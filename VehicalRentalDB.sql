CREATE DATABASE VehicleRentalDB;
USE VehicleRentalDB;

CREATE TABLE [User] (
    User_Number INT IDENTITY(1,1) NOT NULL,
    User_ID AS ('U' + CAST(User_Number AS VARCHAR(10))) PERSISTED,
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

INSERT INTO [User] (First_Name,Last_Name, Email,Created_At,Gender,Date_Of_Birth,Password_Hash,National_ID) VALUES
( N'Ahmed', N'Fahmy', 'ahmed.fahmy01@gmail.com', '2024-01-05 09:00:00', 'Male', '1985-01-01', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28501010100014'),
( N'Salma', N'Nassar', 'salma.nassar02@gmail.com', '2024-01-21 10:07:00', 'Female', '1986-04-06', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28604060200025'),
( N'Mohamed', N'Ragab', 'mohamed.ragab03@gmail.com', '2024-02-06 11:14:00', 'Male', '1987-07-11', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28707110300036'),
( N'Menna', N'Ghoneim', 'menna.ghoneim04@gmail.com', '2024-02-22 12:21:00', 'Female', '1988-10-16', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28810160400048'),
( N'Mahmoud', N'Sabry', 'mahmoud.sabry05@gmail.com', '2024-03-09 13:28:00', 'Male', '1989-01-21', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28901210500054'),
( N'Yara', N'El-Gohary', 'yara.elgohary06@gmail.com', '2024-03-25 14:35:00', 'Female', '1990-04-26', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29004260600069'),
( N'Mostafa', N'Hosny', 'mostafa.hosny07@gmail.com', '2024-04-10 15:42:00', 'Male', '1991-07-04', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29107040700075'),
( N'Roqia', N'Yaser', 'roqia.yaser08@gmail.com', '2024-04-26 16:49:00', 'Female', '1992-10-09', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29210090800080'),
( N'Youssef', N'Ibrahim', 'youssef.ibrahim09@gmail.com', '2024-05-12 17:56:00', 'Male', '1993-01-14', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29301140900093'),
( N'Lina', N'Mansour', 'lina.mansour10@gmail.com', '2024-05-28 09:03:00', 'Female', '1994-04-19', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29404191000103'),
( N'Omar', N'Tawfik', 'omar.tawfik11@gmail.com', '2024-06-13 10:10:00', 'Male', '1995-07-24', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29507241100113'),
( N'Aya', N'Zaki', 'aya.zaki12@gmail.com', '2024-06-29 11:17:00', 'Female', '1996-10-02', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29610021200123'),
( N'Ali', N'Kamal', 'ali.kamal13@gmail.com', '2024-07-15 12:24:00', 'Male', '1997-01-07', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29701071300133'),
( N'Mariam', N'El-Sayed', 'mariam.elsayed14@gmail.com', '2024-07-31 13:31:00', 'Female', '1998-04-12', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29804121400142'),
( N'Hassan', N'Fouad', 'hassan.fouad15@gmail.com', '2024-08-16 14:38:00', 'Male', '1999-07-17', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29907171500154'),
( N'Nada', N'Abdel-Aziz', 'nada.abdelaziz16@gmail.com', '2024-09-01 15:45:00', 'Female', '2000-10-22', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30010221600162'),
( N'Tarek', N'El-Masry', 'tarek.elmasry17@gmail.com', '2024-09-17 16:52:00', 'Male', '2001-01-27', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30101271700176'),
( N'Hana', N'Farouk', 'hana.farouk18@gmail.com', '2024-10-03 17:59:00', 'Female', '2002-04-05', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30204051800180'),
( N'Khaled', N'Ramadan', 'khaled.ramadan19@gmail.com', '2024-10-19 09:06:00', 'Male', '2003-07-10', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30307101900194'),
( N'Farida', N'Abdel-Rahman', 'farida.abdelrahman20@gmail.com', '2024-11-04 10:13:00', 'Female', '1985-10-15', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28510152000209'),
( N'Karim', N'Hegazy', 'karim.hegazy21@gmail.com', '2024-11-20 11:20:00', 'Male', '1986-01-20', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28601202100216'),
( N'Dina', N'Salem', 'dina.salem22@gmail.com', '2024-12-06 12:27:00', 'Female', '1987-04-25', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28704252200226'),
( N'Amr', N'Badran', 'amr.badran23@gmail.com', '2024-12-22 13:34:00', 'Male', '1988-07-03', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28807032300234'),
( N'Rania', N'Nabil', 'rania.nabil24@gmail.com', '2025-01-07 14:41:00', 'Female', '1989-10-08', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28910082400246'),
( N'Sherif', N'Shalaby', 'sherif.shalaby25@gmail.com', '2025-01-23 15:48:00', 'Male', '1990-01-13', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29001132500254'),
( N'Shaimaa', N'Fahmy', 'shaimaa.fahmy26@gmail.com', '2025-02-08 16:55:00', 'Female', '1991-04-18', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29104182600263'),
( N'Islam', N'Nassar', 'islam.nassar27@gmail.com', '2025-02-24 17:02:00', 'Male', '1992-07-23', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29207232700276'),
( N'Yasmin', N'Ragab', 'yasmin.ragab28@gmail.com', '2025-03-12 09:09:00', 'Female', '1993-10-01', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29310010100282'),
( N'Sameh', N'Ghoneim', 'sameh.ghoneim29@gmail.com', '2025-03-28 10:16:00', 'Male', '1994-01-06', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29401060200297'),
( N'Heba', N'Sabry', 'heba.sabry30@gmail.com', '2025-04-13 11:23:00', 'Female', '1995-04-11', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29504110300309'),
( N'Adel', N'El-Gohary', 'adel.elgohary31@gmail.com', '2025-04-29 12:30:00', 'Male', '1996-07-16', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29607160400319'),
( N'Amira', N'Hosny', 'amira.hosny32@gmail.com', '2025-05-15 13:37:00', 'Female', '1997-10-21', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29710210500329'),
( N'Fady', N'Yaser', 'fady.yaser33@gmail.com', '2025-05-31 14:44:00', 'Male', '1998-01-26', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29801260600331'),
( N'Eman', N'Ibrahim', 'eman.ibrahim34@gmail.com', '2025-06-16 15:51:00', 'Female', '1999-04-04', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29904040700341'),
( N'Nader', N'Mansour', 'nader.mansour35@gmail.com', '2025-07-02 16:58:00', 'Male', '2000-07-09', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30007090800353'),
( N'Reem', N'Tawfik', 'reem.tawfik36@gmail.com', '2025-07-18 17:05:00', 'Female', '2001-10-14', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30110140900366'),
( N'Ziad', N'Zaki', 'ziad.zaki37@gmail.com', '2025-08-03 09:12:00', 'Male', '2002-01-19', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30201191000374'),
( N'Sara', N'Kamal', 'sara.kamal38@gmail.com', '2025-08-19 10:19:00', 'Female', '2003-04-24', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '30304241100380'),
( N'Tamer', N'El-Sayed', 'tamer.elsayed39@gmail.com', '2025-09-04 11:26:00', 'Male', '1985-07-02', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28507021200390'),
( N'Dalia', N'Fouad', 'dalia.fouad40@gmail.com', '2025-09-20 12:33:00', 'Female', '1986-10-07', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28610071300409'),
( N'Hesham', N'Abdel-Aziz', 'hesham.abdelaziz41@gmail.com', '2025-10-06 13:40:00', 'Male', '1987-01-12', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28701121400412'),
( N'Passant', N'El-Masry', 'passant.elmasry42@gmail.com', '2025-10-22 14:47:00', 'Female', '1988-04-17', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28804171500420'),
( N'Ayman', N'Farouk', 'ayman.farouk43@gmail.com', '2025-11-07 15:54:00', 'Male', '1989-07-22', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '28907221600438'),
( N'Nesma', N'Ramadan', 'nesma.ramadan44@gmail.com', '2025-11-23 16:01:00', 'Female', '1990-10-27', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29010271700441'),
( N'Bassem', N'Abdel-Rahman', 'bassem.abdelrahman45@gmail.com', '2025-12-09 17:08:00', 'Male', '1991-01-05', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29101051800459'),
( N'Ghada', N'Hegazy', 'ghada.hegazy46@gmail.com', '2025-12-25 09:15:00', 'Female', '1992-04-10', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29204101900463'),
( N'Wael', N'Salem', 'wael.salem47@gmail.com', '2026-01-10 10:22:00', 'Male', '1993-07-15', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29307152000478'),
( N'Rana', N'Badran', 'rana.badran48@gmail.com', '2026-01-26 11:29:00', 'Female', '1994-10-20', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29410202100485'),
( N'Hany', N'Nabil', 'hany.nabil49@gmail.com', '2026-02-11 12:36:00', 'Male', '1995-01-25', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29501252200498'),
( N'Nour', N'Shalaby', 'nour.shalaby50@gmail.com', '2026-02-27 13:43:00', 'Female', '1996-04-03', 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697', '29604032300503');

CREATE TABLE User_Phone (
    User_ID VARCHAR(11) NOT NULL,
    Phone_Number VARCHAR(11) NOT NULL,
    CONSTRAINT PK_User_Phone PRIMARY KEY (User_ID, Phone_Number),
    CONSTRAINT FK_User_Phone_User FOREIGN KEY (User_ID) REFERENCES [User](User_ID)
);

INSERT INTO User_Phone (User_ID, Phone_Number) VALUES
('U1', '01291486229'),
('U2', '01148785504'),
('U2', '01107439616'),
('U3', '01041233371'),
('U4', '01109961517'),
('U4', '01171868543'),
('U5', '01111228845'),
('U6', '01198308691'),
('U6', '01021890079'),
('U7', '01294385509'),
('U8', '01018298056'),
('U9', '01016477741'),
('U9', '01240217617'),
('U10', '01011359975'),
('U10', '01566759858'),
('U11', '01274054858'),
('U11', '01090549862'),
('U12', '01084538418'),
('U12', '01276047587'),
('U12', '01125144462'),
('U13', '01107516626'),
('U13', '01592171516'),
('U14', '01010486918'),
('U14', '01192194796'),
('U15', '01175384403'),
('U16', '01031700258'),
('U16', '01500352267'),
('U17', '01040982510'),
('U17', '01240674150'),
('U18', '01074891560'),
('U19', '01246446519'),
('U20', '01009022958'),
('U20', '01280291192'),
('U21', '01019627221'),
('U22', '01052570723'),
('U23', '01049458943'),
('U23', '01543470853'),
('U24', '01158886751'),
('U25', '01117579073'),
('U26', '01068433572'),
('U26', '01539630464'),
('U27', '01023172097'),
('U28', '01067929449'),
('U29', '01016709921'),
('U30', '01014886422'),
('U30', '01564632003'),
('U31', '01067970346'),
('U31', '01176861775'),
('U32', '01078756620'),
('U32', '01043867786'),
('U33', '01183394134'),
('U33', '01508924465'),
('U34', '01019439501'),
('U34', '01252215955'),
('U35', '01152982437'),
('U36', '01144043562'),
('U37', '01243442462'),
('U38', '01106926392'),
('U38', '01126759417'),
('U39', '01274299430'),
('U40', '01012367936'),
('U41', '01051518958'),
('U41', '01098725775'),
('U42', '01032297020'),
('U42', '01238702723'),
('U43', '01157683012'),
('U43', '01119478598'),
('U43', '01041431690'),
('U44', '01024980048'),
('U45', '01083347199'),
('U45', '01077660472'),
('U46', '01033870541'),
('U46', '01024762406'),
('U47', '01238364926'),
('U48', '01024667847'),
('U49', '01101317157'),
('U50', '01069945687'),
('U50', '01529222090');

CREATE TABLE Owner(
Owner_Number INT IDENTITY(1,1) NOT NULL,
Owner_ID AS ('O' + CAST(Owner_Number AS VARCHAR(10))) PERSISTED,
First_Name VARCHAR(50) NOT NULL,
Last_Name VARCHAR(50) NOT NULL,
Email VARCHAR(100) NOT NULL UNIQUE,
City VARCHAR(20) NULL,
Street VARCHAR(100) NULL,
Building_No INT NULL,
Password_Hash  VARCHAR(100)  NOT NULL,
CONSTRAINT PK_Owner PRIMARY KEY (Owner_ID)
);

INSERT INTO Owner (First_Name,Last_Name,Email,City,Street, Building_No,Password_Hash) VALUES 
( N'Salma', N'Badran', 'owner.salma01@rentcars-eg.com', N'Alexandria', N'Nile St', 5, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Omar', N'Hegazy', 'owner.omar02@rentcars-eg.com', N'Port Said', N'El-Horreya St', 8, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Karim', N'Ramadan', 'owner.karim03@rentcars-eg.com', N'Cairo', N'Gamal Abdel Nasser St', 11, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Farida', N'El-Masry', 'owner.farida04@rentcars-eg.com', N'Suez', N'El-Gomhoria St', 14, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Hesham', N'Fouad', 'owner.hesham05@rentcars-eg.com', N'Banha', N'Mostafa El-Nahhas St', 17, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Ahmed', N'Kamal', 'owner.ahmed06@rentcars-eg.com', N'Zagazig', N'Talaat Harb St', 20, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Sara', N'Tawfik', 'owner.sara07@rentcars-eg.com', N'Sadat City', N'Port Said St', 23, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Karim', N'Ibrahim', 'owner.karim08@rentcars-eg.com', N'Mansoura', N'Salah Salem St', 26, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Adel', N'Hosny', 'owner.adel09@rentcars-eg.com', N'Damietta', N'Ahmed Orabi St', 29, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Yara', N'Sabry', 'owner.yara10@rentcars-eg.com', N'Giza', N'El-Thawra St', 32, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Ahmed', N'Ragab', 'owner.ahmed11@rentcars-eg.com', N'Ismailia', N'Said St', 35, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Omar', N'Fahmy', 'owner.omar12@rentcars-eg.com', N'Kafr El-Sheikh', N'El-Nasr St', 38, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Rania', N'Nabil', 'owner.rania13@rentcars-eg.com', N'Shibin El-Kom', N'El-Moatamad St', 41, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Adel', N'Salem', 'owner.adel14@rentcars-eg.com', N'Menouf', N'El-Hegaz St', 44, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Hesham', N'Abdel-Rahman', 'owner.hesham15@rentcars-eg.com', N'Tanta', N'Nile St', 47, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Passant', N'Farouk', 'owner.passant16@rentcars-eg.com', N'Fayoum', N'El-Horreya St', 50, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Omar', N'Abdel-Aziz', 'owner.omar17@rentcars-eg.com', N'Alexandria', N'Gamal Abdel Nasser St', 53, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Karim', N'El-Sayed', 'owner.karim18@rentcars-eg.com', N'Port Said', N'El-Gomhoria St', 56, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Lina', N'Zaki', 'owner.lina19@rentcars-eg.com', N'Cairo', N'Mostafa El-Nahhas St', 59, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Hesham', N'Mansour', 'owner.hesham20@rentcars-eg.com', N'Suez', N'Talaat Harb St', 62, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Ahmed', N'Yaser', 'owner.ahmed21@rentcars-eg.com', N'Banha', N'Port Said St', 65, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Yasmin', N'El-Gohary', 'owner.yasmin22@rentcars-eg.com', N'Zagazig', N'Salah Salem St', 68, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Karim', N'Ghoneim', 'owner.karim23@rentcars-eg.com', N'Sadat City', N'Ahmed Orabi St', 71, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Adel', N'Nassar', 'owner.adel24@rentcars-eg.com', N'Mansoura', N'El-Thawra St', 74, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Ghada', N'Shalaby', 'owner.ghada25@rentcars-eg.com', N'Damietta', N'Said St', 77, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Ahmed', N'Badran', 'owner.ahmed26@rentcars-eg.com', N'Giza', N'El-Nasr St', 80, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Omar', N'Hegazy', 'owner.omar27@rentcars-eg.com', N'Ismailia', N'El-Moatamad St', 83, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Mariam', N'Ramadan', 'owner.mariam28@rentcars-eg.com', N'Kafr El-Sheikh', N'El-Hegaz St', 86, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Adel', N'El-Masry', 'owner.adel29@rentcars-eg.com', N'Shibin El-Kom', N'Nile St', 89, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Hesham', N'Fouad', 'owner.hesham30@rentcars-eg.com', N'Menouf', N'El-Horreya St', 92, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Amira', N'Kamal', 'owner.amira31@rentcars-eg.com', N'Tanta', N'Gamal Abdel Nasser St', 95, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Omar', N'Tawfik', 'owner.omar32@rentcars-eg.com', N'Fayoum', N'El-Gomhoria St', 98, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Karim', N'Ibrahim', 'owner.karim33@rentcars-eg.com', N'Alexandria', N'Mostafa El-Nahhas St', 101, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Nour', N'Hosny', 'owner.nour34@rentcars-eg.com', N'Port Said', N'Talaat Harb St', 104, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Hesham', N'Sabry', 'owner.hesham35@rentcars-eg.com', N'Cairo', N'Port Said St', 107, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Ahmed', N'Ragab', 'owner.ahmed36@rentcars-eg.com', N'Suez', N'Salah Salem St', 110, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Hana', N'Fahmy', 'owner.hana37@rentcars-eg.com', N'Banha', N'Ahmed Orabi St', 113, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Karim', N'Nabil', 'owner.karim38@rentcars-eg.com', N'Zagazig', N'El-Thawra St', 116, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Adel', N'Salem', 'owner.adel39@rentcars-eg.com', N'Sadat City', N'Said St', 119, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Reem', N'Abdel-Rahman', 'owner.reem40@rentcars-eg.com', N'Mansoura', N'El-Nasr St', 122, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Ahmed', N'Farouk', 'owner.ahmed41@rentcars-eg.com', N'Damietta', N'El-Moatamad St', 125, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Omar', N'Abdel-Aziz', 'owner.omar42@rentcars-eg.com', N'Giza', N'El-Hegaz St', 128, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Menna', N'El-Sayed', 'owner.menna43@rentcars-eg.com', N'Ismailia', N'Nile St', 131, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Adel', N'Zaki', 'owner.adel44@rentcars-eg.com', N'Kafr El-Sheikh', N'El-Horreya St', 134, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Hesham', N'Mansour', 'owner.hesham45@rentcars-eg.com', N'Shibin El-Kom', N'Gamal Abdel Nasser St', 137, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Dina', N'Yaser', 'owner.dina46@rentcars-eg.com', N'Menouf', N'El-Gomhoria St', 140, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Omar', N'El-Gohary', 'owner.omar47@rentcars-eg.com', N'Tanta', N'Mostafa El-Nahhas St', 143, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Karim', N'Ghoneim', 'owner.karim48@rentcars-eg.com', N'Fayoum', N'Talaat Harb St', 146, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Dalia', N'Nassar', 'owner.dalia49@rentcars-eg.com', N'Alexandria', N'Port Said St', 149, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697'),
( N'Hesham', N'Shalaby', 'owner.hesham50@rentcars-eg.com', N'Port Said', N'Salah Salem St', 152, 'sha256:b6bc7b58510319a151d168ba3d5aecb3ac0a9708d06dd930f37fbc89b6cdc697');

CREATE TABLE Owner_Phone(
Owner_ID  VARCHAR(11) NOT NULL,
Phone_Number VARCHAR(20) NOT NULL,
PRIMARY KEY(Owner_ID, Phone_Number),
FOREIGN KEY (Owner_ID) REFERENCES Owner(Owner_ID)
)

INSERT INTO Owner_Phone (Owner_ID,Phone_Number) VALUES 
('O1', '01116451583'),
('O1', '01140789843'),
('O2', '01500214929'),
('O3', '01509670604'),
('O3', '01085349652'),
('O4', '01023662307'),
('O4', '01554693958'),
('O5', '01136478484'),
('O5', '01590220365'),
('O6', '01054860249'),
('O7', '01200580458'),
('O8', '01024127467'),
('O9', '01005852320'),
('O9', '01510503536'),
('O10', '01010904369'),
('O10', '01232150994'),
('O11', '01506627672'),
('O12', '01075209990'),
('O13', '01001672127'),
('O13', '01073325137'),
('O14', '01073342660'),
('O14', '01264271159'),
('O15', '01101523005'),
('O15', '01293232269'),
('O16', '01026084980'),
('O16', '01205429863'),
('O16', '01200805092'),
('O17', '01093131232'),
('O17', '01526706994'),
('O18', '01247904692'),
('O19', '01246446038'),
('O19', '01570561168'),
('O19', '01151725665'),
('O20', '01156622384'),
('O21', '01265746943'),
('O22', '01575724311'),
('O23', '01009667817'),
('O23', '01076102998'),
('O24', '01094320061'),
('O25', '01167034318'),
('O26', '01074853983'),
('O26', '01236752819'),
('O27', '01173390286'),
('O27', '01169113776'),
('O28', '01057933185'),
('O29', '01016896635'),
('O29', '01157573913'),
('O30', '01001541805'),
('O31', '01086353707'),
('O31', '01185713384'),
('O32', '01088753154'),
('O33', '01109669253'),
('O34', '01110320343'),
('O34', '01241873642'),
('O35', '01535722821'),
('O36', '01000529671'),
('O37', '01078867818'),
('O37', '01206557666'),
('O38', '01022393021'),
('O39', '01068119657'),
('O39', '01548109271'),
('O40', '01001414599'),
('O40', '01161265461'),
('O41', '01102501246'),
('O41', '01237125662'),
('O42', '01023681094'),
('O42', '01145531858'),
('O43', '01575048814'),
('O44', '01131657229'),
('O45', '01125454029'),
('O45', '01208178265'),
('O46', '01103202083'),
('O47', '01215398390'),
('O48', '01009031905'),
('O49', '01143424563'),
('O49', '01575410819'),
('O50', '01034281084'),
('O50', '01589981497');

CREATE TABLE Vehicle (
    Vehicle_Number INT IDENTITY(1,1) NOT NULL,
    Vehicle_ID AS ('V' + CAST(Vehicle_Number AS VARCHAR(10))) PERSISTED,
    owner_id       VARCHAR(11)    NOT NULL,
    Brand          NVARCHAR(40)   NOT NULL,
    Color          NVARCHAR(30)   NOT NULL,
    Vehicle_Type   NVARCHAR(30)   NOT NULL,
    Availability   VARCHAR(15)    NOT NULL,
    Price_Per_Day  DECIMAL(10, 2) NOT NULL,
    Model          NVARCHAR(40)   NOT NULL,
    Image_Path AS ('images/vehicles/V' + CAST(Vehicle_Number AS VARCHAR(10)) + '.png'),
	CONSTRAINT PK_Vehicle PRIMARY KEY (Vehicle_ID),
    CONSTRAINT FK_Vehicle_Owner FOREIGN KEY (Owner_ID) REFERENCES Owner(Owner_ID),
    CONSTRAINT CK_Vehicle_Price CHECK (Price_Per_Day > 0),
    CONSTRAINT CK_Vehicle_Avail CHECK (Availability IN ('Available', 'Rented', 'Maintenance'))
);

INSERT INTO Vehicle (Owner_ID,Brand,Model,Vehicle_Type,Color,Availability,Price_Per_Day) VALUES 
('O9', N'Chevrolet', N'Aveo', 'Car', N'White', 'Rented', 2250.00),
('O26', N'Honda', N'Civic', 'Car', N'Grey', 'Available', 1100.00),
('O6', N'Nissan', N'Sentra', 'Car', N'Dark Blue', 'Available', 1850.00),
('O6', N'MG', N'MG ZS', 'Car', N'Black', 'Rented', 1400.00),
('O22', N'Hyundai', N'Accent', 'Car', N'Red', 'Available', 2200.00),
('O10', N'Skoda', N'Octavia', 'Car', N'Beige', 'Available', 750.00),
('O14', N'Mitsubishi', N'Attrage', 'Car', N'Silver', 'Available', 2250.00),
('O21', N'Fiat', N'Tipo', 'Car', N'Blue', 'Available', 2500.00),
('O31', N'Peugeot', N'208', 'Car', N'White', 'Available', 1150.00),
('O29', N'Kia', N'Cerato', 'Car', N'Grey', 'Available', 950.00),
('O14', N'Toyota', N'Corolla', 'Car', N'Dark Blue', 'Available', 2050.00),
('O19', N'Renault', N'Logan', 'Car', N'Black', 'Maintenance', 850.00),
('O8', N'Suzuki', N'Dzire', 'Car', N'Red', 'Maintenance', 1850.00),
('O11', N'Chery', N'Tiggo 4', 'Car', N'Beige', 'Available', 1450.00),
('O4', N'BYD', N'F3', 'Car', N'Silver', 'Available', 1250.00),
('O7', N'Opel', N'Corsa', 'Car', N'Blue', 'Available', 2350.00),
('O24', N'Seat', N'Ibiza', 'Car', N'White', 'Available', 1300.00),
('O30', N'Volkswagen', N'Polo', 'Car', N'Grey', 'Available', 1500.00),
('O8', N'Ford', N'Figo', 'Car', N'Dark Blue', 'Available', 1500.00),
('O33', N'Lada', N'Granta', 'Car', N'Black', 'Available', 700.00),
('O1', N'Chevrolet', N'Aveo', 'Car', N'Red', 'Available', 1700.00),
('O34', N'Honda', N'Civic', 'Car', N'Beige', 'Available', 2350.00),
('O5', N'Nissan', N'Sentra', 'Car', N'Silver', 'Available', 1700.00),
('O12', N'MG', N'MG ZS', 'Car', N'Blue', 'Available', 900.00),
('O13', N'Hyundai', N'Accent', 'Car', N'White', 'Available', 1950.00),
('O2', N'Skoda', N'Octavia', 'Car', N'Grey', 'Maintenance', 1200.00),
('O9', N'Mitsubishi', N'Attrage', 'Car', N'Dark Blue', 'Available', 1500.00),
('O2', N'Fiat', N'Tipo', 'Car', N'Black', 'Available', 1300.00),
('O15', N'Peugeot', N'208', 'Car', N'Red', 'Available', 2250.00),
('O12', N'Kia', N'Cerato', 'Car', N'Beige', 'Available', 1300.00),
('O4', N'Toyota', N'Corolla', 'Car', N'Silver', 'Available', 2350.00),
('O20', N'Renault', N'Logan', 'Car', N'Blue', 'Available', 1050.00),
('O13', N'Suzuki', N'Dzire', 'Car', N'White', 'Maintenance', 1900.00),
('O7', N'Chery', N'Tiggo 4', 'Car', N'Grey', 'Available', 1050.00),
('O28', N'BYD', N'F3', 'Car', N'Dark Blue', 'Available', 950.00),
('O17', N'Opel', N'Corsa', 'Car', N'Black', 'Available', 2550.00),
('O32', N'Seat', N'Ibiza', 'Car', N'Red', 'Available', 1600.00),
('O10', N'Volkswagen', N'Polo', 'Car', N'Beige', 'Available', 2250.00),
('O3', N'Ford', N'Figo', 'Car', N'Silver', 'Maintenance', 900.00),
('O5', N'Lada', N'Granta', 'Car', N'Blue', 'Available', 750.00),
('O16', N'Chevrolet', N'Aveo', 'Car', N'White', 'Available', 2100.00),
('O11', N'Honda', N'Civic', 'Car', N'Grey', 'Available', 2350.00),
('O27', N'Nissan', N'Sentra', 'Car', N'Dark Blue', 'Rented', 2250.00),
('O1', N'MG', N'MG ZS', 'Car', N'Black', 'Available', 950.00),
('O15', N'Hyundai', N'Accent', 'Car', N'Red', 'Available', 1900.00),
('O18', N'Skoda', N'Octavia', 'Car', N'Beige', 'Rented', 2300.00),
('O25', N'Mitsubishi', N'Attrage', 'Car', N'Silver', 'Available', 2050.00),
('O23', N'Fiat', N'Tipo', 'Car', N'Blue', 'Available', 1050.00),
('O35', N'Peugeot', N'208', 'Car', N'White', 'Available', 2550.00),
('O3', N'Kia', N'Cerato', 'Car', N'Grey', 'Available', 2250.00);

CREATE TABLE BOOKING (
    Booking_Number INT IDENTITY(1,1) NOT NULL,
    Booking_ID AS ('B' + CAST(Booking_Number AS VARCHAR(10))) PERSISTED,
    user_id          VARCHAR(11) NOT NULL,
    vehicle_id       VARCHAR(11) NOT NULL,
    start_datetime   DATETIME2 NOT NULL,
    end_datetime     DATETIME2 NOT NULL,
    booking_status   VARCHAR(20) NOT NULL,
    total_cost       DECIMAL(10,2),
	CONSTRAINT PK_Booking PRIMARY KEY (Booking_ID),
    CONSTRAINT FK_Booking_User  FOREIGN KEY (user_id) REFERENCES [USER](User_id),
    CONSTRAINT FK_Booking_Vehicle  FOREIGN KEY  (vehicle_id) REFERENCES Vehicle(Vehicle_ID)
);

INSERT INTO BOOKING (user_id,vehicle_id,start_datetime,end_datetime,booking_status,total_cost) VALUES
( 'U22', 'V35', '2025-02-04 12:49:00', '2025-02-10 12:49:00', 'Completed', 5700.00),
( 'U19', 'V22', '2025-02-19 10:49:00', '2025-02-21 10:49:00', 'Completed', 4700.00),
( 'U20', 'V23', '2025-03-06 09:21:00', '2025-03-14 09:21:00', 'Completed', 13600.00),
( 'U22', 'V9', '2025-03-22 16:21:00', '2025-03-29 16:21:00', 'Completed', 8050.00),
( 'U19', 'V32', '2025-04-04 16:07:00', '2025-04-06 16:07:00', 'Cancelled', 2100.00),
( 'U2', 'V19', '2025-04-20 11:21:00', '2025-05-01 11:21:00', 'Completed', 16500.00),
( 'U10', 'V13', '2025-04-29 15:07:00', '2025-05-01 15:07:00', 'Completed', 3700.00),
( 'U24', 'V31', '2025-05-15 15:42:00', '2025-05-22 15:42:00', 'Completed', 16450.00),
( 'U16', 'V6', '2025-06-02 13:00:00', '2025-06-13 13:00:00', 'Completed', 8250.00),
( 'U23', 'V25', '2025-06-13 12:49:00', '2025-06-26 12:49:00', 'Completed', 25350.00),
( 'U23', 'V1', '2025-06-29 09:00:00', '2025-07-12 09:00:00', 'Completed', 29250.00),
( 'U12', 'V50', '2025-07-15 14:42:00', '2025-07-29 14:42:00', 'Completed', 31500.00),
( 'U30', 'V15', '2025-07-28 12:28:00', '2025-07-31 12:28:00', 'Completed', 3750.00),
( 'U5', 'V3', '2025-08-10 09:56:00', '2025-08-14 09:56:00', 'Completed', 7400.00),
( 'U12', 'V50', '2025-08-29 10:42:00', '2025-09-08 10:42:00', 'Completed', 22500.00),
( 'U17', 'V15', '2025-09-12 09:35:00', '2025-09-16 09:35:00', 'Completed', 5000.00),
( 'U13', 'V35', '2025-09-26 16:28:00', '2025-09-28 16:28:00', 'Cancelled', 1900.00),
( 'U14', 'V44', '2025-10-07 15:49:00', '2025-10-11 15:49:00', 'Completed', 3800.00),
( 'U36', 'V12', '2025-10-23 14:21:00', '2025-10-27 14:21:00', 'Completed', 3400.00),
( 'U33', 'V11', '2025-11-07 16:56:00', '2025-11-18 16:56:00', 'Completed', 22550.00),
( 'U35', 'V32', '2025-11-23 16:35:00', '2025-11-30 16:35:00', 'Completed', 7350.00),
( 'U25', 'V39', '2025-12-07 12:42:00', '2025-12-10 12:42:00', 'Completed', 2700.00),
( 'U34', 'V19', '2025-12-19 16:49:00', '2026-01-01 16:49:00', 'Completed', 19500.00),
( 'U35', 'V36', '2026-01-02 15:35:00', '2026-01-15 15:35:00', 'Completed', 33150.00),
( 'U24', 'V32', '2026-01-21 14:28:00', '2026-02-03 14:28:00', 'Completed', 13650.00),
( 'U24', 'V1', '2026-02-06 14:00:00', '2026-02-10 14:00:00', 'Completed', 9000.00),
( 'U32', 'V43', '2026-02-21 13:07:00', '2026-02-26 13:07:00', 'Cancelled', 11250.00),
( 'U50', 'V9', '2026-03-08 10:56:00', '2026-03-21 10:56:00', 'Completed', 14950.00),
( 'U3', 'V7', '2026-03-18 15:42:00', '2026-03-28 15:42:00', 'Completed', 22500.00),
( 'U20', 'V10', '2026-04-02 09:07:00', '2026-04-10 09:07:00', 'Completed', 7600.00),
( 'U35', 'V27', '2026-04-16 15:07:00', '2026-04-28 15:07:00', 'Completed', 18000.00),
( 'U33', 'V7', '2026-05-04 13:21:00', '2026-05-13 13:21:00', 'Completed', 20250.00),
( 'U36', 'V27', '2026-05-16 09:00:00', '2026-05-21 09:00:00', 'Completed', 7500.00),
( 'U49', 'V10', '2026-05-28 16:56:00', '2026-06-08 16:56:00', 'Completed', 10450.00),
( 'U12', 'V12', '2026-06-13 09:56:00', '2026-06-20 09:56:00', 'Completed', 5950.00),
( 'U23', 'V10', '2026-07-02 16:28:00', '2026-07-10 16:28:00', 'Completed', 7600.00),
( 'U33', 'V20', '2026-07-13 15:49:00', '2026-07-22 15:49:00', 'Completed', 6300.00),
( 'U22', 'V43', '2026-07-30 13:21:00', '2026-08-08 13:21:00', 'Completed', 20250.00),
( 'U24', 'V40', '2026-08-14 12:07:00', '2026-08-22 12:07:00', 'Completed', 6000.00),
( 'U36', 'V44', '2026-08-26 12:21:00', '2026-09-07 12:21:00', 'Completed', 11400.00),
( 'U21', 'V23', '2026-09-13 11:00:00', '2026-09-25 11:00:00', 'Cancelled', 20400.00),
( 'U50', 'V13', '2026-09-27 11:00:00', '2026-09-30 11:00:00', 'Completed', 5550.00),
( 'U26', 'V16', '2026-10-13 15:28:00', '2026-10-27 15:28:00', 'Completed', 32900.00),
( 'U29', 'V13', '2026-10-24 09:56:00', '2026-11-06 09:56:00', 'Completed', 24050.00),
( 'U11', 'V50', '2026-11-10 16:35:00', '2026-11-12 16:35:00', 'Completed', 4500.00),
( 'U48', 'V18', '2026-11-21 12:14:00', '2026-11-26 12:14:00', 'Completed', 7500.00),
( 'U31', 'V46', '2026-12-09 14:35:00', '2026-12-16 14:35:00', 'Confirmed', 16100.00),
( 'U14', 'V43', '2026-12-19 16:14:00', '2027-01-02 16:14:00', 'Confirmed', 31500.00),
( 'U18', 'V1', '2027-01-03 10:56:00', '2027-01-16 10:56:00', 'Confirmed', 29250.00),
( 'U38', 'V4', '2027-01-19 15:07:00', '2027-01-21 15:07:00', 'Confirmed', 2800.00);

CREATE TABLE Payment (
    Payment_Number INT IDENTITY(1,1) NOT NULL,
    Payment_ID AS ('P' + CAST(Payment_Number AS VARCHAR(10))) PERSISTED,
    Booking_ID VARCHAR(11) NOT NULL,
    amount DECIMAL(10, 2) NOT NULL 
    CHECK (amount >= 0),
    payment_date DATETIME NOT NULL 
    DEFAULT CURRENT_TIMESTAMP,
    payment_method VARCHAR(50) NOT NULL,
    payment_status VARCHAR(30) NOT NULL,
	CONSTRAINT PK_Payment PRIMARY KEY (Payment_ID),
    CONSTRAINT FK_Payment_Booking FOREIGN KEY (Booking_ID)REFERENCES Booking(Booking_ID)
);

INSERT INTO Payment (Booking_ID,amount,payment_date,payment_method,payment_status)VALUES  
( 'B1', 5700.00, '2025-02-04 12:49:00', 'Cash', 'Paid'),
( 'B2', 4700.00, '2025-02-19 10:49:00', 'Visa', 'Paid'),
( 'B3', 13600.00, '2025-03-06 09:21:00', 'Wallet', 'Paid'),
( 'B4', 8050.00, '2025-03-22 16:21:00', 'Cash', 'Paid'),
( 'B5', 2100.00, '2025-04-04 16:07:00', 'Visa', 'Refunded'),
( 'B6', 16500.00, '2025-04-20 11:21:00', 'Wallet', 'Paid'),
( 'B7', 3700.00, '2025-04-29 15:07:00', 'Cash', 'Paid'),
( 'B8', 16450.00, '2025-05-15 15:42:00', 'Visa', 'Paid'),
( 'B9', 8250.00, '2025-06-02 13:00:00', 'Wallet', 'Paid'),
( 'B10', 25350.00, '2025-06-13 12:49:00', 'Cash', 'Paid'),
( 'B11', 29250.00, '2025-06-29 09:00:00', 'Visa', 'Paid'),
( 'B12', 31500.00, '2025-07-15 14:42:00', 'Wallet', 'Paid'),
( 'B13', 3750.00, '2025-07-28 12:28:00', 'Cash', 'Paid'),
( 'B14', 7400.00, '2025-08-10 09:56:00', 'Visa', 'Paid'),
( 'B15', 22500.00, '2025-08-29 10:42:00', 'Wallet', 'Paid'),
( 'B16', 5000.00, '2025-09-12 09:35:00', 'Cash', 'Paid'),
( 'B17', 1900.00, '2025-09-26 16:28:00', 'Visa', 'Refunded'),
( 'B18', 3800.00, '2025-10-07 15:49:00', 'Wallet', 'Paid'),
( 'B19', 3400.00, '2025-10-23 14:21:00', 'Cash', 'Paid'),
( 'B20', 22550.00, '2025-11-07 16:56:00', 'Visa', 'Paid'),
( 'B21', 7350.00, '2025-11-23 16:35:00', 'Wallet', 'Paid'),
( 'B22', 2700.00, '2025-12-07 12:42:00', 'Cash', 'Paid'),
( 'B23', 19500.00, '2025-12-19 16:49:00', 'Visa', 'Paid'),
( 'B24', 33150.00, '2026-01-02 15:35:00', 'Wallet', 'Paid'),
( 'B25', 13650.00, '2026-01-21 14:28:00', 'Cash', 'Paid'),
( 'B26', 9000.00, '2026-02-06 14:00:00', 'Visa', 'Paid'),
( 'B27', 11250.00, '2026-02-21 13:07:00', 'Wallet', 'Refunded'),
( 'B28', 14950.00, '2026-03-08 10:56:00', 'Cash', 'Paid'),
( 'B29', 22500.00, '2026-03-18 15:42:00', 'Visa', 'Paid'),
( 'B30', 7600.00, '2026-04-02 09:07:00', 'Wallet', 'Paid'),
( 'B31', 18000.00, '2026-04-16 15:07:00', 'Cash', 'Paid'),
( 'B32', 20250.00, '2026-05-04 13:21:00', 'Visa', 'Paid'),
( 'B33', 7500.00, '2026-05-16 09:00:00', 'Wallet', 'Paid'),
( 'B34', 10450.00, '2026-05-28 16:56:00', 'Cash', 'Paid'),
( 'B35', 5950.00, '2026-06-13 09:56:00', 'Visa', 'Paid'),
( 'B36', 7600.00, '2026-07-02 16:28:00', 'Wallet', 'Paid'),
( 'B37', 6300.00, '2026-07-13 15:49:00', 'Cash', 'Paid'),
( 'B38', 20250.00, '2026-07-30 13:21:00', 'Visa', 'Paid'),
( 'B39', 6000.00, '2026-08-14 12:07:00', 'Wallet', 'Paid'),
( 'B40', 11400.00, '2026-08-26 12:21:00', 'Cash', 'Paid'),
( 'B41', 20400.00, '2026-09-13 11:00:00', 'Visa', 'Refunded'),
( 'B42', 5550.00, '2026-09-27 11:00:00', 'Wallet', 'Paid'),
( 'B43', 32900.00, '2026-10-13 15:28:00', 'Cash', 'Paid'),
( 'B44', 24050.00, '2026-10-24 09:56:00', 'Visa', 'Paid'),
( 'B45', 4500.00, '2026-11-10 16:35:00', 'Wallet', 'Paid'),
( 'B46', 7500.00, '2026-11-21 12:14:00', 'Cash', 'Paid'),
( 'B47', 16100.00, '2026-12-09 14:35:00', 'Visa', 'Pending'),
( 'B48', 31500.00, '2026-12-19 16:14:00', 'Wallet', 'Pending'),
( 'B49', 29250.00, '2027-01-03 10:56:00', 'Cash', 'Pending'),
( 'B50', 2800.00, '2027-01-19 15:07:00', 'Visa', 'Pending');

CREATE TABLE Review (
    Review_Number INT IDENTITY(1,1) NOT NULL,
    Review_ID AS ('R' + CAST(Review_Number AS VARCHAR(10))) PERSISTED,
    user_id      VARCHAR(11)   NOT NULL,
    vehicle_id   VARCHAR(11)   NOT NULL,
    booking_id   VARCHAR(11)   NOT NULL,
    rating       INT           NOT NULL,
    comment      NVARCHAR(300) NULL,
    review_date  DATE          NOT NULL,
	CONSTRAINT PK_Review PRIMARY KEY (Review_ID),
    CONSTRAINT FK_Review_User FOREIGN KEY (user_id) REFERENCES [User](User_ID),
    CONSTRAINT FK_Review_Vehicle FOREIGN KEY (vehicle_id) REFERENCES Vehicle(Vehicle_ID),
    CONSTRAINT FK_Review_Booking FOREIGN KEY (booking_id) REFERENCES Booking(Booking_ID),
    CONSTRAINT UQ_Review_Booking UNIQUE (booking_id),
    CONSTRAINT CK_Review_Rating CHECK (rating BETWEEN 1 AND 5)
);

INSERT INTO Review(user_id,vehicle_id,booking_id,rating,comment,review_date)VALUES
( 'U22', 'V35', 'B1', 4, N'The car was new and the price was very reasonable.', '2025-02-12'),
( 'U19', 'V22', 'B2', 4, N'Fast paperwork, done in half an hour.', '2025-02-26'),
( 'U20', 'V23', 'B3', 2, N'Fast paperwork, done in half an hour.', '2025-03-19'),
( 'U22', 'V9', 'B4', 5, N'Fast paperwork, done in half an hour.', '2025-04-01'),
( 'U2', 'V19', 'B6', 4, N'The car was new and the price was very reasonable.', '2025-05-03'),
( 'U10', 'V13', 'B7', 3, NULL, '2025-05-02'),
( 'U24', 'V31', 'B8', 4, N'Fair price and respectful staff, I would come back.', '2025-05-28'),
( 'U16', 'V6', 'B9', 3, N'The car was acceptable, but fuel consumption is a bit high.', '2025-06-19'),
( 'U23', 'V25', 'B10', 1, N'Fair price and respectful staff, I would come back.', '2025-06-27'),
( 'U23', 'V1', 'B11', 4, NULL, '2025-07-17'),
( 'U12', 'V50', 'B12', 3, N'The car was new and the price was very reasonable.', '2025-08-03'),
( 'U30', 'V15', 'B13', 4, N'Fair price and respectful staff, I would come back.', '2025-08-01'),
( 'U5', 'V3', 'B14', 4, N'The car drives well but the AC needs servicing.', '2025-08-16'),
( 'U12', 'V50', 'B15', 4, N'They were late with the pickup and I paid for an extra day.', '2025-09-13'),
( 'U17', 'V15', 'B16', 5, N'Everything was fine, but the car needs a wash.', '2025-09-20'),
( 'U14', 'V44', 'B18', 5, N'Fair price and respectful staff, I would come back.', '2025-10-16'),
( 'U36', 'V12', 'B19', 4, N'Excellent service and the office helped me with everything.', '2025-10-29'),
( 'U33', 'V11', 'B20', 5, N'Fast paperwork, done in half an hour.', '2025-11-20'),
( 'U35', 'V32', 'B21', 4, N'Fast paperwork, done in half an hour.', '2025-12-02'),
( 'U25', 'V39', 'B22', 5, N'The car was exactly as described, a comfortable experience.', '2025-12-14'),
( 'U34', 'V19', 'B23', 2, N'Excellent service and the office helped me with everything.', '2026-01-02'),
( 'U35', 'V36', 'B24', 5, N'The car was acceptable, but fuel consumption is a bit high.', '2026-01-19'),
( 'U24', 'V32', 'B25', 2, N'The car was acceptable, but fuel consumption is a bit high.', '2026-02-06'),
( 'U24', 'V1', 'B26', 4, N'Fast paperwork, done in half an hour.', '2026-02-11'),
( 'U50', 'V9', 'B28', 5, N'Fair price and respectful staff, I would come back.', '2026-03-25'),
( 'U3', 'V7', 'B29', 4, N'The car was exactly as described, a comfortable experience.', '2026-03-29'),
( 'U20', 'V10', 'B30', 2, N'Fair price and respectful staff, I would come back.', '2026-04-11'),
( 'U35', 'V27', 'B31', 4, NULL, '2026-05-03'),
( 'U33', 'V7', 'B32', 2, N'Fast paperwork, done in half an hour.', '2026-05-17'),
( 'U36', 'V27', 'B33', 5, N'Everything was fine, but the car needs a wash.', '2026-05-23'),
( 'U49', 'V10', 'B34', 2, N'Fair price and respectful staff, I would come back.', '2026-06-14'),
( 'U12', 'V12', 'B35', 5, N'Excellent service and the office helped me with everything.', '2026-06-26'),
( 'U23', 'V10', 'B36', 4, N'Pickup was half an hour late, otherwise all good.', '2026-07-16'),
( 'U33', 'V20', 'B37', 3, N'The car drives well but the AC needs servicing.', '2026-07-23'),
( 'U22', 'V43', 'B38', 3, N'Pickup was half an hour late, otherwise all good.', '2026-08-10'),
( 'U24', 'V40', 'B39', 2, N'The car drives well but the AC needs servicing.', '2026-08-28'),
( 'U36', 'V44', 'B40', 4, N'Pickup was half an hour late, otherwise all good.', '2026-09-09'),
( 'U50', 'V13', 'B42', 2, N'The car was exactly as described, a comfortable experience.', '2026-10-04'),
( 'U26', 'V16', 'B43', 5, N'The car was new and the price was very reasonable.', '2026-11-02'),
( 'U29', 'V13', 'B44', 4, N'The car was new and the price was very reasonable.', '2026-11-10'),
( 'U11', 'V50', 'B45', 5, N'Pickup was half an hour late, otherwise all good.', '2026-11-18'),
( 'U48', 'V18', 'B46', 5, N'The car was acceptable, but fuel consumption is a bit high.', '2026-11-30');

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
