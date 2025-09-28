CREATE TABLE Vehicle (
    vehicle_id INT PRIMARY KEY,
    make VARCHAR(50),
    model VARCHAR(50),
    plate_number VARCHAR(20)
);
INSERT INTO Vehicle (vehicle_id, make, model, plate_number) VALUES (1, 'Toyota', 'Corolla', 'ABC123');
INSERT INTO Vehicle (vehicle_id, make, model, plate_number) VALUES (2, 'Honda', 'Civic', 'XYZ789');
CREATE TABLE Adminn (
    tracking_id INT,
    order_id INT,
    vehicle_id INT,
    billing_id INT,
    customer_id INT,
    driver_id INT,
    admin_id INT PRIMARY KEY,
    adminname VARCHAR(50) NOT NULL,
    adminpass VARCHAR(50) NOT NULL,
    FOREIGN KEY (tracking_id) REFERENCES Tracking_Record(tracking_id),
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (vehicle_id) REFERENCES vehicle(vehicle_id),
    FOREIGN KEY (billing_id) REFERENCES billing_details(billing_id),
    FOREIGN KEY (customer_id) REFERENCES customerrs(customer_id),
    FOREIGN KEY (driver_id) REFERENCES driver(driver_id)
);


INSERT INTO Adminn (admin_id, adminname, adminpass) VALUES (1, 'areeba', 'mom');

CREATE TABLE Customerrs (
    customer_id INT PRIMARY KEY,
    order_id INT,
    billing_id INT,
    cusname VARCHAR(50) NOT NULL,
    cuspass VARCHAR(50) NOT NULL,
    cusaddress VARCHAR(30),
    cuscontact VARCHAR(20),
    FOREIGN KEY (order_id) REFERENCES Orders(order_id),
    FOREIGN KEY (billing_id) REFERENCES Billing_Details(billing_id)
);
-- 1. Adding driver_id column to Customerrs table
ALTER TABLE Customerrs
ADD driver_id INT;

-- 2. Adding the foreign key constraint for driver_id in Customerrs table
ALTER TABLE Customerrs
ADD CONSTRAINT fk_driver
FOREIGN KEY (driver_id) REFERENCES Driver(driver_id);
INSERT INTO Customerrs (customer_id, cusname, cuspass, cusaddress, cuscontact) VALUES (1, 'cus1', 'cus123', 'NY', '56775');
INSERT INTO Customerrs (customer_id, cusname, cuspass, cusaddress, cuscontact) VALUES (2, 'cus2', 'cus456', 'EY', '598775');

CREATE TABLE Driver (
    driver_id INT PRIMARY KEY,
    vehicle_id INT,
    order_id INT,
    customer_id INT,
    driname VARCHAR(50) NOT NULL,
    dripass VARCHAR(50) NOT NULL,
    dricontact VARCHAR(20),
    licenseNo VARCHAR(20),
    FOREIGN KEY (vehicle_id) REFERENCES Vehicle(vehicle_id),
    FOREIGN KEY (customer_id) REFERENCES Customerrs(customer_id),
    FOREIGN KEY (order_id) REFERENCES Orders(order_id)
);

INSERT INTO Driver (driver_id, driname, dripass, dricontact, licenseNo) VALUES (1, 'dri1', 'dri123', '98876', 'AD456');
INSERT INTO Driver (driver_id, driname, dripass, dricontact, licenseNo) VALUES (2, 'dri2', 'dri456', '1066', 'frd6');



CREATE TABLE Tracking_Record (
    tracking_id INT PRIMARY KEY,
    current_location VARCHAR(100),
    status VARCHAR(20)
);

INSERT INTO Tracking_Record (tracking_id, current_location, status) VALUES (1, 'Location A', 'In Transit');
INSERT INTO Tracking_Record (tracking_id, current_location, status) VALUES (2, 'Location B', 'Reached');

SELECT * FROM Adminn;
SELECT * FROM Customerrs;
SELECT * FROM Driver;
SELECT * FROM Vehicle;
SELECT * FROM Orders;
SELECT * FROM Billing_Details;
SELECT * FROM Tracking_Record;



-- 3. Create a trigger to assign a driver to a customer when a new customer is added
CREATE OR REPLACE TRIGGER assign_driver_to_customer
AFTER INSERT ON Customerrs
FOR EACH ROW
DECLARE
    v_driver_id INT;
BEGIN
    -- Find an available driver (this logic can be more sophisticated based on your business rules)
    SELECT driver_id INTO v_driver_id
    FROM Driver
    WHERE customer_id IS NULL
    AND ROWNUM = 1; -- This ensures only one driver is picked

    -- Assign the driver to the customer
    UPDATE Driver
    SET customer_id = :NEW.customer_id
    WHERE driver_id = v_driver_id;

    -- Update the customer with the assigned driver's ID
    UPDATE Customerrs
    SET driver_id = v_driver_id
    WHERE customer_id = :NEW.customer_id;
END;
/
CREATE OR REPLACE TRIGGER assign_driver_to_customer
BEFORE INSERT ON Customerrs
FOR EACH ROW
DECLARE
    v_driver_id INT;
BEGIN
    -- Find an available driver (this logic can be more sophisticated based on your business rules)
    SELECT driver_id INTO v_driver_id
    FROM Driver
    WHERE customer_id IS NULL
    AND ROWNUM = 1; -- This ensures only one driver is picked

    -- Assign the driver to the customer
    :NEW.driver_id := v_driver_id;
END;
/

drop view customer_view;
SELECT *
FROM Customer_View
WHERE   customer_id = 1;

CREATE OR REPLACE VIEW Customer_View AS
SELECT 
    c.customer_id,
    d.driname AS driver_name,
    d.dricontact AS driver_contact,
    v.make AS vehicle_make,
    v.model AS vehicle_model,
    v.plate_number AS vehicle_plate_number
FROM 
    Customerrs c
JOIN 
    Driver d ON c.driver_id = d.driver_id
JOIN 
    Vehicle v ON d.vehicle_id = v.vehicle_id;


select * from Driver_View where driver_id=3;
CREATE OR REPLACE VIEW Driver_View AS
SELECT 
    d.driver_id,
    c.cusname AS customer_name,
    c.cusaddress AS customer_address,
    c.cuscontact AS customer_contact,
    v.make AS vehicle_make,
    v.model AS vehicle_model,
    v.plate_number AS vehicle_plate_number
FROM 
    Customerrs c
JOIN 
    Driver d ON c.driver_id = d.driver_id
JOIN 
    Vehicle v ON d.vehicle_id = v.vehicle_id;



-- ensuring that an order cannot be assigned to a driver without a vehicle.
CREATE OR REPLACE TRIGGER check_driver_vehicle
BEFORE INSERT OR UPDATE ON Driver
FOR EACH ROW
BEGIN
    IF :NEW.vehicle_id IS NULL THEN
        RAISE_APPLICATION_ERROR(-20001, 'Cannot assign driver without a vehicle.');
    END IF;
END;
/








--CREATE TABLE Orders (
    order_id INT PRIMARY KEY,
  
    status VARCHAR(20),
    from_location VARCHAR(100),
    to_location VARCHAR(100),
    order_amount INT,
    delivery_date DATE,
   
    CONSTRAINT status_check CHECK (status IN ('Placed', 'In Progress', 'Completed'))
);


--CREATE TABLE Billing_Details (
    billing_id INT PRIMARY KEY,
    total_amount DECIMAL(10,2),
    payment_status VARCHAR(10)
  
);


--CREATE TABLE Manufacturing_Centre (
    centre_id INT PRIMARY KEY,
    location VARCHAR(100),
    capacity INT
);

--CREATE TABLE Company (
    company_id INT PRIMARY KEY,
    company_name VARCHAR(100),
    headquarters_location VARCHAR(100)
);


--ALTER TABLE Adminn
ADD  centre_id INT 
ADD CONSTRAINT fk_manufacturing_centre FOREIGN KEY (centre_id) REFERENCES Manufacturing_Centre(centre_id);

--alter table adminn
add company_id int
add constraint fk_company foreign key (company_id) references company(company_id);

--UPDATE Adminn SET manufacturing_centre_id = 1, company_id = 1 WHERE admin_id = 1;
--SELECT Orders.order_id, Orders.status, Orders.from_location, Orders.to_location, Orders.order_amount,
       Customerrs.cusname, Customerrs.cusaddress, Customerrs.cuscontact
FROM Orders
JOIN Customerrs ON Orders.order_id = Customerrs.order_id;

--CREATE OR REPLACE VIEW Order_Status_View AS
SELECT Orders.order_id, Orders.status AS order_status,
       Tracking_Record.current_location AS delivery_location,
       Tracking_Record.status AS delivery_status
FROM Orders
JOIN Tracking_Record ON Orders.order_id = Tracking_Record.tracking_id;
select * from Order_Status_View;
-- View for pending orders
--CREATE OR REPLACE VIEW Pending_Orders AS
SELECT * 
FROM Orders
WHERE status = 'Placed';
select * from Pending_Orders ;
-- View for completed orders
--CREATE OR REPLACE VIEW Completed_Orders AS
SELECT * 
FROM Orders
WHERE status = 'Completed';
select * from Completed_Orders;

--CREATE OR REPLACE VIEW Admin_Drivers AS
SELECT d.driver_id, d.driname, d.dricontact, v.make, v.model, v.plate_number
FROM Driver d
LEFT JOIN Vehicle v ON d.vehicle_id = v.vehicle_id;
select * from Admin_Drivers;

-- First, add a new column to the Customerrs table
--ALTER TABLE Customerrs
-- Then, insert a new record into the Customerrs table including the email
