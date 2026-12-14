package com.checkout.components.interfaces.model;

import A.B;
import android.support.v4.media.session.a;
import j0.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010#J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013HÆ\u0003JÄ\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006?"}, d2 = {"Lcom/checkout/components/interfaces/model/CardMetadata;", "", "scheme", "", "schemeLocal", "cardType", "cardCategory", "currency", "issuer", "issuerCountry", "issuerCountryName", "productId", "subProductId", "productType", "regulatedIndicator", "", "bin", "binMax", "localSchemes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getScheme", "()Ljava/lang/String;", "getSchemeLocal", "getCardType", "getCardCategory", "getCurrency", "getIssuer", "getIssuerCountry", "getIssuerCountryName", "getProductId", "getSubProductId", "getProductType", "getRegulatedIndicator", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBin", "getBinMax", "getLocalSchemes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/checkout/components/interfaces/model/CardMetadata;", "equals", "other", "hashCode", "", "toString", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CardMetadata {
    public static final int $stable = 8;
    private final String bin;
    private final String binMax;
    private final String cardCategory;
    private final String cardType;
    private final String currency;
    private final String issuer;
    private final String issuerCountry;
    private final String issuerCountryName;
    private final List<String> localSchemes;
    private final String productId;
    private final String productType;
    private final Boolean regulatedIndicator;
    private final String scheme;
    private final String schemeLocal;
    private final String subProductId;

    public CardMetadata(String scheme, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Boolean bool, String bin, String str11, List<String> list) {
        Intrinsics.d(scheme, "scheme");
        Intrinsics.d(bin, "bin");
        this.scheme = scheme;
        this.schemeLocal = str;
        this.cardType = str2;
        this.cardCategory = str3;
        this.currency = str4;
        this.issuer = str5;
        this.issuerCountry = str6;
        this.issuerCountryName = str7;
        this.productId = str8;
        this.subProductId = str9;
        this.productType = str10;
        this.regulatedIndicator = bool;
        this.bin = bin;
        this.binMax = str11;
        this.localSchemes = list;
    }

    /* renamed from: component1, reason: from getter */
    public final String getScheme() {
        return this.scheme;
    }

    /* renamed from: component10, reason: from getter */
    public final String getSubProductId() {
        return this.subProductId;
    }

    /* renamed from: component11, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* renamed from: component12, reason: from getter */
    public final Boolean getRegulatedIndicator() {
        return this.regulatedIndicator;
    }

    /* renamed from: component13, reason: from getter */
    public final String getBin() {
        return this.bin;
    }

    /* renamed from: component14, reason: from getter */
    public final String getBinMax() {
        return this.binMax;
    }

    public final List<String> component15() {
        return this.localSchemes;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSchemeLocal() {
        return this.schemeLocal;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCardCategory() {
        return this.cardCategory;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component6, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    /* renamed from: component7, reason: from getter */
    public final String getIssuerCountry() {
        return this.issuerCountry;
    }

    /* renamed from: component8, reason: from getter */
    public final String getIssuerCountryName() {
        return this.issuerCountryName;
    }

    /* renamed from: component9, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public final CardMetadata copy(String scheme, String schemeLocal, String cardType, String cardCategory, String currency, String issuer, String issuerCountry, String issuerCountryName, String productId, String subProductId, String productType, Boolean regulatedIndicator, String bin, String binMax, List<String> localSchemes) {
        Intrinsics.d(scheme, "scheme");
        Intrinsics.d(bin, "bin");
        return new CardMetadata(scheme, schemeLocal, cardType, cardCategory, currency, issuer, issuerCountry, issuerCountryName, productId, subProductId, productType, regulatedIndicator, bin, binMax, localSchemes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardMetadata)) {
            return false;
        }
        CardMetadata cardMetadata = (CardMetadata) other;
        return Intrinsics.areEqual(this.scheme, cardMetadata.scheme) && Intrinsics.areEqual(this.schemeLocal, cardMetadata.schemeLocal) && Intrinsics.areEqual(this.cardType, cardMetadata.cardType) && Intrinsics.areEqual(this.cardCategory, cardMetadata.cardCategory) && Intrinsics.areEqual(this.currency, cardMetadata.currency) && Intrinsics.areEqual(this.issuer, cardMetadata.issuer) && Intrinsics.areEqual(this.issuerCountry, cardMetadata.issuerCountry) && Intrinsics.areEqual(this.issuerCountryName, cardMetadata.issuerCountryName) && Intrinsics.areEqual(this.productId, cardMetadata.productId) && Intrinsics.areEqual(this.subProductId, cardMetadata.subProductId) && Intrinsics.areEqual(this.productType, cardMetadata.productType) && Intrinsics.areEqual(this.regulatedIndicator, cardMetadata.regulatedIndicator) && Intrinsics.areEqual(this.bin, cardMetadata.bin) && Intrinsics.areEqual(this.binMax, cardMetadata.binMax) && Intrinsics.areEqual(this.localSchemes, cardMetadata.localSchemes);
    }

    public final String getBin() {
        return this.bin;
    }

    public final String getBinMax() {
        return this.binMax;
    }

    public final String getCardCategory() {
        return this.cardCategory;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public final String getIssuerCountry() {
        return this.issuerCountry;
    }

    public final String getIssuerCountryName() {
        return this.issuerCountryName;
    }

    public final List<String> getLocalSchemes() {
        return this.localSchemes;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final Boolean getRegulatedIndicator() {
        return this.regulatedIndicator;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getSchemeLocal() {
        return this.schemeLocal;
    }

    public final String getSubProductId() {
        return this.subProductId;
    }

    public int hashCode() {
        int hashCode = this.scheme.hashCode() * 31;
        String str = this.schemeLocal;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cardType;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardCategory;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.currency;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.issuer;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.issuerCountry;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.issuerCountryName;
        int hashCode8 = (hashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.productId;
        int hashCode9 = (hashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.subProductId;
        int hashCode10 = (hashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.productType;
        int hashCode11 = (hashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Boolean bool = this.regulatedIndicator;
        int e10 = a.e(this.bin, (hashCode11 + (bool == null ? 0 : bool.hashCode())) * 31);
        String str11 = this.binMax;
        int hashCode12 = (e10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List<String> list = this.localSchemes;
        return hashCode12 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.scheme;
        String str2 = this.schemeLocal;
        String str3 = this.cardType;
        String str4 = this.cardCategory;
        String str5 = this.currency;
        String str6 = this.issuer;
        String str7 = this.issuerCountry;
        String str8 = this.issuerCountryName;
        String str9 = this.productId;
        String str10 = this.subProductId;
        String str11 = this.productType;
        Boolean bool = this.regulatedIndicator;
        String str12 = this.bin;
        String str13 = this.binMax;
        List<String> list = this.localSchemes;
        StringBuilder p10 = f.p("CardMetadata(scheme=", str, ", schemeLocal=", str2, ", cardType=");
        B.z(p10, str3, ", cardCategory=", str4, ", currency=");
        B.z(p10, str5, ", issuer=", str6, ", issuerCountry=");
        B.z(p10, str7, ", issuerCountryName=", str8, ", productId=");
        B.z(p10, str9, ", subProductId=", str10, ", productType=");
        p10.append(str11);
        p10.append(", regulatedIndicator=");
        p10.append(bool);
        p10.append(", bin=");
        B.z(p10, str12, ", binMax=", str13, ", localSchemes=");
        p10.append(list);
        p10.append(")");
        return p10.toString();
    }

    public /* synthetic */ CardMetadata(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Boolean bool, String str12, String str13, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & 512) != 0 ? null : str10, (i10 & 1024) != 0 ? null : str11, (i10 & 2048) != 0 ? null : bool, str12, (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? null : str13, (i10 & 16384) != 0 ? null : list);
    }
}
