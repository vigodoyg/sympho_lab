drop database if exists sympho_lab;
create database sympho_lab;
use sympho_lab;

create table cliente (
                           id_cliente int auto_increment primary key,
                            nombre varchar(80) not null,
                            telefono varchar(20) not null
);

create table reserva (
                         id_reserva int auto_increment primary key,
                        id_cliente int not null,
                         codigo varchar(20) not null unique,
                         tipo enum('ENSAYO', 'GRABACION') not null,
                         nombre_sala varchar(40) not null,
                         horas int not null check (horas > 0),
                         tarifa_hora int not null check (tarifa_hora > 0),
                         instrumento enum('GUITARRA', 'BAJO', 'TECLADO') null,
                         foreign key (id_cliente) references cliente(id_cliente)
);

create table reserva_ensayo (
                                id_reserva int primary key,
                                estacionamiento boolean not null,
                                consumo_frigobar int not null check (consumo_frigobar >= 0),
                                foreign key (id_reserva) references reserva(id_reserva) on delete cascade
);

create table reserva_grabacion (
                                   id_reserva int primary key,
                                   tecnico varchar(60) not null,
                                   incluye_mezcla boolean not null,
                                   foreign key (id_reserva) references reserva(id_reserva) on delete cascade
);

insert into cliente (nombre, telefono) values


                                           ('@1diotek333', '+56956209908'),
                                           ('Los buques', '+56912345678'),
                                           ('31 gramos', '+56911111111'),
                                           ('Los Crustaceos', '+56922222222');

insert into reserva (id_cliente, codigo, tipo, nombre_sala, horas, tarifa_hora, instrumento)
values (1, 'ENS-001', 'ENSAYO', 'Sala 1 (25 m2)', 2, 13000, 'GUITARRA');

insert into reserva_ensayo (id_reserva, estacionamiento, consumo_frigobar)
values (1, true, 4500);

insert into reserva (id_cliente, codigo, tipo, nombre_sala, horas, tarifa_hora, instrumento)
values (2, 'GRA-001', 'GRABACION', 'Sala 2 (23 m2)', 3, 13000, null);

insert into reserva_grabacion (id_reserva, tecnico, incluye_mezcla)
values (2, 'Carlos Mendez', true);