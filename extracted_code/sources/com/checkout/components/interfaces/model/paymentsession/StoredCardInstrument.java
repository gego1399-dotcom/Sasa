package com.checkout.components.interfaces.model.paymentsession;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bT\b\u0087\b\u0018\u00002\u00020\u0001BÃ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0012\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0018J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0018J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0018J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0018J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0018J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0018J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0018J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u0018JÎ\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u0018J\u0010\u0010-\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u00103\u001a\u0004\b6\u0010\u0018R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00103\u0012\u0004\b9\u0010:\u001a\u0004\b8\u0010\u0018R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u00103\u0012\u0004\b=\u0010:\u001a\u0004\b<\u0010\u0018R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bA\u0010:\u001a\u0004\b@\u0010\u001dR\"\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010?\u0012\u0004\bD\u0010:\u001a\u0004\bC\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u00103\u001a\u0004\bF\u0010\u0018R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010H\u0012\u0004\bI\u0010:\u001a\u0004\b\f\u0010!R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bJ\u00103\u001a\u0004\bK\u0010\u0018R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bL\u00103\u0012\u0004\bN\u0010:\u001a\u0004\bM\u0010\u0018R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bO\u00103\u001a\u0004\bP\u0010\u0018R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bQ\u00103\u0012\u0004\bS\u0010:\u001a\u0004\bR\u0010\u0018R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bT\u00103\u0012\u0004\bV\u0010:\u001a\u0004\bU\u0010\u0018R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bW\u00103\u001a\u0004\bX\u0010\u0018R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bY\u00103\u0012\u0004\b[\u0010:\u001a\u0004\bZ\u0010\u0018R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\\\u00103\u0012\u0004\b^\u0010:\u001a\u0004\b]\u0010\u0018¨\u0006_"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/StoredCardInstrument;", "", "", "type", "bin", "cardCategory", "cardType", "", "expiryMonth", "expiryYear", "fingerprint", "", "isDefault", "issuer", "issuerCountry", "last4", "productId", "productType", "scheme", "schemeLocal", "instrumentReference", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "component7", "component8", "()Ljava/lang/Boolean;", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/checkout/components/interfaces/model/paymentsession/StoredCardInstrument;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getType", "b", "getBin", "c", "getCardCategory", "getCardCategory$annotations", "()V", "d", "getCardType", "getCardType$annotations", "e", "Ljava/lang/Integer;", "getExpiryMonth", "getExpiryMonth$annotations", "f", "getExpiryYear", "getExpiryYear$annotations", "g", "getFingerprint", "h", "Ljava/lang/Boolean;", "isDefault$annotations", "i", "getIssuer", "j", "getIssuerCountry", "getIssuerCountry$annotations", "k", "getLast4", "l", "getProductId", "getProductId$annotations", "m", "getProductType", "getProductType$annotations", "n", "getScheme", "o", "getSchemeLocal", "getSchemeLocal$annotations", "p", "getInstrumentReference", "getInstrumentReference$annotations", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class StoredCardInstrument {
    public static final int $stable = 0;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String type;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String bin;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String cardCategory;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String cardType;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Integer expiryMonth;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Integer expiryYear;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String fingerprint;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Boolean isDefault;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String issuer;

    /* renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final String issuerCountry;

    /* renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String last4;

    /* renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final String productId;

    /* renamed from: m, reason: from kotlin metadata */
    private final String productType;

    /* renamed from: n, reason: from kotlin metadata */
    private final String scheme;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final String schemeLocal;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final String instrumentReference;

    public StoredCardInstrument(String type, String str, @InterfaceC0529o(name = "card_category") String str2, @InterfaceC0529o(name = "card_type") String str3, @InterfaceC0529o(name = "expiry_month") Integer num, @InterfaceC0529o(name = "expiry_year") Integer num2, String str4, @InterfaceC0529o(name = "is_default") Boolean bool, String str5, @InterfaceC0529o(name = "issuer_country") String str6, String str7, @InterfaceC0529o(name = "product_id") String str8, @InterfaceC0529o(name = "product_type") String str9, String str10, @InterfaceC0529o(name = "scheme_local") String str11, @InterfaceC0529o(name = "instrument_reference") String str12) {
        Intrinsics.d(type, "type");
        this.type = type;
        this.bin = str;
        this.cardCategory = str2;
        this.cardType = str3;
        this.expiryMonth = num;
        this.expiryYear = num2;
        this.fingerprint = str4;
        this.isDefault = bool;
        this.issuer = str5;
        this.issuerCountry = str6;
        this.last4 = str7;
        this.productId = str8;
        this.productType = str9;
        this.scheme = str10;
        this.schemeLocal = str11;
        this.instrumentReference = str12;
    }

    @InterfaceC0529o(name = "card_category")
    public static /* synthetic */ void getCardCategory$annotations() {
    }

    @InterfaceC0529o(name = "card_type")
    public static /* synthetic */ void getCardType$annotations() {
    }

    @InterfaceC0529o(name = "expiry_month")
    public static /* synthetic */ void getExpiryMonth$annotations() {
    }

    @InterfaceC0529o(name = "expiry_year")
    public static /* synthetic */ void getExpiryYear$annotations() {
    }

    @InterfaceC0529o(name = "instrument_reference")
    public static /* synthetic */ void getInstrumentReference$annotations() {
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

    @InterfaceC0529o(name = "is_default")
    public static /* synthetic */ void isDefault$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component10, reason: from getter */
    public final String getIssuerCountry() {
        return this.issuerCountry;
    }

    /* renamed from: component11, reason: from getter */
    public final String getLast4() {
        return this.last4;
    }

    /* renamed from: component12, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* renamed from: component13, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* renamed from: component14, reason: from getter */
    public final String getScheme() {
        return this.scheme;
    }

    /* renamed from: component15, reason: from getter */
    public final String getSchemeLocal() {
        return this.schemeLocal;
    }

    /* renamed from: component16, reason: from getter */
    public final String getInstrumentReference() {
        return this.instrumentReference;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBin() {
        return this.bin;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCardCategory() {
        return this.cardCategory;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getExpiryMonth() {
        return this.expiryMonth;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getExpiryYear() {
        return this.expiryYear;
    }

    /* renamed from: component7, reason: from getter */
    public final String getFingerprint() {
        return this.fingerprint;
    }

    /* renamed from: component8, reason: from getter */
    public final Boolean getIsDefault() {
        return this.isDefault;
    }

    /* renamed from: component9, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    public final StoredCardInstrument copy(String type, String bin, @InterfaceC0529o(name = "card_category") String cardCategory, @InterfaceC0529o(name = "card_type") String cardType, @InterfaceC0529o(name = "expiry_month") Integer expiryMonth, @InterfaceC0529o(name = "expiry_year") Integer expiryYear, String fingerprint, @InterfaceC0529o(name = "is_default") Boolean isDefault, String issuer, @InterfaceC0529o(name = "issuer_country") String issuerCountry, String last4, @InterfaceC0529o(name = "product_id") String productId, @InterfaceC0529o(name = "product_type") String productType, String scheme, @InterfaceC0529o(name = "scheme_local") String schemeLocal, @InterfaceC0529o(name = "instrument_reference") String instrumentReference) {
        Intrinsics.d(type, "type");
        return new StoredCardInstrument(type, bin, cardCategory, cardType, expiryMonth, expiryYear, fingerprint, isDefault, issuer, issuerCountry, last4, productId, productType, scheme, schemeLocal, instrumentReference);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoredCardInstrument)) {
            return false;
        }
        StoredCardInstrument storedCardInstrument = (StoredCardInstrument) other;
        return Intrinsics.areEqual(this.type, storedCardInstrument.type) && Intrinsics.areEqual(this.bin, storedCardInstrument.bin) && Intrinsics.areEqual(this.cardCategory, storedCardInstrument.cardCategory) && Intrinsics.areEqual(this.cardType, storedCardInstrument.cardType) && Intrinsics.areEqual(this.expiryMonth, storedCardInstrument.expiryMonth) && Intrinsics.areEqual(this.expiryYear, storedCardInstrument.expiryYear) && Intrinsics.areEqual(this.fingerprint, storedCardInstrument.fingerprint) && Intrinsics.areEqual(this.isDefault, storedCardInstrument.isDefault) && Intrinsics.areEqual(this.issuer, storedCardInstrument.issuer) && Intrinsics.areEqual(this.issuerCountry, storedCardInstrument.issuerCountry) && Intrinsics.areEqual(this.last4, storedCardInstrument.last4) && Intrinsics.areEqual(this.productId, storedCardInstrument.productId) && Intrinsics.areEqual(this.productType, storedCardInstrument.productType) && Intrinsics.areEqual(this.scheme, storedCardInstrument.scheme) && Intrinsics.areEqual(this.schemeLocal, storedCardInstrument.schemeLocal) && Intrinsics.areEqual(this.instrumentReference, storedCardInstrument.instrumentReference);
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

    public final Integer getExpiryMonth() {
        return this.expiryMonth;
    }

    public final Integer getExpiryYear() {
        return this.expiryYear;
    }

    public final String getFingerprint() {
        return this.fingerprint;
    }

    public final String getInstrumentReference() {
        return this.instrumentReference;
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

    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        String str = this.bin;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cardCategory;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardType;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.expiryMonth;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.expiryYear;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.fingerprint;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isDefault;
        int hashCode8 = (hashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.issuer;
        int hashCode9 = (hashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.issuerCountry;
        int hashCode10 = (hashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.last4;
        int hashCode11 = (hashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.productId;
        int hashCode12 = (hashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.productType;
        int hashCode13 = (hashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.scheme;
        int hashCode14 = (hashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.schemeLocal;
        int hashCode15 = (hashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.instrumentReference;
        return hashCode15 + (str12 != null ? str12.hashCode() : 0);
    }

    public final Boolean isDefault() {
        return this.isDefault;
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.bin;
        String str3 = this.cardCategory;
        String str4 = this.cardType;
        Integer num = this.expiryMonth;
        Integer num2 = this.expiryYear;
        String str5 = this.fingerprint;
        Boolean bool = this.isDefault;
        String str6 = this.issuer;
        String str7 = this.issuerCountry;
        String str8 = this.last4;
        String str9 = this.productId;
        String str10 = this.productType;
        String str11 = this.scheme;
        String str12 = this.schemeLocal;
        String str13 = this.instrumentReference;
        StringBuilder p10 = f.p("StoredCardInstrument(type=", str, ", bin=", str2, ", cardCategory=");
        B.z(p10, str3, ", cardType=", str4, ", expiryMonth=");
        p10.append(num);
        p10.append(", expiryYear=");
        p10.append(num2);
        p10.append(", fingerprint=");
        p10.append(str5);
        p10.append(", isDefault=");
        p10.append(bool);
        p10.append(", issuer=");
        B.z(p10, str6, ", issuerCountry=", str7, ", last4=");
        B.z(p10, str8, ", productId=", str9, ", productType=");
        B.z(p10, str10, ", scheme=", str11, ", schemeLocal=");
        return B.r(p10, str12, ", instrumentReference=", str13, ")");
    }

    public /* synthetic */ StoredCardInstrument(String str, String str2, String str3, String str4, Integer num, Integer num2, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : num2, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : bool, (i10 & 256) != 0 ? null : str6, (i10 & 512) != 0 ? null : str7, (i10 & 1024) != 0 ? null : str8, (i10 & 2048) != 0 ? null : str9, (i10 & 4096) != 0 ? null : str10, (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? null : str11, (i10 & 16384) != 0 ? null : str12, (i10 & 32768) != 0 ? null : str13);
    }
}
