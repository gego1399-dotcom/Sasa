package com.deliveryhero.perseus.data.local.db.dao;

import A2.k;
import C5.i;
import Rd.A0;
import Rj.InterfaceC0848d;
import Vb.c;
import W4.q;
import W7.h;
import androidx.room.AbstractC1398c;
import androidx.room.AbstractC1399d;
import androidx.room.H;
import com.deliveryhero.perseus.data.local.db.entity.DatabaseEventInfo;
import com.deliveryhero.perseus.data.local.db.entity.DatabaseEventInfoMetadata;
import com.deliveryhero.perseus.data.local.db.entity.HitEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;
import ua.a;
import ua.b;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/dao/CachedHitEventsDao_Impl;", "Lcom/deliveryhero/perseus/data/local/db/dao/CachedHitEventsDao;", "Landroidx/room/H;", "__db", "<init>", "(Landroidx/room/H;)V", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "event", "", "insertEventTimestamp", "(Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;)J", "", "events", "insertEventTimestamps", "(Ljava/util/List;)Ljava/util/List;", "hitEvents", "", "deleteHitEvents", "(Ljava/util/List;)V", "Lcom/deliveryhero/perseus/data/local/db/entity/DatabaseEventInfo;", "loggingInformation", "()Lcom/deliveryhero/perseus/data/local/db/entity/DatabaseEventInfo;", "", "batchSize", "getHitEvents", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/perseus/data/local/db/entity/DatabaseEventInfoMetadata;", "getDatabaseEventInfoMetadata", "()Ljava/util/List;", "oldestEventTimestamp", "()J", "sizeOfBacklog", "()I", "timestamp", "deleteEventsOlderThan", "(J)I", "Landroidx/room/H;", "Landroidx/room/d;", "__insertAdapterOfHitEvent", "Landroidx/room/d;", "Landroidx/room/c;", "__deleteAdapterOfHitEvent", "Landroidx/room/c;", "Companion", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CachedHitEventsDao_Impl extends CachedHitEventsDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final H __db;
    private final AbstractC1398c __deleteAdapterOfHitEvent;
    private final AbstractC1399d __insertAdapterOfHitEvent;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/dao/CachedHitEventsDao_Impl$Companion;", "", "<init>", "()V", "", "LRj/d;", "getRequiredConverters", "()Ljava/util/List;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<InterfaceC0848d> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    public CachedHitEventsDao_Impl(H __db) {
        Intrinsics.d(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfHitEvent = new AbstractC1399d() { // from class: com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao_Impl.1
            @Override // androidx.room.AbstractC1399d
            public String createQuery() {
                return "INSERT OR REPLACE INTO `tracking_perseus_events` (`id`,`timestamp`,`payloadTimeStamp`,`country`,`advertisingId`,`appId`,`appName`,`appVersionCode`,`adjustId`,`userId`,`uaId`,`clientId`,`sessionId`,`sdkVersionName`,`globalEntityId`,`consent`,`sessionOffset`,`eventVariables`,`ecommerceItems`,`ecommerceComponents`,`isDebug`,`eventAction`,`appBuildVersion`,`rechargeTo`,`firebaseInstanceId`,`priority`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.AbstractC1399d
            public void bind(InterfaceC4645c statement, HitEvent entity) {
                Intrinsics.d(statement, "statement");
                Intrinsics.d(entity, "entity");
                statement.r(1, entity.getId());
                statement.r(2, entity.getTimestamp());
                statement.Z(3, entity.getPayloadTimeStamp());
                statement.Z(4, entity.getCountry());
                String advertisingId = entity.getAdvertisingId();
                if (advertisingId == null) {
                    statement.t(5);
                } else {
                    statement.Z(5, advertisingId);
                }
                statement.Z(6, entity.getAppId());
                statement.Z(7, entity.getAppName());
                statement.Z(8, entity.getAppVersionCode());
                String adjustId = entity.getAdjustId();
                if (adjustId == null) {
                    statement.t(9);
                } else {
                    statement.Z(9, adjustId);
                }
                statement.Z(10, entity.getUserId());
                String uaId = entity.getUaId();
                if (uaId == null) {
                    statement.t(11);
                } else {
                    statement.Z(11, uaId);
                }
                statement.Z(12, entity.getClientId());
                statement.Z(13, entity.getSessionId());
                statement.Z(14, entity.getSdkVersionName());
                String globalEntityId = entity.getGlobalEntityId();
                if (globalEntityId == null) {
                    statement.t(15);
                } else {
                    statement.Z(15, globalEntityId);
                }
                String consent = entity.getConsent();
                if (consent == null) {
                    statement.t(16);
                } else {
                    statement.Z(16, consent);
                }
                statement.r(17, entity.getSessionOffset());
                statement.Z(18, entity.getEventVariables());
                String ecommerceItems = entity.getEcommerceItems();
                if (ecommerceItems == null) {
                    statement.t(19);
                } else {
                    statement.Z(19, ecommerceItems);
                }
                String ecommerceComponents = entity.getEcommerceComponents();
                if (ecommerceComponents == null) {
                    statement.t(20);
                } else {
                    statement.Z(20, ecommerceComponents);
                }
                statement.r(21, entity.isDebug() ? 1L : 0L);
                String eventAction = entity.getEventAction();
                if (eventAction == null) {
                    statement.t(22);
                } else {
                    statement.Z(22, eventAction);
                }
                statement.Z(23, entity.getAppBuildVersion());
                String rechargeTo = entity.getRechargeTo();
                if (rechargeTo == null) {
                    statement.t(24);
                } else {
                    statement.Z(24, rechargeTo);
                }
                String firebaseInstanceId = entity.getFirebaseInstanceId();
                if (firebaseInstanceId == null) {
                    statement.t(25);
                } else {
                    statement.Z(25, firebaseInstanceId);
                }
                if (entity.getPriority() == null) {
                    statement.t(26);
                } else {
                    statement.r(26, r6.intValue());
                }
            }
        };
        this.__deleteAdapterOfHitEvent = new AbstractC1398c() { // from class: com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao_Impl.2
            @Override // androidx.room.AbstractC1398c
            public String createQuery() {
                return "DELETE FROM `tracking_perseus_events` WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC1398c
            public void bind(InterfaceC4645c statement, HitEvent entity) {
                Intrinsics.d(statement, "statement");
                Intrinsics.d(entity, "entity");
                statement.r(1, entity.getId());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int deleteEventsOlderThan$lambda$0(String str, long j10, InterfaceC4643a _connection) {
        Intrinsics.d(_connection, "_connection");
        InterfaceC4645c p22 = _connection.p2(str);
        try {
            p22.r(1, j10);
            p22.l2();
            return A0.y(_connection);
        } finally {
            p22.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteHitEvents$lambda$0(CachedHitEventsDao_Impl cachedHitEventsDao_Impl, List list, InterfaceC4643a _connection) {
        Intrinsics.d(_connection, "_connection");
        cachedHitEventsDao_Impl.__deleteAdapterOfHitEvent.handleMultiple(_connection, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getDatabaseEventInfoMetadata$lambda$0(String str, InterfaceC4643a _connection) {
        Intrinsics.d(_connection, "_connection");
        InterfaceC4645c p22 = _connection.p2(str);
        try {
            ArrayList arrayList = new ArrayList();
            while (p22.l2()) {
                arrayList.add(new DatabaseEventInfoMetadata(p22.M1(2), (int) p22.getLong(0), (int) p22.getLong(1)));
            }
            return arrayList;
        } finally {
            p22.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getHitEvents$lambda$0(String str, int i10, InterfaceC4643a _connection) {
        String M1;
        int i11;
        int i12;
        int i13;
        Intrinsics.d(_connection, "_connection");
        InterfaceC4645c p22 = _connection.p2(str);
        try {
            p22.r(1, i10);
            int x10 = c.x(p22, User.JsonKeys.ID);
            int x11 = c.x(p22, "timestamp");
            int x12 = c.x(p22, "payloadTimeStamp");
            int x13 = c.x(p22, "country");
            int x14 = c.x(p22, "advertisingId");
            int x15 = c.x(p22, "appId");
            int x16 = c.x(p22, "appName");
            int x17 = c.x(p22, "appVersionCode");
            int x18 = c.x(p22, "adjustId");
            int x19 = c.x(p22, "userId");
            int x20 = c.x(p22, "uaId");
            int x21 = c.x(p22, "clientId");
            int x22 = c.x(p22, "sessionId");
            int x23 = c.x(p22, "sdkVersionName");
            int x24 = c.x(p22, "globalEntityId");
            int x25 = c.x(p22, "consent");
            int x26 = c.x(p22, "sessionOffset");
            int x27 = c.x(p22, "eventVariables");
            int x28 = c.x(p22, "ecommerceItems");
            int x29 = c.x(p22, "ecommerceComponents");
            int x30 = c.x(p22, "isDebug");
            int x31 = c.x(p22, "eventAction");
            int x32 = c.x(p22, "appBuildVersion");
            int x33 = c.x(p22, "rechargeTo");
            int x34 = c.x(p22, "firebaseInstanceId");
            int x35 = c.x(p22, RemoteMessageConst.Notification.PRIORITY);
            ArrayList arrayList = new ArrayList();
            while (p22.l2()) {
                long j10 = p22.getLong(x10);
                long j11 = p22.getLong(x11);
                String M12 = p22.M1(x12);
                String M13 = p22.M1(x13);
                Integer num = null;
                String M14 = p22.isNull(x14) ? null : p22.M1(x14);
                String M15 = p22.M1(x15);
                String M16 = p22.M1(x16);
                String M17 = p22.M1(x17);
                String M18 = p22.isNull(x18) ? null : p22.M1(x18);
                String M19 = p22.M1(x19);
                String M110 = p22.isNull(x20) ? null : p22.M1(x20);
                String M111 = p22.M1(x21);
                String M112 = p22.M1(x22);
                String M113 = p22.M1(x23);
                int i14 = x10;
                int i15 = x24;
                String M114 = p22.isNull(i15) ? null : p22.M1(i15);
                x24 = i15;
                int i16 = x25;
                String M115 = p22.isNull(i16) ? null : p22.M1(i16);
                x25 = i16;
                int i17 = x26;
                long j12 = p22.getLong(i17);
                x26 = i17;
                int i18 = x27;
                String M116 = p22.M1(i18);
                x27 = i18;
                int i19 = x28;
                String M117 = p22.isNull(i19) ? null : p22.M1(i19);
                x28 = i19;
                int i20 = x29;
                if (p22.isNull(i20)) {
                    M1 = null;
                    x29 = i20;
                    i11 = x12;
                } else {
                    M1 = p22.M1(i20);
                    i11 = x12;
                    x29 = i20;
                }
                int i21 = x30;
                int i22 = x11;
                boolean z5 = ((int) p22.getLong(i21)) != 0;
                int i23 = x31;
                String M118 = p22.isNull(i23) ? null : p22.M1(i23);
                int i24 = x32;
                String M119 = p22.M1(i24);
                int i25 = x33;
                String M120 = p22.isNull(i25) ? null : p22.M1(i25);
                x33 = i25;
                int i26 = x34;
                String M121 = p22.isNull(i26) ? null : p22.M1(i26);
                x34 = i26;
                int i27 = x35;
                if (p22.isNull(i27)) {
                    i12 = i23;
                    i13 = i24;
                } else {
                    i12 = i23;
                    i13 = i24;
                    num = Integer.valueOf((int) p22.getLong(i27));
                }
                arrayList.add(new HitEvent(j10, j11, M12, M13, M14, M15, M16, M17, M18, M19, M110, M111, M112, M113, M114, M115, j12, M116, M117, M1, z5, M118, M119, M120, M121, num));
                x11 = i22;
                x30 = i21;
                x31 = i12;
                x32 = i13;
                x12 = i11;
                x35 = i27;
                x10 = i14;
            }
            return arrayList;
        } finally {
            p22.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long insertEventTimestamp$lambda$0(CachedHitEventsDao_Impl cachedHitEventsDao_Impl, HitEvent hitEvent, InterfaceC4643a _connection) {
        Intrinsics.d(_connection, "_connection");
        return cachedHitEventsDao_Impl.__insertAdapterOfHitEvent.insertAndReturnId(_connection, hitEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List insertEventTimestamps$lambda$0(CachedHitEventsDao_Impl cachedHitEventsDao_Impl, List list, InterfaceC4643a _connection) {
        Intrinsics.d(_connection, "_connection");
        return cachedHitEventsDao_Impl.__insertAdapterOfHitEvent.insertAndReturnIdsList(_connection, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DatabaseEventInfo loggingInformation$lambda$0(CachedHitEventsDao_Impl cachedHitEventsDao_Impl, InterfaceC4643a interfaceC4643a) {
        Intrinsics.d(interfaceC4643a, "<unused var>");
        return super.loggingInformation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long oldestEventTimestamp$lambda$0(String str, InterfaceC4643a _connection) {
        Intrinsics.d(_connection, "_connection");
        InterfaceC4645c p22 = _connection.p2(str);
        try {
            return p22.l2() ? p22.getLong(0) : 0L;
        } finally {
            p22.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sizeOfBacklog$lambda$0(String str, InterfaceC4643a _connection) {
        Intrinsics.d(_connection, "_connection");
        InterfaceC4645c p22 = _connection.p2(str);
        try {
            return p22.l2() ? (int) p22.getLong(0) : 0;
        } finally {
            p22.close();
        }
    }

    @Override // com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao
    public int deleteEventsOlderThan(long timestamp) {
        return ((Number) k.O(this.__db, false, true, new b(timestamp, 0))).intValue();
    }

    @Override // com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao
    public void deleteHitEvents(List<HitEvent> hitEvents) {
        Intrinsics.d(hitEvents, "hitEvents");
        k.O(this.__db, false, true, new a(this, hitEvents, 0));
    }

    @Override // com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao
    public List<DatabaseEventInfoMetadata> getDatabaseEventInfoMetadata() {
        return (List) k.O(this.__db, true, false, new com.deliveryhero.adtechsdk.di.b(26));
    }

    @Override // com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao
    public Object getHitEvents(int i10, Continuation<? super List<HitEvent>> continuation) {
        return k.P(this.__db, true, true, new q(i10, 1), continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao
    public long insertEventTimestamp(HitEvent event) {
        Intrinsics.d(event, "event");
        return ((Number) k.O(this.__db, false, true, new h(22, this, event))).longValue();
    }

    @Override // com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao
    public List<Long> insertEventTimestamps(List<HitEvent> events) {
        Intrinsics.d(events, "events");
        return (List) k.O(this.__db, false, true, new a(this, events, 1));
    }

    @Override // com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao
    public DatabaseEventInfo loggingInformation() {
        return (DatabaseEventInfo) k.O(this.__db, false, true, new i(9, this));
    }

    @Override // com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao
    public long oldestEventTimestamp() {
        return ((Number) k.O(this.__db, true, false, new com.deliveryhero.adtechsdk.di.b(27))).longValue();
    }

    @Override // com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao
    public int sizeOfBacklog() {
        return ((Number) k.O(this.__db, true, false, new com.deliveryhero.adtechsdk.di.b(25))).intValue();
    }
}
