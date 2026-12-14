package com.deliveryhero.perseus.data.local.db.migration;

import android.database.Cursor;
import com.deliveryhero.perseus.utils.EventVariablesJsonSerializer;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.protocol.User;
import j4.AbstractC3920a;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import r4.InterfaceC4695a;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/migration/AddHitsInOneTable;", "Lj4/a;", "<init>", "()V", "Lr4/a;", "database", "", "migrate", "(Lr4/a;)V", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AddHitsInOneTable extends AbstractC3920a {
    public AddHitsInOneTable() {
        super(4, 5);
    }

    @Override // j4.AbstractC3920a
    public void migrate(InterfaceC4695a database) {
        Intrinsics.d(database, "database");
        database.L("ALTER TABLE tracking_perseus_events ADD COLUMN eventVariables TEXT NOT NULL DEFAULT \"{}\"");
        Cursor F12 = database.F1("SELECT * FROM tracking_perseus_events");
        int columnIndex = F12.getColumnIndex(User.JsonKeys.ID);
        while (F12.moveToNext()) {
            long j10 = F12.getLong(columnIndex);
            Cursor F13 = database.F1("SELECT * FROM HitEventValues WHERE timestampId=" + j10 + " order by id");
            int columnIndex2 = F13.getColumnIndex("key");
            int columnIndex3 = F13.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.VALUE);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (F13.moveToNext()) {
                linkedHashMap.put(F13.getString(columnIndex2), F13.getString(columnIndex3));
            }
            database.L("UPDATE tracking_perseus_events SET eventVariables = '" + EventVariablesJsonSerializer.INSTANCE.toJson(linkedHashMap) + "' WHERE id = " + j10);
        }
    }
}
