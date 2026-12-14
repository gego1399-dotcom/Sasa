package com.google.android.gms.common.api;

import Fb.k;
import Fb.r;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.PlatformVersion;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import za.f;

/* loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements k, ReflectedParcelable {

    /* renamed from: a, reason: collision with root package name */
    public final int f28743a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28744b;

    /* renamed from: c, reason: collision with root package name */
    public final PendingIntent f28745c;

    /* renamed from: d, reason: collision with root package name */
    public final ConnectionResult f28746d;
    public static final Status RESULT_SUCCESS_CACHE = new Status(-1, null, null, null);
    public static final Status RESULT_SUCCESS = new Status(0, null, null, null);
    public static final Status RESULT_INTERRUPTED = new Status(14, null, null, null);
    public static final Status RESULT_INTERNAL_ERROR = new Status(8, null, null, null);
    public static final Status RESULT_TIMEOUT = new Status(15, null, null, null);
    public static final Status RESULT_CANCELED = new Status(16, null, null, null);
    public static final Status RESULT_API_NOT_CONNECTED = new Status(17, null, null, null);
    public static final Status RESULT_DEAD_CLIENT = new Status(18, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new r(0);

    public Status(int i10, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.f28743a = i10;
        this.f28744b = str;
        this.f28745c = pendingIntent;
        this.f28746d = connectionResult;
    }

    public final void R(Activity activity, int i10) {
        PendingIntent pendingIntent = this.f28745c;
        if (pendingIntent != null) {
            Bundle bundle = PlatformVersion.isAtLeastU() ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            Preconditions.checkNotNull(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i10, null, 0, 0, 0, bundle);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f28743a == status.f28743a && Objects.equal(this.f28744b, status.f28744b) && Objects.equal(this.f28745c, status.f28745c) && Objects.equal(this.f28746d, status.f28746d);
    }

    public final boolean f() {
        return this.f28743a <= 0;
    }

    @Override // Fb.k
    public final Status getStatus() {
        return this;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f28743a), this.f28744b, this.f28745c, this.f28746d);
    }

    public final String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        String str = this.f28744b;
        if (str == null) {
            str = CommonStatusCodes.a(this.f28743a);
        }
        stringHelper.add(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, str);
        stringHelper.add("resolution", this.f28745c);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f28743a);
        f.P0(parcel, 2, this.f28744b, false);
        f.O0(parcel, 3, this.f28745c, i10);
        f.O0(parcel, 4, this.f28746d, i10);
        f.W0(V0, parcel);
    }

    @Deprecated
    public Status(ConnectionResult connectionResult, String str, int i10) {
        this(i10, str, connectionResult.f28686c, connectionResult);
    }
}
