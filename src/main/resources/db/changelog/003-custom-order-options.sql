CREATE TABLE IF NOT EXISTS "customOrderSelectedOptions" (
    "orderId" uuid NOT NULL REFERENCES "customOrders"("id"),
    "nodeType" text NOT NULL,
    "optionId" uuid NOT NULL REFERENCES "componentOptions"("id"),
    PRIMARY KEY ("orderId", "nodeType")
);

