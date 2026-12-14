package com.deliveryhero.perseus.data.local.db.entity;

import A.B;
import Rh.C;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.protocol.User;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/entity/HitEventValues;", "", "timestampId", "", "timestamp", "key", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, User.JsonKeys.ID, "", "<init>", "(JJLjava/lang/String;Ljava/lang/String;I)V", "getTimestampId", "()J", "getTimestamp", "getKey", "()Ljava/lang/String;", "getValue", "getId", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class HitEventValues {
    public static final String TABLE_NAME = "HitEventValues";
    private final int id;
    private final String key;
    private final long timestamp;
    private final long timestampId;
    private final String value;

    public HitEventValues(long j10, long j11, String key, String value, int i10) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        this.timestampId = j10;
        this.timestamp = j11;
        this.key = key;
        this.value = value;
        this.id = i10;
    }

    public static /* synthetic */ HitEventValues copy$default(HitEventValues hitEventValues, long j10, long j11, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j10 = hitEventValues.timestampId;
        }
        long j12 = j10;
        if ((i11 & 2) != 0) {
            j11 = hitEventValues.timestamp;
        }
        long j13 = j11;
        if ((i11 & 4) != 0) {
            str = hitEventValues.key;
        }
        String str3 = str;
        if ((i11 & 8) != 0) {
            str2 = hitEventValues.value;
        }
        String str4 = str2;
        if ((i11 & 16) != 0) {
            i10 = hitEventValues.id;
        }
        return hitEventValues.copy(j12, j13, str3, str4, i10);
    }

    /* renamed from: component1, reason: from getter */
    public final long getTimestampId() {
        return this.timestampId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component3, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* renamed from: component4, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component5, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final HitEventValues copy(long timestampId, long timestamp, String key, String value, int id2) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        return new HitEventValues(timestampId, timestamp, key, value, id2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HitEventValues)) {
            return false;
        }
        HitEventValues hitEventValues = (HitEventValues) other;
        return this.timestampId == hitEventValues.timestampId && this.timestamp == hitEventValues.timestamp && Intrinsics.areEqual(this.key, hitEventValues.key) && Intrinsics.areEqual(this.value, hitEventValues.value) && this.id == hitEventValues.id;
    }

    public final int getId() {
        return this.id;
    }

    public final String getKey() {
        return this.key;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final long getTimestampId() {
        return this.timestampId;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return Integer.hashCode(this.id) + C.e(C.e(B.f(Long.hashCode(this.timestampId) * 31, 31, this.timestamp), 31, this.key), 31, this.value);
    }

    public String toString() {
        long j10 = this.timestampId;
        long j11 = this.timestamp;
        String str = this.key;
        String str2 = this.value;
        int i10 = this.id;
        StringBuilder n = f.n("HitEventValues(timestampId=", j10, ", timestamp=");
        n.append(j11);
        n.append(", key=");
        n.append(str);
        n.append(", value=");
        n.append(str2);
        n.append(", id=");
        n.append(i10);
        n.append(")");
        return n.toString();
    }

    public /* synthetic */ HitEventValues(long j10, long j11, String str, String str2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, str, str2, (i11 & 16) != 0 ? 0 : i10);
    }
}
