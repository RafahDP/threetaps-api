ALTER TABLE public.academies
    DROP CONSTRAINT academies_subscription_status_check;

ALTER TABLE public.academies
    ADD CONSTRAINT academies_subscription_status_check
    CHECK (subscription_status IN ('TRIALING', 'ACTIVE', 'PAST_DUE', 'CANCELED'));