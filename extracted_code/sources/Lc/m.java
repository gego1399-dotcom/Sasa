package lc;

import android.accounts.Account;
import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.exoplayer.offline.DownloadRequest;
import androidx.room.I;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zaaa;
import com.google.android.gms.common.internal.zab;
import com.google.android.gms.common.internal.zay;
import com.google.android.gms.common.internal.zzai;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import com.google.android.gms.common.server.FavaDiagnosticsEntity;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.converter.zac;
import com.google.android.gms.common.server.response.SafeParcelResponse;
import com.google.android.gms.common.server.response.zal;
import com.google.android.gms.common.server.response.zam;
import com.google.android.gms.common.server.response.zan;
import com.google.android.gms.common.stats.WakeLockEvent;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.PolygonOptions;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class m implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51379a;

    public /* synthetic */ m(int i10) {
        this.f51379a = i10;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f51379a) {
            case 0:
                int V1 = I.V1(parcel);
                ArrayList arrayList = new ArrayList();
                float f6 = BitmapDescriptorFactory.HUE_RED;
                ArrayList arrayList2 = null;
                int i10 = 0;
                int i11 = 0;
                boolean z5 = false;
                boolean z6 = false;
                boolean z10 = false;
                int i12 = 0;
                float f10 = 0.0f;
                ArrayList arrayList3 = null;
                while (parcel.dataPosition() < V1) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            arrayList3 = I.x0(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            ClassLoader classLoader = m.class.getClassLoader();
                            int F12 = I.F1(parcel, readInt);
                            int dataPosition = parcel.dataPosition();
                            if (F12 != 0) {
                                parcel.readList(arrayList, classLoader);
                                parcel.setDataPosition(dataPosition + F12);
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            f6 = I.z1(parcel, readInt);
                            break;
                        case 5:
                            i10 = I.C1(parcel, readInt);
                            break;
                        case 6:
                            i11 = I.C1(parcel, readInt);
                            break;
                        case 7:
                            f10 = I.z1(parcel, readInt);
                            break;
                        case '\b':
                            z5 = I.w1(parcel, readInt);
                            break;
                        case '\t':
                            z6 = I.w1(parcel, readInt);
                            break;
                        case '\n':
                            z10 = I.w1(parcel, readInt);
                            break;
                        case 11:
                            i12 = I.C1(parcel, readInt);
                            break;
                        case '\f':
                            arrayList2 = I.x0(parcel, readInt, PatternItem.CREATOR);
                            break;
                        default:
                            I.K1(parcel, readInt);
                            break;
                    }
                }
                I.U0(parcel, V1);
                return new PolygonOptions(arrayList3, arrayList, f6, i10, i11, f10, z5, z6, z10, i12, arrayList2);
            case 1:
                return new ParcelImpl(parcel);
            case 2:
                int V12 = I.V1(parcel);
                int i13 = 0;
                while (parcel.dataPosition() < V12) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        I.K1(parcel, readInt2);
                    } else {
                        i13 = I.C1(parcel, readInt2);
                    }
                }
                I.U0(parcel, V12);
                return new GetPhoneNumberHintIntentRequest(i13);
            case 3:
                int V13 = I.V1(parcel);
                String str = null;
                byte[] bArr = null;
                Bundle bundle = null;
                long j10 = 0;
                int i14 = 0;
                int i15 = 0;
                while (parcel.dataPosition() < V13) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        str = I.t0(parcel, readInt3);
                    } else if (c2 == 2) {
                        i15 = I.C1(parcel, readInt3);
                    } else if (c2 == 3) {
                        j10 = I.D1(parcel, readInt3);
                    } else if (c2 == 4) {
                        bArr = I.d0(parcel, readInt3);
                    } else if (c2 == 5) {
                        bundle = I.c0(parcel, readInt3);
                    } else if (c2 != 1000) {
                        I.K1(parcel, readInt3);
                    } else {
                        i14 = I.C1(parcel, readInt3);
                    }
                }
                I.U0(parcel, V13);
                return new ProxyRequest(i14, str, i15, j10, bArr, bundle);
            case 4:
                int V14 = I.V1(parcel);
                PendingIntent pendingIntent = null;
                Bundle bundle2 = null;
                byte[] bArr2 = null;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < V14) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 1) {
                        i17 = I.C1(parcel, readInt4);
                    } else if (c4 == 2) {
                        pendingIntent = (PendingIntent) I.q0(parcel, readInt4, PendingIntent.CREATOR);
                    } else if (c4 == 3) {
                        i18 = I.C1(parcel, readInt4);
                    } else if (c4 == 4) {
                        bundle2 = I.c0(parcel, readInt4);
                    } else if (c4 == 5) {
                        bArr2 = I.d0(parcel, readInt4);
                    } else if (c4 != 1000) {
                        I.K1(parcel, readInt4);
                    } else {
                        i16 = I.C1(parcel, readInt4);
                    }
                }
                I.U0(parcel, V14);
                return new ProxyResponse(i16, i17, pendingIntent, i18, bundle2, bArr2);
            case 5:
                int V15 = I.V1(parcel);
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                Uri uri = null;
                String str6 = null;
                String str7 = null;
                ArrayList arrayList4 = null;
                String str8 = null;
                String str9 = null;
                long j11 = 0;
                while (parcel.dataPosition() < V15) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 2:
                            str2 = I.t0(parcel, readInt5);
                            break;
                        case 3:
                            str3 = I.t0(parcel, readInt5);
                            break;
                        case 4:
                            str4 = I.t0(parcel, readInt5);
                            break;
                        case 5:
                            str5 = I.t0(parcel, readInt5);
                            break;
                        case 6:
                            uri = (Uri) I.q0(parcel, readInt5, Uri.CREATOR);
                            break;
                        case 7:
                            str6 = I.t0(parcel, readInt5);
                            break;
                        case '\b':
                            j11 = I.D1(parcel, readInt5);
                            break;
                        case '\t':
                            str7 = I.t0(parcel, readInt5);
                            break;
                        case '\n':
                            arrayList4 = I.x0(parcel, readInt5, Scope.CREATOR);
                            break;
                        case 11:
                            str8 = I.t0(parcel, readInt5);
                            break;
                        case '\f':
                            str9 = I.t0(parcel, readInt5);
                            break;
                        default:
                            I.K1(parcel, readInt5);
                            break;
                    }
                }
                I.U0(parcel, V15);
                return new GoogleSignInAccount(str2, str3, str4, str5, uri, str6, j11, str7, arrayList4, str8, str9);
            case 6:
                int V16 = I.V1(parcel);
                ArrayList arrayList5 = null;
                ArrayList arrayList6 = null;
                Account account = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                int i19 = 0;
                boolean z11 = false;
                boolean z12 = false;
                boolean z13 = false;
                while (parcel.dataPosition() < V16) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            i19 = I.C1(parcel, readInt6);
                            break;
                        case 2:
                            arrayList6 = I.x0(parcel, readInt6, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) I.q0(parcel, readInt6, Account.CREATOR);
                            break;
                        case 4:
                            z11 = I.w1(parcel, readInt6);
                            break;
                        case 5:
                            z12 = I.w1(parcel, readInt6);
                            break;
                        case 6:
                            z13 = I.w1(parcel, readInt6);
                            break;
                        case 7:
                            str10 = I.t0(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = I.t0(parcel, readInt6);
                            break;
                        case '\t':
                            arrayList5 = I.x0(parcel, readInt6, GoogleSignInOptionsExtensionParcelable.CREATOR);
                            break;
                        case '\n':
                            str12 = I.t0(parcel, readInt6);
                            break;
                        default:
                            I.K1(parcel, readInt6);
                            break;
                    }
                }
                I.U0(parcel, V16);
                return new GoogleSignInOptions(i19, arrayList6, account, z11, z12, z13, str10, str11, GoogleSignInOptions.R(arrayList5), str12);
            case 7:
                int V17 = I.V1(parcel);
                String str13 = "";
                GoogleSignInAccount googleSignInAccount = null;
                String str14 = "";
                while (parcel.dataPosition() < V17) {
                    int readInt7 = parcel.readInt();
                    char c10 = (char) readInt7;
                    if (c10 == 4) {
                        str13 = I.t0(parcel, readInt7);
                    } else if (c10 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) I.q0(parcel, readInt7, GoogleSignInAccount.CREATOR);
                    } else if (c10 != '\b') {
                        I.K1(parcel, readInt7);
                    } else {
                        str14 = I.t0(parcel, readInt7);
                    }
                }
                I.U0(parcel, V17);
                return new SignInAccount(str13, googleSignInAccount, str14);
            case 8:
                int V18 = I.V1(parcel);
                int i20 = 0;
                int i21 = 0;
                Uri uri2 = null;
                int i22 = 0;
                while (parcel.dataPosition() < V18) {
                    int readInt8 = parcel.readInt();
                    char c11 = (char) readInt8;
                    if (c11 == 1) {
                        i20 = I.C1(parcel, readInt8);
                    } else if (c11 == 2) {
                        uri2 = (Uri) I.q0(parcel, readInt8, Uri.CREATOR);
                    } else if (c11 == 3) {
                        i22 = I.C1(parcel, readInt8);
                    } else if (c11 != 4) {
                        I.K1(parcel, readInt8);
                    } else {
                        i21 = I.C1(parcel, readInt8);
                    }
                }
                I.U0(parcel, V18);
                return new WebImage(i20, uri2, i22, i21);
            case 9:
                int V19 = I.V1(parcel);
                String str15 = null;
                int i23 = 0;
                while (parcel.dataPosition() < V19) {
                    int readInt9 = parcel.readInt();
                    char c12 = (char) readInt9;
                    if (c12 == 1) {
                        i23 = I.C1(parcel, readInt9);
                    } else if (c12 != 2) {
                        I.K1(parcel, readInt9);
                    } else {
                        str15 = I.t0(parcel, readInt9);
                    }
                }
                I.U0(parcel, V19);
                return new ClientIdentity(i23, str15);
            case 10:
                int V110 = I.V1(parcel);
                int i24 = 0;
                boolean z14 = false;
                boolean z15 = false;
                IBinder iBinder = null;
                ConnectionResult connectionResult = null;
                while (parcel.dataPosition() < V110) {
                    int readInt10 = parcel.readInt();
                    char c13 = (char) readInt10;
                    if (c13 == 1) {
                        i24 = I.C1(parcel, readInt10);
                    } else if (c13 == 2) {
                        iBinder = I.B1(parcel, readInt10);
                    } else if (c13 == 3) {
                        connectionResult = (ConnectionResult) I.q0(parcel, readInt10, ConnectionResult.CREATOR);
                    } else if (c13 == 4) {
                        z14 = I.w1(parcel, readInt10);
                    } else if (c13 != 5) {
                        I.K1(parcel, readInt10);
                    } else {
                        z15 = I.w1(parcel, readInt10);
                    }
                }
                I.U0(parcel, V110);
                return new zaaa(i24, iBinder, connectionResult, z14, z15);
            case 11:
                int V111 = I.V1(parcel);
                int i25 = 0;
                int i26 = 0;
                boolean z16 = false;
                long j12 = 0;
                String str16 = null;
                while (parcel.dataPosition() < V111) {
                    int readInt11 = parcel.readInt();
                    char c14 = (char) readInt11;
                    if (c14 == 1) {
                        i25 = I.C1(parcel, readInt11);
                    } else if (c14 == 2) {
                        str16 = I.t0(parcel, readInt11);
                    } else if (c14 == 3) {
                        j12 = I.D1(parcel, readInt11);
                    } else if (c14 == 4) {
                        i26 = I.C1(parcel, readInt11);
                    } else if (c14 != 5) {
                        I.K1(parcel, readInt11);
                    } else {
                        z16 = I.w1(parcel, readInt11);
                    }
                }
                I.U0(parcel, V111);
                return new zab(i25, i26, j12, str16, z16);
            case 12:
                int V112 = I.V1(parcel);
                Account account2 = null;
                int i27 = 0;
                int i28 = 0;
                GoogleSignInAccount googleSignInAccount2 = null;
                while (parcel.dataPosition() < V112) {
                    int readInt12 = parcel.readInt();
                    char c15 = (char) readInt12;
                    if (c15 == 1) {
                        i27 = I.C1(parcel, readInt12);
                    } else if (c15 == 2) {
                        account2 = (Account) I.q0(parcel, readInt12, Account.CREATOR);
                    } else if (c15 == 3) {
                        i28 = I.C1(parcel, readInt12);
                    } else if (c15 != 4) {
                        I.K1(parcel, readInt12);
                    } else {
                        googleSignInAccount2 = (GoogleSignInAccount) I.q0(parcel, readInt12, GoogleSignInAccount.CREATOR);
                    }
                }
                I.U0(parcel, V112);
                return new zay(i27, account2, i28, googleSignInAccount2);
            case 13:
                int V113 = I.V1(parcel);
                int i29 = 0;
                while (parcel.dataPosition() < V113) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 1) {
                        I.K1(parcel, readInt13);
                    } else {
                        i29 = I.C1(parcel, readInt13);
                    }
                }
                I.U0(parcel, V113);
                return new zzai(i29);
            case 14:
                return new BinderWrapper(parcel);
            case 15:
                int V114 = I.V1(parcel);
                RootTelemetryConfiguration rootTelemetryConfiguration = null;
                int[] iArr = null;
                int[] iArr2 = null;
                boolean z17 = false;
                boolean z18 = false;
                int i30 = 0;
                while (parcel.dataPosition() < V114) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 1:
                            rootTelemetryConfiguration = (RootTelemetryConfiguration) I.q0(parcel, readInt14, RootTelemetryConfiguration.CREATOR);
                            break;
                        case 2:
                            z17 = I.w1(parcel, readInt14);
                            break;
                        case 3:
                            z18 = I.w1(parcel, readInt14);
                            break;
                        case 4:
                            iArr = I.m0(parcel, readInt14);
                            break;
                        case 5:
                            i30 = I.C1(parcel, readInt14);
                            break;
                        case 6:
                            iArr2 = I.m0(parcel, readInt14);
                            break;
                        default:
                            I.K1(parcel, readInt14);
                            break;
                    }
                }
                I.U0(parcel, V114);
                return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, z17, z18, iArr, i30, iArr2);
            case 16:
                int V115 = I.V1(parcel);
                boolean z19 = false;
                int i31 = 0;
                while (parcel.dataPosition() < V115) {
                    int readInt15 = parcel.readInt();
                    char c16 = (char) readInt15;
                    if (c16 == 1) {
                        z19 = I.w1(parcel, readInt15);
                    } else if (c16 != 2) {
                        I.K1(parcel, readInt15);
                    } else {
                        i31 = I.C1(parcel, readInt15);
                    }
                }
                I.U0(parcel, V115);
                return new ModuleAvailabilityResponse(z19, i31);
            case 17:
                int V116 = I.V1(parcel);
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < V116) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        I.K1(parcel, readInt16);
                    } else {
                        pendingIntent2 = (PendingIntent) I.q0(parcel, readInt16, PendingIntent.CREATOR);
                    }
                }
                I.U0(parcel, V116);
                return new ModuleInstallIntentResponse(pendingIntent2);
            case 18:
                int V117 = I.V1(parcel);
                int i32 = 0;
                boolean z20 = false;
                while (parcel.dataPosition() < V117) {
                    int readInt17 = parcel.readInt();
                    char c17 = (char) readInt17;
                    if (c17 == 1) {
                        i32 = I.C1(parcel, readInt17);
                    } else if (c17 != 2) {
                        I.K1(parcel, readInt17);
                    } else {
                        z20 = I.w1(parcel, readInt17);
                    }
                }
                I.U0(parcel, V117);
                return new ModuleInstallResponse(i32, z20);
            case 19:
                int V118 = I.V1(parcel);
                int i33 = 0;
                int i34 = 0;
                int i35 = 0;
                Long l10 = null;
                Long l11 = null;
                while (parcel.dataPosition() < V118) {
                    int readInt18 = parcel.readInt();
                    char c18 = (char) readInt18;
                    if (c18 == 1) {
                        i33 = I.C1(parcel, readInt18);
                    } else if (c18 == 2) {
                        i34 = I.C1(parcel, readInt18);
                    } else if (c18 == 3) {
                        l10 = I.E1(parcel, readInt18);
                    } else if (c18 == 4) {
                        l11 = I.E1(parcel, readInt18);
                    } else if (c18 != 5) {
                        I.K1(parcel, readInt18);
                    } else {
                        i35 = I.C1(parcel, readInt18);
                    }
                }
                I.U0(parcel, V118);
                return new ModuleInstallStatusUpdate(i33, i34, l10, l11, i35);
            case 20:
                int V119 = I.V1(parcel);
                ArrayList arrayList7 = null;
                String str17 = null;
                boolean z21 = false;
                String str18 = null;
                while (parcel.dataPosition() < V119) {
                    int readInt19 = parcel.readInt();
                    char c19 = (char) readInt19;
                    if (c19 == 1) {
                        arrayList7 = I.x0(parcel, readInt19, Feature.CREATOR);
                    } else if (c19 == 2) {
                        z21 = I.w1(parcel, readInt19);
                    } else if (c19 == 3) {
                        str18 = I.t0(parcel, readInt19);
                    } else if (c19 != 4) {
                        I.K1(parcel, readInt19);
                    } else {
                        str17 = I.t0(parcel, readInt19);
                    }
                }
                I.U0(parcel, V119);
                return new ApiFeatureRequest(arrayList7, z21, str18, str17);
            case 21:
                int V120 = I.V1(parcel);
                int i36 = 0;
                String str19 = null;
                int i37 = 0;
                while (parcel.dataPosition() < V120) {
                    int readInt20 = parcel.readInt();
                    char c20 = (char) readInt20;
                    if (c20 == 1) {
                        i36 = I.C1(parcel, readInt20);
                    } else if (c20 == 2) {
                        str19 = I.t0(parcel, readInt20);
                    } else if (c20 != 3) {
                        I.K1(parcel, readInt20);
                    } else {
                        i37 = I.C1(parcel, readInt20);
                    }
                }
                I.U0(parcel, V120);
                return new FavaDiagnosticsEntity(i36, i37, str19);
            case 22:
                int V121 = I.V1(parcel);
                StringToIntConverter stringToIntConverter = null;
                int i38 = 0;
                while (parcel.dataPosition() < V121) {
                    int readInt21 = parcel.readInt();
                    char c21 = (char) readInt21;
                    if (c21 == 1) {
                        i38 = I.C1(parcel, readInt21);
                    } else if (c21 != 2) {
                        I.K1(parcel, readInt21);
                    } else {
                        stringToIntConverter = (StringToIntConverter) I.q0(parcel, readInt21, StringToIntConverter.CREATOR);
                    }
                }
                I.U0(parcel, V121);
                return new zaa(i38, stringToIntConverter);
            case 23:
                int V122 = I.V1(parcel);
                ArrayList arrayList8 = null;
                int i39 = 0;
                while (parcel.dataPosition() < V122) {
                    int readInt22 = parcel.readInt();
                    char c22 = (char) readInt22;
                    if (c22 == 1) {
                        i39 = I.C1(parcel, readInt22);
                    } else if (c22 != 2) {
                        I.K1(parcel, readInt22);
                    } else {
                        arrayList8 = I.x0(parcel, readInt22, zac.CREATOR);
                    }
                }
                I.U0(parcel, V122);
                return new StringToIntConverter(i39, arrayList8);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                int V123 = I.V1(parcel);
                int i40 = 0;
                String str20 = null;
                int i41 = 0;
                while (parcel.dataPosition() < V123) {
                    int readInt23 = parcel.readInt();
                    char c23 = (char) readInt23;
                    if (c23 == 1) {
                        i40 = I.C1(parcel, readInt23);
                    } else if (c23 == 2) {
                        str20 = I.t0(parcel, readInt23);
                    } else if (c23 != 3) {
                        I.K1(parcel, readInt23);
                    } else {
                        i41 = I.C1(parcel, readInt23);
                    }
                }
                I.U0(parcel, V123);
                return new zac(i40, i41, str20);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                int V124 = I.V1(parcel);
                ArrayList arrayList9 = null;
                int i42 = 0;
                String str21 = null;
                while (parcel.dataPosition() < V124) {
                    int readInt24 = parcel.readInt();
                    char c24 = (char) readInt24;
                    if (c24 == 1) {
                        i42 = I.C1(parcel, readInt24);
                    } else if (c24 == 2) {
                        arrayList9 = I.x0(parcel, readInt24, zal.CREATOR);
                    } else if (c24 != 3) {
                        I.K1(parcel, readInt24);
                    } else {
                        str21 = I.t0(parcel, readInt24);
                    }
                }
                I.U0(parcel, V124);
                return new zan(i42, str21, arrayList9);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                int V125 = I.V1(parcel);
                String str22 = null;
                int i43 = 0;
                ArrayList arrayList10 = null;
                while (parcel.dataPosition() < V125) {
                    int readInt25 = parcel.readInt();
                    char c25 = (char) readInt25;
                    if (c25 == 1) {
                        i43 = I.C1(parcel, readInt25);
                    } else if (c25 == 2) {
                        str22 = I.t0(parcel, readInt25);
                    } else if (c25 != 3) {
                        I.K1(parcel, readInt25);
                    } else {
                        arrayList10 = I.x0(parcel, readInt25, zam.CREATOR);
                    }
                }
                I.U0(parcel, V125);
                return new zal(i43, str22, arrayList10);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                int V126 = I.V1(parcel);
                int i44 = 0;
                Parcel parcel2 = null;
                zan zanVar = null;
                while (parcel.dataPosition() < V126) {
                    int readInt26 = parcel.readInt();
                    char c26 = (char) readInt26;
                    if (c26 == 1) {
                        i44 = I.C1(parcel, readInt26);
                    } else if (c26 == 2) {
                        int F13 = I.F1(parcel, readInt26);
                        int dataPosition2 = parcel.dataPosition();
                        if (F13 == 0) {
                            parcel2 = null;
                        } else {
                            Parcel obtain = Parcel.obtain();
                            obtain.appendFrom(parcel, dataPosition2, F13);
                            parcel.setDataPosition(dataPosition2 + F13);
                            parcel2 = obtain;
                        }
                    } else if (c26 != 3) {
                        I.K1(parcel, readInt26);
                    } else {
                        zanVar = (zan) I.q0(parcel, readInt26, zan.CREATOR);
                    }
                }
                I.U0(parcel, V126);
                return new SafeParcelResponse(i44, parcel2, zanVar);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                int V127 = I.V1(parcel);
                int i45 = 0;
                int i46 = 0;
                int i47 = 0;
                int i48 = 0;
                boolean z22 = false;
                String str23 = null;
                ArrayList arrayList11 = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                long j13 = 0;
                long j14 = 0;
                long j15 = 0;
                float f11 = 0.0f;
                while (parcel.dataPosition() < V127) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 1:
                            i45 = I.C1(parcel, readInt27);
                            break;
                        case 2:
                            j13 = I.D1(parcel, readInt27);
                            break;
                        case 3:
                        case 7:
                        case '\t':
                        default:
                            I.K1(parcel, readInt27);
                            break;
                        case 4:
                            str23 = I.t0(parcel, readInt27);
                            break;
                        case 5:
                            i47 = I.C1(parcel, readInt27);
                            break;
                        case 6:
                            arrayList11 = I.v0(parcel, readInt27);
                            break;
                        case '\b':
                            j14 = I.D1(parcel, readInt27);
                            break;
                        case '\n':
                            str25 = I.t0(parcel, readInt27);
                            break;
                        case 11:
                            i46 = I.C1(parcel, readInt27);
                            break;
                        case '\f':
                            str24 = I.t0(parcel, readInt27);
                            break;
                        case '\r':
                            str26 = I.t0(parcel, readInt27);
                            break;
                        case 14:
                            i48 = I.C1(parcel, readInt27);
                            break;
                        case 15:
                            f11 = I.z1(parcel, readInt27);
                            break;
                        case 16:
                            j15 = I.D1(parcel, readInt27);
                            break;
                        case 17:
                            str27 = I.t0(parcel, readInt27);
                            break;
                        case 18:
                            z22 = I.w1(parcel, readInt27);
                            break;
                    }
                }
                I.U0(parcel, V127);
                return new WakeLockEvent(i45, j13, i46, str23, i47, arrayList11, str24, j14, i48, str25, str26, f11, j15, str27, z22);
            default:
                return new DownloadRequest(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f51379a) {
            case 0:
                return new PolygonOptions[i10];
            case 1:
                return new ParcelImpl[i10];
            case 2:
                return new GetPhoneNumberHintIntentRequest[i10];
            case 3:
                return new ProxyRequest[i10];
            case 4:
                return new ProxyResponse[i10];
            case 5:
                return new GoogleSignInAccount[i10];
            case 6:
                return new GoogleSignInOptions[i10];
            case 7:
                return new SignInAccount[i10];
            case 8:
                return new WebImage[i10];
            case 9:
                return new ClientIdentity[i10];
            case 10:
                return new zaaa[i10];
            case 11:
                return new zab[i10];
            case 12:
                return new zay[i10];
            case 13:
                return new zzai[i10];
            case 14:
                return new BinderWrapper[i10];
            case 15:
                return new ConnectionTelemetryConfiguration[i10];
            case 16:
                return new ModuleAvailabilityResponse[i10];
            case 17:
                return new ModuleInstallIntentResponse[i10];
            case 18:
                return new ModuleInstallResponse[i10];
            case 19:
                return new ModuleInstallStatusUpdate[i10];
            case 20:
                return new ApiFeatureRequest[i10];
            case 21:
                return new FavaDiagnosticsEntity[i10];
            case 22:
                return new zaa[i10];
            case 23:
                return new StringToIntConverter[i10];
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new zac[i10];
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new zan[i10];
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return new zal[i10];
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new SafeParcelResponse[i10];
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return new WakeLockEvent[i10];
            default:
                return new DownloadRequest[i10];
        }
    }
}
