package com.braze.models;

import A.AbstractC0032a;
import A.B;
import Rh.C;
import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.json.JSONObject;
import vl.InterfaceC5073b;
import wl.AbstractC5155i0;
import wl.t0;

@sl.g
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b+\b\u0007\u0018\u0000 U2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0002VWBk\b\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0016B}\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\n\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\n\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0014\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010#H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010'J'\u00100\u001a\u00020-2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0004\u00101\u0012\u0004\b2\u00103R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00104\u0012\u0004\b6\u00103\u001a\u0004\b5\u0010\u001dR \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00107\u0012\u0004\b:\u00103\u001a\u0004\b8\u00109R \u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00107\u0012\u0004\b<\u00103\u001a\u0004\b;\u00109R \u0010\u000b\u001a\u00020\n8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010=\u0012\u0004\b?\u00103\u001a\u0004\b>\u0010'R \u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010=\u0012\u0004\bA\u00103\u001a\u0004\b@\u0010'R \u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010=\u0012\u0004\bC\u00103\u001a\u0004\bB\u0010'R \u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010D\u0012\u0004\bG\u00103\u001a\u0004\bE\u0010FR \u0010\u0010\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010D\u0012\u0004\bI\u00103\u001a\u0004\bH\u0010FR \u0010\u0011\u001a\u00020\u000e8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010D\u0012\u0004\bK\u00103\u001a\u0004\bJ\u0010FR \u0010\u0012\u001a\u00020\u000e8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010D\u0012\u0004\bM\u00103\u001a\u0004\bL\u0010FR \u0010\u0013\u001a\u00020\n8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010=\u0012\u0004\bO\u00103\u001a\u0004\bN\u0010'R\"\u0010\u0018\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u00107\u001a\u0004\bP\u00109\"\u0004\bQ\u0010RR\u0011\u0010T\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bS\u00109¨\u0006X"}, d2 = {"Lcom/braze/models/BrazeGeofence;", "Lcom/braze/models/IPutIntoJson;", "Lorg/json/JSONObject;", "", "jsonObject", "", User.JsonKeys.ID, "", Param.LATITUDE, Param.LONGITUDE, "", "radiusMeter", "cooldownEnterSeconds", "cooldownExitSeconds", "", "analyticsEnabledEnter", "analyticsEnabledExit", "enterEvents", "exitEvents", "notificationResponsivenessMs", "<init>", "(Lorg/json/JSONObject;Ljava/lang/String;DDIIIZZZZI)V", "(Lorg/json/JSONObject;)V", "seen0", "distanceFromGeofenceRefresh", "Lwl/t0;", "serializationConstructorMarker", "(ILjava/lang/String;DDIIIZZZZIDLwl/t0;)V", "toString", "()Ljava/lang/String;", "forJsonPut", "()Lorg/json/JSONObject;", "other", "compareTo", "(Lcom/braze/models/BrazeGeofence;)I", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "self", "Lvl/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$android_sdk_base_release", "(Lcom/braze/models/BrazeGeofence;Lvl/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Lorg/json/JSONObject;", "getJsonObject$annotations", "()V", "Ljava/lang/String;", "getId", "getId$annotations", "D", "getLatitude", "()D", "getLatitude$annotations", "getLongitude", "getLongitude$annotations", "I", "getRadiusMeter", "getRadiusMeter$annotations", "getCooldownEnterSeconds", "getCooldownEnterSeconds$annotations", "getCooldownExitSeconds", "getCooldownExitSeconds$annotations", "Z", "getAnalyticsEnabledEnter", "()Z", "getAnalyticsEnabledEnter$annotations", "getAnalyticsEnabledExit", "getAnalyticsEnabledExit$annotations", "getEnterEvents", "getEnterEvents$annotations", "getExitEvents", "getExitEvents$annotations", "getNotificationResponsivenessMs", "getNotificationResponsivenessMs$annotations", "getDistanceFromGeofenceRefresh", "setDistanceFromGeofenceRefresh", "(D)V", "getRadiusMeters", "radiusMeters", "Companion", "com/braze/models/d", "com/braze/models/c", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BrazeGeofence implements IPutIntoJson<JSONObject>, Comparable<BrazeGeofence> {
    public static final d Companion = new d();
    private final boolean analyticsEnabledEnter;
    private final boolean analyticsEnabledExit;
    private final int cooldownEnterSeconds;
    private final int cooldownExitSeconds;
    private double distanceFromGeofenceRefresh;
    private final boolean enterEvents;
    private final boolean exitEvents;
    private final String id;
    private final JSONObject jsonObject;
    private final double latitude;
    private final double longitude;
    private final int notificationResponsivenessMs;
    private final int radiusMeter;

    public /* synthetic */ BrazeGeofence(int i10, String str, double d7, double d8, int i11, int i12, int i13, boolean z5, boolean z6, boolean z10, boolean z11, int i14, double d10, t0 t0Var) {
        if (2047 != (i10 & 2047)) {
            AbstractC5155i0.j(i10, 2047, c.f24814a.getDescriptor());
            throw null;
        }
        this.jsonObject = new JSONObject();
        this.id = str;
        this.latitude = d7;
        this.longitude = d8;
        this.radiusMeter = i11;
        this.cooldownEnterSeconds = i12;
        this.cooldownExitSeconds = i13;
        this.analyticsEnabledEnter = z5;
        this.analyticsEnabledExit = z6;
        this.enterEvents = z10;
        this.exitEvents = z11;
        this.notificationResponsivenessMs = i14;
        this.distanceFromGeofenceRefresh = (i10 & 2048) == 0 ? -1.0d : d10;
    }

    public static final /* synthetic */ void write$Self$android_sdk_base_release(BrazeGeofence self, InterfaceC5073b output, SerialDescriptor serialDesc) {
        za.f fVar = (za.f) output;
        fVar.L(serialDesc, 0, self.id);
        fVar.F(serialDesc, 1, self.latitude);
        fVar.F(serialDesc, 2, self.longitude);
        fVar.I(3, self.radiusMeter, serialDesc);
        fVar.I(4, self.cooldownEnterSeconds, serialDesc);
        fVar.I(5, self.cooldownExitSeconds, serialDesc);
        fVar.E(serialDesc, 6, self.analyticsEnabledEnter);
        fVar.E(serialDesc, 7, self.analyticsEnabledExit);
        fVar.E(serialDesc, 8, self.enterEvents);
        fVar.E(serialDesc, 9, self.exitEvents);
        fVar.I(10, self.notificationResponsivenessMs, serialDesc);
        if (!fVar.k(serialDesc) && Double.compare(self.distanceFromGeofenceRefresh, -1.0d) == 0) {
            return;
        }
        fVar.F(serialDesc, 11, self.distanceFromGeofenceRefresh);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(BrazeGeofence.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.b(other, "null cannot be cast to non-null type com.braze.models.BrazeGeofence");
        BrazeGeofence brazeGeofence = (BrazeGeofence) other;
        return Intrinsics.areEqual(this.id, brazeGeofence.id) && this.latitude == brazeGeofence.latitude && this.longitude == brazeGeofence.longitude && this.radiusMeter == brazeGeofence.radiusMeter && this.cooldownEnterSeconds == brazeGeofence.cooldownEnterSeconds && this.cooldownExitSeconds == brazeGeofence.cooldownExitSeconds && this.analyticsEnabledEnter == brazeGeofence.analyticsEnabledEnter && this.analyticsEnabledExit == brazeGeofence.analyticsEnabledExit && this.enterEvents == brazeGeofence.enterEvents && this.exitEvents == brazeGeofence.exitEvents && this.notificationResponsivenessMs == brazeGeofence.notificationResponsivenessMs;
    }

    public final String getId() {
        return this.id;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final double getRadiusMeters() {
        return this.radiusMeter;
    }

    public int hashCode() {
        return Double.hashCode(getRadiusMeters()) + ((B.h(B.h(B.h(B.h((((((AbstractC0032a.b(this.longitude, AbstractC0032a.b(this.latitude, C.e(this.jsonObject.hashCode() * 31, 31, this.id), 31), 31) + this.radiusMeter) * 31) + this.cooldownEnterSeconds) * 31) + this.cooldownExitSeconds) * 31, 31, this.analyticsEnabledEnter), 31, this.analyticsEnabledExit), 31, this.enterEvents), 31, this.exitEvents) + this.notificationResponsivenessMs) * 31);
    }

    public final void setDistanceFromGeofenceRefresh(double d7) {
        this.distanceFromGeofenceRefresh = d7;
    }

    public String toString() {
        String str = this.id;
        double d7 = this.latitude;
        double d8 = this.longitude;
        int i10 = this.radiusMeter;
        int i11 = this.cooldownEnterSeconds;
        int i12 = this.cooldownExitSeconds;
        boolean z5 = this.analyticsEnabledEnter;
        boolean z6 = this.analyticsEnabledExit;
        boolean z10 = this.enterEvents;
        boolean z11 = this.exitEvents;
        int i13 = this.notificationResponsivenessMs;
        double d10 = this.distanceFromGeofenceRefresh;
        StringBuilder sb2 = new StringBuilder("BrazeGeofence{id=");
        sb2.append(str);
        sb2.append(", \n            |latitude, longitude=(");
        sb2.append(d7);
        sb2.append(", ");
        sb2.append(d8);
        sb2.append("),\n            |radiusMeters=");
        B.w(sb2, i10, ", \n            |cooldownEnterSeconds=", i11, ", \n            |cooldownExitSeconds=");
        sb2.append(i12);
        sb2.append(", \n            |analyticsEnabledEnter=");
        sb2.append(z5);
        sb2.append(", \n            |analyticsEnabledExit=");
        sb2.append(z6);
        sb2.append(", \n            |enterEvents=");
        sb2.append(z10);
        sb2.append(", \n            |exitEvents=");
        sb2.append(z11);
        sb2.append(", \n            |notificationResponsivenessMs=");
        sb2.append(i13);
        sb2.append(", \n            |distanceFromGeofenceRefresh=");
        sb2.append(d10);
        sb2.append(" }\n            |\n        ");
        return l.Z0(sb2.toString());
    }

    @Override // java.lang.Comparable
    public int compareTo(BrazeGeofence other) {
        Intrinsics.d(other, "other");
        double d7 = this.distanceFromGeofenceRefresh;
        return (d7 != -1.0d && d7 < other.distanceFromGeofenceRefresh) ? -1 : 1;
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut, reason: avoid collision after fix types in other method and from getter */
    public JSONObject getJsonObject() {
        return this.jsonObject;
    }

    public BrazeGeofence(JSONObject jsonObject, String id2, double d7, double d8, int i10, int i11, int i12, boolean z5, boolean z6, boolean z10, boolean z11, int i13) {
        Intrinsics.d(jsonObject, "jsonObject");
        Intrinsics.d(id2, "id");
        this.jsonObject = jsonObject;
        this.id = id2;
        this.latitude = d7;
        this.longitude = d8;
        this.radiusMeter = i10;
        this.cooldownEnterSeconds = i11;
        this.cooldownExitSeconds = i12;
        this.analyticsEnabledEnter = z5;
        this.analyticsEnabledExit = z6;
        this.enterEvents = z10;
        this.exitEvents = z11;
        this.notificationResponsivenessMs = i13;
        this.distanceFromGeofenceRefresh = -1.0d;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BrazeGeofence(org.json.JSONObject r16) {
        /*
            r15 = this;
            r1 = r16
            java.lang.String r0 = "jsonObject"
            kotlin.jvm.internal.Intrinsics.d(r1, r0)
            java.lang.String r0 = "id"
            java.lang.String r2 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.c(r2, r0)
            java.lang.String r0 = "latitude"
            double r3 = r1.getDouble(r0)
            java.lang.String r0 = "longitude"
            double r5 = r1.getDouble(r0)
            java.lang.String r0 = "radius"
            int r7 = r1.getInt(r0)
            java.lang.String r0 = "cooldown_enter"
            int r8 = r1.getInt(r0)
            java.lang.String r0 = "cooldown_exit"
            int r9 = r1.getInt(r0)
            java.lang.String r0 = "analytics_enabled_enter"
            boolean r10 = r1.getBoolean(r0)
            java.lang.String r0 = "analytics_enabled_exit"
            boolean r11 = r1.getBoolean(r0)
            java.lang.String r0 = "enter_events"
            r12 = 1
            boolean r0 = r1.optBoolean(r0, r12)
            java.lang.String r13 = "exit_events"
            boolean r13 = r1.optBoolean(r13, r12)
            java.lang.String r12 = "notification_responsiveness"
            r14 = 30000(0x7530, float:4.2039E-41)
            int r14 = r1.optInt(r12, r14)
            r12 = r0
            r0 = r15
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.models.BrazeGeofence.<init>(org.json.JSONObject):void");
    }
}
