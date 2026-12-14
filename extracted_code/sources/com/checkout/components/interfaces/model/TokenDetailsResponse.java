package com.checkout.components.interfaces.model;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import android.support.v4.media.session.a;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b6\b\u0087\b\u0018\u00002\u00020\u0001BÉ\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0010\u0010!\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0010\u0010\"\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b$\u0010\u001eJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b&\u0010\u001eJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b'\u0010\u001eJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b*\u0010\u001eJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b/\u0010\u001eJÚ\u0001\u00100\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b2\u0010\u001eJ\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u0010\u001bJ\u001a\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b;\u0010<\u001a\u0004\b:\u0010\u001bR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u00109\u0012\u0004\b?\u0010<\u001a\u0004\b>\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bC\u0010A\u001a\u0004\bD\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bE\u0010A\u001a\u0004\bF\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bG\u0010A\u001a\u0004\bH\u0010\u001eR \u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bI\u0010A\u0012\u0004\bK\u0010<\u001a\u0004\bJ\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bL\u0010A\u001a\u0004\bM\u0010\u001eR\"\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bN\u0010A\u0012\u0004\bP\u0010<\u001a\u0004\bO\u0010\u001eR\"\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bQ\u0010A\u0012\u0004\bS\u0010<\u001a\u0004\bR\u0010\u001eR\"\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bT\u0010A\u0012\u0004\bV\u0010<\u001a\u0004\bU\u0010\u001eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bW\u0010A\u001a\u0004\bX\u0010\u001eR\"\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bY\u0010A\u0012\u0004\b[\u0010<\u001a\u0004\bZ\u0010\u001eR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\\\u0010A\u0012\u0004\b^\u0010<\u001a\u0004\b]\u0010\u001eR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b_\u0010A\u0012\u0004\ba\u0010<\u001a\u0004\b`\u0010\u001eR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bb\u0010c\u0012\u0004\be\u0010<\u001a\u0004\bd\u0010,R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010.R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bi\u0010A\u001a\u0004\bj\u0010\u001e¨\u0006k"}, d2 = {"Lcom/checkout/components/interfaces/model/TokenDetailsResponse;", "", "", "expiryMonth", "expiryYear", "", "last4", "bin", "type", "token", "expiresOn", "scheme", "schemeLocal", "cardType", "cardCategory", "issuer", "issuerCountry", "productId", "productType", "Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "billingAddress", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "phone", "name", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Ljava/lang/String;)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "()Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "component17", "()Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "component18", "copy", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;Ljava/lang/String;)Lcom/checkout/components/interfaces/model/TokenDetailsResponse;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getExpiryMonth", "getExpiryMonth$annotations", "()V", "b", "getExpiryYear", "getExpiryYear$annotations", "c", "Ljava/lang/String;", "getLast4", "d", "getBin", "e", "getType", "f", "getToken", "g", "getExpiresOn", "getExpiresOn$annotations", "h", "getScheme", "i", "getSchemeLocal", "getSchemeLocal$annotations", "j", "getCardType", "getCardType$annotations", "k", "getCardCategory", "getCardCategory$annotations", "l", "getIssuer", "m", "getIssuerCountry", "getIssuerCountry$annotations", "n", "getProductId", "getProductId$annotations", "o", "getProductType", "getProductType$annotations", "p", "Lcom/checkout/components/interfaces/model/BillingAddressNetworkEntity;", "getBillingAddress", "getBillingAddress$annotations", "q", "Lcom/checkout/components/interfaces/model/PhoneNetworkEntity;", "getPhone", "r", "getName", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TokenDetailsResponse {
    public static final int $stable = 0;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int expiryMonth;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int expiryYear;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String last4;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String bin;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String type;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String token;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String expiresOn;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String scheme;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String schemeLocal;

    /* renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final String cardType;

    /* renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String cardCategory;

    /* renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final String issuer;

    /* renamed from: m, reason: from kotlin metadata */
    private final String issuerCountry;

    /* renamed from: n, reason: from kotlin metadata */
    private final String productId;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final String productType;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final BillingAddressNetworkEntity billingAddress;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final PhoneNetworkEntity phone;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final String name;

    public TokenDetailsResponse(@InterfaceC0529o(name = "expiry_month") int i10, @InterfaceC0529o(name = "expiry_year") int i11, String last4, String bin, String type, String token, @InterfaceC0529o(name = "expires_on") String expiresOn, String str, @InterfaceC0529o(name = "scheme_local") String str2, @InterfaceC0529o(name = "card_type") String str3, @InterfaceC0529o(name = "card_category") String str4, String str5, @InterfaceC0529o(name = "issuer_country") String str6, @InterfaceC0529o(name = "product_id") String str7, @InterfaceC0529o(name = "product_type") String str8, @InterfaceC0529o(name = "billing_address") BillingAddressNetworkEntity billingAddressNetworkEntity, PhoneNetworkEntity phoneNetworkEntity, String str9) {
        Intrinsics.d(last4, "last4");
        Intrinsics.d(bin, "bin");
        Intrinsics.d(type, "type");
        Intrinsics.d(token, "token");
        Intrinsics.d(expiresOn, "expiresOn");
        this.expiryMonth = i10;
        this.expiryYear = i11;
        this.last4 = last4;
        this.bin = bin;
        this.type = type;
        this.token = token;
        this.expiresOn = expiresOn;
        this.scheme = str;
        this.schemeLocal = str2;
        this.cardType = str3;
        this.cardCategory = str4;
        this.issuer = str5;
        this.issuerCountry = str6;
        this.productId = str7;
        this.productType = str8;
        this.billingAddress = billingAddressNetworkEntity;
        this.phone = phoneNetworkEntity;
        this.name = str9;
    }

    public static /* synthetic */ TokenDetailsResponse copy$default(TokenDetailsResponse tokenDetailsResponse, int i10, int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, BillingAddressNetworkEntity billingAddressNetworkEntity, PhoneNetworkEntity phoneNetworkEntity, String str14, int i12, Object obj) {
        String str15;
        PhoneNetworkEntity phoneNetworkEntity2;
        int i13 = (i12 & 1) != 0 ? tokenDetailsResponse.expiryMonth : i10;
        int i14 = (i12 & 2) != 0 ? tokenDetailsResponse.expiryYear : i11;
        String str16 = (i12 & 4) != 0 ? tokenDetailsResponse.last4 : str;
        String str17 = (i12 & 8) != 0 ? tokenDetailsResponse.bin : str2;
        String str18 = (i12 & 16) != 0 ? tokenDetailsResponse.type : str3;
        String str19 = (i12 & 32) != 0 ? tokenDetailsResponse.token : str4;
        String str20 = (i12 & 64) != 0 ? tokenDetailsResponse.expiresOn : str5;
        String str21 = (i12 & 128) != 0 ? tokenDetailsResponse.scheme : str6;
        String str22 = (i12 & 256) != 0 ? tokenDetailsResponse.schemeLocal : str7;
        String str23 = (i12 & 512) != 0 ? tokenDetailsResponse.cardType : str8;
        String str24 = (i12 & 1024) != 0 ? tokenDetailsResponse.cardCategory : str9;
        String str25 = (i12 & 2048) != 0 ? tokenDetailsResponse.issuer : str10;
        String str26 = (i12 & 4096) != 0 ? tokenDetailsResponse.issuerCountry : str11;
        String str27 = (i12 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? tokenDetailsResponse.productId : str12;
        int i15 = i13;
        String str28 = (i12 & 16384) != 0 ? tokenDetailsResponse.productType : str13;
        BillingAddressNetworkEntity billingAddressNetworkEntity2 = (i12 & 32768) != 0 ? tokenDetailsResponse.billingAddress : billingAddressNetworkEntity;
        PhoneNetworkEntity phoneNetworkEntity3 = (i12 & 65536) != 0 ? tokenDetailsResponse.phone : phoneNetworkEntity;
        if ((i12 & 131072) != 0) {
            phoneNetworkEntity2 = phoneNetworkEntity3;
            str15 = tokenDetailsResponse.name;
        } else {
            str15 = str14;
            phoneNetworkEntity2 = phoneNetworkEntity3;
        }
        return tokenDetailsResponse.copy(i15, i14, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, billingAddressNetworkEntity2, phoneNetworkEntity2, str15);
    }

    @InterfaceC0529o(name = "billing_address")
    public static /* synthetic */ void getBillingAddress$annotations() {
    }

    @InterfaceC0529o(name = "card_category")
    public static /* synthetic */ void getCardCategory$annotations() {
    }

    @InterfaceC0529o(name = "card_type")
    public static /* synthetic */ void getCardType$annotations() {
    }

    @InterfaceC0529o(name = "expires_on")
    public static /* synthetic */ void getExpiresOn$annotations() {
    }

    @InterfaceC0529o(name = "expiry_month")
    public static /* synthetic */ void getExpiryMonth$annotations() {
    }

    @InterfaceC0529o(name = "expiry_year")
    public static /* synthetic */ void getExpiryYear$annotations() {
    }

    @InterfaceC0529o(name = "issuer_country")
    public static /* synthetic */ void getIssuerCountry$annotations() {
    }

    @InterfaceC0529o(name = "product_id")
    public static /* synthetic */ void getProductId$annotations() {
    }

    @InterfaceC0529o(name = "product_type")
    public static /* synthetic */ void getProductType$annotations() {
    }

    @InterfaceC0529o(name = "scheme_local")
    public static /* synthetic */ void getSchemeLocal$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final int getExpiryMonth() {
        return this.expiryMonth;
    }

    /* renamed from: component10, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* renamed from: component11, reason: from getter */
    public final String getCardCategory() {
        return this.cardCategory;
    }

    /* renamed from: component12, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    /* renamed from: component13, reason: from getter */
    public final String getIssuerCountry() {
        return this.issuerCountry;
    }

    /* renamed from: component14, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* renamed from: component15, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* renamed from: component16, reason: from getter */
    public final BillingAddressNetworkEntity getBillingAddress() {
        return this.billingAddress;
    }

    /* renamed from: component17, reason: from getter */
    public final PhoneNetworkEntity getPhone() {
        return this.phone;
    }

    /* renamed from: component18, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final int getExpiryYear() {
        return this.expiryYear;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLast4() {
        return this.last4;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBin() {
        return this.bin;
    }

    /* renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component6, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* renamed from: component7, reason: from getter */
    public final String getExpiresOn() {
        return this.expiresOn;
    }

    /* renamed from: component8, reason: from getter */
    public final String getScheme() {
        return this.scheme;
    }

    /* renamed from: component9, reason: from getter */
    public final String getSchemeLocal() {
        return this.schemeLocal;
    }

    public final TokenDetailsResponse copy(@InterfaceC0529o(name = "expiry_month") int expiryMonth, @InterfaceC0529o(name = "expiry_year") int expiryYear, String last4, String bin, String type, String token, @InterfaceC0529o(name = "expires_on") String expiresOn, String scheme, @InterfaceC0529o(name = "scheme_local") String schemeLocal, @InterfaceC0529o(name = "card_type") String cardType, @InterfaceC0529o(name = "card_category") String cardCategory, String issuer, @InterfaceC0529o(name = "issuer_country") String issuerCountry, @InterfaceC0529o(name = "product_id") String productId, @InterfaceC0529o(name = "product_type") String productType, @InterfaceC0529o(name = "billing_address") BillingAddressNetworkEntity billingAddress, PhoneNetworkEntity phone, String name) {
        Intrinsics.d(last4, "last4");
        Intrinsics.d(bin, "bin");
        Intrinsics.d(type, "type");
        Intrinsics.d(token, "token");
        Intrinsics.d(expiresOn, "expiresOn");
        return new TokenDetailsResponse(expiryMonth, expiryYear, last4, bin, type, token, expiresOn, scheme, schemeLocal, cardType, cardCategory, issuer, issuerCountry, productId, productType, billingAddress, phone, name);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenDetailsResponse)) {
            return false;
        }
        TokenDetailsResponse tokenDetailsResponse = (TokenDetailsResponse) other;
        return this.expiryMonth == tokenDetailsResponse.expiryMonth && this.expiryYear == tokenDetailsResponse.expiryYear && Intrinsics.areEqual(this.last4, tokenDetailsResponse.last4) && Intrinsics.areEqual(this.bin, tokenDetailsResponse.bin) && Intrinsics.areEqual(this.type, tokenDetailsResponse.type) && Intrinsics.areEqual(this.token, tokenDetailsResponse.token) && Intrinsics.areEqual(this.expiresOn, tokenDetailsResponse.expiresOn) && Intrinsics.areEqual(this.scheme, tokenDetailsResponse.scheme) && Intrinsics.areEqual(this.schemeLocal, tokenDetailsResponse.schemeLocal) && Intrinsics.areEqual(this.cardType, tokenDetailsResponse.cardType) && Intrinsics.areEqual(this.cardCategory, tokenDetailsResponse.cardCategory) && Intrinsics.areEqual(this.issuer, tokenDetailsResponse.issuer) && Intrinsics.areEqual(this.issuerCountry, tokenDetailsResponse.issuerCountry) && Intrinsics.areEqual(this.productId, tokenDetailsResponse.productId) && Intrinsics.areEqual(this.productType, tokenDetailsResponse.productType) && Intrinsics.areEqual(this.billingAddress, tokenDetailsResponse.billingAddress) && Intrinsics.areEqual(this.phone, tokenDetailsResponse.phone) && Intrinsics.areEqual(this.name, tokenDetailsResponse.name);
    }

    public final BillingAddressNetworkEntity getBillingAddress() {
        return this.billingAddress;
    }

    public final String getBin() {
        return this.bin;
    }

    public final String getCardCategory() {
        return this.cardCategory;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getExpiresOn() {
        return this.expiresOn;
    }

    public final int getExpiryMonth() {
        return this.expiryMonth;
    }

    public final int getExpiryYear() {
        return this.expiryYear;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public final String getIssuerCountry() {
        return this.issuerCountry;
    }

    public final String getLast4() {
        return this.last4;
    }

    public final String getName() {
        return this.name;
    }

    public final PhoneNetworkEntity getPhone() {
        return this.phone;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getSchemeLocal() {
        return this.schemeLocal;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int e10 = a.e(this.expiresOn, a.e(this.token, a.e(this.type, a.e(this.bin, a.e(this.last4, B.e(this.expiryYear, Integer.hashCode(this.expiryMonth) * 31, 31))))));
        String str = this.scheme;
        int hashCode = (e10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.schemeLocal;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardType;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardCategory;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.issuer;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.issuerCountry;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.productId;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.productType;
        int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        BillingAddressNetworkEntity billingAddressNetworkEntity = this.billingAddress;
        int hashCode9 = (hashCode8 + (billingAddressNetworkEntity == null ? 0 : billingAddressNetworkEntity.hashCode())) * 31;
        PhoneNetworkEntity phoneNetworkEntity = this.phone;
        int hashCode10 = (hashCode9 + (phoneNetworkEntity == null ? 0 : phoneNetworkEntity.hashCode())) * 31;
        String str9 = this.name;
        return hashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        int i10 = this.expiryMonth;
        int i11 = this.expiryYear;
        String str = this.last4;
        String str2 = this.bin;
        String str3 = this.type;
        String str4 = this.token;
        String str5 = this.expiresOn;
        String str6 = this.scheme;
        String str7 = this.schemeLocal;
        String str8 = this.cardType;
        String str9 = this.cardCategory;
        String str10 = this.issuer;
        String str11 = this.issuerCountry;
        String str12 = this.productId;
        String str13 = this.productType;
        BillingAddressNetworkEntity billingAddressNetworkEntity = this.billingAddress;
        PhoneNetworkEntity phoneNetworkEntity = this.phone;
        String str14 = this.name;
        StringBuilder k10 = f.k(i10, i11, "TokenDetailsResponse(expiryMonth=", ", expiryYear=", ", last4=");
        B.z(k10, str, ", bin=", str2, ", type=");
        B.z(k10, str3, ", token=", str4, ", expiresOn=");
        B.z(k10, str5, ", scheme=", str6, ", schemeLocal=");
        B.z(k10, str7, ", cardType=", str8, ", cardCategory=");
        B.z(k10, str9, ", issuer=", str10, ", issuerCountry=");
        B.z(k10, str11, ", productId=", str12, ", productType=");
        k10.append(str13);
        k10.append(", billingAddress=");
        k10.append(billingAddressNetworkEntity);
        k10.append(", phone=");
        k10.append(phoneNetworkEntity);
        k10.append(", name=");
        k10.append(str14);
        k10.append(")");
        return k10.toString();
    }

    public /* synthetic */ TokenDetailsResponse(int i10, int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, BillingAddressNetworkEntity billingAddressNetworkEntity, PhoneNetworkEntity phoneNetworkEntity, String str14, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, str, str2, str3, str4, str5, (i12 & 128) != 0 ? null : str6, (i12 & 256) != 0 ? null : str7, (i12 & 512) != 0 ? null : str8, (i12 & 1024) != 0 ? null : str9, (i12 & 2048) != 0 ? null : str10, (i12 & 4096) != 0 ? null : str11, (i12 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? null : str12, (i12 & 16384) != 0 ? null : str13, (32768 & i12) != 0 ? null : billingAddressNetworkEntity, (65536 & i12) != 0 ? null : phoneNetworkEntity, (i12 & 131072) != 0 ? null : str14);
    }
}
