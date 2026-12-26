
CREATE TABLE public.academies (
    academy_id uuid NOT NULL,
    owner_id uuid,
    paid_until date,
    plan character varying(255),
    shop_url character varying(255),
    subscription_status character varying(255),
    team_logo_url character varying(255),
    team_name character varying(255) NOT NULL,
    tournament_enabled boolean,
    CONSTRAINT academies_plan_check CHECK (((plan)::text = ANY ((ARRAY['SMALL'::character varying, 'MEDIUM'::character varying, 'LARGE'::character varying])::text[]))),
    CONSTRAINT academies_subscription_status_check CHECK (((subscription_status)::text = ANY ((ARRAY['ACTIVE'::character varying, 'PAST_DUE'::character varying, 'CANCELED'::character varying])::text[])))
);



CREATE TABLE public.attendances (
    attendance_id uuid NOT NULL,
    attendance_day date,
    student_id uuid,
    training_class_id uuid,
    training_photo_id uuid
);




CREATE TABLE public.classes (
    class_id uuid NOT NULL,
    class_name character varying(255),
    end_time time(0) without time zone,
    start_time time(0) without time zone,
    academy_id uuid,
    teacher_id uuid
);




CREATE TABLE public.position_media (
    position_media_id uuid NOT NULL,
    day_of_position_post date,
    media_url character varying(255),
    position_name character varying(255),
    academy_id uuid,
    teacher_id uuid
);



CREATE TABLE public.recommended_contents (
    recommended_content_id uuid NOT NULL,
    content_url character varying(255),
    created_at date,
    description character varying(255),
    thumbnail_url character varying(255),
    title character varying(255),
    academy_id uuid,
    teacher_id uuid
);




CREATE TABLE public.registrations (
    registration_id uuid NOT NULL,
    active boolean,
    enrolled_at date,
    student_id uuid,
    training_class_id uuid
);



CREATE TABLE public.training_class_week_days (
    training_class_class_id uuid NOT NULL,
    week_days character varying(255),
    CONSTRAINT training_class_week_days_week_days_check CHECK (((week_days)::text = ANY ((ARRAY['MONDAY'::character varying, 'TUESDAY'::character varying, 'WEDNESDAY'::character varying, 'THURSDAY'::character varying, 'FRIDAY'::character varying, 'SATURDAY'::character varying, 'SUNDAY'::character varying])::text[])))
);




CREATE TABLE public.training_photos (
    training_photo_id uuid NOT NULL,
    photo_url character varying(255),
    training_day date,
    training_class_id uuid
);



CREATE TABLE public.useful_links (
    useful_link_id uuid NOT NULL,
    active boolean,
    display_order integer NOT NULL,
    icon_type character varying(255),
    title character varying(255),
    url character varying(255),
    academy_id uuid,
    CONSTRAINT useful_links_icon_type_check CHECK (((icon_type)::text = ANY ((ARRAY['SHOP'::character varying, 'PAYMENT'::character varying, 'SOCIAL'::character varying, 'OTHER'::character varying])::text[])))
);



CREATE TABLE public.users (
    user_id uuid NOT NULL,
    belt character varying(255),
    birth_date date,
    email character varying(255),
    name character varying(255),
    password_hash character varying(255),
    phone character varying(255),
    photo_url character varying(255),
    role character varying(255),
    status character varying(255),
    stripes integer,
    academy_id uuid,
    CONSTRAINT users_belt_check CHECK (((belt)::text = ANY ((ARRAY['WHITE'::character varying, 'GREY_WHITE'::character varying, 'GREY'::character varying, 'GREY_BLACK'::character varying, 'YELLOW_WHITE'::character varying, 'YELLOW'::character varying, 'YELLOW_BLACK'::character varying, 'ORANGE_WHITE'::character varying, 'ORANGE'::character varying, 'ORANGE_BLACK'::character varying, 'GREEN_WHITE'::character varying, 'GREEN'::character varying, 'GREEN_BLACK'::character varying, 'BLUE'::character varying, 'PURPLE'::character varying, 'BROWN'::character varying, 'BLACK'::character varying])::text[]))),
    CONSTRAINT users_role_check CHECK (((role)::text = ANY ((ARRAY['TEACHER'::character varying, 'STUDENT'::character varying])::text[]))),
    CONSTRAINT users_status_check CHECK (((status)::text = ANY ((ARRAY['PENDING'::character varying, 'ACTIVE'::character varying, 'INACTIVE'::character varying])::text[])))
);



ALTER TABLE ONLY public.academies
    ADD CONSTRAINT academies_pkey PRIMARY KEY (academy_id);



ALTER TABLE ONLY public.attendances
    ADD CONSTRAINT attendances_pkey PRIMARY KEY (attendance_id);




ALTER TABLE ONLY public.classes
    ADD CONSTRAINT classes_pkey PRIMARY KEY (class_id);



ALTER TABLE ONLY public.position_media
    ADD CONSTRAINT position_media_pkey PRIMARY KEY (position_media_id);



ALTER TABLE ONLY public.recommended_contents
    ADD CONSTRAINT recommended_contents_pkey PRIMARY KEY (recommended_content_id);




ALTER TABLE ONLY public.registrations
    ADD CONSTRAINT registrations_pkey PRIMARY KEY (registration_id);




ALTER TABLE ONLY public.training_photos
    ADD CONSTRAINT training_photos_pkey PRIMARY KEY (training_photo_id);



ALTER TABLE ONLY public.attendances
    ADD CONSTRAINT uk1sl4s521mctfql4da3hnmx6jn UNIQUE (student_id, training_class_id, attendance_day);



ALTER TABLE ONLY public.users
    ADD CONSTRAINT uk6dotkott2kjsp8vw4d0m25fb7 UNIQUE (email);



ALTER TABLE ONLY public.registrations
    ADD CONSTRAINT ukjmv0lr6qsgui5k7idumn8d8m UNIQUE (student_id, training_class_id);


ALTER TABLE ONLY public.useful_links
    ADD CONSTRAINT useful_links_pkey PRIMARY KEY (useful_link_id);




ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_pkey PRIMARY KEY (user_id);



ALTER TABLE ONLY public.classes
    ADD CONSTRAINT fk2cwwvxtr20k9oh6dcp7073ixg FOREIGN KEY (academy_id) REFERENCES public.academies(academy_id);



ALTER TABLE ONLY public.recommended_contents
    ADD CONSTRAINT fk2kyrenla09qiaivseyhnuxa7s FOREIGN KEY (teacher_id) REFERENCES public.users(user_id);



ALTER TABLE ONLY public.attendances
    ADD CONSTRAINT fk4rio7qq0lp3uhwuus8phh6uwk FOREIGN KEY (training_class_id) REFERENCES public.classes(class_id);




ALTER TABLE ONLY public.classes
    ADD CONSTRAINT fk4tv5efpqhlo8xg8l8dpba8v75 FOREIGN KEY (teacher_id) REFERENCES public.users(user_id);



ALTER TABLE ONLY public.users
    ADD CONSTRAINT fk5x0nb6neclrppbsrxbpk35qy FOREIGN KEY (academy_id) REFERENCES public.academies(academy_id);


ALTER TABLE ONLY public.training_class_week_days
    ADD CONSTRAINT fk6rj10jvvn9vr5uloihgp7h517 FOREIGN KEY (training_class_class_id) REFERENCES public.classes(class_id);




ALTER TABLE ONLY public.useful_links
    ADD CONSTRAINT fk84hrqnds3c3pfqvfgol8b4r6p FOREIGN KEY (academy_id) REFERENCES public.academies(academy_id);



ALTER TABLE ONLY public.attendances
    ADD CONSTRAINT fk8rw9g2dvy0k41jwi5750bt1y5 FOREIGN KEY (student_id) REFERENCES public.users(user_id);




ALTER TABLE ONLY public.registrations
    ADD CONSTRAINT fk9i0q5cwttb80ao05glfqr0805 FOREIGN KEY (student_id) REFERENCES public.users(user_id);




ALTER TABLE ONLY public.attendances
    ADD CONSTRAINT fke8516jwhobutxhud7vfjucuhs FOREIGN KEY (training_photo_id) REFERENCES public.training_photos(training_photo_id);



ALTER TABLE ONLY public.training_photos
    ADD CONSTRAINT fkjtq3cmp948tree1vjyb9crp56 FOREIGN KEY (training_class_id) REFERENCES public.classes(class_id);




ALTER TABLE ONLY public.recommended_contents
    ADD CONSTRAINT fkm58jiwbk30elun28da7yet42p FOREIGN KEY (academy_id) REFERENCES public.academies(academy_id);



ALTER TABLE ONLY public.position_media
    ADD CONSTRAINT fko0y6dc91kjd8olct4wy4lugce FOREIGN KEY (teacher_id) REFERENCES public.users(user_id);




ALTER TABLE ONLY public.registrations
    ADD CONSTRAINT fksp4qk9wh7f3vd2sw8ne7mup20 FOREIGN KEY (training_class_id) REFERENCES public.classes(class_id);




ALTER TABLE ONLY public.position_media
    ADD CONSTRAINT fkxw5wlp0xh9vdih0p76504ll6 FOREIGN KEY (academy_id) REFERENCES public.academies(academy_id);




