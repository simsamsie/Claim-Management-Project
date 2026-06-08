CREATE TABLE `surveyor` (
  `surveyor_id` int NOT NULL,
  `estimate_limit` int DEFAULT NULL,
  `first_name` varchar(255) DEFAULT NULL,
  `last_name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`surveyor_id`)
);


CREATE TABLE `policy` (
  `policy_no` varchar(255) NOT NULL,
  `date_of_insurance` date DEFAULT NULL,
  `email_id` varchar(255) DEFAULT NULL,
  `insured_first_name` varchar(255) DEFAULT NULL,
  `insured_last_name` varchar(255) DEFAULT NULL,
  `status` bit(1) DEFAULT NULL,
  `vehicle_no` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`policy_no`),
  CONSTRAINT `fees_insured_first_name_ck` CHECK (LENGTH(insured_first_name) > 4),
  CONSTRAINT `fees_insured_last_name_ck` CHECK (LENGTH(insured_last_name) > 4),
  CONSTRAINT `policy_policy_no_ck` CHECK (LENGTH(policy_no) = 7),
  CONSTRAINT `policy_date_of_insurance_ck` CHECK (date_of_insurance<now())
);

CREATE TABLE policy_status(
    status_id INT PRIMARY KEY,
    status_name VARCHAR(50)
);

CREATE TABLE `fees` (
  `fee_id` int NOT NULL,
  `estimate_end_limit` int DEFAULT NULL,
  `estimate_start_limit` int DEFAULT NULL,
  `fees` int DEFAULT NULL,
  PRIMARY KEY (`fee_id`),
  CONSTRAINT `claim_details_estimate_end_limit_ck` CHECK (estimate_end_limit >=0),
  CONSTRAINT `claim_details_estimate_start_limit_ck` CHECK (estimate_start_limit >=0),
  CONSTRAINT `claim_details_estimate_start_end_limit_ck` CHECK (estimate_start_limit < estimate_end_limit)
);

CREATE TABLE `claim_details` (
  `claim_id` varchar(255) NOT NULL,
  `amount_approved_by_surveyor` int DEFAULT NULL,
  `claim_status` bit(1) DEFAULT NULL,
  `date_of_accident` date DEFAULT NULL,
  `estimated_loss` int DEFAULT NULL,
  `insurance_company_approval` bit(1) DEFAULT 0,
  `withdraw_claim` bit(1) DEFAULT 0,
  `surveyor_fees` int DEFAULT NULL,
  `policy_no` varchar(255) DEFAULT NULL,
  `surveyor_id` int DEFAULT NULL,
  PRIMARY KEY (`claim_id`),
  CONSTRAINT `FK_claim_details_fees` FOREIGN KEY (`surveyor_fees`) REFERENCES `fees` (`fee_id`),
  CONSTRAINT `FK_claim_details_surveyor` FOREIGN KEY (`surveyor_id`) REFERENCES `surveyor` (`surveyor_id`),
  CONSTRAINT `FK_claim_details_policy` FOREIGN KEY (`policy_no`) REFERENCES `policy` (`policy_no`),
  CONSTRAINT `claim_details_claim_id_ck` CHECK (LENGTH(claim_id) = 10),
  CONSTRAINT `claim_details_claim_status_ck` CHECK (claim_status =0 or claim_status=1),
  CONSTRAINT `claim_details_estimated_loss_ck` CHECK (estimated_loss >=0),
  CONSTRAINT `claim_details_amount_approved_by_surveyor_ck` CHECK (amount_approved_by_surveyor >=0)
);

CREATE TABLE claim_status(
    status_id INT PRIMARY KEY,
    status_name VARCHAR(50)
);

