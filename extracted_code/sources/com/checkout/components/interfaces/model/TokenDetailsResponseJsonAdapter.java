package com.checkout.components.interfaces.model;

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

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/TokenDetailsResponseJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/TokenDetailsResponse;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/TokenDetailsResponse;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/TokenDetailsResponse;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TokenDetailsResponseJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26114a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26115b;

    /* renamed from: c, reason: collision with root package name */
    private final r f26116c;

    /* renamed from: d, reason: collision with root package name */
    private final r f26117d;

    /* renamed from: e, reason: collision with root package name */
    private final r f26118e;

    /* renamed from: f, reason: collision with root package name */
    private final r f26119f;

    /* renamed from: g, reason: collision with root package name */
    private volatile Constructor f26120g;

    public TokenDetailsResponseJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26114a = w.a("expiry_month", "expiry_year", "last4", "bin", "type", "token", "expires_on", "scheme", "scheme_local", "card_type", "card_category", "issuer", "issuer_country", "product_id", "product_type", "billing_address", "phone", "name");
        Class cls = Integer.TYPE;
        u uVar = u.f50854a;
        this.f26115b = moshi.b(cls, uVar, "expiryMonth");
        this.f26116c = moshi.b(String.class, uVar, "last4");
        this.f26117d = moshi.b(String.class, uVar, "scheme");
        this.f26118e = moshi.b(BillingAddressNetworkEntity.class, uVar, "billingAddress");
        this.f26119f = moshi.b(PhoneNetworkEntity.class, uVar, "phone");
    }

    public final String toString() {
        return AbstractC4307q.f(42, "GeneratedJsonAdapter(TokenDetailsResponse)");
    }

    @Override // Ig.r
    public final TokenDetailsResponse fromJson(y reader) {
        String str;
        int i10;
        Intrinsics.d(reader, "reader");
        reader.D();
        int i11 = -1;
        Integer num = null;
        Integer num2 = null;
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
        String str12 = null;
        String str13 = null;
        String str14 = null;
        BillingAddressNetworkEntity billingAddressNetworkEntity = null;
        PhoneNetworkEntity phoneNetworkEntity = null;
        String str15 = null;
        while (true) {
            Integer num3 = num;
            Integer num4 = num2;
            String str16 = str2;
            String str17 = str3;
            String str18 = str4;
            String str19 = str5;
            if (!reader.hasNext()) {
                String str20 = str6;
                reader.F();
                if (i11 == -262017) {
                    if (num3 == null) {
                        throw f.g("expiryMonth", "expiry_month", reader);
                    }
                    int intValue = num3.intValue();
                    if (num4 == null) {
                        throw f.g("expiryYear", "expiry_year", reader);
                    }
                    int intValue2 = num4.intValue();
                    if (str16 == null) {
                        throw f.g("last4", "last4", reader);
                    }
                    if (str17 == null) {
                        throw f.g("bin", "bin", reader);
                    }
                    if (str18 == null) {
                        throw f.g("type", "type", reader);
                    }
                    if (str19 == null) {
                        throw f.g("token", "token", reader);
                    }
                    if (str20 != null) {
                        return new TokenDetailsResponse(intValue, intValue2, str16, str17, str18, str19, str20, str7, str8, str9, str10, str11, str12, str13, str14, billingAddressNetworkEntity, phoneNetworkEntity, str15);
                    }
                    throw f.g("expiresOn", "expires_on", reader);
                }
                int i12 = i11;
                Constructor constructor = this.f26120g;
                if (constructor == null) {
                    Class cls = f.f9238c;
                    Class cls2 = Integer.TYPE;
                    Class[] clsArr = {cls2, cls2, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, BillingAddressNetworkEntity.class, PhoneNetworkEntity.class, String.class, cls2, cls};
                    str = str17;
                    constructor = TokenDetailsResponse.class.getDeclaredConstructor(clsArr);
                    this.f26120g = constructor;
                    Intrinsics.c(constructor, "also(...)");
                } else {
                    str = str17;
                }
                if (num3 == null) {
                    throw f.g("expiryMonth", "expiry_month", reader);
                }
                if (num4 == null) {
                    throw f.g("expiryYear", "expiry_year", reader);
                }
                if (str16 == null) {
                    throw f.g("last4", "last4", reader);
                }
                if (str == null) {
                    throw f.g("bin", "bin", reader);
                }
                if (str18 == null) {
                    throw f.g("type", "type", reader);
                }
                if (str19 == null) {
                    throw f.g("token", "token", reader);
                }
                if (str20 == null) {
                    throw f.g("expiresOn", "expires_on", reader);
                }
                String str21 = str;
                Object newInstance = constructor.newInstance(num3, num4, str16, str21, str18, str19, str20, str7, str8, str9, str10, str11, str12, str13, str14, billingAddressNetworkEntity, phoneNetworkEntity, str15, Integer.valueOf(i12), null);
                Intrinsics.c(newInstance, "newInstance(...)");
                return (TokenDetailsResponse) newInstance;
            }
            String str22 = str6;
            switch (reader.h(this.f26114a)) {
                case -1:
                    reader.j();
                    reader.N();
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 0:
                    num = (Integer) this.f26115b.fromJson(reader);
                    if (num == null) {
                        throw f.m("expiryMonth", "expiry_month", reader);
                    }
                    str6 = str22;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 1:
                    num2 = (Integer) this.f26115b.fromJson(reader);
                    if (num2 == null) {
                        throw f.m("expiryYear", "expiry_year", reader);
                    }
                    str6 = str22;
                    num = num3;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 2:
                    String str23 = (String) this.f26116c.fromJson(reader);
                    if (str23 == null) {
                        throw f.m("last4", "last4", reader);
                    }
                    str2 = str23;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 3:
                    String str24 = (String) this.f26116c.fromJson(reader);
                    if (str24 == null) {
                        throw f.m("bin", "bin", reader);
                    }
                    str3 = str24;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str4 = str18;
                    str5 = str19;
                case 4:
                    String str25 = (String) this.f26116c.fromJson(reader);
                    if (str25 == null) {
                        throw f.m("type", "type", reader);
                    }
                    str4 = str25;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str5 = str19;
                case 5:
                    String str26 = (String) this.f26116c.fromJson(reader);
                    if (str26 == null) {
                        throw f.m("token", "token", reader);
                    }
                    str5 = str26;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                case 6:
                    str6 = (String) this.f26116c.fromJson(reader);
                    if (str6 == null) {
                        throw f.m("expiresOn", "expires_on", reader);
                    }
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 7:
                    str7 = (String) this.f26117d.fromJson(reader);
                    i11 &= -129;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 8:
                    str8 = (String) this.f26117d.fromJson(reader);
                    i11 &= -257;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 9:
                    str9 = (String) this.f26117d.fromJson(reader);
                    i11 &= -513;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 10:
                    str10 = (String) this.f26117d.fromJson(reader);
                    i11 &= -1025;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 11:
                    str11 = (String) this.f26117d.fromJson(reader);
                    i11 &= -2049;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 12:
                    str12 = (String) this.f26117d.fromJson(reader);
                    i11 &= -4097;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 13:
                    str13 = (String) this.f26117d.fromJson(reader);
                    i11 &= -8193;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 14:
                    str14 = (String) this.f26117d.fromJson(reader);
                    i11 &= -16385;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 15:
                    billingAddressNetworkEntity = (BillingAddressNetworkEntity) this.f26118e.fromJson(reader);
                    i10 = -32769;
                    i11 &= i10;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 16:
                    phoneNetworkEntity = (PhoneNetworkEntity) this.f26119f.fromJson(reader);
                    i10 = -65537;
                    i11 &= i10;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                case 17:
                    str15 = (String) this.f26117d.fromJson(reader);
                    i10 = -131073;
                    i11 &= i10;
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
                default:
                    str6 = str22;
                    num = num3;
                    num2 = num4;
                    str2 = str16;
                    str3 = str17;
                    str4 = str18;
                    str5 = str19;
            }
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, TokenDetailsResponse value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("expiry_month");
        this.f26115b.toJson(writer, Integer.valueOf(value_.getExpiryMonth()));
        writer.g("expiry_year");
        this.f26115b.toJson(writer, Integer.valueOf(value_.getExpiryYear()));
        writer.g("last4");
        this.f26116c.toJson(writer, value_.getLast4());
        writer.g("bin");
        this.f26116c.toJson(writer, value_.getBin());
        writer.g("type");
        this.f26116c.toJson(writer, value_.getType());
        writer.g("token");
        this.f26116c.toJson(writer, value_.getToken());
        writer.g("expires_on");
        this.f26116c.toJson(writer, value_.getExpiresOn());
        writer.g("scheme");
        this.f26117d.toJson(writer, value_.getScheme());
        writer.g("scheme_local");
        this.f26117d.toJson(writer, value_.getSchemeLocal());
        writer.g("card_type");
        this.f26117d.toJson(writer, value_.getCardType());
        writer.g("card_category");
        this.f26117d.toJson(writer, value_.getCardCategory());
        writer.g("issuer");
        this.f26117d.toJson(writer, value_.getIssuer());
        writer.g("issuer_country");
        this.f26117d.toJson(writer, value_.getIssuerCountry());
        writer.g("product_id");
        this.f26117d.toJson(writer, value_.getProductId());
        writer.g("product_type");
        this.f26117d.toJson(writer, value_.getProductType());
        writer.g("billing_address");
        this.f26118e.toJson(writer, value_.getBillingAddress());
        writer.g("phone");
        this.f26119f.toJson(writer, value_.getPhone());
        writer.g("name");
        this.f26117d.toJson(writer, value_.getName());
        writer.e();
    }
}
