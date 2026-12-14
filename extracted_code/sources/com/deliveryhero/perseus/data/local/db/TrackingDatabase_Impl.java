package com.deliveryhero.perseus.data.local.db;

import B5.Y;
import P4.y;
import Qb.a;
import Rj.InterfaceC0848d;
import Zl.b;
import androidx.room.C1406k;
import androidx.room.K;
import androidx.room.L;
import com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao;
import com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao_Impl;
import com.deliveryhero.perseus.data.local.db.entity.HitEvent;
import com.deliveryhero.perseus.data.local.db.entity.HitEventValues;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.protocol.User;
import j4.AbstractC3920a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import l4.C4138g;
import l4.C4140i;
import l4.C4141j;
import q4.InterfaceC4643a;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/TrackingDatabase_Impl;", "Lcom/deliveryhero/perseus/data/local/db/TrackingDatabase;", "<init>", "()V", "Landroidx/room/L;", "createOpenDelegate", "()Landroidx/room/L;", "Landroidx/room/k;", "createInvalidationTracker", "()Landroidx/room/k;", "", "clearAllTables", "", "LRj/d;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Lj4/a;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/deliveryhero/perseus/data/local/db/dao/CachedHitEventsDao;", "cachedHitEventsDao", "()Lcom/deliveryhero/perseus/data/local/db/dao/CachedHitEventsDao;", "Lkotlin/Lazy;", "_cachedHitEventsDao", "Lkotlin/Lazy;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TrackingDatabase_Impl extends TrackingDatabase {
    private final Lazy<CachedHitEventsDao> _cachedHitEventsDao = LazyKt.lazy(new Y(21, this));

    /* JADX INFO: Access modifiers changed from: private */
    public static final CachedHitEventsDao_Impl _cachedHitEventsDao$lambda$0(TrackingDatabase_Impl trackingDatabase_Impl) {
        return new CachedHitEventsDao_Impl(trackingDatabase_Impl);
    }

    @Override // com.deliveryhero.perseus.data.local.db.TrackingDatabase
    public CachedHitEventsDao cachedHitEventsDao() {
        return this._cachedHitEventsDao.getValue();
    }

    @Override // androidx.room.H
    public void clearAllTables() {
        performClear(false, HitEvent.TABLE_NAME, HitEventValues.TABLE_NAME);
    }

    @Override // androidx.room.H
    public List<AbstractC3920a> createAutoMigrations(Map<InterfaceC0848d, Object> autoMigrationSpecs) {
        Intrinsics.d(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.H
    public C1406k createInvalidationTracker() {
        return new C1406k(this, new LinkedHashMap(), new LinkedHashMap(), HitEvent.TABLE_NAME, HitEventValues.TABLE_NAME);
    }

    @Override // androidx.room.H
    public Set<InterfaceC0848d> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.H
    public Map<InterfaceC0848d, List<InterfaceC0848d>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(w.f50902a.b(CachedHitEventsDao.class), CachedHitEventsDao_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    @Override // androidx.room.H
    public L createOpenDelegate() {
        return new L() { // from class: com.deliveryhero.perseus.data.local.db.TrackingDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(14, "c52b427d12367615b58ba8f41cde097c", "cbceb9b27ff9144e7e9501c63710b9e1");
            }

            @Override // androidx.room.L
            public void createAllTables(InterfaceC4643a connection) {
                Intrinsics.d(connection, "connection");
                y.S("CREATE TABLE IF NOT EXISTS `tracking_perseus_events` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `payloadTimeStamp` TEXT NOT NULL, `country` TEXT NOT NULL, `advertisingId` TEXT, `appId` TEXT NOT NULL, `appName` TEXT NOT NULL, `appVersionCode` TEXT NOT NULL, `adjustId` TEXT, `userId` TEXT NOT NULL, `uaId` TEXT, `clientId` TEXT NOT NULL, `sessionId` TEXT NOT NULL, `sdkVersionName` TEXT NOT NULL, `globalEntityId` TEXT, `consent` TEXT, `sessionOffset` INTEGER NOT NULL, `eventVariables` TEXT NOT NULL, `ecommerceItems` TEXT, `ecommerceComponents` TEXT, `isDebug` INTEGER NOT NULL, `eventAction` TEXT, `appBuildVersion` TEXT NOT NULL, `rechargeTo` TEXT, `firebaseInstanceId` TEXT, `priority` INTEGER)", connection);
                y.S("CREATE INDEX IF NOT EXISTS `index_tracking_perseus_events_priority` ON `tracking_perseus_events` (`priority`)", connection);
                y.S("CREATE INDEX IF NOT EXISTS `index_tracking_perseus_events_eventAction` ON `tracking_perseus_events` (`eventAction`)", connection);
                y.S("CREATE INDEX IF NOT EXISTS `index_tracking_perseus_events_eventAction_priority` ON `tracking_perseus_events` (`eventAction`, `priority`)", connection);
                y.S("CREATE INDEX IF NOT EXISTS `index_tracking_perseus_events_priority_timestamp` ON `tracking_perseus_events` (`priority` ASC, `timestamp` DESC)", connection);
                y.S("CREATE TABLE IF NOT EXISTS `HitEventValues` (`timestampId` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `key` TEXT NOT NULL, `value` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", connection);
                y.S("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
                y.S("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c52b427d12367615b58ba8f41cde097c')", connection);
            }

            @Override // androidx.room.L
            public void dropAllTables(InterfaceC4643a connection) {
                Intrinsics.d(connection, "connection");
                y.S("DROP TABLE IF EXISTS `tracking_perseus_events`", connection);
                y.S("DROP TABLE IF EXISTS `HitEventValues`", connection);
            }

            @Override // androidx.room.L
            public void onCreate(InterfaceC4643a connection) {
                Intrinsics.d(connection, "connection");
            }

            @Override // androidx.room.L
            public void onOpen(InterfaceC4643a connection) {
                Intrinsics.d(connection, "connection");
                TrackingDatabase_Impl.this.internalInitInvalidationTracker(connection);
            }

            @Override // androidx.room.L
            public void onPostMigrate(InterfaceC4643a connection) {
                Intrinsics.d(connection, "connection");
            }

            @Override // androidx.room.L
            public void onPreMigrate(InterfaceC4643a connection) {
                Intrinsics.d(connection, "connection");
                a.j(connection);
            }

            @Override // androidx.room.L
            public K onValidateSchema(InterfaceC4643a connection) {
                Intrinsics.d(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(User.JsonKeys.ID, new C4138g(1, 1, User.JsonKeys.ID, "INTEGER", null, true));
                linkedHashMap.put("timestamp", new C4138g(0, 1, "timestamp", "INTEGER", null, true));
                linkedHashMap.put("payloadTimeStamp", new C4138g(0, 1, "payloadTimeStamp", "TEXT", null, true));
                linkedHashMap.put("country", new C4138g(0, 1, "country", "TEXT", null, true));
                linkedHashMap.put("advertisingId", new C4138g(0, 1, "advertisingId", "TEXT", null, false));
                linkedHashMap.put("appId", new C4138g(0, 1, "appId", "TEXT", null, true));
                linkedHashMap.put("appName", new C4138g(0, 1, "appName", "TEXT", null, true));
                linkedHashMap.put("appVersionCode", new C4138g(0, 1, "appVersionCode", "TEXT", null, true));
                linkedHashMap.put("adjustId", new C4138g(0, 1, "adjustId", "TEXT", null, false));
                linkedHashMap.put("userId", new C4138g(0, 1, "userId", "TEXT", null, true));
                linkedHashMap.put("uaId", new C4138g(0, 1, "uaId", "TEXT", null, false));
                linkedHashMap.put("clientId", new C4138g(0, 1, "clientId", "TEXT", null, true));
                linkedHashMap.put("sessionId", new C4138g(0, 1, "sessionId", "TEXT", null, true));
                linkedHashMap.put("sdkVersionName", new C4138g(0, 1, "sdkVersionName", "TEXT", null, true));
                linkedHashMap.put("globalEntityId", new C4138g(0, 1, "globalEntityId", "TEXT", null, false));
                linkedHashMap.put("consent", new C4138g(0, 1, "consent", "TEXT", null, false));
                linkedHashMap.put("sessionOffset", new C4138g(0, 1, "sessionOffset", "INTEGER", null, true));
                linkedHashMap.put("eventVariables", new C4138g(0, 1, "eventVariables", "TEXT", null, true));
                linkedHashMap.put("ecommerceItems", new C4138g(0, 1, "ecommerceItems", "TEXT", null, false));
                linkedHashMap.put("ecommerceComponents", new C4138g(0, 1, "ecommerceComponents", "TEXT", null, false));
                linkedHashMap.put("isDebug", new C4138g(0, 1, "isDebug", "INTEGER", null, true));
                linkedHashMap.put("eventAction", new C4138g(0, 1, "eventAction", "TEXT", null, false));
                linkedHashMap.put("appBuildVersion", new C4138g(0, 1, "appBuildVersion", "TEXT", null, true));
                linkedHashMap.put("rechargeTo", new C4138g(0, 1, "rechargeTo", "TEXT", null, false));
                linkedHashMap.put("firebaseInstanceId", new C4138g(0, 1, "firebaseInstanceId", "TEXT", null, false));
                linkedHashMap.put(RemoteMessageConst.Notification.PRIORITY, new C4138g(0, 1, RemoteMessageConst.Notification.PRIORITY, "INTEGER", null, false));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new C4140i("index_tracking_perseus_events_priority", false, o.h(RemoteMessageConst.Notification.PRIORITY), o.h("ASC")));
                linkedHashSet2.add(new C4140i("index_tracking_perseus_events_eventAction", false, o.h("eventAction"), o.h("ASC")));
                linkedHashSet2.add(new C4140i("index_tracking_perseus_events_eventAction_priority", false, CollectionsKt.listOf("eventAction", RemoteMessageConst.Notification.PRIORITY), CollectionsKt.listOf("ASC", "ASC")));
                linkedHashSet2.add(new C4140i("index_tracking_perseus_events_priority_timestamp", false, CollectionsKt.listOf(RemoteMessageConst.Notification.PRIORITY, "timestamp"), CollectionsKt.listOf("ASC", "DESC")));
                C4141j c4141j = new C4141j(HitEvent.TABLE_NAME, linkedHashMap, linkedHashSet, linkedHashSet2);
                C4141j F5 = b.F(HitEvent.TABLE_NAME, connection);
                if (!c4141j.equals(F5)) {
                    return new K(false, "tracking_perseus_events(com.deliveryhero.perseus.data.local.db.entity.HitEvent).\n Expected:\n" + c4141j + "\n Found:\n" + F5);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("timestampId", new C4138g(0, 1, "timestampId", "INTEGER", null, true));
                linkedHashMap2.put("timestamp", new C4138g(0, 1, "timestamp", "INTEGER", null, true));
                linkedHashMap2.put("key", new C4138g(0, 1, "key", "TEXT", null, true));
                linkedHashMap2.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, new C4138g(0, 1, AppMeasurementSdk.ConditionalUserProperty.VALUE, "TEXT", null, true));
                linkedHashMap2.put(User.JsonKeys.ID, new C4138g(1, 1, User.JsonKeys.ID, "INTEGER", null, true));
                C4141j c4141j2 = new C4141j(HitEventValues.TABLE_NAME, linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                C4141j F8 = b.F(HitEventValues.TABLE_NAME, connection);
                if (c4141j2.equals(F8)) {
                    return new K(true, null);
                }
                return new K(false, "HitEventValues(com.deliveryhero.perseus.data.local.db.entity.HitEventValues).\n Expected:\n" + c4141j2 + "\n Found:\n" + F8);
            }
        };
    }
}
