CREATE TABLE Sectii(
id Serial primary key,
nume Varchar(200) NOT NULL,
capacitate int check(capacitate>0)
);

CREATE TABLE Medici(
id SERIAL primary key,
nume varchar(200) NOT NULL,
specializare varchar(200) NOT NULL
);

CREATE TABLE Pacienti(
id serial primary key,
nume varchar(200) not null,
varsta int check(varsta > 0 and varsta <110),
data_internarii date not null,
id_sectie int,

constraint fk_sectie foreign key (id_sectie) references Sectii(id) ON DELETE SET NULL
);

CREATE TABLE TratarePacienti(
id serial primary key,
id_medic int,
id_pacient int,
observatii varchar(200),
data_consultatii date,

constraint fk_medic foreign key (id_medic) references Medici(id) ON DELETE SET NULL,
constraint fk_pacient foreign key (id_pacient) references Pacienti(id) ON DELETE CASCADE
);


Insert into Sectii (nume, capacitate) values ('Cardiologie', 20);
Insert into Sectii (nume, capacitate) values ('Neurologie', 15);
Insert into Sectii (nume, capacitate) values ('Pediatrie', 15);

Insert into Medici (nume, specializare) values ('Dr. Medicovici', 'Cardiolog');
Insert into Medici (nume, specializare) values ('Dr. Frankenstein', 'Neurolog');

Insert into Pacienti (nume, varsta, data_internarii, id_sectie) values ('Ion Ionescu', 40, '2020-02-11', 1);
Insert into Pacienti (nume, varsta, data_internarii, id_sectie) values ('Maria Pop', 30, '2024-06-23', 3);
Insert into Pacienti (nume, varsta, data_internarii, id_sectie) values ('Maria Popescu', 20, '2023-06-23', 3);

Insert into TratarePacienti (id_medic, id_pacient, observatii, data_consultatii) values (1,2, 'A fost ok ig', '2025-10-30');


select * from Pacienti;
select * from Sectii;