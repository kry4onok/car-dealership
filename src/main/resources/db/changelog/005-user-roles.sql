CREATE TABLE IF NOT EXISTS "userRoles" (
    "userId" uuid NOT NULL REFERENCES "users"("id"),
    "role" text NOT NULL,
    PRIMARY KEY ("userId", "role")
);

INSERT INTO "userRoles" ("userId", "role")
SELECT u."id", u."role"
FROM "users" u
WHERE u."role" IS NOT NULL
ON CONFLICT ("userId", "role") DO NOTHING;

