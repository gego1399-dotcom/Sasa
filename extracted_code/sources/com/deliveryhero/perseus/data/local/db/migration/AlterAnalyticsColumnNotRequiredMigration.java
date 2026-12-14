package com.deliveryhero.perseus.data.local.db.migration;

import j4.AbstractC3920a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l;
import r4.InterfaceC4695a;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/migration/AlterAnalyticsColumnNotRequiredMigration;", "Lj4/a;", "<init>", "()V", "Lr4/a;", "database", "", "migrate", "(Lr4/a;)V", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AlterAnalyticsColumnNotRequiredMigration extends AbstractC3920a {
    public AlterAnalyticsColumnNotRequiredMigration() {
        super(8, 9);
    }

    @Override // j4.AbstractC3920a
    public void migrate(InterfaceC4695a database) {
        Intrinsics.d(database, "database");
        database.L("drop table IF EXISTS temp_table");
        database.L(l.Y0("\n            CREATE TABLE IF NOT EXISTS `temp_table` (\n                `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                `timestamp` INTEGER NOT NULL,\n                `payloadTimeStamp` TEXT NOT NULL,\n                `country` TEXT NOT NULL,\n                `advertisingId` TEXT,\n                `appId` TEXT NOT NULL,\n                `appName` TEXT NOT NULL,\n                `appVersionCode` TEXT NOT NULL,\n                `adjustId` TEXT,\n                `userId` TEXT NOT NULL,\n                `uaId` TEXT,\n                `clientId` TEXT NOT NULL,\n                `sessionId` TEXT NOT NULL,\n                `sdkVersionName` TEXT NOT NULL,\n                `globalEntityId` TEXT,\n                `consent` TEXT,\n                `sessionOffset` INTEGER NOT NULL,\n                `eventVariables` TEXT NOT NULL,\n                `ecommerceItems` TEXT,\n                `ecommerceComponents` TEXT,\n                `isDebug` INTEGER NOT NULL,\n                `eventAction` TEXT\n            )\n        "));
        database.L(l.Y0("\n            insert into temp_table\n            (\n                id,\n                timestamp,\n                payloadTimeStamp,\n                country,\n                advertisingId,\n                appId,\n                appName,\n                appVersionCode,\n                adjustId,\n                userId,\n                uaId,\n                clientId,\n                sessionId,\n                sdkVersionName,\n                globalEntityId,\n                consent,\n                sessionOffset,\n                eventVariables,\n                ecommerceItems,\n                ecommerceComponents,\n                isDebug,\n                eventAction\n            )\n            select * from tracking_perseus_events\n        "));
        database.L("DROP TABLE tracking_perseus_events");
        database.L("ALTER TABLE temp_table RENAME TO tracking_perseus_events");
    }
}
