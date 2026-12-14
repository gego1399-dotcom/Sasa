package com.deliveryhero.perseus.data.local.db.migration;

import android.database.Cursor;
import com.huawei.hms.push.constant.RemoteMessageConst;
import j4.AbstractC3920a;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import r4.InterfaceC4695a;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/migration/AddPriorityMigration;", "Lj4/a;", "<init>", "()V", "Lr4/a;", "database", "", "migrate", "(Lr4/a;)V", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AddPriorityMigration extends AbstractC3920a {
    public AddPriorityMigration() {
        super(12, 13);
    }

    @Override // j4.AbstractC3920a
    public void migrate(InterfaceC4695a database) {
        Intrinsics.d(database, "database");
        Cursor F12 = database.F1("pragma table_info(tracking_perseus_events)");
        ArrayList arrayList = new ArrayList();
        while (F12.moveToNext()) {
            String string = F12.getString(F12.getColumnIndex("name"));
            Intrinsics.c(string, "getString(...)");
            arrayList.add(string);
        }
        if (!arrayList.contains(RemoteMessageConst.Notification.PRIORITY)) {
            database.L("ALTER TABLE tracking_perseus_events ADD COLUMN priority INTEGER DEFAULT NULL");
        }
        database.L("CREATE INDEX IF NOT EXISTS index_tracking_perseus_events_eventAction ON tracking_perseus_events(eventAction)");
        database.L("CREATE INDEX IF NOT EXISTS index_tracking_perseus_events_eventAction_priority ON tracking_perseus_events(eventAction, priority)");
        database.L("CREATE INDEX IF NOT EXISTS index_tracking_perseus_events_priority ON tracking_perseus_events(priority)");
    }
}
