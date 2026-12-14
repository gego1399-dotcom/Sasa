package com.checkout.components.rememberme.model;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/rememberme/model/CardDetailsJsonAdapter;", "LIg/r;", "Lcom/checkout/components/rememberme/model/CardDetails;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CardDetailsJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f26352o;

    /* renamed from: p, reason: collision with root package name */
    public final r f26353p;

    /* renamed from: q, reason: collision with root package name */
    public final r f26354q;

    public CardDetailsJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("scheme", "scheme_local", "last4", "expiry_month", "expiry_year", "card_type", "card_category", "issuer", "issuer_country", "name", "bin", "product_id", "product_type");
        u uVar = u.f50854a;
        this.f26352o = moshi.b(String.class, uVar, "scheme");
        this.f26353p = moshi.b(String.class, uVar, "last4");
        this.f26354q = moshi.b(Integer.class, uVar, "expiryMonth");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        Integer num2 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            r rVar = this.f26354q;
            String str12 = str;
            r rVar2 = this.f26352o;
            switch (h6) {
                case -1:
                    reader.j();
                    reader.N();
                    break;
                case 0:
                    str = (String) rVar2.fromJson(reader);
                    continue;
                case 1:
                    str2 = (String) rVar2.fromJson(reader);
                    break;
                case 2:
                    str3 = (String) this.f26353p.fromJson(reader);
                    if (str3 == null) {
                        throw Kg.f.m("last4", "last4", reader);
                    }
                    break;
                case 3:
                    num = (Integer) rVar.fromJson(reader);
                    break;
                case 4:
                    num2 = (Integer) rVar.fromJson(reader);
                    break;
                case 5:
                    str4 = (String) rVar2.fromJson(reader);
                    break;
                case 6:
                    str5 = (String) rVar2.fromJson(reader);
                    break;
                case 7:
                    str6 = (String) rVar2.fromJson(reader);
                    break;
                case 8:
                    str7 = (String) rVar2.fromJson(reader);
                    break;
                case 9:
                    str8 = (String) rVar2.fromJson(reader);
                    break;
                case 10:
                    str9 = (String) rVar2.fromJson(reader);
                    break;
                case 11:
                    str10 = (String) rVar2.fromJson(reader);
                    break;
                case 12:
                    str11 = (String) rVar2.fromJson(reader);
                    break;
            }
            str = str12;
        }
        String str13 = str;
        reader.F();
        if (str3 != null) {
            return new CardDetails(str13, str2, str3, num, num2, str4, str5, str6, str7, str8, str9, str10, str11);
        }
        throw Kg.f.g("last4", "last4", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        CardDetails cardDetails = (CardDetails) obj;
        Intrinsics.d(writer, "writer");
        if (cardDetails == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("scheme");
        String str = cardDetails.f26340a;
        r rVar = this.f26352o;
        rVar.toJson(writer, str);
        writer.g("scheme_local");
        rVar.toJson(writer, cardDetails.schemeLocal);
        writer.g("last4");
        this.f26353p.toJson(writer, cardDetails.f26342c);
        writer.g("expiry_month");
        Integer num = cardDetails.expiryMonth;
        r rVar2 = this.f26354q;
        rVar2.toJson(writer, num);
        writer.g("expiry_year");
        rVar2.toJson(writer, cardDetails.expiryYear);
        writer.g("card_type");
        rVar.toJson(writer, cardDetails.cardType);
        writer.g("card_category");
        rVar.toJson(writer, cardDetails.cardCategory);
        writer.g("issuer");
        rVar.toJson(writer, cardDetails.f26347h);
        writer.g("issuer_country");
        rVar.toJson(writer, cardDetails.issuerCountry);
        writer.g("name");
        rVar.toJson(writer, cardDetails.f26349j);
        writer.g("bin");
        rVar.toJson(writer, cardDetails.f26350k);
        writer.g("product_id");
        rVar.toJson(writer, cardDetails.productId);
        writer.g("product_type");
        rVar.toJson(writer, cardDetails.productType);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(33, "GeneratedJsonAdapter(CardDetails)");
    }
}
