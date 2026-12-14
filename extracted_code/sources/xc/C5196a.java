package xc;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.I;
import com.facebook.AuthenticationToken;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.AuthenticationTokenHeader;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import com.facebook.Profile;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wallet.wobs.LabelValue;
import com.google.android.gms.wallet.wobs.LabelValueRow;
import com.google.android.gms.wallet.wobs.LoyaltyPoints;
import com.google.android.gms.wallet.wobs.LoyaltyPointsBalance;
import com.google.android.gms.wallet.wobs.TextModuleData;
import com.google.android.gms.wallet.wobs.TimeInterval;
import com.google.android.gms.wallet.wobs.UriData;
import com.google.android.gms.wallet.wobs.WalletObjectMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xc.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5196a implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57507a;

    public /* synthetic */ C5196a(int i10) {
        this.f57507a = i10;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        switch (this.f57507a) {
            case 0:
                int V1 = I.V1(source);
                ArrayList newArrayList = ArrayUtils.newArrayList();
                ArrayList newArrayList2 = ArrayUtils.newArrayList();
                ArrayList newArrayList3 = ArrayUtils.newArrayList();
                ArrayList arrayList = newArrayList;
                ArrayList arrayList2 = newArrayList2;
                ArrayList arrayList3 = newArrayList3;
                ArrayList newArrayList4 = ArrayUtils.newArrayList();
                ArrayList newArrayList5 = ArrayUtils.newArrayList();
                ArrayList newArrayList6 = ArrayUtils.newArrayList();
                int i10 = 0;
                boolean z5 = false;
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                TimeInterval timeInterval = null;
                String str9 = null;
                String str10 = null;
                while (source.dataPosition() < V1) {
                    int readInt = source.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = I.t0(source, readInt);
                            break;
                        case 3:
                            str2 = I.t0(source, readInt);
                            break;
                        case 4:
                            str3 = I.t0(source, readInt);
                            break;
                        case 5:
                            str4 = I.t0(source, readInt);
                            break;
                        case 6:
                            str5 = I.t0(source, readInt);
                            break;
                        case 7:
                            str6 = I.t0(source, readInt);
                            break;
                        case '\b':
                            str7 = I.t0(source, readInt);
                            break;
                        case '\t':
                            str8 = I.t0(source, readInt);
                            break;
                        case '\n':
                            i10 = I.C1(source, readInt);
                            break;
                        case 11:
                            arrayList = I.x0(source, readInt, WalletObjectMessage.CREATOR);
                            break;
                        case '\f':
                            timeInterval = (TimeInterval) I.q0(source, readInt, TimeInterval.CREATOR);
                            break;
                        case '\r':
                            arrayList2 = I.x0(source, readInt, LatLng.CREATOR);
                            break;
                        case 14:
                            str9 = I.t0(source, readInt);
                            break;
                        case 15:
                            str10 = I.t0(source, readInt);
                            break;
                        case 16:
                            arrayList3 = I.x0(source, readInt, LabelValueRow.CREATOR);
                            break;
                        case 17:
                            z5 = I.w1(source, readInt);
                            break;
                        case 18:
                            newArrayList4 = I.x0(source, readInt, UriData.CREATOR);
                            break;
                        case 19:
                            newArrayList5 = I.x0(source, readInt, TextModuleData.CREATOR);
                            break;
                        case 20:
                            newArrayList6 = I.x0(source, readInt, UriData.CREATOR);
                            break;
                        default:
                            I.K1(source, readInt);
                            break;
                    }
                }
                I.U0(source, V1);
                return new CommonWalletObject(str, str2, str3, str4, str5, str6, str7, str8, i10, arrayList, timeInterval, arrayList2, str9, str10, arrayList3, z5, newArrayList4, newArrayList5, newArrayList6);
            case 1:
                int V12 = I.V1(source);
                String str11 = null;
                String str12 = null;
                while (source.dataPosition() < V12) {
                    int readInt2 = source.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        str11 = I.t0(source, readInt2);
                    } else if (c2 != 3) {
                        I.K1(source, readInt2);
                    } else {
                        str12 = I.t0(source, readInt2);
                    }
                }
                I.U0(source, V12);
                LabelValue labelValue = new LabelValue();
                labelValue.f31050a = str11;
                labelValue.f31051b = str12;
                return labelValue;
            case 2:
                int V13 = I.V1(source);
                ArrayList newArrayList7 = ArrayUtils.newArrayList();
                String str13 = null;
                String str14 = null;
                while (source.dataPosition() < V13) {
                    int readInt3 = source.readInt();
                    char c4 = (char) readInt3;
                    if (c4 == 2) {
                        str13 = I.t0(source, readInt3);
                    } else if (c4 == 3) {
                        str14 = I.t0(source, readInt3);
                    } else if (c4 != 4) {
                        I.K1(source, readInt3);
                    } else {
                        newArrayList7 = I.x0(source, readInt3, LabelValue.CREATOR);
                    }
                }
                I.U0(source, V13);
                return new LabelValueRow(str13, str14, newArrayList7);
            case 3:
                int V14 = I.V1(source);
                int i11 = -1;
                long j10 = 0;
                String str15 = null;
                int i12 = 0;
                double d7 = 0.0d;
                String str16 = null;
                while (source.dataPosition() < V14) {
                    int readInt4 = source.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i12 = I.C1(source, readInt4);
                            break;
                        case 3:
                            str15 = I.t0(source, readInt4);
                            break;
                        case 4:
                            d7 = I.y1(source, readInt4);
                            break;
                        case 5:
                            str16 = I.t0(source, readInt4);
                            break;
                        case 6:
                            j10 = I.D1(source, readInt4);
                            break;
                        case 7:
                            i11 = I.C1(source, readInt4);
                            break;
                        default:
                            I.K1(source, readInt4);
                            break;
                    }
                }
                I.U0(source, V14);
                LoyaltyPointsBalance loyaltyPointsBalance = new LoyaltyPointsBalance();
                loyaltyPointsBalance.f31058a = i12;
                loyaltyPointsBalance.f31059b = str15;
                loyaltyPointsBalance.f31060c = d7;
                loyaltyPointsBalance.f31061d = str16;
                loyaltyPointsBalance.f31062e = j10;
                loyaltyPointsBalance.f31063f = i11;
                return loyaltyPointsBalance;
            case 4:
                int V15 = I.V1(source);
                String str17 = null;
                LoyaltyPointsBalance loyaltyPointsBalance2 = null;
                TimeInterval timeInterval2 = null;
                while (source.dataPosition() < V15) {
                    int readInt5 = source.readInt();
                    char c10 = (char) readInt5;
                    if (c10 == 2) {
                        str17 = I.t0(source, readInt5);
                    } else if (c10 == 3) {
                        loyaltyPointsBalance2 = (LoyaltyPointsBalance) I.q0(source, readInt5, LoyaltyPointsBalance.CREATOR);
                    } else if (c10 != 5) {
                        I.K1(source, readInt5);
                    } else {
                        timeInterval2 = (TimeInterval) I.q0(source, readInt5, TimeInterval.CREATOR);
                    }
                }
                I.U0(source, V15);
                LoyaltyPoints loyaltyPoints = new LoyaltyPoints();
                loyaltyPoints.f31055a = str17;
                loyaltyPoints.f31056b = loyaltyPointsBalance2;
                loyaltyPoints.f31057c = timeInterval2;
                return loyaltyPoints;
            case 5:
                int V16 = I.V1(source);
                String str18 = null;
                String str19 = null;
                while (source.dataPosition() < V16) {
                    int readInt6 = source.readInt();
                    char c11 = (char) readInt6;
                    if (c11 == 2) {
                        str18 = I.t0(source, readInt6);
                    } else if (c11 != 3) {
                        I.K1(source, readInt6);
                    } else {
                        str19 = I.t0(source, readInt6);
                    }
                }
                I.U0(source, V16);
                TextModuleData textModuleData = new TextModuleData();
                textModuleData.f31064a = str18;
                textModuleData.f31065b = str19;
                return textModuleData;
            case 6:
                int V17 = I.V1(source);
                long j11 = 0;
                long j12 = 0;
                while (source.dataPosition() < V17) {
                    int readInt7 = source.readInt();
                    char c12 = (char) readInt7;
                    if (c12 == 2) {
                        j11 = I.D1(source, readInt7);
                    } else if (c12 != 3) {
                        I.K1(source, readInt7);
                    } else {
                        j12 = I.D1(source, readInt7);
                    }
                }
                I.U0(source, V17);
                TimeInterval timeInterval3 = new TimeInterval();
                timeInterval3.f31066a = j11;
                timeInterval3.f31067b = j12;
                return timeInterval3;
            case 7:
                int V18 = I.V1(source);
                String str20 = null;
                String str21 = null;
                while (source.dataPosition() < V18) {
                    int readInt8 = source.readInt();
                    char c13 = (char) readInt8;
                    if (c13 == 2) {
                        str20 = I.t0(source, readInt8);
                    } else if (c13 != 3) {
                        I.K1(source, readInt8);
                    } else {
                        str21 = I.t0(source, readInt8);
                    }
                }
                I.U0(source, V18);
                UriData uriData = new UriData();
                uriData.f31068a = str20;
                uriData.f31069b = str21;
                return uriData;
            case 8:
                int V19 = I.V1(source);
                String str22 = null;
                String str23 = null;
                TimeInterval timeInterval4 = null;
                UriData uriData2 = null;
                UriData uriData3 = null;
                while (source.dataPosition() < V19) {
                    int readInt9 = source.readInt();
                    char c14 = (char) readInt9;
                    if (c14 == 2) {
                        str22 = I.t0(source, readInt9);
                    } else if (c14 == 3) {
                        str23 = I.t0(source, readInt9);
                    } else if (c14 == 4) {
                        timeInterval4 = (TimeInterval) I.q0(source, readInt9, TimeInterval.CREATOR);
                    } else if (c14 == 5) {
                        uriData2 = (UriData) I.q0(source, readInt9, UriData.CREATOR);
                    } else if (c14 != 6) {
                        I.K1(source, readInt9);
                    } else {
                        uriData3 = (UriData) I.q0(source, readInt9, UriData.CREATOR);
                    }
                }
                I.U0(source, V19);
                WalletObjectMessage walletObjectMessage = new WalletObjectMessage();
                walletObjectMessage.f31070a = str22;
                walletObjectMessage.f31071b = str23;
                walletObjectMessage.f31072c = timeInterval4;
                walletObjectMessage.f31073d = uriData2;
                walletObjectMessage.f31074e = uriData3;
                return walletObjectMessage;
            case 9:
                Intrinsics.d(source, "source");
                return new AuthenticationToken(source);
            case 10:
                Intrinsics.d(source, "source");
                return new AuthenticationTokenClaims(source);
            case 11:
                Intrinsics.d(source, "source");
                return new AuthenticationTokenHeader(source);
            case 12:
                Intrinsics.d(source, "source");
                return new GraphRequest$ParcelableResourceWithMimeType(source);
            case 13:
                Intrinsics.d(source, "source");
                return new Profile(source);
            default:
                int V110 = I.V1(source);
                String str24 = null;
                Long l10 = null;
                ArrayList arrayList4 = null;
                String str25 = null;
                int i13 = 0;
                boolean z6 = false;
                boolean z10 = false;
                while (source.dataPosition() < V110) {
                    int readInt10 = source.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            i13 = I.C1(source, readInt10);
                            break;
                        case 2:
                            str24 = I.t0(source, readInt10);
                            break;
                        case 3:
                            l10 = I.E1(source, readInt10);
                            break;
                        case 4:
                            z6 = I.w1(source, readInt10);
                            break;
                        case 5:
                            z10 = I.w1(source, readInt10);
                            break;
                        case 6:
                            arrayList4 = I.v0(source, readInt10);
                            break;
                        case 7:
                            str25 = I.t0(source, readInt10);
                            break;
                        default:
                            I.K1(source, readInt10);
                            break;
                    }
                }
                I.U0(source, V110);
                return new TokenData(i13, str24, l10, z6, z10, arrayList4, str25);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f57507a) {
            case 0:
                return new CommonWalletObject[i10];
            case 1:
                return new LabelValue[i10];
            case 2:
                return new LabelValueRow[i10];
            case 3:
                return new LoyaltyPointsBalance[i10];
            case 4:
                return new LoyaltyPoints[i10];
            case 5:
                return new TextModuleData[i10];
            case 6:
                return new TimeInterval[i10];
            case 7:
                return new UriData[i10];
            case 8:
                return new WalletObjectMessage[i10];
            case 9:
                return new AuthenticationToken[i10];
            case 10:
                return new AuthenticationTokenClaims[i10];
            case 11:
                return new AuthenticationTokenHeader[i10];
            case 12:
                return new GraphRequest$ParcelableResourceWithMimeType[i10];
            case 13:
                return new Profile[i10];
            default:
                return new TokenData[i10];
        }
    }
}
