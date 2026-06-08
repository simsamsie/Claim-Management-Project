INSERT INTO `policy` (`policy_no`, `date_of_insurance`, `email_id`, `insured_first_name`, `insured_last_name`, `status`, `vehicle_no`) VALUES ('RATS023', '2023-04-12', 'seema@gmail.com', 'SEEMA', 'RANIZ', 1, 'TS09UJ7861');
INSERT INTO `policy` (`policy_no`, `date_of_insurance`, `email_id`, `insured_first_name`, `insured_last_name`, `status`, `vehicle_no`) VALUES ('SITS123', '2023-04-12', 'rohan@gmail.com', 'ROHAN', 'SINGH', 1, 'TS13UJ7862');
INSERT INTO `policy` (`policy_no`, `date_of_insurance`, `email_id`, `insured_first_name`, `insured_last_name`, `status`, `vehicle_no`) VALUES ('FATS223', '2023-04-12', 'faizan@gmail.com', 'MOHAMMAD', 'FAIZAN', 1, 'TS29UJ7863');
INSERT INTO `policy` (`policy_no`, `date_of_insurance`, `email_id`, `insured_first_name`, `insured_last_name`, `status`, `vehicle_no`) VALUES ('JATS323', '2023-02-09', 'ankit@gmail.com',  'ANKIT', 'JAMBHULKAR', 1, 'TS29UJ7864');
INSERT INTO `policy` (`policy_no`, `date_of_insurance`, `email_id`, `insured_first_name`, `insured_last_name`, `status`, `vehicle_no`) VALUES ('KUTS423', '2022-06-12', 'krishna@gmail.com',  'KRISHNA', 'KUMAR', 1, 'TS29UJ7865');
INSERT INTO `policy` (`policy_no`, `date_of_insurance`, `email_id`, `insured_first_name`, `insured_last_name`, `status`, `vehicle_no`) VALUES ('RATS523', '2023-03-05', 'adarsh@gmail.com',  'ADARSH', 'RAIZADA', 1, 'TS29UJ7866');
INSERT INTO `policy` (`policy_no`, `date_of_insurance`, `email_id`, `insured_first_name`, `insured_last_name`, `status`, `vehicle_no`) VALUES ('RATS623', '2023-04-12', 'harsh@gmail.com',  'HARSH', 'RAJPUT', 1, 'TS29UJ7867');

INSERT INTO policy_status VALUES (1,'ACTIVE');
INSERT INTO policy_status VALUES (2,'EXPIRED');
INSERT INTO policy_status VALUES (3,'CANCELLED');

INSERT INTO `surveyor` (`surveyor_id`, `estimate_limit`, `first_name`, `last_name`) VALUES ('1', '12000', 'PRANJAL', 'SINGH');
INSERT INTO `surveyor` (`surveyor_id`, `estimate_limit`, `first_name`, `last_name`) VALUES ('2', '14000', 'AKHAND', 'SINGHANIA');
INSERT INTO `surveyor` (`surveyor_id`, `estimate_limit`, `first_name`, `last_name`) VALUES ('3', '16000', 'ROYAL', 'KUMAR');


INSERT INTO `fees` (`fee_id`, `estimate_end_limit`, `estimate_start_limit`, `fees`) VALUES ('1', '10000', '5000', '1000');
INSERT INTO `fees` (`fee_id`, `estimate_end_limit`, `estimate_start_limit`, `fees`) VALUES ('2', '20000', '10000', '2000');
INSERT INTO `fees` (`fee_id`, `estimate_end_limit`, `estimate_start_limit`, `fees`) VALUES ('3', '70000', '20000', '7000');


INSERT INTO `claim_details` (`claim_id`, `claim_status`, `estimated_loss`, `policy_no`,`date_of_accident`,`surveyor_id`) VALUES ('CLRATS2023', 1, '12000', 'RATS023','2023-04-12', 2);
INSERT INTO `claim_details` (`claim_id`, `claim_status`, `estimated_loss`, `policy_no`,`date_of_accident`,`surveyor_id`) VALUES ('CLSITS2023', 1, '15000', 'SITS123','2023-04-17', 3);
INSERT INTO `claim_details` (`claim_id`, `claim_status`, `estimated_loss`, `policy_no`,`date_of_accident`,`surveyor_id`) VALUES ('CLKUTS2023', 1, '14000', 'KUTS423','2023-04-12', 2);

INSERT INTO claim_status VALUES (1,'NEW');
INSERT INTO claim_status VALUES (2,'SURVEYOR_ASSIGNED');
INSERT INTO claim_status VALUES (3,'UNDER_REVIEW');
INSERT INTO claim_status VALUES (4,'APPROVED');
INSERT INTO claim_status VALUES (5,'REJECTED');
INSERT INTO claim_status VALUES (6,'WITHDRAWN');
INSERT INTO claim_status VALUES (7,'CLOSED');