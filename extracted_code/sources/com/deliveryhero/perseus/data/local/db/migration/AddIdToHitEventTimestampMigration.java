package com.deliveryhero.perseus.data.local.db.migration;

import android.database.Cursor;
import io.sentry.protocol.User;
import j0.f;
import j4.AbstractC3920a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import r4.InterfaceC4695a;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/migration/AddIdToHitEventTimestampMigration;", "Lj4/a;", "<init>", "()V", "Lr4/a;", "database", "", "migrate", "(Lr4/a;)V", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AddIdToHitEventTimestampMigration extends AbstractC3920a {
    public AddIdToHitEventTimestampMigration() {
        super(3, 4);
    }

    @Override // j4.AbstractC3920a
    public void migrate(InterfaceC4695a database) {
        Intrinsics.d(database, "database");
        database.L("CREATE TABLE IF NOT EXISTS `temp_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `payloadTimeStamp` TEXT NOT NULL, `country` TEXT NOT NULL, `advertisingId` TEXT NOT NULL, `appId` TEXT NOT NULL, `appName` TEXT NOT NULL, `appVersionCode` TEXT NOT NULL, `adjustId` TEXT NOT NULL, `userId` TEXT NOT NULL, `uaId` TEXT NOT NULL, `clientId` TEXT NOT NULL, `sessionId` TEXT NOT NULL, `sdkVersionName` TEXT NOT NULL, `globalEntityId` TEXT, `consent` TEXT, `sessionOffset` INTEGER NOT NULL)");
        database.L("\n            INSERT INTO temp_table\n            (timestamp, payloadTimeStamp, country, advertisingId, appId, appName, appVersionCode, adjustId, userId, uaId, clientId, sessionId, sdkVersionName, globalEntityId, consent, sessionOffset)\n            SELECT timestamp, payloadTimeStamp, country, advertisingId, appId, appName, appVersionCode, adjustId, userId, uaId, clientId, sessionId, sdkVersionName, globalEntityId, consent, sessionOffset FROM tracking_perseus_events\n            ");
        database.L("DROP TABLE tracking_perseus_events");
        database.L("ALTER TABLE `temp_table` RENAME TO tracking_perseus_events");
        database.L("ALTER TABLE HitEventValues ADD COLUMN `timestampId` INTEGER NOT NULL DEFAULT 0");
        Cursor F12 = database.F1("SELECT timestamp, id FROM tracking_perseus_events");
        int columnIndex = F12.getColumnIndex("timestamp");
        int columnIndex2 = F12.getColumnIndex(User.JsonKeys.ID);
        while (F12.moveToNext()) {
            long j10 = F12.getLong(columnIndex);
            StringBuilder n = f.n("UPDATE HitEventValues SET timestampId = ", F12.getLong(columnIndex2), " WHERE timestamp = ");
            n.append(j10);
            database.L(n.toString());
        }
    }
}
