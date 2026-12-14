package Fb;

import android.accounts.Account;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.I;
import com.facebook.AccessToken;
import com.facebook.FacebookRequestError;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzpl;
import com.google.android.gms.measurement.internal.zzr;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class r implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5111a;

    public /* synthetic */ r(int i10) {
        this.f5111a = i10;
    }

    public static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        int i11 = getServiceRequest.f29033a;
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(i11);
        int i12 = getServiceRequest.f29034b;
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(i12);
        int i13 = getServiceRequest.f29035c;
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(i13);
        za.f.P0(parcel, 4, getServiceRequest.f29036d, false);
        za.f.J0(parcel, 5, getServiceRequest.f29037e);
        za.f.S0(parcel, 6, getServiceRequest.f29038f, i10);
        za.f.F0(parcel, 7, getServiceRequest.f29039g, false);
        za.f.O0(parcel, 8, getServiceRequest.f29040h, i10);
        za.f.S0(parcel, 10, getServiceRequest.f29041i, i10);
        za.f.S0(parcel, 11, getServiceRequest.f29042j, i10);
        boolean z5 = getServiceRequest.f29043k;
        za.f.U0(parcel, 12, 4);
        parcel.writeInt(z5 ? 1 : 0);
        int i14 = getServiceRequest.f29044l;
        za.f.U0(parcel, 13, 4);
        parcel.writeInt(i14);
        boolean z6 = getServiceRequest.m;
        za.f.U0(parcel, 14, 4);
        parcel.writeInt(z6 ? 1 : 0);
        za.f.P0(parcel, 15, getServiceRequest.getAttributionTag(), false);
        za.f.W0(V0, parcel);
    }

    public static void b(zzbh zzbhVar, Parcel parcel, int i10) {
        String str = zzbhVar.f30821a;
        int V0 = za.f.V0(20293, parcel);
        za.f.P0(parcel, 2, str, false);
        za.f.O0(parcel, 3, zzbhVar.f30822b, i10);
        za.f.P0(parcel, 4, zzbhVar.f30823c, false);
        long j10 = zzbhVar.f30824d;
        za.f.U0(parcel, 5, 8);
        parcel.writeLong(j10);
        long j11 = zzbhVar.f30825e;
        za.f.U0(parcel, 6, 8);
        parcel.writeLong(j11);
        za.f.W0(V0, parcel);
    }

    public static void c(zzpl zzplVar, Parcel parcel) {
        int i10 = zzplVar.f30838a;
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(i10);
        za.f.P0(parcel, 2, zzplVar.f30839b, false);
        long j10 = zzplVar.f30840c;
        za.f.U0(parcel, 3, 8);
        parcel.writeLong(j10);
        za.f.N0(parcel, 4, zzplVar.f30841d);
        za.f.P0(parcel, 6, zzplVar.f30842e, false);
        za.f.P0(parcel, 7, zzplVar.f30843f, false);
        Double d7 = zzplVar.f30844g;
        if (d7 != null) {
            za.f.U0(parcel, 8, 8);
            parcel.writeDouble(d7.doubleValue());
        }
        za.f.W0(V0, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        switch (this.f5111a) {
            case 0:
                int V1 = I.V1(source);
                String str = null;
                ConnectionResult connectionResult = null;
                int i10 = 0;
                PendingIntent pendingIntent = null;
                while (source.dataPosition() < V1) {
                    int readInt = source.readInt();
                    char c2 = (char) readInt;
                    if (c2 == 1) {
                        i10 = I.C1(source, readInt);
                    } else if (c2 == 2) {
                        str = I.t0(source, readInt);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) I.q0(source, readInt, PendingIntent.CREATOR);
                    } else if (c2 != 4) {
                        I.K1(source, readInt);
                    } else {
                        connectionResult = (ConnectionResult) I.q0(source, readInt, ConnectionResult.CREATOR);
                    }
                }
                I.U0(source, V1);
                return new Status(i10, str, pendingIntent, connectionResult);
            case 1:
                int V12 = I.V1(source);
                ArrayList arrayList = null;
                int i11 = 0;
                while (source.dataPosition() < V12) {
                    int readInt2 = source.readInt();
                    char c4 = (char) readInt2;
                    if (c4 == 1) {
                        i11 = I.C1(source, readInt2);
                    } else if (c4 != 2) {
                        I.K1(source, readInt2);
                    } else {
                        arrayList = I.x0(source, readInt2, MethodInvocation.CREATOR);
                    }
                }
                I.U0(source, V12);
                return new TelemetryData(i11, arrayList);
            case 2:
                int V13 = I.V1(source);
                int i12 = -1;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                String str2 = null;
                String str3 = null;
                long j10 = 0;
                long j11 = 0;
                while (source.dataPosition() < V13) {
                    int readInt3 = source.readInt();
                    switch ((char) readInt3) {
                        case 1:
                            i13 = I.C1(source, readInt3);
                            break;
                        case 2:
                            i14 = I.C1(source, readInt3);
                            break;
                        case 3:
                            i15 = I.C1(source, readInt3);
                            break;
                        case 4:
                            j10 = I.D1(source, readInt3);
                            break;
                        case 5:
                            j11 = I.D1(source, readInt3);
                            break;
                        case 6:
                            str2 = I.t0(source, readInt3);
                            break;
                        case 7:
                            str3 = I.t0(source, readInt3);
                            break;
                        case '\b':
                            i16 = I.C1(source, readInt3);
                            break;
                        case '\t':
                            i12 = I.C1(source, readInt3);
                            break;
                        default:
                            I.K1(source, readInt3);
                            break;
                    }
                }
                I.U0(source, V13);
                return new MethodInvocation(i13, i14, i15, j10, j11, str2, str3, i16, i12);
            case 3:
                int V14 = I.V1(source);
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                boolean z5 = false;
                boolean z6 = false;
                while (source.dataPosition() < V14) {
                    int readInt4 = source.readInt();
                    char c10 = (char) readInt4;
                    if (c10 == 1) {
                        i17 = I.C1(source, readInt4);
                    } else if (c10 == 2) {
                        z5 = I.w1(source, readInt4);
                    } else if (c10 == 3) {
                        z6 = I.w1(source, readInt4);
                    } else if (c10 == 4) {
                        i18 = I.C1(source, readInt4);
                    } else if (c10 != 5) {
                        I.K1(source, readInt4);
                    } else {
                        i19 = I.C1(source, readInt4);
                    }
                }
                I.U0(source, V14);
                return new RootTelemetryConfiguration(i17, i18, i19, z5, z6);
            case 4:
                int V15 = I.V1(source);
                Bundle bundle = null;
                ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
                int i20 = 0;
                Feature[] featureArr = null;
                while (source.dataPosition() < V15) {
                    int readInt5 = source.readInt();
                    char c11 = (char) readInt5;
                    if (c11 == 1) {
                        bundle = I.c0(source, readInt5);
                    } else if (c11 == 2) {
                        featureArr = (Feature[]) I.w0(source, readInt5, Feature.CREATOR);
                    } else if (c11 == 3) {
                        i20 = I.C1(source, readInt5);
                    } else if (c11 != 4) {
                        I.K1(source, readInt5);
                    } else {
                        connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) I.q0(source, readInt5, ConnectionTelemetryConfiguration.CREATOR);
                    }
                }
                I.U0(source, V15);
                zzj zzjVar = new zzj();
                zzjVar.f29114a = bundle;
                zzjVar.f29115b = featureArr;
                zzjVar.f29116c = i20;
                zzjVar.f29117d = connectionTelemetryConfiguration;
                return zzjVar;
            case 5:
                int V16 = I.V1(source);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = GetServiceRequest.f29031o;
                String str4 = null;
                IBinder iBinder = null;
                Account account = null;
                String str5 = null;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                boolean z10 = false;
                int i24 = 0;
                boolean z11 = false;
                Feature[] featureArr2 = GetServiceRequest.f29032p;
                Feature[] featureArr3 = featureArr2;
                while (source.dataPosition() < V16) {
                    int readInt6 = source.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            i21 = I.C1(source, readInt6);
                            break;
                        case 2:
                            i22 = I.C1(source, readInt6);
                            break;
                        case 3:
                            i23 = I.C1(source, readInt6);
                            break;
                        case 4:
                            str4 = I.t0(source, readInt6);
                            break;
                        case 5:
                            iBinder = I.B1(source, readInt6);
                            break;
                        case 6:
                            scopeArr = (Scope[]) I.w0(source, readInt6, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = I.c0(source, readInt6);
                            break;
                        case '\b':
                            account = (Account) I.q0(source, readInt6, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            I.K1(source, readInt6);
                            break;
                        case '\n':
                            featureArr2 = (Feature[]) I.w0(source, readInt6, Feature.CREATOR);
                            break;
                        case 11:
                            featureArr3 = (Feature[]) I.w0(source, readInt6, Feature.CREATOR);
                            break;
                        case '\f':
                            z10 = I.w1(source, readInt6);
                            break;
                        case '\r':
                            i24 = I.C1(source, readInt6);
                            break;
                        case 14:
                            z11 = I.w1(source, readInt6);
                            break;
                        case 15:
                            str5 = I.t0(source, readInt6);
                            break;
                    }
                }
                I.U0(source, V16);
                return new GetServiceRequest(i21, i22, i23, str4, iBinder, scopeArr, bundle2, account, featureArr2, featureArr3, z10, i24, z11, str5);
            case 6:
                int V17 = I.V1(source);
                PendingIntent pendingIntent2 = null;
                String str6 = null;
                Integer num = null;
                int i25 = 0;
                int i26 = 0;
                while (source.dataPosition() < V17) {
                    int readInt7 = source.readInt();
                    char c12 = (char) readInt7;
                    if (c12 == 1) {
                        i25 = I.C1(source, readInt7);
                    } else if (c12 == 2) {
                        i26 = I.C1(source, readInt7);
                    } else if (c12 == 3) {
                        pendingIntent2 = (PendingIntent) I.q0(source, readInt7, PendingIntent.CREATOR);
                    } else if (c12 == 4) {
                        str6 = I.t0(source, readInt7);
                    } else if (c12 != 5) {
                        I.K1(source, readInt7);
                    } else {
                        int F12 = I.F1(source, readInt7);
                        if (F12 == 0) {
                            num = null;
                        } else {
                            I.Z1(source, F12, 4);
                            num = Integer.valueOf(source.readInt());
                        }
                    }
                }
                I.U0(source, V17);
                return new ConnectionResult(i25, i26, pendingIntent2, str6, num);
            case 7:
                int V18 = I.V1(source);
                int i27 = 0;
                boolean z12 = false;
                long j12 = -1;
                String str7 = null;
                while (source.dataPosition() < V18) {
                    int readInt8 = source.readInt();
                    char c13 = (char) readInt8;
                    if (c13 == 1) {
                        str7 = I.t0(source, readInt8);
                    } else if (c13 == 2) {
                        i27 = I.C1(source, readInt8);
                    } else if (c13 == 3) {
                        j12 = I.D1(source, readInt8);
                    } else if (c13 != 4) {
                        I.K1(source, readInt8);
                    } else {
                        z12 = I.w1(source, readInt8);
                    }
                }
                I.U0(source, V18);
                return new Feature(str7, i27, j12, z12);
            case 8:
                int V19 = I.V1(source);
                Bundle bundle3 = null;
                while (source.dataPosition() < V19) {
                    int readInt9 = source.readInt();
                    if (((char) readInt9) != 2) {
                        I.K1(source, readInt9);
                    } else {
                        bundle3 = I.c0(source, readInt9);
                    }
                }
                I.U0(source, V19);
                return new zzbf(bundle3);
            case 9:
                int V110 = I.V1(source);
                long j13 = 0;
                long j14 = 0;
                String str8 = null;
                zzbf zzbfVar = null;
                String str9 = null;
                while (source.dataPosition() < V110) {
                    int readInt10 = source.readInt();
                    char c14 = (char) readInt10;
                    if (c14 == 2) {
                        str8 = I.t0(source, readInt10);
                    } else if (c14 == 3) {
                        zzbfVar = (zzbf) I.q0(source, readInt10, zzbf.CREATOR);
                    } else if (c14 == 4) {
                        str9 = I.t0(source, readInt10);
                    } else if (c14 == 5) {
                        j13 = I.D1(source, readInt10);
                    } else if (c14 != 6) {
                        I.K1(source, readInt10);
                    } else {
                        j14 = I.D1(source, readInt10);
                    }
                }
                I.U0(source, V110);
                return new zzbh(str8, zzbfVar, str9, j13, j14);
            case 10:
                int V111 = I.V1(source);
                String str10 = null;
                Long l10 = null;
                Float f6 = null;
                String str11 = null;
                String str12 = null;
                Double d7 = null;
                long j15 = 0;
                int i28 = 0;
                while (source.dataPosition() < V111) {
                    int readInt11 = source.readInt();
                    switch ((char) readInt11) {
                        case 1:
                            i28 = I.C1(source, readInt11);
                            break;
                        case 2:
                            str10 = I.t0(source, readInt11);
                            break;
                        case 3:
                            j15 = I.D1(source, readInt11);
                            break;
                        case 4:
                            l10 = I.E1(source, readInt11);
                            break;
                        case 5:
                            f6 = I.A1(source, readInt11);
                            break;
                        case 6:
                            str11 = I.t0(source, readInt11);
                            break;
                        case 7:
                            str12 = I.t0(source, readInt11);
                            break;
                        case '\b':
                            int F13 = I.F1(source, readInt11);
                            if (F13 != 0) {
                                I.Z1(source, F13, 8);
                                d7 = Double.valueOf(source.readDouble());
                                break;
                            } else {
                                d7 = null;
                                break;
                            }
                        default:
                            I.K1(source, readInt11);
                            break;
                    }
                }
                I.U0(source, V111);
                return new zzpl(i28, str10, j15, l10, f6, str11, str12, d7);
            case 11:
                int V112 = I.V1(source);
                long j16 = 0;
                long j17 = 0;
                long j18 = 0;
                long j19 = 0;
                long j20 = 0;
                long j21 = 0;
                long j22 = 0;
                long j23 = 0;
                boolean z13 = false;
                int i29 = 0;
                boolean z14 = false;
                boolean z15 = false;
                int i30 = 0;
                int i31 = 0;
                String str13 = "";
                String str14 = str13;
                String str15 = str14;
                String str16 = str15;
                String str17 = null;
                String str18 = null;
                String str19 = null;
                String str20 = null;
                String str21 = null;
                String str22 = null;
                Boolean bool = null;
                ArrayList arrayList2 = null;
                String str23 = null;
                String str24 = null;
                int i32 = 100;
                boolean z16 = true;
                boolean z17 = true;
                long j24 = -2147483648L;
                while (source.dataPosition() < V112) {
                    int readInt12 = source.readInt();
                    switch ((char) readInt12) {
                        case 2:
                            str17 = I.t0(source, readInt12);
                            break;
                        case 3:
                            str18 = I.t0(source, readInt12);
                            break;
                        case 4:
                            str19 = I.t0(source, readInt12);
                            break;
                        case 5:
                            str20 = I.t0(source, readInt12);
                            break;
                        case 6:
                            j16 = I.D1(source, readInt12);
                            break;
                        case 7:
                            j17 = I.D1(source, readInt12);
                            break;
                        case '\b':
                            str21 = I.t0(source, readInt12);
                            break;
                        case '\t':
                            z16 = I.w1(source, readInt12);
                            break;
                        case '\n':
                            z13 = I.w1(source, readInt12);
                            break;
                        case 11:
                            j24 = I.D1(source, readInt12);
                            break;
                        case '\f':
                            str22 = I.t0(source, readInt12);
                            break;
                        case '\r':
                        case 17:
                        case 19:
                        case 20:
                        case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                        default:
                            I.K1(source, readInt12);
                            break;
                        case 14:
                            j18 = I.D1(source, readInt12);
                            break;
                        case 15:
                            i29 = I.C1(source, readInt12);
                            break;
                        case 16:
                            z17 = I.w1(source, readInt12);
                            break;
                        case 18:
                            z14 = I.w1(source, readInt12);
                            break;
                        case 21:
                            int F14 = I.F1(source, readInt12);
                            if (F14 != 0) {
                                I.Z1(source, F14, 4);
                                bool = Boolean.valueOf(source.readInt() != 0);
                                break;
                            } else {
                                bool = null;
                                break;
                            }
                        case 22:
                            j19 = I.D1(source, readInt12);
                            break;
                        case 23:
                            arrayList2 = I.v0(source, readInt12);
                            break;
                        case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                            str13 = I.t0(source, readInt12);
                            break;
                        case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                            str14 = I.t0(source, readInt12);
                            break;
                        case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                            str23 = I.t0(source, readInt12);
                            break;
                        case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                            z15 = I.w1(source, readInt12);
                            break;
                        case AvailableCode.HMS_IS_SPOOF /* 29 */:
                            j20 = I.D1(source, readInt12);
                            break;
                        case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                            i32 = I.C1(source, readInt12);
                            break;
                        case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                            str15 = I.t0(source, readInt12);
                            break;
                        case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                            i30 = I.C1(source, readInt12);
                            break;
                        case '\"':
                            j21 = I.D1(source, readInt12);
                            break;
                        case '#':
                            str24 = I.t0(source, readInt12);
                            break;
                        case '$':
                            str16 = I.t0(source, readInt12);
                            break;
                        case '%':
                            j22 = I.D1(source, readInt12);
                            break;
                        case '&':
                            i31 = I.C1(source, readInt12);
                            break;
                        case '\'':
                            j23 = I.D1(source, readInt12);
                            break;
                    }
                }
                I.U0(source, V112);
                return new zzr(str17, str18, str19, str20, j16, j17, str21, z16, z13, j24, str22, j18, i29, z17, z14, bool, j19, arrayList2, str13, str14, str23, z15, j20, i32, str15, i30, j21, str24, str16, j22, i31, j23);
            case 12:
                Intrinsics.d(source, "source");
                return new AccessToken(source);
            default:
                Intrinsics.d(source, "parcel");
                return new FacebookRequestError(source.readInt(), source.readInt(), source.readInt(), source.readString(), source.readString(), source.readString(), source.readString(), null, null, false);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f5111a) {
            case 0:
                return new Status[i10];
            case 1:
                return new TelemetryData[i10];
            case 2:
                return new MethodInvocation[i10];
            case 3:
                return new RootTelemetryConfiguration[i10];
            case 4:
                return new zzj[i10];
            case 5:
                return new GetServiceRequest[i10];
            case 6:
                return new ConnectionResult[i10];
            case 7:
                return new Feature[i10];
            case 8:
                return new zzbf[i10];
            case 9:
                return new zzbh[i10];
            case 10:
                return new zzpl[i10];
            case 11:
                return new zzr[i10];
            case 12:
                return new AccessToken[i10];
            default:
                return new FacebookRequestError[i10];
        }
    }
}
