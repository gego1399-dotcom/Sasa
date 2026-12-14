package com.checkout.components.card.operations.network.model;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/card/operations/network/model/CardMetaDataResponseJsonAdapter;", "LIg/r;", "Lcom/checkout/components/card/operations/network/model/CardMetaDataResponse;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "card_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CardMetaDataResponseJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25672o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25673p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25674q;

    /* renamed from: r, reason: collision with root package name */
    public final r f25675r;

    public CardMetaDataResponseJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("scheme", "scheme_local", "card_type", "card_category", "currency", "issuer", "issuer_country", "issuer_country_name", "product_id", "sub_product_id", "product_type", "regulated_indicator", "bin", "bin_max", "local_schemes");
        u uVar = u.f50854a;
        this.f25672o = moshi.b(String.class, uVar, "scheme");
        this.f25673p = moshi.b(String.class, uVar, "schemeLocal");
        this.f25674q = moshi.b(Boolean.class, uVar, "regulatedIndicator");
        this.f25675r = moshi.b(S.f(List.class, String.class), uVar, "localSchemes");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        Boolean bool = null;
        String str12 = null;
        String str13 = null;
        List list = null;
        while (reader.hasNext()) {
            String str14 = str;
            int h6 = reader.h(this.n);
            r rVar = this.f25672o;
            String str15 = str2;
            r rVar2 = this.f25673p;
            switch (h6) {
                case -1:
                    reader.j();
                    reader.N();
                    str = str14;
                    str2 = str15;
                case 0:
                    str = (String) rVar.fromJson(reader);
                    if (str == null) {
                        throw f.m("scheme", "scheme", reader);
                    }
                    str2 = str15;
                case 1:
                    str2 = (String) rVar2.fromJson(reader);
                    str = str14;
                case 2:
                    str3 = (String) rVar2.fromJson(reader);
                    str = str14;
                    str2 = str15;
                case 3:
                    str4 = (String) rVar2.fromJson(reader);
                    str = str14;
                    str2 = str15;
                case 4:
                    str5 = (String) rVar2.fromJson(reader);
                    str = str14;
                    str2 = str15;
                case 5:
                    str6 = (String) rVar2.fromJson(reader);
                    str = str14;
                    str2 = str15;
                case 6:
                    str7 = (String) rVar2.fromJson(reader);
                    str = str14;
                    str2 = str15;
                case 7:
                    str8 = (String) rVar2.fromJson(reader);
                    str = str14;
                    str2 = str15;
                case 8:
                    str9 = (String) rVar2.fromJson(reader);
                    str = str14;
                    str2 = str15;
                case 9:
                    str10 = (String) rVar2.fromJson(reader);
                    str = str14;
                    str2 = str15;
                case 10:
                    str11 = (String) rVar2.fromJson(reader);
                    str = str14;
                    str2 = str15;
                case 11:
                    bool = (Boolean) this.f25674q.fromJson(reader);
                    str = str14;
                    str2 = str15;
                case 12:
                    str12 = (String) rVar.fromJson(reader);
                    if (str12 == null) {
                        throw f.m("bin", "bin", reader);
                    }
                    str = str14;
                    str2 = str15;
                case 13:
                    str13 = (String) rVar2.fromJson(reader);
                    str = str14;
                    str2 = str15;
                case 14:
                    list = (List) this.f25675r.fromJson(reader);
                    str = str14;
                    str2 = str15;
                default:
                    str = str14;
                    str2 = str15;
            }
        }
        String str16 = str;
        String str17 = str2;
        reader.F();
        if (str16 == null) {
            throw f.g("scheme", "scheme", reader);
        }
        if (str12 != null) {
            return new CardMetaDataResponse(str16, str17, str3, str4, str5, str6, str7, str8, str9, str10, str11, bool, str12, str13, list);
        }
        throw f.g("bin", "bin", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        CardMetaDataResponse cardMetaDataResponse = (CardMetaDataResponse) obj;
        Intrinsics.d(writer, "writer");
        if (cardMetaDataResponse == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("scheme");
        String str = cardMetaDataResponse.f25659a;
        r rVar = this.f25672o;
        rVar.toJson(writer, str);
        writer.g("scheme_local");
        String str2 = cardMetaDataResponse.schemeLocal;
        r rVar2 = this.f25673p;
        rVar2.toJson(writer, str2);
        writer.g("card_type");
        rVar2.toJson(writer, cardMetaDataResponse.cardType);
        writer.g("card_category");
        rVar2.toJson(writer, cardMetaDataResponse.cardCategory);
        writer.g("currency");
        rVar2.toJson(writer, cardMetaDataResponse.f25663e);
        writer.g("issuer");
        rVar2.toJson(writer, cardMetaDataResponse.f25664f);
        writer.g("issuer_country");
        rVar2.toJson(writer, cardMetaDataResponse.issuerCountry);
        writer.g("issuer_country_name");
        rVar2.toJson(writer, cardMetaDataResponse.issuerCountryName);
        writer.g("product_id");
        rVar2.toJson(writer, cardMetaDataResponse.productId);
        writer.g("sub_product_id");
        rVar2.toJson(writer, cardMetaDataResponse.subProductId);
        writer.g("product_type");
        rVar2.toJson(writer, cardMetaDataResponse.productType);
        writer.g("regulated_indicator");
        this.f25674q.toJson(writer, cardMetaDataResponse.regulatedIndicator);
        writer.g("bin");
        rVar.toJson(writer, cardMetaDataResponse.m);
        writer.g("bin_max");
        rVar2.toJson(writer, cardMetaDataResponse.binMax);
        writer.g("local_schemes");
        this.f25675r.toJson(writer, cardMetaDataResponse.localSchemes);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(42, "GeneratedJsonAdapter(CardMetaDataResponse)");
    }
}
