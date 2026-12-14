package com.google.android.gms.common;

import Fb.r;
import Rh.C;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.oppwa.mobile.connect.BuildConfig;

/* loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {
    public static final int SUCCESS = 0;
    public static final int UNKNOWN = -1;

    /* renamed from: a, reason: collision with root package name */
    public final int f28684a;

    /* renamed from: b, reason: collision with root package name */
    public final int f28685b;

    /* renamed from: c, reason: collision with root package name */
    public final PendingIntent f28686c;

    /* renamed from: d, reason: collision with root package name */
    public final String f28687d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f28688e;
    public static final ConnectionResult RESULT_SUCCESS = new ConnectionResult(0, null, null);
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new r(6);

    public ConnectionResult(int i10, int i11, PendingIntent pendingIntent, String str, Integer num) {
        this.f28684a = i10;
        this.f28685b = i11;
        this.f28686c = pendingIntent;
        this.f28687d = str;
        this.f28688e = num;
    }

    public static String R(int i10) {
        if (i10 == 99) {
            return "UNFINISHED";
        }
        if (i10 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i10) {
            case -1:
                return GrsBaseInfo.CountryCodeSource.UNKNOWN;
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i10) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        return "API_DISABLED_FOR_CONNECTION";
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        return "API_INSTALL_REQUIRED";
                    default:
                        return C.t(new StringBuilder(String.valueOf(i10).length() + 20), "UNKNOWN_ERROR_CODE(", i10, ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.f28685b == connectionResult.f28685b && Objects.equal(this.f28686c, connectionResult.f28686c) && Objects.equal(this.f28687d, connectionResult.f28687d) && Objects.equal(this.f28688e, connectionResult.f28688e);
    }

    public final boolean f() {
        return this.f28685b == 0;
    }

    public Integer getClientMethodKey() {
        return this.f28688e;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f28685b), this.f28686c, this.f28687d, this.f28688e);
    }

    public final String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, R(this.f28685b));
        stringHelper.add("resolution", this.f28686c);
        stringHelper.add("message", this.f28687d);
        stringHelper.add("clientMethodKey", this.f28688e);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f28684a);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f28685b);
        za.f.O0(parcel, 3, this.f28686c, i10);
        za.f.P0(parcel, 4, this.f28687d, false);
        Integer clientMethodKey = getClientMethodKey();
        if (clientMethodKey != null) {
            za.f.U0(parcel, 5, 4);
            parcel.writeInt(clientMethodKey.intValue());
        }
        za.f.W0(V0, parcel);
    }

    public ConnectionResult(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str, null);
    }

    public ConnectionResult(int i10, PendingIntent pendingIntent, String str, Integer num) {
        this(1, i10, pendingIntent, str, num);
    }
}
