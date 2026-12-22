--
-- PostgreSQL database dump
--

\restrict UAg5psKv92crRiB35O6fDO4GnlxA32eTfsGToc7lgXVE95eB9bB2i2ekJPIBr6A

-- Dumped from database version 18.7 (Debian 18.7-1.pgdg13+5)
-- Dumped by pg_dump version 18.7 (Debian 18.7-1.pgdg13+5)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

CREATE EXTENSION IF NOT EXISTS unaccent WITH SCHEMA public;

--
-- Name: address; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.address (
    id bigint NOT NULL,
    city character varying(255) NOT NULL,
    latitude double precision NOT NULL,
    longitude double precision NOT NULL,
    number character varying(255) NOT NULL,
    postal_code character varying(255) NOT NULL,
    road_tipe character varying(255) NOT NULL,
    street character varying(255) NOT NULL,
    CONSTRAINT address_road_tipe_check CHECK (((road_tipe)::text = ANY ((ARRAY['CALLE'::character varying, 'AVENIDA'::character varying, 'PLAZA'::character varying, 'PASEO'::character varying, 'CARRETERA'::character varying, 'CAMINO'::character varying, 'URBANIZACION'::character varying, 'POLIGONO'::character varying])::text[])))
);


--
-- Name: address_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.address_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: assessment; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.assessment (
    id bigint NOT NULL,
    comment character varying(255) NOT NULL,
    date timestamp(6) without time zone NOT NULL,
    point integer NOT NULL,
    booking_id bigint NOT NULL,
    sport_facility_id bigint NOT NULL
);


--
-- Name: assessment_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.assessment_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: block_time_slot; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.block_time_slot (
    id bigint NOT NULL,
    cause character varying(255),
    date date NOT NULL,
    end_hour time(0) without time zone NOT NULL,
    start_hour time(0) without time zone NOT NULL,
    sport_facility_id bigint NOT NULL
);


--
-- Name: block_time_slot_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.block_time_slot_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: booking; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.booking (
    id bigint NOT NULL,
    canceled_by character varying(255),
    canceled_date timestamp(6) without time zone,
    creation_date timestamp(6) without time zone NOT NULL,
    end_booking timestamp(6) without time zone NOT NULL,
    price numeric(10,2) NOT NULL,
    start_booking timestamp(6) without time zone NOT NULL,
    state character varying(255) NOT NULL,
    sport_facility_id bigint NOT NULL,
    user_id bigint NOT NULL,
    CONSTRAINT booking_canceled_by_check CHECK (((canceled_by)::text = ANY ((ARRAY['OWNER'::character varying, 'CUSTOMER'::character varying, 'SYSTEM'::character varying])::text[]))),
    CONSTRAINT booking_state_check CHECK (((state)::text = ANY ((ARRAY['PENDING'::character varying, 'CONFIRMED'::character varying, 'COMPLETED'::character varying, 'CANCELED'::character varying])::text[])))
);


--
-- Name: booking_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.booking_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: notification; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.notification (
    id bigint NOT NULL,
    booking_id bigint,
    creation_date timestamp(6) without time zone NOT NULL,
    message character varying(255),
    notification_context character varying(255),
    read boolean NOT NULL,
    type character varying(255) NOT NULL,
    user_id bigint NOT NULL,
    CONSTRAINT notification_notification_context_check CHECK (((notification_context)::text = ANY ((ARRAY['OWNER'::character varying, 'CUSTOMER'::character varying])::text[]))),
    CONSTRAINT notification_type_check CHECK (((type)::text = ANY ((ARRAY['NEW_RESERVATION'::character varying, 'CONFIRMED_RESERVATION'::character varying, 'CANCELLED_RESERVATION'::character varying])::text[])))
);


--
-- Name: notification_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.notification_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: owner; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.owner (
    id bigint NOT NULL,
    business_name character varying(255),
    owner_mail character varying(255),
    iban character varying(255) NOT NULL,
    name_iban character varying(255) NOT NULL,
    nif_cif character varying(255) NOT NULL,
    owner_type character varying(255) NOT NULL,
    phone character varying(255) NOT NULL,
    user_id bigint NOT NULL,
    CONSTRAINT owner_owner_type_check CHECK (((owner_type)::text = ANY ((ARRAY['COMPANY'::character varying, 'PARTICULAR'::character varying])::text[])))
);


--
-- Name: owner_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.owner_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: password_resset; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.password_resset (
    id bigint NOT NULL,
    created_at timestamp(6) without time zone NOT NULL,
    expires_at timestamp(6) without time zone NOT NULL,
    token_hash character varying(255) NOT NULL,
    used_at timestamp(6) without time zone,
    user_id bigint NOT NULL
);


--
-- Name: password_resset_id_seq; Type: SEQUENCE; Schema: public; Owner: -
--

ALTER TABLE public.password_resset ALTER COLUMN id ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME public.password_resset_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: pay; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.pay (
    id bigint NOT NULL,
    amount numeric(10,2) NOT NULL,
    creation_date timestamp(6) without time zone NOT NULL,
    pay_date timestamp(6) without time zone,
    refunded_date timestamp(6) without time zone,
    state character varying(255) NOT NULL,
    booking_id bigint NOT NULL,
    CONSTRAINT pay_state_check CHECK (((state)::text = ANY ((ARRAY['PENDING'::character varying, 'COMPLETED'::character varying, 'FAILED'::character varying, 'REFUNDED'::character varying])::text[])))
);


--
-- Name: pay_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.pay_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: sport_facility; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.sport_facility (
    id bigint NOT NULL,
    ability integer NOT NULL,
    description character varying(255) NOT NULL,
    min_duration integer NOT NULL,
    name character varying(255) NOT NULL,
    price_per_hour numeric(10,2) NOT NULL,
    registration_date date NOT NULL,
    sport_type character varying(255) NOT NULL,
    state_facility character varying(255) NOT NULL,
    termination_date date,
    address_id bigint,
    owner_id bigint NOT NULL,
    CONSTRAINT sport_facility_sport_type_check CHECK (((sport_type)::text = ANY ((ARRAY['PADEL'::character varying, 'TENNIS'::character varying, 'FOOTBALL7'::character varying, 'FOOTBALL11'::character varying, 'FUTSAL'::character varying, 'BASKETBALL'::character varying, 'VOLLEYBALL'::character varying, 'BADMINTON'::character varying, 'SQUASH'::character varying, 'CLIMBING'::character varying, 'SWIMINGPOOL'::character varying])::text[]))),
    CONSTRAINT sport_facility_state_facility_check CHECK (((state_facility)::text = ANY ((ARRAY['ASSET'::character varying, 'SUSPENDED'::character varying, 'DELETED'::character varying])::text[])))
);


--
-- Name: sport_facility_photo; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.sport_facility_photo (
    id bigint NOT NULL,
    clodinary_id character varying(255),
    sort_order integer NOT NULL,
    url character varying(255) NOT NULL,
    sport_facility_id bigint NOT NULL
);


--
-- Name: sport_facility_photo_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.sport_facility_photo_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: sport_facility_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.sport_facility_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: time_slot; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.time_slot (
    id bigint NOT NULL,
    end_hour time(0) without time zone NOT NULL,
    start_hour time(0) without time zone NOT NULL,
    week_day character varying(255) NOT NULL,
    sport_facility_id bigint NOT NULL,
    CONSTRAINT time_slot_week_day_check CHECK (((week_day)::text = ANY ((ARRAY['MONDAY'::character varying, 'TUESDAY'::character varying, 'WEDNESDAY'::character varying, 'THURSDAY'::character varying, 'FRIDAY'::character varying, 'SATURDAY'::character varying, 'SUNDAY'::character varying])::text[])))
);


--
-- Name: time_slot_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.time_slot_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: users; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.users (
    id bigint NOT NULL,
    email character varying(255) NOT NULL,
    is_enabled boolean,
    is_owner boolean NOT NULL,
    last_name character varying(255) NOT NULL,
    name character varying(255) NOT NULL,
    password character varying(255) NOT NULL,
    phone character varying(255) NOT NULL,
    registration_date date NOT NULL,
    rol character varying(255) NOT NULL,
    termination_date date,
    state character varying(255) NOT NULL,
    address_id bigint,
    CONSTRAINT users_rol_check CHECK (((rol)::text = ANY ((ARRAY['CUSTOMER'::character varying, 'BOTH'::character varying, 'ADMIN'::character varying])::text[]))),
    CONSTRAINT users_state_check CHECK (((state)::text = ANY ((ARRAY['ASSET'::character varying, 'SUSPENDED'::character varying, 'DELETED'::character varying])::text[])))
);


--
-- Name: users_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.users_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Data for Name: address; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.address (id, city, latitude, longitude, number, postal_code, road_tipe, street) FROM stdin;
1	Ronda	36.7455807	-5.1591462	9	29400	CALLE	Granada
2	Madrid	40.3210133	-3.7791264	10	28003	CALLE	Melquiades Alvarez
3	Madrid	40.4333052	-3.7325235	8	28008	CALLE	Senda del rey
4	Valencia	39.4790422	-0.3808575	7	46003	CALLE	Doctor Chiarri
5	Ronda	36.7455807	-5.1591462	s/n	29400	CALLE	Granada
6	Bilbao	43.2526619	-2.9239209	2	48003	CALLE	Mina San Luis
7	Madrid	40.4524494	-3.7788376	99	28023	CALLE	Arroyo de Pozuelo
8	Malaga	36.7204094	-4.4477613	7	29007	AVENIDA	Santa Rosa de Lima
9	Malaga	36.7502566	-4.4230512	s/n	29014	PLAZA	John F. Kennedy
10	Ronda	36.7448463	-5.151368	27	29400	CALLE	San pedro
11	Ronda	36.7301427	-5.1659163	31	29400	CALLE	Las kabilas
12	Ronda	36.7490367	-5.1543383	s/n	29400	AVENIDA	Malaga
13	Ronda	36.7455807	-5.1591462	52	29400	CALLE	Granada
14	Ronda	36.7455807	-5.1591462	52	29400	CALLE	Granada
\.


--
-- Data for Name: assessment; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.assessment (id, comment, date, point, booking_id, sport_facility_id) FROM stdin;
1	Instalaciones excelentes, todo estaba muy limpio y cuidado. Repetiré sin duda.	2026-12-19 13:51:11.779432	5	3301	1
51	Buena experiencia en general. Las instalaciones estaban en buen estado.	2026-12-19 13:51:11.779432	4	2751	1
101	La experiencia ha sido correcta, aunque hay algunos aspectos que se podrían mejorar.	2026-12-19 13:51:11.779432	3	2201	1
151	Instalaciones excelentes, todo estaba muy limpio y cuidado. Repetiré sin duda.	2026-12-19 13:51:11.779432	5	3351	2
201	Buena experiencia en general. Las instalaciones estaban en buen estado.	2026-12-19 13:51:11.779432	4	2801	2
251	La experiencia ha sido correcta, aunque hay algunos aspectos que se podrían mejorar.	2026-12-19 13:51:11.779432	3	2251	2
301	Instalaciones excelentes, todo estaba muy limpio y cuidado. Repetiré sin duda.	2026-12-19 13:51:11.779432	5	3401	3
351	Buena experiencia en general. Las instalaciones estaban en buen estado.	2026-12-19 13:51:11.779432	4	2851	3
401	La experiencia ha sido correcta, aunque hay algunos aspectos que se podrían mejorar.	2026-12-19 13:51:11.779432	3	2301	3
451	Instalaciones excelentes, todo estaba muy limpio y cuidado. Repetiré sin duda.	2026-12-19 13:51:11.779432	5	3451	4
501	Buena experiencia en general. Las instalaciones estaban en buen estado.	2026-12-19 13:51:11.779432	4	2901	4
551	La experiencia ha sido correcta, aunque hay algunos aspectos que se podrían mejorar.	2026-12-19 13:51:11.779432	3	2351	4
601	Instalaciones excelentes, todo estaba muy limpio y cuidado. Repetiré sin duda.	2026-12-19 13:51:11.779432	5	3501	5
651	Buena experiencia en general. Las instalaciones estaban en buen estado.	2026-12-19 13:51:11.779432	4	2951	5
701	La experiencia ha sido correcta, aunque hay algunos aspectos que se podrían mejorar.	2026-12-19 13:51:11.779432	3	2401	5
751	Instalaciones excelentes, todo estaba muy limpio y cuidado. Repetiré sin duda.	2026-12-19 13:51:11.779432	5	3551	6
801	Buena experiencia en general. Las instalaciones estaban en buen estado.	2026-12-19 13:51:11.779432	4	3001	6
851	La experiencia ha sido correcta, aunque hay algunos aspectos que se podrían mejorar.	2026-12-19 13:51:11.779432	3	2451	6
901	Instalaciones excelentes, todo estaba muy limpio y cuidado. Repetiré sin duda.	2026-12-19 13:51:11.779432	5	3601	7
951	Buena experiencia en general. Las instalaciones estaban en buen estado.	2026-12-19 13:51:11.779432	4	3051	7
1001	La experiencia ha sido correcta, aunque hay algunos aspectos que se podrían mejorar.	2026-12-19 13:51:11.779432	3	2501	7
1051	Instalaciones excelentes, todo estaba muy limpio y cuidado. Repetiré sin duda.	2026-12-19 13:51:11.779432	5	3651	8
1101	Buena experiencia en general. Las instalaciones estaban en buen estado.	2026-12-19 13:51:11.779432	4	3101	8
1151	La experiencia ha sido correcta, aunque hay algunos aspectos que se podrían mejorar.	2026-12-19 13:51:11.779432	3	2551	8
1201	Instalaciones excelentes, todo estaba muy limpio y cuidado. Repetiré sin duda.	2026-12-19 13:51:11.779432	5	3701	9
1251	Buena experiencia en general. Las instalaciones estaban en buen estado.	2026-12-19 13:51:11.779432	4	3151	9
1301	La experiencia ha sido correcta, aunque hay algunos aspectos que se podrían mejorar.	2026-12-19 13:51:11.779432	3	2601	9
1351	Instalaciones excelentes, todo estaba muy limpio y cuidado. Repetiré sin duda.	2026-12-19 13:51:11.779432	5	3751	10
1401	Buena experiencia en general. Las instalaciones estaban en buen estado.	2026-12-19 13:51:11.779432	4	3201	10
1451	La experiencia ha sido correcta, aunque hay algunos aspectos que se podrían mejorar.	2026-12-19 13:51:11.779432	3	2651	10
1501	Instalaciones excelentes, todo estaba muy limpio y cuidado. Repetiré sin duda.	2026-12-19 13:51:11.779432	5	3801	11
1551	Buena experiencia en general. Las instalaciones estaban en buen estado.	2026-12-19 13:51:11.779432	4	3251	11
1601	La experiencia ha sido correcta, aunque hay algunos aspectos que se podrían mejorar.	2026-12-19 13:51:11.779432	3	2701	11
\.


--
-- Data for Name: block_time_slot; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.block_time_slot (id, cause, date, end_hour, start_hour, sport_facility_id) FROM stdin;
\.


--
-- Data for Name: booking; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.booking (id, canceled_by, canceled_date, creation_date, end_booking, price, start_booking, state, sport_facility_id, user_id) FROM stdin;
1	\N	\N	2026-12-15 09:00:00	2026-12-18 11:00:00	20.00	2026-12-18 10:00:00	COMPLETED	1	3
51	\N	\N	2026-12-15 09:00:00	2026-12-18 11:00:00	30.00	2026-12-18 10:00:00	COMPLETED	2	3
101	\N	\N	2026-12-15 09:00:00	2026-12-18 11:00:00	50.00	2026-12-18 10:00:00	COMPLETED	3	3
151	\N	\N	2026-12-15 09:00:00	2026-12-18 11:00:00	150.00	2026-12-18 10:00:00	COMPLETED	4	3
201	\N	\N	2026-12-15 09:00:00	2026-12-18 11:00:00	60.00	2026-12-18 10:00:00	COMPLETED	5	3
251	\N	\N	2026-12-15 09:00:00	2026-12-18 11:00:00	70.00	2026-12-18 10:00:00	COMPLETED	6	3
301	\N	\N	2026-12-15 09:00:00	2026-12-18 11:00:00	20.00	2026-12-18 10:00:00	COMPLETED	7	3
351	\N	\N	2026-12-15 09:00:00	2026-12-18 11:00:00	30.00	2026-12-18 10:00:00	COMPLETED	8	3
401	\N	\N	2026-12-15 09:00:00	2026-12-18 11:00:00	30.00	2026-12-18 10:00:00	COMPLETED	9	3
451	\N	\N	2026-12-15 09:00:00	2026-12-18 11:00:00	40.00	2026-12-18 10:00:00	COMPLETED	10	3
501	\N	\N	2026-12-15 09:00:00	2026-12-18 11:00:00	30.00	2026-12-18 10:00:00	COMPLETED	11	3
551	\N	\N	2026-12-14 09:00:00	2026-12-17 11:00:00	20.00	2026-12-17 10:00:00	COMPLETED	1	3
601	\N	\N	2026-12-14 09:00:00	2026-12-17 11:00:00	30.00	2026-12-17 10:00:00	COMPLETED	2	3
651	\N	\N	2026-12-14 09:00:00	2026-12-17 11:00:00	50.00	2026-12-17 10:00:00	COMPLETED	3	3
701	\N	\N	2026-12-14 09:00:00	2026-12-17 11:00:00	150.00	2026-12-17 10:00:00	COMPLETED	4	3
751	\N	\N	2026-12-14 09:00:00	2026-12-17 11:00:00	60.00	2026-12-17 10:00:00	COMPLETED	5	3
801	\N	\N	2026-12-14 09:00:00	2026-12-17 11:00:00	70.00	2026-12-17 10:00:00	COMPLETED	6	3
851	\N	\N	2026-12-14 09:00:00	2026-12-17 11:00:00	20.00	2026-12-17 10:00:00	COMPLETED	7	3
901	\N	\N	2026-12-14 09:00:00	2026-12-17 11:00:00	30.00	2026-12-17 10:00:00	COMPLETED	8	3
951	\N	\N	2026-12-14 09:00:00	2026-12-17 11:00:00	30.00	2026-12-17 10:00:00	COMPLETED	9	3
1001	\N	\N	2026-12-14 09:00:00	2026-12-17 11:00:00	40.00	2026-12-17 10:00:00	COMPLETED	10	3
1051	\N	\N	2026-12-14 09:00:00	2026-12-17 11:00:00	30.00	2026-12-17 10:00:00	COMPLETED	11	3
1101	\N	\N	2026-12-13 09:00:00	2026-12-16 11:00:00	20.00	2026-12-16 10:00:00	COMPLETED	1	3
1151	\N	\N	2026-12-13 09:00:00	2026-12-16 11:00:00	30.00	2026-12-16 10:00:00	COMPLETED	2	3
1201	\N	\N	2026-12-13 09:00:00	2026-12-16 11:00:00	50.00	2026-12-16 10:00:00	COMPLETED	3	3
1251	\N	\N	2026-12-13 09:00:00	2026-12-16 11:00:00	150.00	2026-12-16 10:00:00	COMPLETED	4	3
1301	\N	\N	2026-12-13 09:00:00	2026-12-16 11:00:00	60.00	2026-12-16 10:00:00	COMPLETED	5	3
1351	\N	\N	2026-12-13 09:00:00	2026-12-16 11:00:00	70.00	2026-12-16 10:00:00	COMPLETED	6	3
1401	\N	\N	2026-12-13 09:00:00	2026-12-16 11:00:00	20.00	2026-12-16 10:00:00	COMPLETED	7	3
1451	\N	\N	2026-12-13 09:00:00	2026-12-16 11:00:00	30.00	2026-12-16 10:00:00	COMPLETED	8	3
1501	\N	\N	2026-12-13 09:00:00	2026-12-16 11:00:00	30.00	2026-12-16 10:00:00	COMPLETED	9	3
1551	\N	\N	2026-12-13 09:00:00	2026-12-16 11:00:00	40.00	2026-12-16 10:00:00	COMPLETED	10	3
1601	\N	\N	2026-12-13 09:00:00	2026-12-16 11:00:00	30.00	2026-12-16 10:00:00	COMPLETED	11	3
1651	\N	\N	2026-12-12 09:00:00	2026-12-15 11:00:00	20.00	2026-12-15 10:00:00	COMPLETED	1	3
1701	\N	\N	2026-12-12 09:00:00	2026-12-15 11:00:00	30.00	2026-12-15 10:00:00	COMPLETED	2	3
1751	\N	\N	2026-12-12 09:00:00	2026-12-15 11:00:00	50.00	2026-12-15 10:00:00	COMPLETED	3	3
1801	\N	\N	2026-12-12 09:00:00	2026-12-15 11:00:00	150.00	2026-12-15 10:00:00	COMPLETED	4	3
1851	\N	\N	2026-12-12 09:00:00	2026-12-15 11:00:00	60.00	2026-12-15 10:00:00	COMPLETED	5	3
1901	\N	\N	2026-12-12 09:00:00	2026-12-15 11:00:00	70.00	2026-12-15 10:00:00	COMPLETED	6	3
1951	\N	\N	2026-12-12 09:00:00	2026-12-15 11:00:00	20.00	2026-12-15 10:00:00	COMPLETED	7	3
2001	\N	\N	2026-12-12 09:00:00	2026-12-15 11:00:00	30.00	2026-12-15 10:00:00	COMPLETED	8	3
2051	\N	\N	2026-12-12 09:00:00	2026-12-15 11:00:00	30.00	2026-12-15 10:00:00	COMPLETED	9	3
2101	\N	\N	2026-12-12 09:00:00	2026-12-15 11:00:00	40.00	2026-12-15 10:00:00	COMPLETED	10	3
2151	\N	\N	2026-12-12 09:00:00	2026-12-15 11:00:00	30.00	2026-12-15 10:00:00	COMPLETED	11	3
2201	\N	\N	2026-12-11 09:00:00	2026-12-14 11:00:00	20.00	2026-12-14 10:00:00	COMPLETED	1	3
2251	\N	\N	2026-12-11 09:00:00	2026-12-14 11:00:00	30.00	2026-12-14 10:00:00	COMPLETED	2	3
2301	\N	\N	2026-12-11 09:00:00	2026-12-14 11:00:00	50.00	2026-12-14 10:00:00	COMPLETED	3	3
2351	\N	\N	2026-12-11 09:00:00	2026-12-14 11:00:00	150.00	2026-12-14 10:00:00	COMPLETED	4	3
2401	\N	\N	2026-12-11 09:00:00	2026-12-14 11:00:00	60.00	2026-12-14 10:00:00	COMPLETED	5	3
2451	\N	\N	2026-12-11 09:00:00	2026-12-14 11:00:00	70.00	2026-12-14 10:00:00	COMPLETED	6	3
2501	\N	\N	2026-12-11 09:00:00	2026-12-14 11:00:00	20.00	2026-12-14 10:00:00	COMPLETED	7	3
2551	\N	\N	2026-12-11 09:00:00	2026-12-14 11:00:00	30.00	2026-12-14 10:00:00	COMPLETED	8	3
2601	\N	\N	2026-12-11 09:00:00	2026-12-14 11:00:00	30.00	2026-12-14 10:00:00	COMPLETED	9	3
2651	\N	\N	2026-12-11 09:00:00	2026-12-14 11:00:00	40.00	2026-12-14 10:00:00	COMPLETED	10	3
2701	\N	\N	2026-12-11 09:00:00	2026-12-14 11:00:00	30.00	2026-12-14 10:00:00	COMPLETED	11	3
2751	\N	\N	2026-12-10 09:00:00	2026-12-13 11:00:00	20.00	2026-12-13 10:00:00	COMPLETED	1	3
2801	\N	\N	2026-12-10 09:00:00	2026-12-13 11:00:00	30.00	2026-12-13 10:00:00	COMPLETED	2	3
2851	\N	\N	2026-12-10 09:00:00	2026-12-13 11:00:00	50.00	2026-12-13 10:00:00	COMPLETED	3	3
2901	\N	\N	2026-12-10 09:00:00	2026-12-13 11:00:00	150.00	2026-12-13 10:00:00	COMPLETED	4	3
2951	\N	\N	2026-12-10 09:00:00	2026-12-13 11:00:00	60.00	2026-12-13 10:00:00	COMPLETED	5	3
3001	\N	\N	2026-12-10 09:00:00	2026-12-13 11:00:00	70.00	2026-12-13 10:00:00	COMPLETED	6	3
3051	\N	\N	2026-12-10 09:00:00	2026-12-13 11:00:00	20.00	2026-12-13 10:00:00	COMPLETED	7	3
3101	\N	\N	2026-12-10 09:00:00	2026-12-13 11:00:00	30.00	2026-12-13 10:00:00	COMPLETED	8	3
3151	\N	\N	2026-12-10 09:00:00	2026-12-13 11:00:00	30.00	2026-12-13 10:00:00	COMPLETED	9	3
3201	\N	\N	2026-12-10 09:00:00	2026-12-13 11:00:00	40.00	2026-12-13 10:00:00	COMPLETED	10	3
3251	\N	\N	2026-12-10 09:00:00	2026-12-13 11:00:00	30.00	2026-12-13 10:00:00	COMPLETED	11	3
3301	\N	\N	2026-12-09 09:00:00	2026-12-12 11:00:00	20.00	2026-12-12 10:00:00	COMPLETED	1	3
3351	\N	\N	2026-12-09 09:00:00	2026-12-12 11:00:00	30.00	2026-12-12 10:00:00	COMPLETED	2	3
3401	\N	\N	2026-12-09 09:00:00	2026-12-12 11:00:00	50.00	2026-12-12 10:00:00	COMPLETED	3	3
3451	\N	\N	2026-12-09 09:00:00	2026-12-12 11:00:00	150.00	2026-12-12 10:00:00	COMPLETED	4	3
3501	\N	\N	2026-12-09 09:00:00	2026-12-12 11:00:00	60.00	2026-12-12 10:00:00	COMPLETED	5	3
3551	\N	\N	2026-12-09 09:00:00	2026-12-12 11:00:00	70.00	2026-12-12 10:00:00	COMPLETED	6	3
3601	\N	\N	2026-12-09 09:00:00	2026-12-12 11:00:00	20.00	2026-12-12 10:00:00	COMPLETED	7	3
3651	\N	\N	2026-12-09 09:00:00	2026-12-12 11:00:00	30.00	2026-12-12 10:00:00	COMPLETED	8	3
3701	\N	\N	2026-12-09 09:00:00	2026-12-12 11:00:00	30.00	2026-12-12 10:00:00	COMPLETED	9	3
3751	\N	\N	2026-12-09 09:00:00	2026-12-12 11:00:00	40.00	2026-12-12 10:00:00	COMPLETED	10	3
3801	\N	\N	2026-12-09 09:00:00	2026-12-12 11:00:00	30.00	2026-12-12 10:00:00	COMPLETED	11	3
\.


--
-- Data for Name: notification; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.notification (id, booking_id, creation_date, message, notification_context, read, type, user_id) FROM stdin;
\.


--
-- Data for Name: owner; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.owner (id, business_name, owner_mail, iban, name_iban, nif_cif, owner_type, phone, user_id) FROM stdin;
1	Multideportes S.L	propietarioprueba@gmail.com	ES9121000418450200051332	prueba	45657867M	COMPANY	666666666	1
\.


--
-- Data for Name: password_resset; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.password_resset (id, created_at, expires_at, token_hash, used_at, user_id) FROM stdin;
\.


--
-- Data for Name: pay; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.pay (id, amount, creation_date, pay_date, refunded_date, state, booking_id) FROM stdin;
1	20.00	2026-12-15 09:00:00	2026-12-17 10:00:00	2026-12-15 09:00:00	COMPLETED	1
51	30.00	2026-12-15 09:00:00	2026-12-17 10:00:00	2026-12-15 09:00:00	COMPLETED	51
101	50.00	2026-12-15 09:00:00	2026-12-17 10:00:00	2026-12-15 09:00:00	COMPLETED	101
151	150.00	2026-12-15 09:00:00	2026-12-17 10:00:00	2026-12-15 09:00:00	COMPLETED	151
201	60.00	2026-12-15 09:00:00	2026-12-17 10:00:00	2026-12-15 09:00:00	COMPLETED	201
251	70.00	2026-12-15 09:00:00	2026-12-17 10:00:00	2026-12-15 09:00:00	COMPLETED	251
301	20.00	2026-12-15 09:00:00	2026-12-17 10:00:00	2026-12-15 09:00:00	COMPLETED	301
351	30.00	2026-12-15 09:00:00	2026-12-17 10:00:00	2026-12-15 09:00:00	COMPLETED	351
401	30.00	2026-12-15 09:00:00	2026-12-17 10:00:00	2026-12-15 09:00:00	COMPLETED	401
451	40.00	2026-12-15 09:00:00	2026-12-17 10:00:00	2026-12-15 09:00:00	COMPLETED	451
501	30.00	2026-12-15 09:00:00	2026-12-17 10:00:00	2026-12-15 09:00:00	COMPLETED	501
551	20.00	2026-12-14 09:00:00	2026-12-16 10:00:00	2026-12-14 09:00:00	COMPLETED	551
601	30.00	2026-12-14 09:00:00	2026-12-16 10:00:00	2026-12-14 09:00:00	COMPLETED	601
651	50.00	2026-12-14 09:00:00	2026-12-16 10:00:00	2026-12-14 09:00:00	COMPLETED	651
701	150.00	2026-12-14 09:00:00	2026-12-16 10:00:00	2026-12-14 09:00:00	COMPLETED	701
751	60.00	2026-12-14 09:00:00	2026-12-16 10:00:00	2026-12-14 09:00:00	COMPLETED	751
801	70.00	2026-12-14 09:00:00	2026-12-16 10:00:00	2026-12-14 09:00:00	COMPLETED	801
851	20.00	2026-12-14 09:00:00	2026-12-16 10:00:00	2026-12-14 09:00:00	COMPLETED	851
901	30.00	2026-12-14 09:00:00	2026-12-16 10:00:00	2026-12-14 09:00:00	COMPLETED	901
951	30.00	2026-12-14 09:00:00	2026-12-16 10:00:00	2026-12-14 09:00:00	COMPLETED	951
1001	40.00	2026-12-14 09:00:00	2026-12-16 10:00:00	2026-12-14 09:00:00	COMPLETED	1001
1051	30.00	2026-12-14 09:00:00	2026-12-16 10:00:00	2026-12-14 09:00:00	COMPLETED	1051
1101	20.00	2026-12-13 09:00:00	2026-12-15 10:00:00	2026-12-13 09:00:00	COMPLETED	1101
1151	30.00	2026-12-13 09:00:00	2026-12-15 10:00:00	2026-12-13 09:00:00	COMPLETED	1151
1201	50.00	2026-12-13 09:00:00	2026-12-15 10:00:00	2026-12-13 09:00:00	COMPLETED	1201
1251	150.00	2026-12-13 09:00:00	2026-12-15 10:00:00	2026-12-13 09:00:00	COMPLETED	1251
1301	60.00	2026-12-13 09:00:00	2026-12-15 10:00:00	2026-12-13 09:00:00	COMPLETED	1301
1351	70.00	2026-12-13 09:00:00	2026-12-15 10:00:00	2026-12-13 09:00:00	COMPLETED	1351
1401	20.00	2026-12-13 09:00:00	2026-12-15 10:00:00	2026-12-13 09:00:00	COMPLETED	1401
1451	30.00	2026-12-13 09:00:00	2026-12-15 10:00:00	2026-12-13 09:00:00	COMPLETED	1451
1501	30.00	2026-12-13 09:00:00	2026-12-15 10:00:00	2026-12-13 09:00:00	COMPLETED	1501
1551	40.00	2026-12-13 09:00:00	2026-12-15 10:00:00	2026-12-13 09:00:00	COMPLETED	1551
1601	30.00	2026-12-13 09:00:00	2026-12-15 10:00:00	2026-12-13 09:00:00	COMPLETED	1601
1651	20.00	2026-12-12 09:00:00	2026-12-14 10:00:00	2026-12-12 09:00:00	COMPLETED	1651
1701	30.00	2026-12-12 09:00:00	2026-12-14 10:00:00	2026-12-12 09:00:00	COMPLETED	1701
1751	50.00	2026-12-12 09:00:00	2026-12-14 10:00:00	2026-12-12 09:00:00	COMPLETED	1751
1801	150.00	2026-12-12 09:00:00	2026-12-14 10:00:00	2026-12-12 09:00:00	COMPLETED	1801
1851	60.00	2026-12-12 09:00:00	2026-12-14 10:00:00	2026-12-12 09:00:00	COMPLETED	1851
1901	70.00	2026-12-12 09:00:00	2026-12-14 10:00:00	2026-12-12 09:00:00	COMPLETED	1901
1951	20.00	2026-12-12 09:00:00	2026-12-14 10:00:00	2026-12-12 09:00:00	COMPLETED	1951
2001	30.00	2026-12-12 09:00:00	2026-12-14 10:00:00	2026-12-12 09:00:00	COMPLETED	2001
2051	30.00	2026-12-12 09:00:00	2026-12-14 10:00:00	2026-12-12 09:00:00	COMPLETED	2051
2101	40.00	2026-12-12 09:00:00	2026-12-14 10:00:00	2026-12-12 09:00:00	COMPLETED	2101
2151	30.00	2026-12-12 09:00:00	2026-12-14 10:00:00	2026-12-12 09:00:00	COMPLETED	2151
2201	20.00	2026-12-11 09:00:00	2026-12-13 10:00:00	2026-12-11 09:00:00	COMPLETED	2201
2251	30.00	2026-12-11 09:00:00	2026-12-13 10:00:00	2026-12-11 09:00:00	COMPLETED	2251
2301	50.00	2026-12-11 09:00:00	2026-12-13 10:00:00	2026-12-11 09:00:00	COMPLETED	2301
2351	150.00	2026-12-11 09:00:00	2026-12-13 10:00:00	2026-12-11 09:00:00	COMPLETED	2351
2401	60.00	2026-12-11 09:00:00	2026-12-13 10:00:00	2026-12-11 09:00:00	COMPLETED	2401
2451	70.00	2026-12-11 09:00:00	2026-12-13 10:00:00	2026-12-11 09:00:00	COMPLETED	2451
2501	20.00	2026-12-11 09:00:00	2026-12-13 10:00:00	2026-12-11 09:00:00	COMPLETED	2501
2551	30.00	2026-12-11 09:00:00	2026-12-13 10:00:00	2026-12-11 09:00:00	COMPLETED	2551
2601	30.00	2026-12-11 09:00:00	2026-12-13 10:00:00	2026-12-11 09:00:00	COMPLETED	2601
2651	40.00	2026-12-11 09:00:00	2026-12-13 10:00:00	2026-12-11 09:00:00	COMPLETED	2651
2701	30.00	2026-12-11 09:00:00	2026-12-13 10:00:00	2026-12-11 09:00:00	COMPLETED	2701
2751	20.00	2026-12-10 09:00:00	2026-12-12 10:00:00	2026-12-10 09:00:00	COMPLETED	2751
2801	30.00	2026-12-10 09:00:00	2026-12-12 10:00:00	2026-12-10 09:00:00	COMPLETED	2801
2851	50.00	2026-12-10 09:00:00	2026-12-12 10:00:00	2026-12-10 09:00:00	COMPLETED	2851
2901	150.00	2026-12-10 09:00:00	2026-12-12 10:00:00	2026-12-10 09:00:00	COMPLETED	2901
2951	60.00	2026-12-10 09:00:00	2026-12-12 10:00:00	2026-12-10 09:00:00	COMPLETED	2951
3001	70.00	2026-12-10 09:00:00	2026-12-12 10:00:00	2026-12-10 09:00:00	COMPLETED	3001
3051	20.00	2026-12-10 09:00:00	2026-12-12 10:00:00	2026-12-10 09:00:00	COMPLETED	3051
3101	30.00	2026-12-10 09:00:00	2026-12-12 10:00:00	2026-12-10 09:00:00	COMPLETED	3101
3151	30.00	2026-12-10 09:00:00	2026-12-12 10:00:00	2026-12-10 09:00:00	COMPLETED	3151
3201	40.00	2026-12-10 09:00:00	2026-12-12 10:00:00	2026-12-10 09:00:00	COMPLETED	3201
3251	30.00	2026-12-10 09:00:00	2026-12-12 10:00:00	2026-12-10 09:00:00	COMPLETED	3251
3301	20.00	2026-12-09 09:00:00	2026-12-11 10:00:00	2026-12-09 09:00:00	COMPLETED	3301
3351	30.00	2026-12-09 09:00:00	2026-12-11 10:00:00	2026-12-09 09:00:00	COMPLETED	3351
3401	50.00	2026-12-09 09:00:00	2026-12-11 10:00:00	2026-12-09 09:00:00	COMPLETED	3401
3451	150.00	2026-12-09 09:00:00	2026-12-11 10:00:00	2026-12-09 09:00:00	COMPLETED	3451
3501	60.00	2026-12-09 09:00:00	2026-12-11 10:00:00	2026-12-09 09:00:00	COMPLETED	3501
3551	70.00	2026-12-09 09:00:00	2026-12-11 10:00:00	2026-12-09 09:00:00	COMPLETED	3551
3601	20.00	2026-12-09 09:00:00	2026-12-11 10:00:00	2026-12-09 09:00:00	COMPLETED	3601
3651	30.00	2026-12-09 09:00:00	2026-12-11 10:00:00	2026-12-09 09:00:00	COMPLETED	3651
3701	30.00	2026-12-09 09:00:00	2026-12-11 10:00:00	2026-12-09 09:00:00	COMPLETED	3701
3751	40.00	2026-12-09 09:00:00	2026-12-11 10:00:00	2026-12-09 09:00:00	COMPLETED	3751
3801	30.00	2026-12-09 09:00:00	2026-12-11 10:00:00	2026-12-09 09:00:00	COMPLETED	3801
\.


--
-- Data for Name: sport_facility; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.sport_facility (id, ability, description, min_duration, name, price_per_hour, registration_date, sport_type, state_facility, termination_date, address_id, owner_id) FROM stdin;
1	4	Pistas de bádminton totalmente equipadas con todo lo que necesitas, disponemos de vestuarios, parquin, restaurante, taquillas. Ven a disfrutar de tu deporte favorito y sal con una grata sonrisa. 	60	Pistas de badminton	20.00	2026-12-19	BADMINTON	ASSET	\N	2	1
2	10	Pistas de baloncesto totalmente equipadas con todo lo que necesitas, disponemos de vestuarios, parquin, restaurante, taquillas. Ven a disfrutar de tu deporte favorito y sal con una grata sonrisa. 	58	Pista de Baloncesto	30.00	2026-12-19	BASKETBALL	ASSET	\N	3	1
3	20	\nPistas de bádminton totalmente equipadas con todo lo que necesitas, disponemos de vestuarios, parquin, restaurante, taquillas. Ven a disfrutar de tu deporte favorito y sal con una grata sonrisa. 	60	Pista de Escalada	50.00	2026-12-19	CLIMBING	ASSET	\N	4	1
4	22	\nPistas de bádminton totalmente equipadas con todo lo que necesitas, disponemos de vestuarios, parquin, restaurante, taquillas. Ven a disfrutar de tu deporte favorito y sal con una grata sonrisa. 	60	Pista Futbol 11 	150.00	2026-12-19	FOOTBALL11	ASSET	\N	5	1
5	10	Pistas de bádminton totalmente equipadas con todo lo que necesitas, disponemos de vestuarios, parquin, restaurante, taquillas. Ven a disfrutar de tu deporte favorito y sal con una grata sonrisa. 	60	Pista futbol Sala	60.00	2026-12-19	FUTSAL	ASSET	\N	6	1
6	14	Pistas de bádminton totalmente equipadas con todo lo que necesitas, disponemos de vestuarios, parquin, restaurante, taquillas. Ven a disfrutar de tu deporte favorito y sal con una grata sonrisa. 	90	Pista Futbol 7	70.00	2026-12-19	FOOTBALL7	ASSET	\N	7	1
7	21	Pistas de bádminton totalmente equipadas con todo lo que necesitas, disponemos de vestuarios, parquin, restaurante, taquillas. Ven a disfrutar de tu deporte favorito y sal con una grata sonrisa. 	60	Pista de Natación	20.00	2026-12-19	SWIMINGPOOL	ASSET	\N	8	1
8	4	Pistas de padel totalmente equipadas con todo lo que necesitas, disponemos de vestuarios, parquin, restaurante, taquillas. Ven a disfrutar de tu deporte favorito y sal con una grata sonrisa. 	59	Pista de Padel	30.00	2026-12-19	PADEL	ASSET	\N	9	1
9	3	Pistas de squash totalmente equipadas con todo lo que necesitas, disponemos de vestuarios, parquin, restaurante, taquillas. Ven a disfrutar de tu deporte favorito y sal con una grata sonrisa. 	60	Pista de Squash	30.00	2026-12-19	SQUASH	ASSET	\N	10	1
10	4	Pistas de bádminton totalmente equipadas con todo lo que necesitas, disponemos de vestuarios, parquin, restaurante, taquillas. Ven a disfrutar de tu deporte favorito y sal con una grata sonrisa.	60	Pista de tennis	40.00	2026-12-19	TENNIS	ASSET	\N	11	1
11	4	Pistas de bádminton totalmente equipadas con todo lo que necesitas, disponemos de vestuarios, parquin, restaurante, taquillas. Ven a disfrutar de tu deporte favorito y sal con una grata sonrisa. 	60	Pista de VolleyBall	30.00	2026-12-19	VOLLEYBALL	ASSET	\N	12	1
\.


--
-- Data for Name: sport_facility_photo; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.sport_facility_photo (id, clodinary_id, sort_order, url, sport_facility_id) FROM stdin;
1	reservame/facilities/gshyvp4d8ilk6mjyks2w	0	https://res.cloudinary.com/yjtrepry/image/upload/v1797681536/reservame/facilities/gshyvp4d8ilk6mjyks2w.jpg	1
2	reservame/facilities/rxe0gt3xvlpeugtqeva7	1	https://res.cloudinary.com/yjtrepry/image/upload/v1797681537/reservame/facilities/rxe0gt3xvlpeugtqeva7.jpg	1
3	reservame/facilities/rjhtsfsxelcd1vd0wy7p	2	https://res.cloudinary.com/yjtrepry/image/upload/v1797681538/reservame/facilities/rjhtsfsxelcd1vd0wy7p.jpg	1
4	reservame/facilities/brjw38ybcqhdhoansho4	0	https://res.cloudinary.com/yjtrepry/image/upload/v1797681711/reservame/facilities/brjw38ybcqhdhoansho4.jpg	2
5	reservame/facilities/a2jwz8cvxq7lsgavkvgj	1	https://res.cloudinary.com/yjtrepry/image/upload/v1797681712/reservame/facilities/a2jwz8cvxq7lsgavkvgj.jpg	2
6	reservame/facilities/nzwp9w2cjwsjvyu50wfz	2	https://res.cloudinary.com/yjtrepry/image/upload/v1797681714/reservame/facilities/nzwp9w2cjwsjvyu50wfz.jpg	2
7	reservame/facilities/a4ylvfyrqf2hsgwk5zrd	0	https://res.cloudinary.com/yjtrepry/image/upload/v1797681931/reservame/facilities/a4ylvfyrqf2hsgwk5zrd.jpg	3
8	reservame/facilities/ah7396bpfdco28lmndpr	1	https://res.cloudinary.com/yjtrepry/image/upload/v1797681932/reservame/facilities/ah7396bpfdco28lmndpr.jpg	3
9	reservame/facilities/up4i5a2jmmfd0lt4gyoq	2	https://res.cloudinary.com/yjtrepry/image/upload/v1797681933/reservame/facilities/up4i5a2jmmfd0lt4gyoq.jpg	3
10	reservame/facilities/kalbolmhrzisdlcdtkdn	0	https://res.cloudinary.com/yjtrepry/image/upload/v1797682196/reservame/facilities/kalbolmhrzisdlcdtkdn.jpg	4
11	reservame/facilities/tbpi9zzctjysrmkgi1jo	1	https://res.cloudinary.com/yjtrepry/image/upload/v1797682198/reservame/facilities/tbpi9zzctjysrmkgi1jo.jpg	4
12	reservame/facilities/ifpm1jb5trxwv2ycoo2d	2	https://res.cloudinary.com/yjtrepry/image/upload/v1797682199/reservame/facilities/ifpm1jb5trxwv2ycoo2d.avif	4
13	reservame/facilities/p5n7oybi3wsvetcysuxv	0	https://res.cloudinary.com/yjtrepry/image/upload/v1797682495/reservame/facilities/p5n7oybi3wsvetcysuxv.jpg	5
14	reservame/facilities/w5fgyxjnhaydyvbu24cg	1	https://res.cloudinary.com/yjtrepry/image/upload/v1797682496/reservame/facilities/w5fgyxjnhaydyvbu24cg.jpg	5
15	reservame/facilities/d6cwxciw9fbdba6dlfez	2	https://res.cloudinary.com/yjtrepry/image/upload/v1797682496/reservame/facilities/d6cwxciw9fbdba6dlfez.jpg	5
16	reservame/facilities/eralo0ksgzw1teipfor4	0	https://res.cloudinary.com/yjtrepry/image/upload/v1797682652/reservame/facilities/eralo0ksgzw1teipfor4.jpg	6
17	reservame/facilities/oahnym506wkktts0kspg	1	https://res.cloudinary.com/yjtrepry/image/upload/v1797682653/reservame/facilities/oahnym506wkktts0kspg.jpg	6
18	reservame/facilities/g0bgazg7118aqpmxrhyl	2	https://res.cloudinary.com/yjtrepry/image/upload/v1797682655/reservame/facilities/g0bgazg7118aqpmxrhyl.png	6
19	reservame/facilities/p3bxa2maco68yaki4gn3	0	https://res.cloudinary.com/yjtrepry/image/upload/v1797682800/reservame/facilities/p3bxa2maco68yaki4gn3.avif	7
20	reservame/facilities/y9y01mprxumrowsb8pcf	1	https://res.cloudinary.com/yjtrepry/image/upload/v1797682801/reservame/facilities/y9y01mprxumrowsb8pcf.jpg	7
21	reservame/facilities/tqk8bbczn6fi8ej7erov	2	https://res.cloudinary.com/yjtrepry/image/upload/v1797682802/reservame/facilities/tqk8bbczn6fi8ej7erov.jpg	7
22	reservame/facilities/fjxg5oel4yf6p0wdvylh	0	https://res.cloudinary.com/yjtrepry/image/upload/v1797682942/reservame/facilities/fjxg5oel4yf6p0wdvylh.jpg	8
23	reservame/facilities/ya8ocysvj2fx7rgbh5ua	1	https://res.cloudinary.com/yjtrepry/image/upload/v1797682943/reservame/facilities/ya8ocysvj2fx7rgbh5ua.avif	8
24	reservame/facilities/ehwqdvjunzwvlrvvjyg3	2	https://res.cloudinary.com/yjtrepry/image/upload/v1797682944/reservame/facilities/ehwqdvjunzwvlrvvjyg3.jpg	8
25	reservame/facilities/f7fdsiqwebsccesjg2am	3	https://res.cloudinary.com/yjtrepry/image/upload/v1797682945/reservame/facilities/f7fdsiqwebsccesjg2am.jpg	8
26	reservame/facilities/n4wcpyf5ynztt34btcmb	4	https://res.cloudinary.com/yjtrepry/image/upload/v1797682946/reservame/facilities/n4wcpyf5ynztt34btcmb.jpg	8
27	reservame/facilities/xjbrhzykmdstb4puk1yw	0	https://res.cloudinary.com/yjtrepry/image/upload/v1797683161/reservame/facilities/xjbrhzykmdstb4puk1yw.jpg	9
28	reservame/facilities/x0rvamandde4oifwheni	1	https://res.cloudinary.com/yjtrepry/image/upload/v1797683162/reservame/facilities/x0rvamandde4oifwheni.jpg	9
29	reservame/facilities/qpetphjcr6yn5rar3cfe	2	https://res.cloudinary.com/yjtrepry/image/upload/v1797683163/reservame/facilities/qpetphjcr6yn5rar3cfe.jpg	9
30	reservame/facilities/bpwgaivtdahsmroepxvk	0	https://res.cloudinary.com/yjtrepry/image/upload/v1797683270/reservame/facilities/bpwgaivtdahsmroepxvk.jpg	10
31	reservame/facilities/yaykwnjmokmloga8hncn	1	https://res.cloudinary.com/yjtrepry/image/upload/v1797683271/reservame/facilities/yaykwnjmokmloga8hncn.jpg	10
32	reservame/facilities/f6w9huns9uiuhsw9a2qc	2	https://res.cloudinary.com/yjtrepry/image/upload/v1797683272/reservame/facilities/f6w9huns9uiuhsw9a2qc.jpg	10
33	reservame/facilities/rhixu8jznw0evqzsz1lr	0	https://res.cloudinary.com/yjtrepry/image/upload/v1797683404/reservame/facilities/rhixu8jznw0evqzsz1lr.webp	11
34	reservame/facilities/pqhw3zr1bk45hqm6lvpo	1	https://res.cloudinary.com/yjtrepry/image/upload/v1797683406/reservame/facilities/pqhw3zr1bk45hqm6lvpo.jpg	11
35	reservame/facilities/vehnzajxpwwtkk90sf2w	2	https://res.cloudinary.com/yjtrepry/image/upload/v1797683407/reservame/facilities/vehnzajxpwwtkk90sf2w.jpg	11
\.


--
-- Data for Name: time_slot; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.time_slot (id, end_hour, start_hour, week_day, sport_facility_id) FROM stdin;
1	20:00:00	10:00:00	MONDAY	1
2	20:00:00	10:00:00	TUESDAY	1
3	20:00:00	10:00:00	WEDNESDAY	1
4	20:00:00	10:00:00	THURSDAY	1
5	20:00:00	10:00:00	FRIDAY	1
6	20:00:00	10:00:00	SATURDAY	1
7	20:00:00	10:00:00	MONDAY	2
8	20:00:00	10:00:00	TUESDAY	2
9	20:00:00	10:00:00	WEDNESDAY	2
10	20:00:00	10:00:00	FRIDAY	2
11	20:00:00	10:00:00	SATURDAY	2
12	20:00:00	10:00:00	MONDAY	3
13	20:00:00	10:00:00	TUESDAY	3
14	20:00:00	10:00:00	WEDNESDAY	3
15	20:00:00	10:00:00	FRIDAY	3
16	20:00:00	10:00:00	SATURDAY	3
17	20:00:00	10:00:00	MONDAY	4
18	20:00:00	10:00:00	TUESDAY	4
19	20:00:00	10:00:00	WEDNESDAY	4
20	20:00:00	10:00:00	THURSDAY	4
21	20:00:00	10:00:00	FRIDAY	4
22	20:00:00	10:00:00	MONDAY	5
23	20:00:00	10:00:00	TUESDAY	5
24	20:00:00	10:00:00	WEDNESDAY	5
25	20:00:00	10:00:00	SATURDAY	5
26	20:00:00	10:00:00	SUNDAY	5
27	20:00:00	10:00:00	MONDAY	6
28	21:00:00	11:00:00	TUESDAY	6
29	20:00:00	10:00:00	THURSDAY	6
30	20:00:00	14:00:00	SATURDAY	6
31	17:00:00	09:00:00	SUNDAY	6
32	14:00:00	10:00:00	MONDAY	7
33	14:00:00	10:00:00	TUESDAY	7
34	14:00:00	10:00:00	WEDNESDAY	7
35	14:00:00	10:00:00	THURSDAY	7
36	14:00:00	10:00:00	FRIDAY	7
37	21:00:00	10:00:00	MONDAY	8
38	21:00:00	10:00:00	TUESDAY	8
39	21:00:00	10:00:00	FRIDAY	8
40	21:00:00	10:00:00	SATURDAY	8
41	21:00:00	10:00:00	SUNDAY	8
42	21:00:00	10:00:00	MONDAY	9
43	14:00:00	10:00:00	TUESDAY	9
44	14:00:00	10:00:00	WEDNESDAY	9
45	21:00:00	10:00:00	THURSDAY	9
46	20:00:00	15:00:00	FRIDAY	9
47	21:00:00	10:00:00	MONDAY	10
48	21:00:00	10:00:00	TUESDAY	10
49	21:00:00	10:00:00	WEDNESDAY	10
50	21:00:00	10:00:00	THURSDAY	10
51	21:00:00	10:00:00	FRIDAY	10
52	21:00:00	10:00:00	MONDAY	11
53	21:00:00	10:00:00	TUESDAY	11
54	21:00:00	10:00:00	WEDNESDAY	11
55	21:00:00	10:00:00	THURSDAY	11
56	21:00:00	10:00:00	SATURDAY	11
\.


--
-- Data for Name: users; Type: TABLE DATA; Schema: public; Owner: -
--

COPY public.users (id, email, is_enabled, is_owner, last_name, name, password, phone, registration_date, rol, termination_date, state, address_id) FROM stdin;
1	propietario@gmail.com	t	t	Prueba	Propietario	$2a$10$uCVlXTvezVtxLS54Ewb9OOzCiTaMdyDAB9rWx8zFV./20tx6HK2Xa	666666666	2026-12-19	BOTH	\N	ASSET	1
3	cliente@gmail.com	t	f	Prueba	Cliente 	$2a$10$Juj0VCBypS4c4HQ8m1XmquZXwpzTAcbVvGFBeMvLGfEmROCKADnhi	555555555	2026-12-19	CUSTOMER	\N	ASSET	14
\.


--
-- Name: address_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.address_seq', 51, true);


--
-- Name: assessment_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.assessment_seq', 1601, true);


--
-- Name: block_time_slot_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.block_time_slot_seq', 1, false);


--
-- Name: booking_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.booking_seq', 3801, true);


--
-- Name: notification_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.notification_seq', 1, false);


--
-- Name: owner_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.owner_seq', 1, true);


--
-- Name: password_resset_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.password_resset_id_seq', 1, false);


--
-- Name: pay_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.pay_seq', 3801, true);


--
-- Name: sport_facility_photo_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.sport_facility_photo_seq', 51, true);


--
-- Name: sport_facility_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.sport_facility_seq', 51, true);


--
-- Name: time_slot_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.time_slot_seq', 101, true);


--
-- Name: users_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.users_seq', 51, true);


--
-- Name: address address_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.address
    ADD CONSTRAINT address_pkey PRIMARY KEY (id);


--
-- Name: assessment assessment_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.assessment
    ADD CONSTRAINT assessment_pkey PRIMARY KEY (id);


--
-- Name: block_time_slot block_time_slot_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.block_time_slot
    ADD CONSTRAINT block_time_slot_pkey PRIMARY KEY (id);


--
-- Name: booking booking_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.booking
    ADD CONSTRAINT booking_pkey PRIMARY KEY (id);


--
-- Name: notification notification_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.notification
    ADD CONSTRAINT notification_pkey PRIMARY KEY (id);


--
-- Name: owner owner_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.owner
    ADD CONSTRAINT owner_pkey PRIMARY KEY (id);


--
-- Name: password_resset password_resset_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.password_resset
    ADD CONSTRAINT password_resset_pkey PRIMARY KEY (id);


--
-- Name: pay pay_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.pay
    ADD CONSTRAINT pay_pkey PRIMARY KEY (id);


--
-- Name: sport_facility_photo sport_facility_photo_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.sport_facility_photo
    ADD CONSTRAINT sport_facility_photo_pkey PRIMARY KEY (id);


--
-- Name: sport_facility sport_facility_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.sport_facility
    ADD CONSTRAINT sport_facility_pkey PRIMARY KEY (id);


--
-- Name: time_slot time_slot_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.time_slot
    ADD CONSTRAINT time_slot_pkey PRIMARY KEY (id);


--
-- Name: assessment uk4qw9gsx6m28xour481076lwpt; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.assessment
    ADD CONSTRAINT uk4qw9gsx6m28xour481076lwpt UNIQUE (booking_id);


--
-- Name: users uk6dotkott2kjsp8vw4d0m25fb7; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT uk6dotkott2kjsp8vw4d0m25fb7 UNIQUE (email);


--
-- Name: owner uk8nrpb1o74o0ol4ejcymyffplg; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.owner
    ADD CONSTRAINT uk8nrpb1o74o0ol4ejcymyffplg UNIQUE (user_id);


--
-- Name: password_resset ukdjsncofv7gj7fifwjndmba5iu; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.password_resset
    ADD CONSTRAINT ukdjsncofv7gj7fifwjndmba5iu UNIQUE (token_hash);


--
-- Name: password_resset ukhbkc40vbp9w80nb2uvp7b4dj4; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.password_resset
    ADD CONSTRAINT ukhbkc40vbp9w80nb2uvp7b4dj4 UNIQUE (user_id);


--
-- Name: users ukhbvhqvjgmhd5omxyo67ynvbyp; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT ukhbvhqvjgmhd5omxyo67ynvbyp UNIQUE (address_id);


--
-- Name: sport_facility ukijjjjrbnq6jobnv64scpintpm; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.sport_facility
    ADD CONSTRAINT ukijjjjrbnq6jobnv64scpintpm UNIQUE (address_id);


--
-- Name: pay ukn7hlklba8vmi4h4ibwdbbe3us; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.pay
    ADD CONSTRAINT ukn7hlklba8vmi4h4ibwdbbe3us UNIQUE (booking_id);


--
-- Name: users users_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_pkey PRIMARY KEY (id);


--
-- Name: idxi8xxqcx0pbvb4enb26bwrk5eg; Type: INDEX; Schema: public; Owner: -
--

CREATE INDEX idxi8xxqcx0pbvb4enb26bwrk5eg ON public.block_time_slot USING btree (sport_facility_id, date);


--
-- Name: idxmdvp8wvrm8rkmtr6uwuixnm04; Type: INDEX; Schema: public; Owner: -
--

CREATE INDEX idxmdvp8wvrm8rkmtr6uwuixnm04 ON public.booking USING btree (sport_facility_id, start_booking);


--
-- Name: idxtf7fr6fr9t9191y777ljstahd; Type: INDEX; Schema: public; Owner: -
--

CREATE INDEX idxtf7fr6fr9t9191y777ljstahd ON public.time_slot USING btree (sport_facility_id, week_day);


--
-- Name: sport_facility_photo fk28m8nslp6g1yj9sww9dmjav48; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.sport_facility_photo
    ADD CONSTRAINT fk28m8nslp6g1yj9sww9dmjav48 FOREIGN KEY (sport_facility_id) REFERENCES public.sport_facility(id);


--
-- Name: time_slot fk3nad5476vihj8jvam9f0qsnu1; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.time_slot
    ADD CONSTRAINT fk3nad5476vihj8jvam9f0qsnu1 FOREIGN KEY (sport_facility_id) REFERENCES public.sport_facility(id);


--
-- Name: pay fk6cb820trf6fcf75og9njuixsl; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.pay
    ADD CONSTRAINT fk6cb820trf6fcf75og9njuixsl FOREIGN KEY (booking_id) REFERENCES public.booking(id);


--
-- Name: booking fk7udbel7q86k041591kj6lfmvw; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.booking
    ADD CONSTRAINT fk7udbel7q86k041591kj6lfmvw FOREIGN KEY (user_id) REFERENCES public.users(id);


--
-- Name: block_time_slot fk8q8wspwshrc1im9wwws6tour8; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.block_time_slot
    ADD CONSTRAINT fk8q8wspwshrc1im9wwws6tour8 FOREIGN KEY (sport_facility_id) REFERENCES public.sport_facility(id);


--
-- Name: assessment fk9hceujy9mlbpta9vhejope83l; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.assessment
    ADD CONSTRAINT fk9hceujy9mlbpta9vhejope83l FOREIGN KEY (booking_id) REFERENCES public.booking(id);


--
-- Name: password_resset fk9hkbfqqyxxodokmnogyop5ca0; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.password_resset
    ADD CONSTRAINT fk9hkbfqqyxxodokmnogyop5ca0 FOREIGN KEY (user_id) REFERENCES public.users(id);


--
-- Name: users fkditu6lr4ek16tkxtdsne0gxib; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT fkditu6lr4ek16tkxtdsne0gxib FOREIGN KEY (address_id) REFERENCES public.address(id);


--
-- Name: booking fkf9bxg9nnp47rveynjdpeu474y; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.booking
    ADD CONSTRAINT fkf9bxg9nnp47rveynjdpeu474y FOREIGN KEY (sport_facility_id) REFERENCES public.sport_facility(id);


--
-- Name: sport_facility fkhalbf5cubrcjld2jktokxn96b; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.sport_facility
    ADD CONSTRAINT fkhalbf5cubrcjld2jktokxn96b FOREIGN KEY (address_id) REFERENCES public.address(id);


--
-- Name: sport_facility fkmndyw1i2f4wyqh56td9t474iu; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.sport_facility
    ADD CONSTRAINT fkmndyw1i2f4wyqh56td9t474iu FOREIGN KEY (owner_id) REFERENCES public.owner(id);


--
-- Name: notification fknk4ftb5am9ubmkv1661h15ds9; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.notification
    ADD CONSTRAINT fknk4ftb5am9ubmkv1661h15ds9 FOREIGN KEY (user_id) REFERENCES public.users(id);


--
-- Name: assessment fkpbghl7c4lnaepy8a8vcyuwxo5; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.assessment
    ADD CONSTRAINT fkpbghl7c4lnaepy8a8vcyuwxo5 FOREIGN KEY (sport_facility_id) REFERENCES public.sport_facility(id);


--
-- Name: owner fksk80mgxau4fje7xby9j990rb; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.owner
    ADD CONSTRAINT fksk80mgxau4fje7xby9j990rb FOREIGN KEY (user_id) REFERENCES public.users(id);


--
-- PostgreSQL database dump complete
--

\unrestrict UAg5psKv92crRiB35O6fDO4GnlxA32eTfsGToc7lgXVE95eB9bB2i2ekJPIBr6A

