CREATE DATABASE VehicleRentalDB;
USE VehicleRentalDB;

CREATE TABLE [User] (
    User_ID        VARCHAR(10)   NOT NULL,
    First_Name     NVARCHAR(50)  NOT NULL,
    Last_Name      NVARCHAR(50)  NOT NULL,
    Email          VARCHAR(100)  NOT NULL,
    Created_At     DATETIME2     NOT NULL,
    Gender         VARCHAR(10)   NOT NULL,
    Date_Of_Birth  DATE          NOT NULL,
    Password_Hash  VARCHAR(100)  NOT NULL,
    National_ID    CHAR(14)      NOT NULL,
    CONSTRAINT PK_User PRIMARY KEY (User_ID),
    CONSTRAINT UQ_User_Email UNIQUE (Email),
    CONSTRAINT UQ_User_National_ID UNIQUE (National_ID)
);

INSERT INTO [User] (User_ID,First_Name,Last_Name, Email,Created_At,Gender,Date_Of_Birth,Password_Hash,National_ID) VALUES
('U001', N'Ahmed', N'Fahmy', 'ahmed.fahmy01@gmail.com', '2024-01-05 09:00:00', 'Male', '1985-01-01', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28501010100014'),
('U002', N'Salma', N'Nassar', 'salma.nassar02@gmail.com', '2024-01-21 10:07:00', 'Female', '1986-04-06', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28604060200025'),
('U003', N'Mohamed', N'Ragab', 'mohamed.ragab03@gmail.com', '2024-02-06 11:14:00', 'Male', '1987-07-11', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28707110300036'),
('U004', N'Menna', N'Ghoneim', 'menna.ghoneim04@gmail.com', '2024-02-22 12:21:00', 'Female', '1988-10-16', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28810160400048'),
('U005', N'Mahmoud', N'Sabry', 'mahmoud.sabry05@gmail.com', '2024-03-09 13:28:00', 'Male', '1989-01-21', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28901210500054'),
('U006', N'Yara', N'El-Gohary', 'yara.elgohary06@gmail.com', '2024-03-25 14:35:00', 'Female', '1990-04-26', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29004260600069'),
('U007', N'Mostafa', N'Hosny', 'mostafa.hosny07@gmail.com', '2024-04-10 15:42:00', 'Male', '1991-07-04', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29107040700075'),
('U008', N'Roqia', N'Yaser', 'roqia.yaser08@gmail.com', '2024-04-26 16:49:00', 'Female', '1992-10-09', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29210090800080'),
('U009', N'Youssef', N'Ibrahim', 'youssef.ibrahim09@gmail.com', '2024-05-12 17:56:00', 'Male', '1993-01-14', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29301140900093'),
('U010', N'Lina', N'Mansour', 'lina.mansour10@gmail.com', '2024-05-28 09:03:00', 'Female', '1994-04-19', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29404191000103'),
('U011', N'Omar', N'Tawfik', 'omar.tawfik11@gmail.com', '2024-06-13 10:10:00', 'Male', '1995-07-24', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29507241100113'),
('U012', N'Aya', N'Zaki', 'aya.zaki12@gmail.com', '2024-06-29 11:17:00', 'Female', '1996-10-02', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29610021200123'),
('U013', N'Ali', N'Kamal', 'ali.kamal13@gmail.com', '2024-07-15 12:24:00', 'Male', '1997-01-07', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29701071300133'),
('U014', N'Mariam', N'El-Sayed', 'mariam.elsayed14@gmail.com', '2024-07-31 13:31:00', 'Female', '1998-04-12', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29804121400142'),
('U015', N'Hassan', N'Fouad', 'hassan.fouad15@gmail.com', '2024-08-16 14:38:00', 'Male', '1999-07-17', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29907171500154'),
('U016', N'Nada', N'Abdel-Aziz', 'nada.abdelaziz16@gmail.com', '2024-09-01 15:45:00', 'Female', '2000-10-22', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30010221600162'),
('U017', N'Tarek', N'El-Masry', 'tarek.elmasry17@gmail.com', '2024-09-17 16:52:00', 'Male', '2001-01-27', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30101271700176'),
('U018', N'Hana', N'Farouk', 'hana.farouk18@gmail.com', '2024-10-03 17:59:00', 'Female', '2002-04-05', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30204051800180'),
('U019', N'Khaled', N'Ramadan', 'khaled.ramadan19@gmail.com', '2024-10-19 09:06:00', 'Male', '2003-07-10', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30307101900194'),
('U020', N'Farida', N'Abdel-Rahman', 'farida.abdelrahman20@gmail.com', '2024-11-04 10:13:00', 'Female', '1985-10-15', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28510152000209'),
('U021', N'Karim', N'Hegazy', 'karim.hegazy21@gmail.com', '2024-11-20 11:20:00', 'Male', '1986-01-20', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28601202100216'),
('U022', N'Dina', N'Salem', 'dina.salem22@gmail.com', '2024-12-06 12:27:00', 'Female', '1987-04-25', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28704252200226'),
('U023', N'Amr', N'Badran', 'amr.badran23@gmail.com', '2024-12-22 13:34:00', 'Male', '1988-07-03', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28807032300234'),
('U024', N'Rania', N'Nabil', 'rania.nabil24@gmail.com', '2025-01-07 14:41:00', 'Female', '1989-10-08', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28910082400246'),
('U025', N'Sherif', N'Shalaby', 'sherif.shalaby25@gmail.com', '2025-01-23 15:48:00', 'Male', '1990-01-13', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29001132500254'),
('U026', N'Shaimaa', N'Fahmy', 'shaimaa.fahmy26@gmail.com', '2025-02-08 16:55:00', 'Female', '1991-04-18', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29104182600263'),
('U027', N'Islam', N'Nassar', 'islam.nassar27@gmail.com', '2025-02-24 17:02:00', 'Male', '1992-07-23', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29207232700276'),
('U028', N'Yasmin', N'Ragab', 'yasmin.ragab28@gmail.com', '2025-03-12 09:09:00', 'Female', '1993-10-01', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29310010100282'),
('U029', N'Sameh', N'Ghoneim', 'sameh.ghoneim29@gmail.com', '2025-03-28 10:16:00', 'Male', '1994-01-06', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29401060200297'),
('U030', N'Heba', N'Sabry', 'heba.sabry30@gmail.com', '2025-04-13 11:23:00', 'Female', '1995-04-11', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29504110300309'),
('U031', N'Adel', N'El-Gohary', 'adel.elgohary31@gmail.com', '2025-04-29 12:30:00', 'Male', '1996-07-16', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29607160400319'),
('U032', N'Amira', N'Hosny', 'amira.hosny32@gmail.com', '2025-05-15 13:37:00', 'Female', '1997-10-21', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29710210500329'),
('U033', N'Fady', N'Yaser', 'fady.yaser33@gmail.com', '2025-05-31 14:44:00', 'Male', '1998-01-26', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29801260600331'),
('U034', N'Eman', N'Ibrahim', 'eman.ibrahim34@gmail.com', '2025-06-16 15:51:00', 'Female', '1999-04-04', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29904040700341'),
('U035', N'Nader', N'Mansour', 'nader.mansour35@gmail.com', '2025-07-02 16:58:00', 'Male', '2000-07-09', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30007090800353'),
('U036', N'Reem', N'Tawfik', 'reem.tawfik36@gmail.com', '2025-07-18 17:05:00', 'Female', '2001-10-14', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30110140900366'),
('U037', N'Ziad', N'Zaki', 'ziad.zaki37@gmail.com', '2025-08-03 09:12:00', 'Male', '2002-01-19', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30201191000374'),
('U038', N'Sara', N'Kamal', 'sara.kamal38@gmail.com', '2025-08-19 10:19:00', 'Female', '2003-04-24', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30304241100380'),
('U039', N'Tamer', N'El-Sayed', 'tamer.elsayed39@gmail.com', '2025-09-04 11:26:00', 'Male', '1985-07-02', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28507021200390'),
('U040', N'Dalia', N'Fouad', 'dalia.fouad40@gmail.com', '2025-09-20 12:33:00', 'Female', '1986-10-07', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28610071300409'),
('U041', N'Hesham', N'Abdel-Aziz', 'hesham.abdelaziz41@gmail.com', '2025-10-06 13:40:00', 'Male', '1987-01-12', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28701121400412'),
('U042', N'Passant', N'El-Masry', 'passant.elmasry42@gmail.com', '2025-10-22 14:47:00', 'Female', '1988-04-17', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28804171500420'),
('U043', N'Ayman', N'Farouk', 'ayman.farouk43@gmail.com', '2025-11-07 15:54:00', 'Male', '1989-07-22', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28907221600438'),
('U044', N'Nesma', N'Ramadan', 'nesma.ramadan44@gmail.com', '2025-11-23 16:01:00', 'Female', '1990-10-27', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29010271700441'),
('U045', N'Bassem', N'Abdel-Rahman', 'bassem.abdelrahman45@gmail.com', '2025-12-09 17:08:00', 'Male', '1991-01-05', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29101051800459'),
('U046', N'Ghada', N'Hegazy', 'ghada.hegazy46@gmail.com', '2025-12-25 09:15:00', 'Female', '1992-04-10', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29204101900463'),
('U047', N'Wael', N'Salem', 'wael.salem47@gmail.com', '2026-01-10 10:22:00', 'Male', '1993-07-15', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29307152000478'),
('U048', N'Rana', N'Badran', 'rana.badran48@gmail.com', '2026-01-26 11:29:00', 'Female', '1994-10-20', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29410202100485'),
('U049', N'Hany', N'Nabil', 'hany.nabil49@gmail.com', '2026-02-11 12:36:00', 'Male', '1995-01-25', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29501252200498'),
('U050', N'Nour', N'Shalaby', 'nour.shalaby50@gmail.com', '2026-02-27 13:43:00', 'Female', '1996-04-03', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29604032300503');

CREATE TABLE Owner(
Owner_ID  VARCHAR(10) PRIMARY KEY,
First_Name VARCHAR(50) NOT NULL,
Last_Name VARCHAR(50) NOT NULL,
Email VARCHAR(100) NOT NULL UNIQUE,
City VARCHAR(20) NULL,
Street VARCHAR(100) NULL,
Building_No INT NULL,
Password_Hash  VARCHAR(100)  NOT NULL
);

INSERT INTO Owner (Owner_ID,First_Name,Last_Name,Email,City,Street, Building_No,Password_Hash) VALUES 
('O001', N'Salma', N'Badran', 'owner.salma01@rentcars-eg.com', N'Alexandria', N'Nile St', 5, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O002', N'Omar', N'Hegazy', 'owner.omar02@rentcars-eg.com', N'Port Said', N'El-Horreya St', 8, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O003', N'Karim', N'Ramadan', 'owner.karim03@rentcars-eg.com', N'Cairo', N'Gamal Abdel Nasser St', 11, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O004', N'Farida', N'El-Masry', 'owner.farida04@rentcars-eg.com', N'Suez', N'El-Gomhoria St', 14, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O005', N'Hesham', N'Fouad', 'owner.hesham05@rentcars-eg.com', N'Banha', N'Mostafa El-Nahhas St', 17, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O006', N'Ahmed', N'Kamal', 'owner.ahmed06@rentcars-eg.com', N'Zagazig', N'Talaat Harb St', 20, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O007', N'Sara', N'Tawfik', 'owner.sara07@rentcars-eg.com', N'Sadat City', N'Port Said St', 23, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O008', N'Karim', N'Ibrahim', 'owner.karim08@rentcars-eg.com', N'Mansoura', N'Salah Salem St', 26, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O009', N'Adel', N'Hosny', 'owner.adel09@rentcars-eg.com', N'Damietta', N'Ahmed Orabi St', 29, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O010', N'Yara', N'Sabry', 'owner.yara10@rentcars-eg.com', N'Giza', N'El-Thawra St', 32, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O011', N'Ahmed', N'Ragab', 'owner.ahmed11@rentcars-eg.com', N'Ismailia', N'Said St', 35, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O012', N'Omar', N'Fahmy', 'owner.omar12@rentcars-eg.com', N'Kafr El-Sheikh', N'El-Nasr St', 38, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O013', N'Rania', N'Nabil', 'owner.rania13@rentcars-eg.com', N'Shibin El-Kom', N'El-Moatamad St', 41, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O014', N'Adel', N'Salem', 'owner.adel14@rentcars-eg.com', N'Menouf', N'El-Hegaz St', 44, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O015', N'Hesham', N'Abdel-Rahman', 'owner.hesham15@rentcars-eg.com', N'Tanta', N'Nile St', 47, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O016', N'Passant', N'Farouk', 'owner.passant16@rentcars-eg.com', N'Fayoum', N'El-Horreya St', 50, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O017', N'Omar', N'Abdel-Aziz', 'owner.omar17@rentcars-eg.com', N'Alexandria', N'Gamal Abdel Nasser St', 53, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O018', N'Karim', N'El-Sayed', 'owner.karim18@rentcars-eg.com', N'Port Said', N'El-Gomhoria St', 56, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O019', N'Lina', N'Zaki', 'owner.lina19@rentcars-eg.com', N'Cairo', N'Mostafa El-Nahhas St', 59, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O020', N'Hesham', N'Mansour', 'owner.hesham20@rentcars-eg.com', N'Suez', N'Talaat Harb St', 62, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O021', N'Ahmed', N'Yaser', 'owner.ahmed21@rentcars-eg.com', N'Banha', N'Port Said St', 65, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O022', N'Yasmin', N'El-Gohary', 'owner.yasmin22@rentcars-eg.com', N'Zagazig', N'Salah Salem St', 68, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O023', N'Karim', N'Ghoneim', 'owner.karim23@rentcars-eg.com', N'Sadat City', N'Ahmed Orabi St', 71, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O024', N'Adel', N'Nassar', 'owner.adel24@rentcars-eg.com', N'Mansoura', N'El-Thawra St', 74, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O025', N'Ghada', N'Shalaby', 'owner.ghada25@rentcars-eg.com', N'Damietta', N'Said St', 77, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O026', N'Ahmed', N'Badran', 'owner.ahmed26@rentcars-eg.com', N'Giza', N'El-Nasr St', 80, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O027', N'Omar', N'Hegazy', 'owner.omar27@rentcars-eg.com', N'Ismailia', N'El-Moatamad St', 83, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O028', N'Mariam', N'Ramadan', 'owner.mariam28@rentcars-eg.com', N'Kafr El-Sheikh', N'El-Hegaz St', 86, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O029', N'Adel', N'El-Masry', 'owner.adel29@rentcars-eg.com', N'Shibin El-Kom', N'Nile St', 89, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O030', N'Hesham', N'Fouad', 'owner.hesham30@rentcars-eg.com', N'Menouf', N'El-Horreya St', 92, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O031', N'Amira', N'Kamal', 'owner.amira31@rentcars-eg.com', N'Tanta', N'Gamal Abdel Nasser St', 95, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O032', N'Omar', N'Tawfik', 'owner.omar32@rentcars-eg.com', N'Fayoum', N'El-Gomhoria St', 98, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O033', N'Karim', N'Ibrahim', 'owner.karim33@rentcars-eg.com', N'Alexandria', N'Mostafa El-Nahhas St', 101, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O034', N'Nour', N'Hosny', 'owner.nour34@rentcars-eg.com', N'Port Said', N'Talaat Harb St', 104, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O035', N'Hesham', N'Sabry', 'owner.hesham35@rentcars-eg.com', N'Cairo', N'Port Said St', 107, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O036', N'Ahmed', N'Ragab', 'owner.ahmed36@rentcars-eg.com', N'Suez', N'Salah Salem St', 110, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O037', N'Hana', N'Fahmy', 'owner.hana37@rentcars-eg.com', N'Banha', N'Ahmed Orabi St', 113, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O038', N'Karim', N'Nabil', 'owner.karim38@rentcars-eg.com', N'Zagazig', N'El-Thawra St', 116, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O039', N'Adel', N'Salem', 'owner.adel39@rentcars-eg.com', N'Sadat City', N'Said St', 119, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O040', N'Reem', N'Abdel-Rahman', 'owner.reem40@rentcars-eg.com', N'Mansoura', N'El-Nasr St', 122, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O041', N'Ahmed', N'Farouk', 'owner.ahmed41@rentcars-eg.com', N'Damietta', N'El-Moatamad St', 125, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O042', N'Omar', N'Abdel-Aziz', 'owner.omar42@rentcars-eg.com', N'Giza', N'El-Hegaz St', 128, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O043', N'Menna', N'El-Sayed', 'owner.menna43@rentcars-eg.com', N'Ismailia', N'Nile St', 131, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O044', N'Adel', N'Zaki', 'owner.adel44@rentcars-eg.com', N'Kafr El-Sheikh', N'El-Horreya St', 134, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O045', N'Hesham', N'Mansour', 'owner.hesham45@rentcars-eg.com', N'Shibin El-Kom', N'Gamal Abdel Nasser St', 137, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O046', N'Dina', N'Yaser', 'owner.dina46@rentcars-eg.com', N'Menouf', N'El-Gomhoria St', 140, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O047', N'Omar', N'El-Gohary', 'owner.omar47@rentcars-eg.com', N'Tanta', N'Mostafa El-Nahhas St', 143, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O048', N'Karim', N'Ghoneim', 'owner.karim48@rentcars-eg.com', N'Fayoum', N'Talaat Harb St', 146, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O049', N'Dalia', N'Nassar', 'owner.dalia49@rentcars-eg.com', N'Alexandria', N'Port Said St', 149, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
('O050', N'Hesham', N'Shalaby', 'owner.hesham50@rentcars-eg.com', N'Port Said', N'Salah Salem St', 152, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697');

CREATE TABLE Owner_Phone(
Owner_ID  VARCHAR(10) NOT NULL,
Phone_Number VARCHAR(20) NOT NULL,
PRIMARY KEY(Owner_ID, Phone_Number),
FOREIGN KEY (Owner_ID) REFERENCES Owner(Owner_ID)
)

INSERT INTO Owner_Phone (Owner_ID,Phone_Number) VALUES 
('O001', '01116451583'),
('O001', '01140789843'),
('O002', '01500214929'),
('O003', '01509670604'),
('O003', '01085349652'),
('O004', '01023662307'),
('O004', '01554693958'),
('O005', '01136478484'),
('O005', '01590220365'),
('O006', '01054860249'),
('O007', '01200580458'),
('O008', '01024127467'),
('O009', '01005852320'),
('O009', '01510503536'),
('O010', '01010904369'),
('O010', '01232150994'),
('O011', '01506627672'),
('O012', '01075209990'),
('O013', '01001672127'),
('O013', '01073325137'),
('O014', '01073342660'),
('O014', '01264271159'),
('O015', '01101523005'),
('O015', '01293232269'),
('O016', '01026084980'),
('O016', '01205429863'),
('O016', '01200805092'),
('O017', '01093131232'),
('O017', '01526706994'),
('O018', '01247904692'),
('O019', '01246446038'),
('O019', '01570561168'),
('O019', '01151725665'),
('O020', '01156622384'),
('O021', '01265746943'),
('O022', '01575724311'),
('O023', '01009667817'),
('O023', '01076102998'),
('O024', '01094320061'),
('O025', '01167034318'),
('O026', '01074853983'),
('O026', '01236752819'),
('O027', '01173390286'),
('O027', '01169113776'),
('O028', '01057933185'),
('O029', '01016896635'),
('O029', '01157573913'),
('O030', '01001541805'),
('O031', '01086353707'),
('O031', '01185713384'),
('O032', '01088753154'),
('O033', '01109669253'),
('O034', '01110320343'),
('O034', '01241873642'),
('O035', '01535722821'),
('O036', '01000529671'),
('O037', '01078867818'),
('O037', '01206557666'),
('O038', '01022393021'),
('O039', '01068119657'),
('O039', '01548109271'),
('O040', '01001414599'),
('O040', '01161265461'),
('O041', '01102501246'),
('O041', '01237125662'),
('O042', '01023681094'),
('O042', '01145531858'),
('O043', '01575048814'),
('O044', '01131657229'),
('O045', '01125454029'),
('O045', '01208178265'),
('O046', '01103202083'),
('O047', '01215398390'),
('O048', '01009031905'),
('O049', '01143424563'),
('O049', '01575410819'),
('O050', '01034281084'),
('O050', '01589981497');

CREATE TABLE Vehicle (
    Vehicle_ID     VARCHAR(10)    NOT NULL PRIMARY KEY,
    owner_id       VARCHAR(10)    NOT NULL,
    Brand          NVARCHAR(40)   NOT NULL,
    Color          NVARCHAR(30)   NOT NULL,
    Availability   VARCHAR(15)    NOT NULL,
    Price_Per_Day  DECIMAL(10, 2) NOT NULL,
    Model          NVARCHAR(40)   NOT NULL,
    Vehicle_Type   VARCHAR(20)    NOT NULL,
    Image_Path     VARCHAR(100)   NOT NULL,
    CONSTRAINT FK_Vehicle_Owner FOREIGN KEY (Owner_ID) REFERENCES Owner(Owner_ID),
    CONSTRAINT CK_Vehicle_Price CHECK (Price_Per_Day > 0),
    CONSTRAINT CK_Vehicle_Avail CHECK (Availability IN ('Available', 'Rented', 'Maintenance'))
);

INSERT INTO Vehicle (Vehicle_ID,Owner_ID,Brand,Color,Availability,Price_Per_Day,Model,Vehicle_Type,Image_Path)VALUES
('V001', 'O009', N'Chevrolet', N'White', 'Rented', 2250.00, N'Aveo', 'Car', 'images/cars/V001.png'),
('V002', 'O026', N'Honda', N'Grey', 'Available', 1100.00, N'Civic', 'Car', 'images/cars/V002.png'),
('V003', 'O006', N'Nissan', N'Dark Blue', 'Available', 1850.00, N'Sentra', 'Car', 'images/cars/V003.png'),
('V004', 'O006', N'MG', N'Black', 'Rented', 1400.00, N'MG ZS', 'Car', 'images/cars/V004.png'),
('V005', 'O022', N'Hyundai', N'Red', 'Available', 2200.00, N'Accent', 'Car', 'images/cars/V005.png'),
('V006', 'O010', N'Skoda', N'Beige', 'Available', 750.00, N'Octavia', 'Car', 'images/cars/V006.png'),
('V007', 'O014', N'Mitsubishi', N'Silver', 'Available', 2250.00, N'Attrage', 'Car', 'images/cars/V007.png'),
('V008', 'O021', N'Fiat', N'Blue', 'Available', 2500.00, N'Tipo', 'Car', 'images/cars/V008.png'),
('V009', 'O031', N'Peugeot', N'White', 'Available', 1150.00, N'208', 'Car', 'images/cars/V009.png'),
('V010', 'O029', N'Kia', N'Grey', 'Available', 950.00, N'Cerato', 'Car', 'images/cars/V010.png'),
('V011', 'O014', N'Toyota', N'Dark Blue', 'Available', 2050.00, N'Corolla', 'Car', 'images/cars/V011.png'),
('V012', 'O019', N'Renault', N'Black', 'Maintenance', 850.00, N'Logan', 'Car', 'images/cars/V012.png'),
('V013', 'O008', N'Suzuki', N'Red', 'Maintenance', 1850.00, N'Dzire', 'Car', 'images/cars/V013.png'),
('V014', 'O011', N'Chery', N'Beige', 'Available', 1450.00, N'Tiggo 4', 'Car', 'images/cars/V014.png'),
('V015', 'O004', N'BYD', N'Silver', 'Available', 1250.00, N'F3', 'Car', 'images/cars/V015.png'),
('V016', 'O007', N'Opel', N'Blue', 'Available', 2350.00, N'Corsa', 'Car', 'images/cars/V016.png'),
('V017', 'O024', N'Seat', N'White', 'Available', 1300.00, N'Ibiza', 'Car', 'images/cars/V017.png'),
('V018', 'O030', N'Volkswagen', N'Grey', 'Available', 1500.00, N'Polo', 'Car', 'images/cars/V018.png'),
('V019', 'O008', N'Ford', N'Dark Blue', 'Available', 1500.00, N'Figo', 'Car', 'images/cars/V019.png'),
('V020', 'O033', N'Lada', N'Black', 'Available', 700.00, N'Granta', 'Car', 'images/cars/V020.png'),
('V021', 'O001', N'Chevrolet', N'Red', 'Available', 1700.00, N'Aveo', 'Car', 'images/cars/V021.png'),
('V022', 'O034', N'Honda', N'Beige', 'Available', 2350.00, N'Civic', 'Car', 'images/cars/V022.png'),
('V023', 'O005', N'Nissan', N'Silver', 'Available', 1700.00, N'Sentra', 'Car', 'images/cars/V023.png'),
('V024', 'O012', N'MG', N'Blue', 'Available', 900.00, N'MG ZS', 'Car', 'images/cars/V024.png'),
('V025', 'O013', N'Hyundai', N'White', 'Available', 1950.00, N'Accent', 'Car', 'images/cars/V025.png'),
('V026', 'O002', N'Skoda', N'Grey', 'Maintenance', 1200.00, N'Octavia', 'Car', 'images/cars/V026.png'),
('V027', 'O009', N'Mitsubishi', N'Dark Blue', 'Available', 1500.00, N'Attrage', 'Car', 'images/cars/V027.png'),
('V028', 'O002', N'Fiat', N'Black', 'Available', 1300.00, N'Tipo', 'Car', 'images/cars/V028.png'),
('V029', 'O015', N'Peugeot', N'Red', 'Available', 2250.00, N'208', 'Car', 'images/cars/V029.png'),
('V030', 'O012', N'Kia', N'Beige', 'Available', 1300.00, N'Cerato', 'Car', 'images/cars/V030.png'),
('V031', 'O004', N'Toyota', N'Silver', 'Available', 2350.00, N'Corolla', 'Car', 'images/cars/V031.png'),
('V032', 'O020', N'Renault', N'Blue', 'Available', 1050.00, N'Logan', 'Car', 'images/cars/V032.png'),
('V033', 'O013', N'Suzuki', N'White', 'Maintenance', 1900.00, N'Dzire', 'Car', 'images/cars/V033.png'),
('V034', 'O007', N'Chery', N'Grey', 'Available', 1050.00, N'Tiggo 4', 'Car', 'images/cars/V034.png'),
('V035', 'O028', N'BYD', N'Dark Blue', 'Available', 950.00, N'F3', 'Car', 'images/cars/V035.png'),
('V036', 'O017', N'Opel', N'Black', 'Available', 2550.00, N'Corsa', 'Car', 'images/cars/V036.png'),
('V037', 'O032', N'Seat', N'Red', 'Available', 1600.00, N'Ibiza', 'Car', 'images/cars/V037.png'),
('V038', 'O010', N'Volkswagen', N'Beige', 'Available', 2250.00, N'Polo', 'Car', 'images/cars/V038.png'),
('V039', 'O003', N'Ford', N'Silver', 'Maintenance', 900.00, N'Figo', 'Car', 'images/cars/V039.png'),
('V040', 'O005', N'Lada', N'Blue', 'Available', 750.00, N'Granta', 'Car', 'images/cars/V040.png'),
('V041', 'O016', N'Chevrolet', N'White', 'Available', 2100.00, N'Aveo', 'Car', 'images/cars/V041.png'),
('V042', 'O011', N'Honda', N'Grey', 'Available', 2350.00, N'Civic', 'Car', 'images/cars/V042.png'),
('V043', 'O027', N'Nissan', N'Dark Blue', 'Rented', 2250.00, N'Sentra', 'Car', 'images/cars/V043.png'),
('V044', 'O001', N'MG', N'Black', 'Available', 950.00, N'MG ZS', 'Car', 'images/cars/V044.png'),
('V045', 'O015', N'Hyundai', N'Red', 'Available', 1900.00, N'Accent', 'Car', 'images/cars/V045.png'),
('V046', 'O018', N'Skoda', N'Beige', 'Rented', 2300.00, N'Octavia', 'Car', 'images/cars/V046.png'),
('V047', 'O025', N'Mitsubishi', N'Silver', 'Available', 2050.00, N'Attrage', 'Car', 'images/cars/V047.png'),
('V048', 'O023', N'Fiat', N'Blue', 'Available', 1050.00, N'Tipo', 'Car', 'images/cars/V048.png'),
('V049', 'O035', N'Peugeot', N'White', 'Available', 2550.00, N'208', 'Car', 'images/cars/V049.png'),
('V050', 'O003', N'Kia', N'Grey', 'Available', 2250.00, N'Cerato', 'Car', 'images/cars/V050.png');

CREATE TABLE BOOKING (
    Booking_ID       VARCHAR(10) PRIMARY KEY,
    user_id          VARCHAR(10) NOT NULL,
    vehicle_id       VARCHAR(10) NOT NULL,
    start_datetime   DATETIME2 NOT NULL,
    end_datetime     DATETIME2 NOT NULL,
    booking_status   VARCHAR(20) NOT NULL,
    total_cost       DECIMAL(10,2),
    CONSTRAINT FK_Booking_User  FOREIGN KEY
    (user_id) REFERENCES [USER](User_id),
    CONSTRAINT FK_Booking_Vehicle  FOREIGN KEY 
    (vehicle_id) REFERENCES Vehicle(Vehicle_ID)
);

INSERT INTO BOOKING (Booking_ID,user_id,vehicle_id,start_datetime,end_datetime,booking_status,total_cost) VALUES
('B001', 'U022', 'V035', '2025-02-04 12:49:00', '2025-02-10 12:49:00', 'Completed', 5700.00),
('B002', 'U019', 'V022', '2025-02-19 10:49:00', '2025-02-21 10:49:00', 'Completed', 4700.00),
('B003', 'U020', 'V023', '2025-03-06 09:21:00', '2025-03-14 09:21:00', 'Completed', 13600.00),
('B004', 'U022', 'V009', '2025-03-22 16:21:00', '2025-03-29 16:21:00', 'Completed', 8050.00),
('B005', 'U019', 'V032', '2025-04-04 16:07:00', '2025-04-06 16:07:00', 'Cancelled', 2100.00),
('B006', 'U002', 'V019', '2025-04-20 11:21:00', '2025-05-01 11:21:00', 'Completed', 16500.00),
('B007', 'U010', 'V013', '2025-04-29 15:07:00', '2025-05-01 15:07:00', 'Completed', 3700.00),
('B008', 'U024', 'V031', '2025-05-15 15:42:00', '2025-05-22 15:42:00', 'Completed', 16450.00),
('B009', 'U016', 'V006', '2025-06-02 13:00:00', '2025-06-13 13:00:00', 'Completed', 8250.00),
('B010', 'U023', 'V025', '2025-06-13 12:49:00', '2025-06-26 12:49:00', 'Completed', 25350.00),
('B011', 'U023', 'V001', '2025-06-29 09:00:00', '2025-07-12 09:00:00', 'Completed', 29250.00),
('B012', 'U012', 'V050', '2025-07-15 14:42:00', '2025-07-29 14:42:00', 'Completed', 31500.00),
('B013', 'U030', 'V015', '2025-07-28 12:28:00', '2025-07-31 12:28:00', 'Completed', 3750.00),
('B014', 'U005', 'V003', '2025-08-10 09:56:00', '2025-08-14 09:56:00', 'Completed', 7400.00),
('B015', 'U012', 'V050', '2025-08-29 10:42:00', '2025-09-08 10:42:00', 'Completed', 22500.00),
('B016', 'U017', 'V015', '2025-09-12 09:35:00', '2025-09-16 09:35:00', 'Completed', 5000.00),
('B017', 'U013', 'V035', '2025-09-26 16:28:00', '2025-09-28 16:28:00', 'Cancelled', 1900.00),
('B018', 'U014', 'V044', '2025-10-07 15:49:00', '2025-10-11 15:49:00', 'Completed', 3800.00),
('B019', 'U036', 'V012', '2025-10-23 14:21:00', '2025-10-27 14:21:00', 'Completed', 3400.00),
('B020', 'U033', 'V011', '2025-11-07 16:56:00', '2025-11-18 16:56:00', 'Completed', 22550.00),
('B021', 'U035', 'V032', '2025-11-23 16:35:00', '2025-11-30 16:35:00', 'Completed', 7350.00),
('B022', 'U025', 'V039', '2025-12-07 12:42:00', '2025-12-10 12:42:00', 'Completed', 2700.00),
('B023', 'U034', 'V019', '2025-12-19 16:49:00', '2026-01-01 16:49:00', 'Completed', 19500.00),
('B024', 'U035', 'V036', '2026-01-02 15:35:00', '2026-01-15 15:35:00', 'Completed', 33150.00),
('B025', 'U024', 'V032', '2026-01-21 14:28:00', '2026-02-03 14:28:00', 'Completed', 13650.00),
('B026', 'U024', 'V001', '2026-02-06 14:00:00', '2026-02-10 14:00:00', 'Completed', 9000.00),
('B027', 'U032', 'V043', '2026-02-21 13:07:00', '2026-02-26 13:07:00', 'Cancelled', 11250.00),
('B028', 'U050', 'V009', '2026-03-08 10:56:00', '2026-03-21 10:56:00', 'Completed', 14950.00),
('B029', 'U003', 'V007', '2026-03-18 15:42:00', '2026-03-28 15:42:00', 'Completed', 22500.00),
('B030', 'U020', 'V010', '2026-04-02 09:07:00', '2026-04-10 09:07:00', 'Completed', 7600.00),
('B031', 'U035', 'V027', '2026-04-16 15:07:00', '2026-04-28 15:07:00', 'Completed', 18000.00),
('B032', 'U033', 'V007', '2026-05-04 13:21:00', '2026-05-13 13:21:00', 'Completed', 20250.00),
('B033', 'U036', 'V027', '2026-05-16 09:00:00', '2026-05-21 09:00:00', 'Completed', 7500.00),
('B034', 'U049', 'V010', '2026-05-28 16:56:00', '2026-06-08 16:56:00', 'Completed', 10450.00),
('B035', 'U012', 'V012', '2026-06-13 09:56:00', '2026-06-20 09:56:00', 'Completed', 5950.00),
('B036', 'U023', 'V010', '2026-07-02 16:28:00', '2026-07-10 16:28:00', 'Completed', 7600.00),
('B037', 'U033', 'V020', '2026-07-13 15:49:00', '2026-07-22 15:49:00', 'Completed', 6300.00),
('B038', 'U022', 'V043', '2026-07-30 13:21:00', '2026-08-08 13:21:00', 'Completed', 20250.00),
('B039', 'U024', 'V040', '2026-08-14 12:07:00', '2026-08-22 12:07:00', 'Completed', 6000.00),
('B040', 'U036', 'V044', '2026-08-26 12:21:00', '2026-09-07 12:21:00', 'Completed', 11400.00),
('B041', 'U021', 'V023', '2026-09-13 11:00:00', '2026-09-25 11:00:00', 'Cancelled', 20400.00),
('B042', 'U050', 'V013', '2026-09-27 11:00:00', '2026-09-30 11:00:00', 'Completed', 5550.00),
('B043', 'U026', 'V016', '2026-10-13 15:28:00', '2026-10-27 15:28:00', 'Completed', 32900.00),
('B044', 'U029', 'V013', '2026-10-24 09:56:00', '2026-11-06 09:56:00', 'Completed', 24050.00),
('B045', 'U011', 'V050', '2026-11-10 16:35:00', '2026-11-12 16:35:00', 'Completed', 4500.00),
('B046', 'U048', 'V018', '2026-11-21 12:14:00', '2026-11-26 12:14:00', 'Completed', 7500.00),
('B047', 'U031', 'V046', '2026-12-09 14:35:00', '2026-12-16 14:35:00', 'Confirmed', 16100.00),
('B048', 'U014', 'V043', '2026-12-19 16:14:00', '2027-01-02 16:14:00', 'Confirmed', 31500.00),
('B049', 'U018', 'V001', '2027-01-03 10:56:00', '2027-01-16 10:56:00', 'Confirmed', 29250.00),
('B050', 'U038', 'V004', '2027-01-19 15:07:00', '2027-01-21 15:07:00', 'Confirmed', 2800.00);

CREATE TABLE Payment (
    Payment_ID VARCHAR(10) PRIMARY KEY,
    Booking_ID VARCHAR(10) NOT NULL,
    amount DECIMAL(10, 2) NOT NULL 
    CHECK (amount >= 0),
    payment_date DATETIME NOT NULL 
    DEFAULT CURRENT_TIMESTAMP,
    payment_method VARCHAR(50) NOT NULL,
    payment_status VARCHAR(30) NOT NULL,
    CONSTRAINT FK_Payment_Booking FOREIGN KEY 
    (Booking_ID)REFERENCES Booking(Booking_ID)
);

INSERT INTO Payment (Payment_ID,Booking_ID,amount,payment_date,payment_method,payment_status)VALUES  
('P001', 'B001', 5700.00, '2025-02-04 12:49:00', 'Cash', 'Paid'),
('P002', 'B002', 4700.00, '2025-02-19 10:49:00', 'Visa', 'Paid'),
('P003', 'B003', 13600.00, '2025-03-06 09:21:00', 'Wallet', 'Paid'),
('P004', 'B004', 8050.00, '2025-03-22 16:21:00', 'Cash', 'Paid'),
('P005', 'B005', 2100.00, '2025-04-04 16:07:00', 'Visa', 'Refunded'),
('P006', 'B006', 16500.00, '2025-04-20 11:21:00', 'Wallet', 'Paid'),
('P007', 'B007', 3700.00, '2025-04-29 15:07:00', 'Cash', 'Paid'),
('P008', 'B008', 16450.00, '2025-05-15 15:42:00', 'Visa', 'Paid'),
('P009', 'B009', 8250.00, '2025-06-02 13:00:00', 'Wallet', 'Paid'),
('P010', 'B010', 25350.00, '2025-06-13 12:49:00', 'Cash', 'Paid'),
('P011', 'B011', 29250.00, '2025-06-29 09:00:00', 'Visa', 'Paid'),
('P012', 'B012', 31500.00, '2025-07-15 14:42:00', 'Wallet', 'Paid'),
('P013', 'B013', 3750.00, '2025-07-28 12:28:00', 'Cash', 'Paid'),
('P014', 'B014', 7400.00, '2025-08-10 09:56:00', 'Visa', 'Paid'),
('P015', 'B015', 22500.00, '2025-08-29 10:42:00', 'Wallet', 'Paid'),
('P016', 'B016', 5000.00, '2025-09-12 09:35:00', 'Cash', 'Paid'),
('P017', 'B017', 1900.00, '2025-09-26 16:28:00', 'Visa', 'Refunded'),
('P018', 'B018', 3800.00, '2025-10-07 15:49:00', 'Wallet', 'Paid'),
('P019', 'B019', 3400.00, '2025-10-23 14:21:00', 'Cash', 'Paid'),
('P020', 'B020', 22550.00, '2025-11-07 16:56:00', 'Visa', 'Paid'),
('P021', 'B021', 7350.00, '2025-11-23 16:35:00', 'Wallet', 'Paid'),
('P022', 'B022', 2700.00, '2025-12-07 12:42:00', 'Cash', 'Paid'),
('P023', 'B023', 19500.00, '2025-12-19 16:49:00', 'Visa', 'Paid'),
('P024', 'B024', 33150.00, '2026-01-02 15:35:00', 'Wallet', 'Paid'),
('P025', 'B025', 13650.00, '2026-01-21 14:28:00', 'Cash', 'Paid'),
('P026', 'B026', 9000.00, '2026-02-06 14:00:00', 'Visa', 'Paid'),
('P027', 'B027', 11250.00, '2026-02-21 13:07:00', 'Wallet', 'Refunded'),
('P028', 'B028', 14950.00, '2026-03-08 10:56:00', 'Cash', 'Paid'),
('P029', 'B029', 22500.00, '2026-03-18 15:42:00', 'Visa', 'Paid'),
('P030', 'B030', 7600.00, '2026-04-02 09:07:00', 'Wallet', 'Paid'),
('P031', 'B031', 18000.00, '2026-04-16 15:07:00', 'Cash', 'Paid'),
('P032', 'B032', 20250.00, '2026-05-04 13:21:00', 'Visa', 'Paid'),
('P033', 'B033', 7500.00, '2026-05-16 09:00:00', 'Wallet', 'Paid'),
('P034', 'B034', 10450.00, '2026-05-28 16:56:00', 'Cash', 'Paid'),
('P035', 'B035', 5950.00, '2026-06-13 09:56:00', 'Visa', 'Paid'),
('P036', 'B036', 7600.00, '2026-07-02 16:28:00', 'Wallet', 'Paid'),
('P037', 'B037', 6300.00, '2026-07-13 15:49:00', 'Cash', 'Paid'),
('P038', 'B038', 20250.00, '2026-07-30 13:21:00', 'Visa', 'Paid'),
('P039', 'B039', 6000.00, '2026-08-14 12:07:00', 'Wallet', 'Paid'),
('P040', 'B040', 11400.00, '2026-08-26 12:21:00', 'Cash', 'Paid'),
('P041', 'B041', 20400.00, '2026-09-13 11:00:00', 'Visa', 'Refunded'),
('P042', 'B042', 5550.00, '2026-09-27 11:00:00', 'Wallet', 'Paid'),
('P043', 'B043', 32900.00, '2026-10-13 15:28:00', 'Cash', 'Paid'),
('P044', 'B044', 24050.00, '2026-10-24 09:56:00', 'Visa', 'Paid'),
('P045', 'B045', 4500.00, '2026-11-10 16:35:00', 'Wallet', 'Paid'),
('P046', 'B046', 7500.00, '2026-11-21 12:14:00', 'Cash', 'Paid'),
('P047', 'B047', 16100.00, '2026-12-09 14:35:00', 'Visa', 'Pending'),
('P048', 'B048', 31500.00, '2026-12-19 16:14:00', 'Wallet', 'Pending'),
('P049', 'B049', 29250.00, '2027-01-03 10:56:00', 'Cash', 'Pending'),
('P050', 'B050', 2800.00, '2027-01-19 15:07:00', 'Visa', 'Pending');

CREATE TABLE Review (
    Review_ID    VARCHAR(10)  Primary Key  NOT NULL,
    user_id      VARCHAR(10)   NOT NULL,
    vehicle_id   VARCHAR(10)   NOT NULL,
    booking_id   VARCHAR(10)   NOT NULL,
    rating       INT           NOT NULL,
    comment      NVARCHAR(300) NULL,
    review_date  DATE          NOT NULL,
    CONSTRAINT FK_Review_User     FOREIGN KEY 
    (user_id)    REFERENCES [User](User_ID),
    CONSTRAINT FK_Review_Vehicle FOREIGN KEY 
    (vehicle_id) REFERENCES Vehicle(Vehicle_ID),
    CONSTRAINT FK_Review_Booking FOREIGN KEY 
    (booking_id) REFERENCES Booking(Booking_ID),
    CONSTRAINT UQ_Review_Booking UNIQUE (booking_id),
    CONSTRAINT CK_Review_Rating CHECK (rating BETWEEN 1 AND 5)
);

INSERT INTO Review(Review_ID,user_id,vehicle_id,booking_id,rating,comment,review_date)VALUES
('R001', 'U022', 'V035', 'B001', 4, N'The car was new and the price was very reasonable.', '2025-02-12'),
('R002', 'U019', 'V022', 'B002', 4, N'Fast paperwork, done in half an hour.', '2025-02-26'),
('R003', 'U020', 'V023', 'B003', 2, N'Fast paperwork, done in half an hour.', '2025-03-19'),
('R004', 'U022', 'V009', 'B004', 5, N'Fast paperwork, done in half an hour.', '2025-04-01'),
('R005', 'U002', 'V019', 'B006', 4, N'The car was new and the price was very reasonable.', '2025-05-03'),
('R006', 'U010', 'V013', 'B007', 3, NULL, '2025-05-02'),
('R007', 'U024', 'V031', 'B008', 4, N'Fair price and respectful staff, I would come back.', '2025-05-28'),
('R008', 'U016', 'V006', 'B009', 3, N'The car was acceptable, but fuel consumption is a bit high.', '2025-06-19'),
('R009', 'U023', 'V025', 'B010', 1, N'Fair price and respectful staff, I would come back.', '2025-06-27'),
('R010', 'U023', 'V001', 'B011', 4, NULL, '2025-07-17'),
('R011', 'U012', 'V050', 'B012', 3, N'The car was new and the price was very reasonable.', '2025-08-03'),
('R012', 'U030', 'V015', 'B013', 4, N'Fair price and respectful staff, I would come back.', '2025-08-01'),
('R013', 'U005', 'V003', 'B014', 4, N'The car drives well but the AC needs servicing.', '2025-08-16'),
('R014', 'U012', 'V050', 'B015', 4, N'They were late with the pickup and I paid for an extra day.', '2025-09-13'),
('R015', 'U017', 'V015', 'B016', 5, N'Everything was fine, but the car needs a wash.', '2025-09-20'),
('R016', 'U014', 'V044', 'B018', 5, N'Fair price and respectful staff, I would come back.', '2025-10-16'),
('R017', 'U036', 'V012', 'B019', 4, N'Excellent service and the office helped me with everything.', '2025-10-29'),
('R018', 'U033', 'V011', 'B020', 5, N'Fast paperwork, done in half an hour.', '2025-11-20'),
('R019', 'U035', 'V032', 'B021', 4, N'Fast paperwork, done in half an hour.', '2025-12-02'),
('R020', 'U025', 'V039', 'B022', 5, N'The car was exactly as described, a comfortable experience.', '2025-12-14'),
('R021', 'U034', 'V019', 'B023', 2, N'Excellent service and the office helped me with everything.', '2026-01-02'),
('R022', 'U035', 'V036', 'B024', 5, N'The car was acceptable, but fuel consumption is a bit high.', '2026-01-19'),
('R023', 'U024', 'V032', 'B025', 2, N'The car was acceptable, but fuel consumption is a bit high.', '2026-02-06'),
('R024', 'U024', 'V001', 'B026', 4, N'Fast paperwork, done in half an hour.', '2026-02-11'),
('R025', 'U050', 'V009', 'B028', 5, N'Fair price and respectful staff, I would come back.', '2026-03-25'),
('R026', 'U003', 'V007', 'B029', 4, N'The car was exactly as described, a comfortable experience.', '2026-03-29'),
('R027', 'U020', 'V010', 'B030', 2, N'Fair price and respectful staff, I would come back.', '2026-04-11'),
('R028', 'U035', 'V027', 'B031', 4, NULL, '2026-05-03'),
('R029', 'U033', 'V007', 'B032', 2, N'Fast paperwork, done in half an hour.', '2026-05-17'),
('R030', 'U036', 'V027', 'B033', 5, N'Everything was fine, but the car needs a wash.', '2026-05-23'),
('R031', 'U049', 'V010', 'B034', 2, N'Fair price and respectful staff, I would come back.', '2026-06-14'),
('R032', 'U012', 'V012', 'B035', 5, N'Excellent service and the office helped me with everything.', '2026-06-26'),
('R033', 'U023', 'V010', 'B036', 4, N'Pickup was half an hour late, otherwise all good.', '2026-07-16'),
('R034', 'U033', 'V020', 'B037', 3, N'The car drives well but the AC needs servicing.', '2026-07-23'),
('R035', 'U022', 'V043', 'B038', 3, N'Pickup was half an hour late, otherwise all good.', '2026-08-10'),
('R036', 'U024', 'V040', 'B039', 2, N'The car drives well but the AC needs servicing.', '2026-08-28'),
('R037', 'U036', 'V044', 'B040', 4, N'Pickup was half an hour late, otherwise all good.', '2026-09-09'),
('R038', 'U050', 'V013', 'B042', 2, N'The car was exactly as described, a comfortable experience.', '2026-10-04'),
('R039', 'U026', 'V016', 'B043', 5, N'The car was new and the price was very reasonable.', '2026-11-02'),
('R040', 'U029', 'V013', 'B044', 4, N'The car was new and the price was very reasonable.', '2026-11-10'),
('R041', 'U011', 'V050', 'B045', 5, N'Pickup was half an hour late, otherwise all good.', '2026-11-18'),
('R042', 'U048', 'V018', 'B046', 5, N'The car was acceptable, but fuel consumption is a bit high.', '2026-11-30');

-- Payment summary by method
SELECT payment_method ,COUNT(*) 
AS Number_of_Payments,SUM(amount) AS Total_Amount
FROM Payment 
GROUP BY payment_method;

--Owner Public View
GO
CREATE VIEW Owner_Public_View AS SELECT
Owner_ID,First_Name,Last_Name,Email,City,
Street,Building_No FROM Owner;
GO

-- Vehicles never booked
SELECT v.Vehicle_ID,v.Owner_ID,v.Brand,
v.Model,v.Color,v.Price_Per_Day,v.Availability
FROM Vehicle v LEFT JOIN BOOKING b
ON v.Vehicle_ID = b.vehicle_id
WHERE b.Booking_ID IS NULL;

-- Booking summary view
GO 
CREATE OR ALTER VIEW vw_Booking_Summary
AS SELECT b.Booking_ID,b.user_id,
    u.First_Name + ' ' + u.Last_Name AS Customer_Name,
    u.Email, b.vehicle_id,v.Brand,
    v.Model,b.start_datetime,b.end_datetime,
    b.booking_status,b.total_cost
FROM BOOKING b INNER JOIN [User] u
ON b.user_id = u.User_ID
INNER JOIN Vehicle v
ON b.vehicle_id = v.Vehicle_ID;
GO

-- View data
SELECT * FROM vw_Booking_Summary;

-- Rank customer bookings
SELECT b.user_id,u.First_Name + ' ' + u.Last_Name AS Customer_Name,
    b.Booking_ID,b.vehicle_id,v.Brand,
    v.Model,b.start_datetime,b.end_datetime,
    b.booking_status,b.total_cost,
    ROW_NUMBER() OVER (
        PARTITION BY b.user_id
        ORDER BY b.start_datetime ASC, b.Booking_ID ASC
    ) AS Booking_Rank
FROM BOOKING b
INNER JOIN [User] u
    ON b.user_id = u.User_ID
INNER JOIN Vehicle v
    ON b.vehicle_id = v.Vehicle_ID
ORDER BY b.user_id, Booking_Rank;

--Booking Details
select b.Booking_id,u.First_Name+' '+u.Last_Name As Customer_Name,
v.Brand,V.Model,b.start_datetime,b.end_datetime,
b.booking_status,b.total_cost
from BOOKING b
inner join [User] u on b.user_id=u.User_ID
inner join Vehicle v on b.vehicle_id=v.Vehicle_ID;

--Vehicle Rating Analysis
select v.Vehicle_ID,v.Brand,v.Model,
AVG(CAST(r.rating as Decimal(4,2)))
as Avg_Rating,
Count(*)as Review_Count
From Vehicle v
inner join Review r on v.Vehicle_ID=r.vehicle_id
Group by v.Vehicle_ID,v.Brand,v.Model
order By Avg_Rating desc;

--Unified Users Report
select User_ID as id ,First_Name,Last_Name,Email,'User' as Account_Type
from [User]
union all
select Owner_ID,First_Name,Last_Name,Email,'Owner' 
from Owner order by Account_type ,ID;

--Available Vehicles
select Vehicle_ID,Brand,Model,Color,Price_Per_Day
from Vehicle
where
Availability='Available'
order  by Price_Per_Day ASC;

--booking Status Classification
select Booking_ID,user_id,vehicle_id,total_cost,
case booking_status
	when 'Completed' then 'Finished'
	when 'Confirmed' then 'Active'
	when 'Cancelled' then 'Cancelled'
	else 'Unknown'
end as Booking_State
from BOOKING;

-- Payment Details View — VIEW + JOIN
GO
CREATE VIEW Payment_Details_View AS
SELECT p.Payment_ID,p.booking_id,b.user_id,b.vehicle_id,p.amount,b.total_cost,
    p.payment_date,p.payment_method,p.payment_status,b.booking_status
FROM Payment p
INNER JOIN Booking b
    ON p.Booking_ID = b.Booking_ID;
GO

SELECT * FROM Payment_Details_View;

-- Above Average Ratings — SUBQUERY + AVG
SELECT Review_ID,user_id,vehicle_id,
    booking_id,rating,comment,review_date
FROM Review
WHERE rating > (
    SELECT AVG(rating)
    FROM Review
);


-- Vehicle Rental Duration — DATEDIFF + ORDER BY
SELECT Booking_ID,user_id,vehicle_id,start_datetime,
    end_datetime,DATEDIFF(DAY, start_datetime, end_datetime) AS Rental_Duration_Days,
    booking_status,total_cost
FROM Booking
ORDER BY Rental_Duration_Days DESC;

--Owner Vehicle Statistics
SELECT Owner.Owner_ID , COUNT(Vehicle_ID) AS Vehicle_count
FROM Vehicle
JOIN Owner
ON Vehicle.Owner_ID = Owner.Owner_ID
GROUP BY Owner.Owner_ID
HAVING COUNT(Vehicle_ID)>1;

--Monthly Revenue Analysis
SELECT MONTH(payment_date) AS Payment_Month,
       YEAR(payment_date) AS Payment_Year,
       SUM(amount) AS Monthly_Revenue
FROM Payment
GROUP BY MONTH(payment_date), YEAR(payment_date);

--Customer Review Analysis
SELECT [User].User_ID , COUNT(Review_ID) AS Review_count
FROM Review
JOIN [User]
ON Review.user_id = [User].User_ID
GROUP BY [User].User_ID
HAVING COUNT(Review_ID)>1;