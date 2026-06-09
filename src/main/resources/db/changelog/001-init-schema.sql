CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS "users" (
                                       "id" uuid PRIMARY KEY,
                                       "createdAt" timestamptz NOT NULL DEFAULT now(),
    "updatedAt" timestamptz NOT NULL DEFAULT now(),
    "removed" boolean NOT NULL DEFAULT false,
    "login" text NOT NULL,
    "role" text NOT NULL,
    "passwordHash" text NOT NULL,
    CONSTRAINT "users_login_uk" UNIQUE ("login")
    );

CREATE TABLE IF NOT EXISTS "userRoles" (
    "userId" uuid NOT NULL REFERENCES "users"("id"),
    "role" text NOT NULL,
    PRIMARY KEY ("userId", "role")
    );

CREATE TABLE IF NOT EXISTS "carModels" (
                                           "id" uuid PRIMARY KEY,
                                           "createdAt" timestamptz NOT NULL DEFAULT now(),
    "updatedAt" timestamptz NOT NULL DEFAULT now(),
    "removed" boolean NOT NULL DEFAULT false,

    "basePrice" numeric(19,2) NOT NULL CHECK ("basePrice" >= 0),
    "brand" text NOT NULL,
    "modelYear" int NOT NULL CHECK ("modelYear" BETWEEN 1886 AND 2100),
    "equipment" text NOT NULL,
    "name" text NOT NULL,

    "bodyType" text NOT NULL,
    "enginePower" int NOT NULL CHECK ("enginePower" > 0),
    "engineVolume" numeric(10,3) NOT NULL CHECK ("engineVolume" > 0),
    "fuelType" text NOT NULL,
    "driveType" text NOT NULL
    );

CREATE TABLE IF NOT EXISTS "componentOptions" (
                                                  "id" uuid PRIMARY KEY,
                                                  "createdAt" timestamptz NOT NULL DEFAULT now(),
    "updatedAt" timestamptz NOT NULL DEFAULT now(),
    "removed" boolean NOT NULL DEFAULT false,

    "nodeType" text NOT NULL,
    "name" text NOT NULL,
    "deltaPrice" numeric(19,2) NOT NULL
    );

CREATE TABLE IF NOT EXISTS "spareParts" (
                                            "id" uuid PRIMARY KEY,
                                            "createdAt" timestamptz NOT NULL DEFAULT now(),
    "updatedAt" timestamptz NOT NULL DEFAULT now(),
    "removed" boolean NOT NULL DEFAULT false,

    "name" text NOT NULL,
    "price" numeric(19,2) NOT NULL CHECK ("price" >= 0)
    );

CREATE TABLE IF NOT EXISTS "cars" (
                                      "id" uuid PRIMARY KEY,
                                      "createdAt" timestamptz NOT NULL DEFAULT now(),
    "updatedAt" timestamptz NOT NULL DEFAULT now(),
    "removed" boolean NOT NULL DEFAULT false,

    "modelId" uuid NOT NULL REFERENCES "carModels"("id"),

    "bodyType" text NOT NULL,
    "fuelType" text NOT NULL,
    "driveType" text NOT NULL,
    "gearboxType" text NOT NULL,
    "color" text NOT NULL,

    "enginePowerHp" int NOT NULL CHECK ("enginePowerHp" > 0),
    "engineVolumeLiters" numeric(10,3) NOT NULL CHECK ("engineVolumeLiters" > 0),

    "price" numeric(19,2) NOT NULL CHECK ("price" >= 0),
    "status" text NOT NULL,
    "availableForTestDrive" boolean NOT NULL DEFAULT false
    );

CREATE TABLE IF NOT EXISTS "componentOptionCompatibleCarModels" (
                                                                    "optionId" uuid NOT NULL REFERENCES "componentOptions"("id"),
    "carModelId" uuid NOT NULL REFERENCES "carModels"("id"),
    PRIMARY KEY ("optionId", "carModelId")
    );

CREATE TABLE IF NOT EXISTS "sparePartCompatibleCarModels" (
                                                              "sparePartId" uuid NOT NULL REFERENCES "spareParts"("id"),
    "carModelId" uuid NOT NULL REFERENCES "carModels"("id"),
    PRIMARY KEY ("sparePartId", "carModelId")
    );

CREATE TABLE IF NOT EXISTS "carModelRequiredNodes" (
    "carModelId" uuid NOT NULL REFERENCES "carModels"("id"),
    "nodeType" text NOT NULL,
    PRIMARY KEY ("carModelId", "nodeType")
    );

CREATE TABLE IF NOT EXISTS "carModelBaseOptions" (
    "carModelId" uuid NOT NULL REFERENCES "carModels"("id"),
    "nodeType" text NOT NULL,
    "optionId" uuid NOT NULL REFERENCES "componentOptions"("id"),
    PRIMARY KEY ("carModelId", "nodeType")
    );

CREATE TABLE IF NOT EXISTS "customOrders" (
    "id" uuid PRIMARY KEY,
    "createdAt" timestamptz NOT NULL DEFAULT now(),
    "updatedAt" timestamptz NOT NULL DEFAULT now(),
    "removed" boolean NOT NULL DEFAULT false,

    "customerId" uuid NOT NULL REFERENCES "users"("id"),
    "managerId" uuid NOT NULL REFERENCES "users"("id"),
    "carModelId" uuid NOT NULL REFERENCES "carModels"("id"),

    "totalPrice" numeric(19,2) NOT NULL CHECK ("totalPrice" >= 0),
    "status" text NOT NULL
    );

CREATE TABLE IF NOT EXISTS "inStockOrders" (
                                               "id" uuid PRIMARY KEY,
                                               "createdAt" timestamptz NOT NULL DEFAULT now(),
    "updatedAt" timestamptz NOT NULL DEFAULT now(),
    "removed" boolean NOT NULL DEFAULT false,

    "customerId" uuid NOT NULL REFERENCES "users"("id"),
    "managerId" uuid NOT NULL REFERENCES "users"("id"),
    "carId" uuid NOT NULL REFERENCES "cars"("id"),

    "status" text NOT NULL
    );

CREATE TABLE IF NOT EXISTS "testDriveRequests" (
                                                   "id" uuid PRIMARY KEY,
                                                   "createdAt" timestamptz NOT NULL DEFAULT now(),
    "updatedAt" timestamptz NOT NULL DEFAULT now(),
    "removed" boolean NOT NULL DEFAULT false,

    "customerId" uuid NOT NULL REFERENCES "users"("id"),
    "carId" uuid NOT NULL REFERENCES "cars"("id"),
    "startsAt" timestamp NOT NULL,
    "status" text NOT NULL
    );