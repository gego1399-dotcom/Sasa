package com.checkout.components.interfaces.model.paymentsession;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/StoredCardInstrumentJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/paymentsession/StoredCardInstrument;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/paymentsession/StoredCardInstrument;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/paymentsession/StoredCardInstrument;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StoredCardInstrumentJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26245a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26246b;

    /* renamed from: c, reason: collision with root package name */
    private final r f26247c;

    /* renamed from: d, reason: collision with root package name */
    private final r f26248d;

    /* renamed from: e, reason: collision with root package name */
    private final r f26249e;

    /* renamed from: f, reason: collision with root package name */
    private volatile Constructor f26250f;

    public StoredCardInstrumentJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26245a = w.a("type", "bin", "card_category", "card_type", "expiry_month", "expiry_year", "fingerprint", "is_default", "issuer", "issuer_country", "last4", "product_id", "product_type", "scheme", "scheme_local", "instrument_reference");
        u uVar = u.f50854a;
        this.f26246b = moshi.b(String.class, uVar, "type");
        this.f26247c = moshi.b(String.class, uVar, "bin");
        this.f26248d = moshi.b(Integer.class, uVar, "expiryMonth");
        this.f26249e = moshi.b(Boolean.class, uVar, "isDefault");
    }

    public final String toString() {
        return AbstractC4307q.f(42, "GeneratedJsonAdapter(StoredCardInstrument)");
    }

    @Override // Ig.r
    public final StoredCardInstrument fromJson(y reader) {
        int i10;
        int i11;
        Intrinsics.d(reader, "reader");
        reader.D();
        int i12 = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num = null;
        Integer num2 = null;
        String str5 = null;
        Boolean bool = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        while (reader.hasNext()) {
            switch (reader.h(this.f26245a)) {
                case -1:
                    reader.j();
                    reader.N();
                    continue;
                case 0:
                    str = (String) this.f26246b.fromJson(reader);
                    if (str == null) {
                        throw f.m("type", "type", reader);
                    }
                    continue;
                case 1:
                    i11 = -3;
                    str2 = (String) this.f26247c.fromJson(reader);
                    break;
                case 2:
                    i11 = -5;
                    str3 = (String) this.f26247c.fromJson(reader);
                    break;
                case 3:
                    i11 = -9;
                    str4 = (String) this.f26247c.fromJson(reader);
                    break;
                case 4:
                    i11 = -17;
                    num = (Integer) this.f26248d.fromJson(reader);
                    break;
                case 5:
                    i11 = -33;
                    num2 = (Integer) this.f26248d.fromJson(reader);
                    break;
                case 6:
                    i11 = -65;
                    str5 = (String) this.f26247c.fromJson(reader);
                    break;
                case 7:
                    i11 = -129;
                    bool = (Boolean) this.f26249e.fromJson(reader);
                    break;
                case 8:
                    i11 = -257;
                    str6 = (String) this.f26247c.fromJson(reader);
                    break;
                case 9:
                    i11 = -513;
                    str7 = (String) this.f26247c.fromJson(reader);
                    break;
                case 10:
                    i11 = -1025;
                    str8 = (String) this.f26247c.fromJson(reader);
                    break;
                case 11:
                    i11 = -2049;
                    str9 = (String) this.f26247c.fromJson(reader);
                    break;
                case 12:
                    i11 = -4097;
                    str10 = (String) this.f26247c.fromJson(reader);
                    break;
                case 13:
                    i11 = -8193;
                    str11 = (String) this.f26247c.fromJson(reader);
                    break;
                case 14:
                    i11 = -16385;
                    str12 = (String) this.f26247c.fromJson(reader);
                    break;
                case 15:
                    i11 = -32769;
                    str13 = (String) this.f26247c.fromJson(reader);
                    break;
            }
            i12 &= i11;
        }
        reader.F();
        if (i12 == -65535) {
            String str14 = str6;
            Boolean bool2 = bool;
            String str15 = str5;
            Integer num3 = num2;
            Integer num4 = num;
            String str16 = str4;
            String str17 = str3;
            String str18 = str2;
            String str19 = str;
            if (str19 != null) {
                return new StoredCardInstrument(str19, str18, str17, str16, num4, num3, str15, bool2, str14, str7, str8, str9, str10, str11, str12, str13);
            }
            throw f.g("type", "type", reader);
        }
        String str20 = str6;
        Boolean bool3 = bool;
        String str21 = str5;
        Integer num5 = num2;
        Integer num6 = num;
        String str22 = str4;
        String str23 = str3;
        String str24 = str2;
        String str25 = str;
        Constructor constructor = this.f26250f;
        if (constructor == null) {
            i10 = i12;
            constructor = StoredCardInstrument.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, Integer.class, Integer.class, String.class, Boolean.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, Integer.TYPE, f.f9238c);
            this.f26250f = constructor;
            Intrinsics.c(constructor, "also(...)");
        } else {
            i10 = i12;
        }
        Constructor constructor2 = constructor;
        if (str25 == null) {
            throw f.g("type", "type", reader);
        }
        Object newInstance = constructor2.newInstance(str25, str24, str23, str22, num6, num5, str21, bool3, str20, str7, str8, str9, str10, str11, str12, str13, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (StoredCardInstrument) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, StoredCardInstrument value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("type");
        this.f26246b.toJson(writer, value_.getType());
        writer.g("bin");
        this.f26247c.toJson(writer, value_.getBin());
        writer.g("card_category");
        this.f26247c.toJson(writer, value_.getCardCategory());
        writer.g("card_type");
        this.f26247c.toJson(writer, value_.getCardType());
        writer.g("expiry_month");
        this.f26248d.toJson(writer, value_.getExpiryMonth());
        writer.g("expiry_year");
        this.f26248d.toJson(writer, value_.getExpiryYear());
        writer.g("fingerprint");
        this.f26247c.toJson(writer, value_.getFingerprint());
        writer.g("is_default");
        this.f26249e.toJson(writer, value_.isDefault());
        writer.g("issuer");
        this.f26247c.toJson(writer, value_.getIssuer());
        writer.g("issuer_country");
        this.f26247c.toJson(writer, value_.getIssuerCountry());
        writer.g("last4");
        this.f26247c.toJson(writer, value_.getLast4());
        writer.g("product_id");
        this.f26247c.toJson(writer, value_.getProductId());
        writer.g("product_type");
        this.f26247c.toJson(writer, value_.getProductType());
        writer.g("scheme");
        this.f26247c.toJson(writer, value_.getScheme());
        writer.g("scheme_local");
        this.f26247c.toJson(writer, value_.getSchemeLocal());
        writer.g("instrument_reference");
        this.f26247c.toJson(writer, value_.getInstrumentReference());
        writer.e();
    }
}
