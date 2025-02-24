-- TODO add indexes if needed
-- TODO add constraints , validations
CREATE TABLE IF NOT EXISTS _user
(
  id        VARCHAR(36) PRIMARY KEY UNIQUE,
  firstname VARCHAR(255),
  lastname  VARCHAR(255),
  email     VARCHAR(255) UNIQUE,
  password  VARCHAR(255),
  role      VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS token
(
  id         VARCHAR(36) PRIMARY KEY UNIQUE,
  token      VARCHAR(500) UNIQUE,
  token_type VARCHAR(50),
  revoked    BOOLEAN,
  expired    BOOLEAN,
  user_id    VARCHAR(36),
  FOREIGN KEY (user_id) REFERENCES _user (id)
);

-- ========================================
-- 1) company (maps to CompanyDto)
-- ========================================
CREATE TABLE IF NOT EXISTS company
(
  idno VARCHAR(13) PRIMARY KEY UNIQUE
);

-- ========================================
-- 2) employee (maps to EmployeeDto)
-- ========================================
CREATE TABLE IF NOT EXISTS employee
(
  idnp VARCHAR(13) PRIMARY KEY UNIQUE
);

-- ========================================
-- 3) insurance_provider_company (maps to InsuranceProviderCompanyDto)
-- ========================================
CREATE TABLE IF NOT EXISTS insurance_provider_company
(
  id           VARCHAR(36) PRIMARY KEY UNIQUE,
  idnx         VARCHAR(13) UNIQUE,
  company_name VARCHAR(50)
);

-- INSERT INTO insurance_provider_company (id, idnx, company_name) VALUES ('8b8b3cb6-245f-498e-86cb-692fceb3a841', '1006600032751', 'Moldasig');
-- INSERT INTO insurance_provider_company (id, idnx, company_name) VALUES ('01f8a611-d469-4db9-8476-05e5c6bf3d25', '1006600032750', 'Asterra');
-- ========================================
-- 4) person (maps to PersonDto)
-- ========================================
CREATE TABLE IF NOT EXISTS person
(
  id           VARCHAR(36) PRIMARY KEY UNIQUE,
  first_name   VARCHAR(50),
  last_name    VARCHAR(50),
  civil_number VARCHAR(13) UNIQUE,
  birth_date   DATE
);

-- ========================================
-- (optional) vehicle (maps to VehicleDto)
-- ========================================
CREATE TABLE IF NOT EXISTS vehicle
(
  id                          VARCHAR(36) PRIMARY KEY UNIQUE,
  registration_certificate_nr VARCHAR(50) NOT NULL ,
  plate_nr                    VARCHAR(20) NOT NULL ,
  brand                       VARCHAR(20),
  model                       VARCHAR(20),
  manufacture_year            VARCHAR(4),
  vin_code                    VARCHAR(50)
);
