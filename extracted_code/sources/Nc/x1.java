package nc;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zaaa;
import com.google.android.gms.common.internal.zay;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.measurement.internal.zzom;
import com.google.android.gms.measurement.internal.zzoo;
import com.google.android.gms.measurement.internal.zzoq;
import com.google.android.gms.recaptchabase.ExecuteRequest;
import com.google.android.gms.recaptchabase.ExecuteResult;
import com.google.android.gms.recaptchabase.InitRequest;
import com.google.android.gms.recaptchabase.InitResult;
import com.google.android.gms.signin.internal.zaa;
import com.google.android.gms.signin.internal.zag;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import com.google.android.gms.wallet.CardInfo;
import com.google.android.gms.wallet.CardRequirements;
import com.google.android.gms.wallet.FullWallet;
import com.google.android.gms.wallet.InstrumentInfo;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.LoyaltyWalletObject;
import com.google.android.gms.wallet.MaskedWallet;
import com.google.android.gms.wallet.OfferWalletObject;
import com.google.android.gms.wallet.PaymentCardRecognitionIntentResponse;
import com.google.android.gms.wallet.PaymentData;
import com.google.android.gms.wallet.PaymentDataRequest;
import com.google.android.gms.wallet.PaymentMethodToken;
import com.google.android.gms.wallet.PaymentMethodTokenizationParameters;
import com.google.android.gms.wallet.ShippingAddressRequirements;
import com.google.android.gms.wallet.TransactionInfo;
import com.google.android.gms.wallet.button.ButtonOptions;
import com.google.android.gms.wallet.button.zzc;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wallet.wobs.LabelValueRow;
import com.google.android.gms.wallet.wobs.LoyaltyPoints;
import com.google.android.gms.wallet.wobs.TextModuleData;
import com.google.android.gms.wallet.wobs.TimeInterval;
import com.google.android.gms.wallet.wobs.UriData;
import com.google.android.gms.wallet.wobs.WalletObjectMessage;
import com.google.android.gms.wallet.zza;
import com.google.android.gms.wallet.zzaj;
import com.google.android.gms.wallet.zzau;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class x1 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52884a;

    public /* synthetic */ x1(int i10) {
        this.f52884a = i10;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f52884a) {
            case 0:
                int V1 = androidx.room.I.V1(parcel);
                ArrayList arrayList = null;
                while (parcel.dataPosition() < V1) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        androidx.room.I.K1(parcel, readInt);
                    } else {
                        arrayList = androidx.room.I.o0(parcel, readInt);
                    }
                }
                androidx.room.I.U0(parcel, V1);
                return new zzoo(arrayList);
            case 1:
                int V12 = androidx.room.I.V1(parcel);
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < V12) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        androidx.room.I.K1(parcel, readInt2);
                    } else {
                        arrayList2 = androidx.room.I.x0(parcel, readInt2, zzom.CREATOR);
                    }
                }
                androidx.room.I.U0(parcel, V12);
                return new zzoq(arrayList2);
            case 2:
                int V13 = androidx.room.I.V1(parcel);
                String str = null;
                String str2 = null;
                while (parcel.dataPosition() < V13) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        str = androidx.room.I.t0(parcel, readInt3);
                    } else if (c2 != 2) {
                        androidx.room.I.K1(parcel, readInt3);
                    } else {
                        str2 = androidx.room.I.t0(parcel, readInt3);
                    }
                }
                androidx.room.I.U0(parcel, V13);
                ExecuteRequest executeRequest = new ExecuteRequest();
                executeRequest.f30889a = str;
                executeRequest.f30890b = str2;
                return executeRequest;
            case 3:
                int V14 = androidx.room.I.V1(parcel);
                String str3 = null;
                while (parcel.dataPosition() < V14) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        androidx.room.I.K1(parcel, readInt4);
                    } else {
                        str3 = androidx.room.I.t0(parcel, readInt4);
                    }
                }
                androidx.room.I.U0(parcel, V14);
                ExecuteResult executeResult = new ExecuteResult();
                executeResult.f30891a = str3;
                return executeResult;
            case 4:
                int V15 = androidx.room.I.V1(parcel);
                while (parcel.dataPosition() < V15) {
                    androidx.room.I.K1(parcel, parcel.readInt());
                }
                androidx.room.I.U0(parcel, V15);
                return new InitRequest();
            case 5:
                int V16 = androidx.room.I.V1(parcel);
                while (parcel.dataPosition() < V16) {
                    androidx.room.I.K1(parcel, parcel.readInt());
                }
                androidx.room.I.U0(parcel, V16);
                return new InitResult();
            case 6:
                int V17 = androidx.room.I.V1(parcel);
                Intent intent = null;
                int i10 = 0;
                int i11 = 0;
                while (parcel.dataPosition() < V17) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 1) {
                        i10 = androidx.room.I.C1(parcel, readInt5);
                    } else if (c4 == 2) {
                        i11 = androidx.room.I.C1(parcel, readInt5);
                    } else if (c4 != 3) {
                        androidx.room.I.K1(parcel, readInt5);
                    } else {
                        intent = (Intent) androidx.room.I.q0(parcel, readInt5, Intent.CREATOR);
                    }
                }
                androidx.room.I.U0(parcel, V17);
                return new zaa(i10, i11, intent);
            case 7:
                int V18 = androidx.room.I.V1(parcel);
                ArrayList arrayList3 = null;
                String str4 = null;
                while (parcel.dataPosition() < V18) {
                    int readInt6 = parcel.readInt();
                    char c10 = (char) readInt6;
                    if (c10 == 1) {
                        arrayList3 = androidx.room.I.v0(parcel, readInt6);
                    } else if (c10 != 2) {
                        androidx.room.I.K1(parcel, readInt6);
                    } else {
                        str4 = androidx.room.I.t0(parcel, readInt6);
                    }
                }
                androidx.room.I.U0(parcel, V18);
                return new zag(str4, arrayList3);
            case 8:
                int V19 = androidx.room.I.V1(parcel);
                zay zayVar = null;
                int i12 = 0;
                while (parcel.dataPosition() < V19) {
                    int readInt7 = parcel.readInt();
                    char c11 = (char) readInt7;
                    if (c11 == 1) {
                        i12 = androidx.room.I.C1(parcel, readInt7);
                    } else if (c11 != 2) {
                        androidx.room.I.K1(parcel, readInt7);
                    } else {
                        zayVar = (zay) androidx.room.I.q0(parcel, readInt7, zay.CREATOR);
                    }
                }
                androidx.room.I.U0(parcel, V19);
                return new zai(i12, zayVar);
            case 9:
                int V110 = androidx.room.I.V1(parcel);
                ConnectionResult connectionResult = null;
                int i13 = 0;
                zaaa zaaaVar = null;
                while (parcel.dataPosition() < V110) {
                    int readInt8 = parcel.readInt();
                    char c12 = (char) readInt8;
                    if (c12 == 1) {
                        i13 = androidx.room.I.C1(parcel, readInt8);
                    } else if (c12 == 2) {
                        connectionResult = (ConnectionResult) androidx.room.I.q0(parcel, readInt8, ConnectionResult.CREATOR);
                    } else if (c12 != 3) {
                        androidx.room.I.K1(parcel, readInt8);
                    } else {
                        zaaaVar = (zaaa) androidx.room.I.q0(parcel, readInt8, zaaa.CREATOR);
                    }
                }
                androidx.room.I.U0(parcel, V110);
                return new zak(i13, connectionResult, zaaaVar);
            case 10:
                int V111 = androidx.room.I.V1(parcel);
                String str5 = null;
                CardInfo cardInfo = null;
                UserAddress userAddress = null;
                PaymentMethodToken paymentMethodToken = null;
                String str6 = null;
                Bundle bundle = null;
                String str7 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < V111) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 1:
                            str5 = androidx.room.I.t0(parcel, readInt9);
                            break;
                        case 2:
                            cardInfo = (CardInfo) androidx.room.I.q0(parcel, readInt9, CardInfo.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) androidx.room.I.q0(parcel, readInt9, UserAddress.CREATOR);
                            break;
                        case 4:
                            paymentMethodToken = (PaymentMethodToken) androidx.room.I.q0(parcel, readInt9, PaymentMethodToken.CREATOR);
                            break;
                        case 5:
                            str6 = androidx.room.I.t0(parcel, readInt9);
                            break;
                        case 6:
                            bundle = androidx.room.I.c0(parcel, readInt9);
                            break;
                        case 7:
                            str7 = androidx.room.I.t0(parcel, readInt9);
                            break;
                        case '\b':
                            bundle2 = androidx.room.I.c0(parcel, readInt9);
                            break;
                        default:
                            androidx.room.I.K1(parcel, readInt9);
                            break;
                    }
                }
                androidx.room.I.U0(parcel, V111);
                PaymentData paymentData = new PaymentData();
                paymentData.f30991a = str5;
                paymentData.f30992b = cardInfo;
                paymentData.f30993c = userAddress;
                paymentData.f30994d = paymentMethodToken;
                paymentData.f30995e = str6;
                paymentData.f30996f = bundle;
                paymentData.f30997g = str7;
                paymentData.f30998h = bundle2;
                return paymentData;
            case 11:
                int V112 = androidx.room.I.V1(parcel);
                CardRequirements cardRequirements = null;
                PaymentMethodTokenizationParameters paymentMethodTokenizationParameters = null;
                TransactionInfo transactionInfo = null;
                String str8 = null;
                byte[] bArr = null;
                Bundle bundle3 = null;
                boolean z5 = true;
                boolean z6 = false;
                boolean z10 = false;
                boolean z11 = false;
                ShippingAddressRequirements shippingAddressRequirements = null;
                ArrayList arrayList4 = null;
                while (parcel.dataPosition() < V112) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z6 = androidx.room.I.w1(parcel, readInt10);
                            break;
                        case 2:
                            z10 = androidx.room.I.w1(parcel, readInt10);
                            break;
                        case 3:
                            cardRequirements = (CardRequirements) androidx.room.I.q0(parcel, readInt10, CardRequirements.CREATOR);
                            break;
                        case 4:
                            z11 = androidx.room.I.w1(parcel, readInt10);
                            break;
                        case 5:
                            shippingAddressRequirements = (ShippingAddressRequirements) androidx.room.I.q0(parcel, readInt10, ShippingAddressRequirements.CREATOR);
                            break;
                        case 6:
                            arrayList4 = androidx.room.I.o0(parcel, readInt10);
                            break;
                        case 7:
                            paymentMethodTokenizationParameters = (PaymentMethodTokenizationParameters) androidx.room.I.q0(parcel, readInt10, PaymentMethodTokenizationParameters.CREATOR);
                            break;
                        case '\b':
                            transactionInfo = (TransactionInfo) androidx.room.I.q0(parcel, readInt10, TransactionInfo.CREATOR);
                            break;
                        case '\t':
                            z5 = androidx.room.I.w1(parcel, readInt10);
                            break;
                        case '\n':
                            str8 = androidx.room.I.t0(parcel, readInt10);
                            break;
                        case 11:
                            bundle3 = androidx.room.I.c0(parcel, readInt10);
                            break;
                        case '\f':
                            bArr = androidx.room.I.d0(parcel, readInt10);
                            break;
                        default:
                            androidx.room.I.K1(parcel, readInt10);
                            break;
                    }
                }
                androidx.room.I.U0(parcel, V112);
                PaymentDataRequest paymentDataRequest = new PaymentDataRequest();
                paymentDataRequest.f30999a = z6;
                paymentDataRequest.f31000b = z10;
                paymentDataRequest.f31001c = cardRequirements;
                paymentDataRequest.f31002d = z11;
                paymentDataRequest.f31003e = shippingAddressRequirements;
                paymentDataRequest.f31004f = arrayList4;
                paymentDataRequest.f31005g = paymentMethodTokenizationParameters;
                paymentDataRequest.f31006h = transactionInfo;
                paymentDataRequest.f31007i = z5;
                paymentDataRequest.f31008j = str8;
                paymentDataRequest.f31009k = bArr;
                paymentDataRequest.f31010l = bundle3;
                return paymentDataRequest;
            case 12:
                int V113 = androidx.room.I.V1(parcel);
                String str9 = null;
                int i14 = 0;
                while (parcel.dataPosition() < V113) {
                    int readInt11 = parcel.readInt();
                    char c13 = (char) readInt11;
                    if (c13 == 2) {
                        i14 = androidx.room.I.C1(parcel, readInt11);
                    } else if (c13 != 3) {
                        androidx.room.I.K1(parcel, readInt11);
                    } else {
                        str9 = androidx.room.I.t0(parcel, readInt11);
                    }
                }
                androidx.room.I.U0(parcel, V113);
                PaymentMethodToken paymentMethodToken2 = new PaymentMethodToken();
                paymentMethodToken2.f31011a = i14;
                paymentMethodToken2.f31012b = str9;
                return paymentMethodToken2;
            case 13:
                int V114 = androidx.room.I.V1(parcel);
                Bundle bundle4 = null;
                int i15 = 0;
                while (parcel.dataPosition() < V114) {
                    int readInt12 = parcel.readInt();
                    char c14 = (char) readInt12;
                    if (c14 == 2) {
                        i15 = androidx.room.I.C1(parcel, readInt12);
                    } else if (c14 != 3) {
                        androidx.room.I.K1(parcel, readInt12);
                    } else {
                        bundle4 = androidx.room.I.c0(parcel, readInt12);
                    }
                }
                androidx.room.I.U0(parcel, V114);
                return new PaymentMethodTokenizationParameters(i15, bundle4);
            case 14:
                int V115 = androidx.room.I.V1(parcel);
                int i16 = 0;
                String str10 = null;
                String str11 = null;
                int i17 = 0;
                while (parcel.dataPosition() < V115) {
                    int readInt13 = parcel.readInt();
                    char c15 = (char) readInt13;
                    if (c15 == 2) {
                        str10 = androidx.room.I.t0(parcel, readInt13);
                    } else if (c15 == 3) {
                        str11 = androidx.room.I.t0(parcel, readInt13);
                    } else if (c15 == 4) {
                        i16 = androidx.room.I.C1(parcel, readInt13);
                    } else if (c15 != 5) {
                        androidx.room.I.K1(parcel, readInt13);
                    } else {
                        i17 = androidx.room.I.C1(parcel, readInt13);
                    }
                }
                androidx.room.I.U0(parcel, V115);
                return new zzaj(str10, str11, i16, i17);
            case 15:
                int V116 = androidx.room.I.V1(parcel);
                ArrayList arrayList5 = null;
                while (parcel.dataPosition() < V116) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        androidx.room.I.K1(parcel, readInt14);
                    } else {
                        arrayList5 = androidx.room.I.v0(parcel, readInt14);
                    }
                }
                androidx.room.I.U0(parcel, V116);
                ShippingAddressRequirements shippingAddressRequirements2 = new ShippingAddressRequirements();
                shippingAddressRequirements2.f31015a = arrayList5;
                return shippingAddressRequirements2;
            case 16:
                int V117 = androidx.room.I.V1(parcel);
                String str12 = null;
                int i18 = 0;
                String str13 = null;
                while (parcel.dataPosition() < V117) {
                    int readInt15 = parcel.readInt();
                    char c16 = (char) readInt15;
                    if (c16 == 1) {
                        i18 = androidx.room.I.C1(parcel, readInt15);
                    } else if (c16 == 2) {
                        str12 = androidx.room.I.t0(parcel, readInt15);
                    } else if (c16 != 3) {
                        androidx.room.I.K1(parcel, readInt15);
                    } else {
                        str13 = androidx.room.I.t0(parcel, readInt15);
                    }
                }
                androidx.room.I.U0(parcel, V117);
                TransactionInfo transactionInfo2 = new TransactionInfo();
                transactionInfo2.f31016a = i18;
                transactionInfo2.f31017b = str12;
                transactionInfo2.f31018c = str13;
                return transactionInfo2;
            case 17:
                int V118 = androidx.room.I.V1(parcel);
                String str14 = null;
                Bundle bundle5 = null;
                while (parcel.dataPosition() < V118) {
                    int readInt16 = parcel.readInt();
                    char c17 = (char) readInt16;
                    if (c17 == 2) {
                        str14 = androidx.room.I.t0(parcel, readInt16);
                    } else if (c17 != 3) {
                        androidx.room.I.K1(parcel, readInt16);
                    } else {
                        bundle5 = androidx.room.I.c0(parcel, readInt16);
                    }
                }
                androidx.room.I.U0(parcel, V118);
                zzau zzauVar = new zzau();
                zzauVar.f31090a = str14;
                zzauVar.f31091b = bundle5;
                return zzauVar;
            case 18:
                int V119 = androidx.room.I.V1(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                String str18 = null;
                String str19 = null;
                String str20 = null;
                String str21 = null;
                String str22 = null;
                String str23 = null;
                boolean z12 = false;
                String str24 = null;
                while (parcel.dataPosition() < V119) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            str15 = androidx.room.I.t0(parcel, readInt17);
                            break;
                        case 3:
                            str24 = androidx.room.I.t0(parcel, readInt17);
                            break;
                        case 4:
                            str16 = androidx.room.I.t0(parcel, readInt17);
                            break;
                        case 5:
                            str17 = androidx.room.I.t0(parcel, readInt17);
                            break;
                        case 6:
                            str18 = androidx.room.I.t0(parcel, readInt17);
                            break;
                        case 7:
                            str19 = androidx.room.I.t0(parcel, readInt17);
                            break;
                        case '\b':
                            str20 = androidx.room.I.t0(parcel, readInt17);
                            break;
                        case '\t':
                            str21 = androidx.room.I.t0(parcel, readInt17);
                            break;
                        case '\n':
                            str22 = androidx.room.I.t0(parcel, readInt17);
                            break;
                        case 11:
                            z12 = androidx.room.I.w1(parcel, readInt17);
                            break;
                        case '\f':
                            str23 = androidx.room.I.t0(parcel, readInt17);
                            break;
                        default:
                            androidx.room.I.K1(parcel, readInt17);
                            break;
                    }
                }
                androidx.room.I.U0(parcel, V119);
                zza zzaVar = new zza();
                zzaVar.f31075a = str15;
                zzaVar.f31076b = str24;
                zzaVar.f31077c = str16;
                zzaVar.f31078d = str17;
                zzaVar.f31079e = str18;
                zzaVar.f31080f = str19;
                zzaVar.f31081g = str20;
                zzaVar.f31082h = str21;
                zzaVar.f31083i = str22;
                zzaVar.f31084j = z12;
                zzaVar.f31085k = str23;
                return zzaVar;
            case 19:
                int V120 = androidx.room.I.V1(parcel);
                String str25 = null;
                String str26 = null;
                UserAddress userAddress2 = null;
                int i19 = 0;
                String str27 = null;
                while (parcel.dataPosition() < V120) {
                    int readInt18 = parcel.readInt();
                    char c18 = (char) readInt18;
                    if (c18 == 1) {
                        str25 = androidx.room.I.t0(parcel, readInt18);
                    } else if (c18 == 2) {
                        str27 = androidx.room.I.t0(parcel, readInt18);
                    } else if (c18 == 3) {
                        str26 = androidx.room.I.t0(parcel, readInt18);
                    } else if (c18 == 4) {
                        i19 = androidx.room.I.C1(parcel, readInt18);
                    } else if (c18 != 5) {
                        androidx.room.I.K1(parcel, readInt18);
                    } else {
                        userAddress2 = (UserAddress) androidx.room.I.q0(parcel, readInt18, UserAddress.CREATOR);
                    }
                }
                androidx.room.I.U0(parcel, V120);
                CardInfo cardInfo2 = new CardInfo();
                cardInfo2.f30928a = str25;
                cardInfo2.f30929b = str27;
                cardInfo2.f30930c = str26;
                cardInfo2.f30931d = i19;
                cardInfo2.f30932e = userAddress2;
                return cardInfo2;
            case 20:
                int V121 = androidx.room.I.V1(parcel);
                boolean z13 = false;
                boolean z14 = true;
                ArrayList arrayList6 = null;
                int i20 = 0;
                while (parcel.dataPosition() < V121) {
                    int readInt19 = parcel.readInt();
                    char c19 = (char) readInt19;
                    if (c19 == 1) {
                        arrayList6 = androidx.room.I.o0(parcel, readInt19);
                    } else if (c19 == 2) {
                        z14 = androidx.room.I.w1(parcel, readInt19);
                    } else if (c19 == 3) {
                        z13 = androidx.room.I.w1(parcel, readInt19);
                    } else if (c19 != 4) {
                        androidx.room.I.K1(parcel, readInt19);
                    } else {
                        i20 = androidx.room.I.C1(parcel, readInt19);
                    }
                }
                androidx.room.I.U0(parcel, V121);
                CardRequirements cardRequirements2 = new CardRequirements();
                cardRequirements2.f30933a = arrayList6;
                cardRequirements2.f30934b = z14;
                cardRequirements2.f30935c = z13;
                cardRequirements2.f30936d = i20;
                return cardRequirements2;
            case 21:
                int V122 = androidx.room.I.V1(parcel);
                String str28 = null;
                String str29 = null;
                zzaj zzajVar = null;
                String str30 = null;
                zza zzaVar2 = null;
                zza zzaVar3 = null;
                String[] strArr = null;
                UserAddress userAddress3 = null;
                UserAddress userAddress4 = null;
                InstrumentInfo[] instrumentInfoArr = null;
                PaymentMethodToken paymentMethodToken3 = null;
                while (parcel.dataPosition() < V122) {
                    int readInt20 = parcel.readInt();
                    switch ((char) readInt20) {
                        case 2:
                            str28 = androidx.room.I.t0(parcel, readInt20);
                            break;
                        case 3:
                            str29 = androidx.room.I.t0(parcel, readInt20);
                            break;
                        case 4:
                            zzajVar = (zzaj) androidx.room.I.q0(parcel, readInt20, zzaj.CREATOR);
                            break;
                        case 5:
                            str30 = androidx.room.I.t0(parcel, readInt20);
                            break;
                        case 6:
                            zzaVar2 = (zza) androidx.room.I.q0(parcel, readInt20, zza.CREATOR);
                            break;
                        case 7:
                            zzaVar3 = (zza) androidx.room.I.q0(parcel, readInt20, zza.CREATOR);
                            break;
                        case '\b':
                            strArr = androidx.room.I.u0(parcel, readInt20);
                            break;
                        case '\t':
                            userAddress3 = (UserAddress) androidx.room.I.q0(parcel, readInt20, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress4 = (UserAddress) androidx.room.I.q0(parcel, readInt20, UserAddress.CREATOR);
                            break;
                        case 11:
                            instrumentInfoArr = (InstrumentInfo[]) androidx.room.I.w0(parcel, readInt20, InstrumentInfo.CREATOR);
                            break;
                        case '\f':
                            paymentMethodToken3 = (PaymentMethodToken) androidx.room.I.q0(parcel, readInt20, PaymentMethodToken.CREATOR);
                            break;
                        default:
                            androidx.room.I.K1(parcel, readInt20);
                            break;
                    }
                }
                androidx.room.I.U0(parcel, V122);
                FullWallet fullWallet = new FullWallet();
                fullWallet.f30937a = str28;
                fullWallet.f30938b = str29;
                fullWallet.f30939c = zzajVar;
                fullWallet.f30940d = str30;
                fullWallet.f30941e = zzaVar2;
                fullWallet.f30942f = zzaVar3;
                fullWallet.f30943g = strArr;
                fullWallet.f30944h = userAddress3;
                fullWallet.f30945i = userAddress4;
                fullWallet.f30946j = instrumentInfoArr;
                fullWallet.f30947k = paymentMethodToken3;
                return fullWallet;
            case 22:
                int V123 = androidx.room.I.V1(parcel);
                int i21 = 0;
                String str31 = null;
                String str32 = null;
                while (parcel.dataPosition() < V123) {
                    int readInt21 = parcel.readInt();
                    char c20 = (char) readInt21;
                    if (c20 == 2) {
                        str31 = androidx.room.I.t0(parcel, readInt21);
                    } else if (c20 == 3) {
                        str32 = androidx.room.I.t0(parcel, readInt21);
                    } else if (c20 != 4) {
                        androidx.room.I.K1(parcel, readInt21);
                    } else {
                        i21 = androidx.room.I.C1(parcel, readInt21);
                    }
                }
                androidx.room.I.U0(parcel, V123);
                InstrumentInfo instrumentInfo = new InstrumentInfo();
                instrumentInfo.f30948a = str31;
                instrumentInfo.f30949b = str32;
                instrumentInfo.f30950c = i21;
                return instrumentInfo;
            case 23:
                int V124 = androidx.room.I.V1(parcel);
                ArrayList arrayList7 = null;
                String str33 = null;
                ArrayList arrayList8 = null;
                String str34 = null;
                boolean z15 = false;
                String str35 = null;
                while (parcel.dataPosition() < V124) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 2:
                            arrayList7 = androidx.room.I.o0(parcel, readInt22);
                            break;
                        case 3:
                        default:
                            androidx.room.I.K1(parcel, readInt22);
                            break;
                        case 4:
                            str35 = androidx.room.I.t0(parcel, readInt22);
                            break;
                        case 5:
                            str33 = androidx.room.I.t0(parcel, readInt22);
                            break;
                        case 6:
                            arrayList8 = androidx.room.I.o0(parcel, readInt22);
                            break;
                        case 7:
                            z15 = androidx.room.I.w1(parcel, readInt22);
                            break;
                        case '\b':
                            str34 = androidx.room.I.t0(parcel, readInt22);
                            break;
                    }
                }
                androidx.room.I.U0(parcel, V124);
                IsReadyToPayRequest isReadyToPayRequest = new IsReadyToPayRequest();
                isReadyToPayRequest.f30951a = arrayList7;
                isReadyToPayRequest.f30952b = str35;
                isReadyToPayRequest.f30953c = str33;
                isReadyToPayRequest.f30954d = arrayList8;
                isReadyToPayRequest.f30955e = z15;
                isReadyToPayRequest.f30956f = str34;
                return isReadyToPayRequest;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                int V125 = androidx.room.I.V1(parcel);
                ArrayList newArrayList = ArrayUtils.newArrayList();
                ArrayList newArrayList2 = ArrayUtils.newArrayList();
                ArrayList newArrayList3 = ArrayUtils.newArrayList();
                ArrayList arrayList9 = newArrayList;
                ArrayList arrayList10 = newArrayList2;
                ArrayList arrayList11 = newArrayList3;
                ArrayList newArrayList4 = ArrayUtils.newArrayList();
                ArrayList newArrayList5 = ArrayUtils.newArrayList();
                ArrayList newArrayList6 = ArrayUtils.newArrayList();
                String str36 = null;
                String str37 = null;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                String str42 = null;
                String str43 = null;
                String str44 = null;
                String str45 = null;
                TimeInterval timeInterval = null;
                String str46 = null;
                String str47 = null;
                LoyaltyPoints loyaltyPoints = null;
                int i22 = 0;
                boolean z16 = false;
                while (parcel.dataPosition() < V125) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str36 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case 3:
                            str37 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case 4:
                            str38 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case 5:
                            str39 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case 6:
                            str40 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case 7:
                            str41 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case '\b':
                            str42 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case '\t':
                            str43 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case '\n':
                            str44 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case 11:
                            str45 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case '\f':
                            i22 = androidx.room.I.C1(parcel, readInt23);
                            break;
                        case '\r':
                            arrayList9 = androidx.room.I.x0(parcel, readInt23, WalletObjectMessage.CREATOR);
                            break;
                        case 14:
                            timeInterval = (TimeInterval) androidx.room.I.q0(parcel, readInt23, TimeInterval.CREATOR);
                            break;
                        case 15:
                            arrayList10 = androidx.room.I.x0(parcel, readInt23, LatLng.CREATOR);
                            break;
                        case 16:
                            str46 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case 17:
                            str47 = androidx.room.I.t0(parcel, readInt23);
                            break;
                        case 18:
                            arrayList11 = androidx.room.I.x0(parcel, readInt23, LabelValueRow.CREATOR);
                            break;
                        case 19:
                            z16 = androidx.room.I.w1(parcel, readInt23);
                            break;
                        case 20:
                            newArrayList4 = androidx.room.I.x0(parcel, readInt23, UriData.CREATOR);
                            break;
                        case 21:
                            newArrayList5 = androidx.room.I.x0(parcel, readInt23, TextModuleData.CREATOR);
                            break;
                        case 22:
                            newArrayList6 = androidx.room.I.x0(parcel, readInt23, UriData.CREATOR);
                            break;
                        case 23:
                            loyaltyPoints = (LoyaltyPoints) androidx.room.I.q0(parcel, readInt23, LoyaltyPoints.CREATOR);
                            break;
                        default:
                            androidx.room.I.K1(parcel, readInt23);
                            break;
                    }
                }
                androidx.room.I.U0(parcel, V125);
                return new LoyaltyWalletObject(str36, str37, str38, str39, str40, str41, str42, str43, str44, str45, i22, arrayList9, timeInterval, arrayList10, str46, str47, arrayList11, z16, newArrayList4, newArrayList5, newArrayList6, loyaltyPoints);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                int V126 = androidx.room.I.V1(parcel);
                String str48 = null;
                String str49 = null;
                String[] strArr2 = null;
                String str50 = null;
                zza zzaVar4 = null;
                zza zzaVar5 = null;
                LoyaltyWalletObject[] loyaltyWalletObjectArr = null;
                OfferWalletObject[] offerWalletObjectArr = null;
                UserAddress userAddress5 = null;
                UserAddress userAddress6 = null;
                InstrumentInfo[] instrumentInfoArr2 = null;
                while (parcel.dataPosition() < V126) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str48 = androidx.room.I.t0(parcel, readInt24);
                            break;
                        case 3:
                            str49 = androidx.room.I.t0(parcel, readInt24);
                            break;
                        case 4:
                            strArr2 = androidx.room.I.u0(parcel, readInt24);
                            break;
                        case 5:
                            str50 = androidx.room.I.t0(parcel, readInt24);
                            break;
                        case 6:
                            zzaVar4 = (zza) androidx.room.I.q0(parcel, readInt24, zza.CREATOR);
                            break;
                        case 7:
                            zzaVar5 = (zza) androidx.room.I.q0(parcel, readInt24, zza.CREATOR);
                            break;
                        case '\b':
                            loyaltyWalletObjectArr = (LoyaltyWalletObject[]) androidx.room.I.w0(parcel, readInt24, LoyaltyWalletObject.CREATOR);
                            break;
                        case '\t':
                            offerWalletObjectArr = (OfferWalletObject[]) androidx.room.I.w0(parcel, readInt24, OfferWalletObject.CREATOR);
                            break;
                        case '\n':
                            userAddress5 = (UserAddress) androidx.room.I.q0(parcel, readInt24, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress6 = (UserAddress) androidx.room.I.q0(parcel, readInt24, UserAddress.CREATOR);
                            break;
                        case '\f':
                            instrumentInfoArr2 = (InstrumentInfo[]) androidx.room.I.w0(parcel, readInt24, InstrumentInfo.CREATOR);
                            break;
                        default:
                            androidx.room.I.K1(parcel, readInt24);
                            break;
                    }
                }
                androidx.room.I.U0(parcel, V126);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.f30976a = str48;
                maskedWallet.f30977b = str49;
                maskedWallet.f30978c = strArr2;
                maskedWallet.f30979d = str50;
                maskedWallet.f30980e = zzaVar4;
                maskedWallet.f30981f = zzaVar5;
                maskedWallet.f30982g = loyaltyWalletObjectArr;
                maskedWallet.f30983h = offerWalletObjectArr;
                maskedWallet.f30984i = userAddress5;
                maskedWallet.f30985j = userAddress6;
                maskedWallet.f30986k = instrumentInfoArr2;
                return maskedWallet;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                int V127 = androidx.room.I.V1(parcel);
                String str51 = null;
                CommonWalletObject commonWalletObject = null;
                int i23 = 0;
                String str52 = null;
                while (parcel.dataPosition() < V127) {
                    int readInt25 = parcel.readInt();
                    char c21 = (char) readInt25;
                    if (c21 == 1) {
                        i23 = androidx.room.I.C1(parcel, readInt25);
                    } else if (c21 == 2) {
                        str51 = androidx.room.I.t0(parcel, readInt25);
                    } else if (c21 == 3) {
                        str52 = androidx.room.I.t0(parcel, readInt25);
                    } else if (c21 != 4) {
                        androidx.room.I.K1(parcel, readInt25);
                    } else {
                        commonWalletObject = (CommonWalletObject) androidx.room.I.q0(parcel, readInt25, CommonWalletObject.CREATOR);
                    }
                }
                androidx.room.I.U0(parcel, V127);
                return new OfferWalletObject(i23, str51, str52, commonWalletObject);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                int V128 = androidx.room.I.V1(parcel);
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < V128) {
                    int readInt26 = parcel.readInt();
                    if (((char) readInt26) != 1) {
                        androidx.room.I.K1(parcel, readInt26);
                    } else {
                        pendingIntent = (PendingIntent) androidx.room.I.q0(parcel, readInt26, PendingIntent.CREATOR);
                    }
                }
                androidx.room.I.U0(parcel, V128);
                PaymentCardRecognitionIntentResponse paymentCardRecognitionIntentResponse = new PaymentCardRecognitionIntentResponse();
                paymentCardRecognitionIntentResponse.f30990a = pendingIntent;
                return paymentCardRecognitionIntentResponse;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                int V129 = androidx.room.I.V1(parcel);
                String str53 = null;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                while (parcel.dataPosition() < V129) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 1) {
                        i24 = androidx.room.I.C1(parcel, readInt27);
                    } else if (c22 == 2) {
                        i25 = androidx.room.I.C1(parcel, readInt27);
                    } else if (c22 == 3) {
                        i26 = androidx.room.I.C1(parcel, readInt27);
                    } else if (c22 != 4) {
                        androidx.room.I.K1(parcel, readInt27);
                    } else {
                        str53 = androidx.room.I.t0(parcel, readInt27);
                    }
                }
                androidx.room.I.U0(parcel, V129);
                ButtonOptions buttonOptions = new ButtonOptions();
                buttonOptions.f31023e = false;
                buttonOptions.f31019a = ((Integer) Preconditions.checkNotNull(Integer.valueOf(i24))).intValue();
                buttonOptions.f31020b = ((Integer) Preconditions.checkNotNull(Integer.valueOf(i25))).intValue();
                buttonOptions.f31021c = ((Integer) Preconditions.checkNotNull(Integer.valueOf(i26))).intValue();
                buttonOptions.f31022d = (String) Preconditions.checkNotNull(str53);
                return buttonOptions;
            default:
                int V130 = androidx.room.I.V1(parcel);
                String str54 = null;
                String str55 = null;
                String str56 = null;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                int i27 = 0;
                boolean z17 = false;
                String str60 = null;
                while (parcel.dataPosition() < V130) {
                    int readInt28 = parcel.readInt();
                    switch ((char) readInt28) {
                        case 1:
                            str54 = androidx.room.I.t0(parcel, readInt28);
                            break;
                        case 2:
                            i27 = androidx.room.I.C1(parcel, readInt28);
                            break;
                        case 3:
                            z17 = androidx.room.I.w1(parcel, readInt28);
                            break;
                        case 4:
                            str60 = androidx.room.I.t0(parcel, readInt28);
                            break;
                        case 5:
                            str55 = androidx.room.I.t0(parcel, readInt28);
                            break;
                        case 6:
                            str56 = androidx.room.I.t0(parcel, readInt28);
                            break;
                        case 7:
                            str57 = androidx.room.I.t0(parcel, readInt28);
                            break;
                        case '\b':
                            str58 = androidx.room.I.t0(parcel, readInt28);
                            break;
                        case '\t':
                            str59 = androidx.room.I.t0(parcel, readInt28);
                            break;
                        default:
                            androidx.room.I.K1(parcel, readInt28);
                            break;
                    }
                }
                androidx.room.I.U0(parcel, V130);
                zzc zzcVar = new zzc();
                zzcVar.f31024a = str54;
                zzcVar.f31025b = i27;
                zzcVar.f31026c = z17;
                zzcVar.f31027d = str60;
                zzcVar.f31028e = str55;
                zzcVar.f31029f = str56;
                zzcVar.f31030g = str57;
                zzcVar.f31031h = str58;
                zzcVar.f31032i = str59;
                return zzcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        switch (this.f52884a) {
            case 0:
                return new zzoo[i10];
            case 1:
                return new zzoq[i10];
            case 2:
                return new ExecuteRequest[i10];
            case 3:
                return new ExecuteResult[i10];
            case 4:
                return new InitRequest[i10];
            case 5:
                return new InitResult[i10];
            case 6:
                return new zaa[i10];
            case 7:
                return new zag[i10];
            case 8:
                return new zai[i10];
            case 9:
                return new zak[i10];
            case 10:
                return new PaymentData[i10];
            case 11:
                return new PaymentDataRequest[i10];
            case 12:
                return new PaymentMethodToken[i10];
            case 13:
                return new PaymentMethodTokenizationParameters[i10];
            case 14:
                return new zzaj[i10];
            case 15:
                return new ShippingAddressRequirements[i10];
            case 16:
                return new TransactionInfo[i10];
            case 17:
                return new zzau[i10];
            case 18:
                return new zza[i10];
            case 19:
                return new CardInfo[i10];
            case 20:
                return new CardRequirements[i10];
            case 21:
                return new FullWallet[i10];
            case 22:
                return new InstrumentInfo[i10];
            case 23:
                return new IsReadyToPayRequest[i10];
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new LoyaltyWalletObject[i10];
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new MaskedWallet[i10];
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return new OfferWalletObject[i10];
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new PaymentCardRecognitionIntentResponse[i10];
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return new ButtonOptions[i10];
            default:
                return new zzc[i10];
        }
    }
}
