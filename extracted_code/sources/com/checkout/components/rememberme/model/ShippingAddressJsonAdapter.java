package com.checkout.components.rememberme.model;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/rememberme/model/ShippingAddressJsonAdapter;", "LIg/r;", "Lcom/checkout/components/rememberme/model/ShippingAddress;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ShippingAddressJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f26392o;

    /* renamed from: p, reason: collision with root package name */
    public final r f26393p;

    /* renamed from: q, reason: collision with root package name */
    public final r f26394q;

    /* renamed from: r, reason: collision with root package name */
    public final r f26395r;

    /* renamed from: s, reason: collision with root package name */
    public final r f26396s;

    public ShippingAddressJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a(User.JsonKeys.ID, "first_name", "last_name", "company_name", "phone", "address", "is_default_shipping_address");
        u uVar = u.f50854a;
        this.f26392o = moshi.b(String.class, uVar, User.JsonKeys.ID);
        this.f26393p = moshi.b(String.class, uVar, "companyName");
        this.f26394q = moshi.b(PhoneNetworkEntity.class, uVar, "phone");
        this.f26395r = moshi.b(BillingAddressNetworkEntity.class, uVar, "address");
        this.f26396s = moshi.b(Boolean.TYPE, uVar, "isDefaultShippingAddress");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        Boolean bool = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        PhoneNetworkEntity phoneNetworkEntity = null;
        BillingAddressNetworkEntity billingAddressNetworkEntity = null;
        while (true) {
            Boolean bool2 = bool;
            String str5 = str;
            if (!reader.hasNext()) {
                String str6 = str2;
                reader.F();
                if (str5 == null) {
                    throw Kg.f.g(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                }
                if (str6 == null) {
                    throw Kg.f.g("firstName", "first_name", reader);
                }
                if (str3 == null) {
                    throw Kg.f.g("lastName", "last_name", reader);
                }
                if (phoneNetworkEntity == null) {
                    throw Kg.f.g("phone", "phone", reader);
                }
                if (billingAddressNetworkEntity == null) {
                    throw Kg.f.g("address", "address", reader);
                }
                if (bool2 != null) {
                    return new ShippingAddress(str5, str6, str3, str4, phoneNetworkEntity, billingAddressNetworkEntity, bool2.booleanValue());
                }
                throw Kg.f.g("isDefaultShippingAddress", "is_default_shipping_address", reader);
            }
            String str7 = str2;
            int h6 = reader.h(this.n);
            r rVar = this.f26392o;
            switch (h6) {
                case -1:
                    reader.j();
                    reader.N();
                    bool = bool2;
                    str2 = str7;
                    str = str5;
                case 0:
                    str = (String) rVar.fromJson(reader);
                    if (str == null) {
                        throw Kg.f.m(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                    }
                    bool = bool2;
                    str2 = str7;
                case 1:
                    str2 = (String) rVar.fromJson(reader);
                    if (str2 == null) {
                        throw Kg.f.m("firstName", "first_name", reader);
                    }
                    bool = bool2;
                    str = str5;
                case 2:
                    str3 = (String) rVar.fromJson(reader);
                    if (str3 == null) {
                        throw Kg.f.m("lastName", "last_name", reader);
                    }
                    bool = bool2;
                    str2 = str7;
                    str = str5;
                case 3:
                    str4 = (String) this.f26393p.fromJson(reader);
                    bool = bool2;
                    str2 = str7;
                    str = str5;
                case 4:
                    phoneNetworkEntity = (PhoneNetworkEntity) this.f26394q.fromJson(reader);
                    if (phoneNetworkEntity == null) {
                        throw Kg.f.m("phone", "phone", reader);
                    }
                    bool = bool2;
                    str2 = str7;
                    str = str5;
                case 5:
                    billingAddressNetworkEntity = (BillingAddressNetworkEntity) this.f26395r.fromJson(reader);
                    if (billingAddressNetworkEntity == null) {
                        throw Kg.f.m("address", "address", reader);
                    }
                    bool = bool2;
                    str2 = str7;
                    str = str5;
                case 6:
                    bool = (Boolean) this.f26396s.fromJson(reader);
                    if (bool == null) {
                        throw Kg.f.m("isDefaultShippingAddress", "is_default_shipping_address", reader);
                    }
                    str2 = str7;
                    str = str5;
                default:
                    bool = bool2;
                    str2 = str7;
                    str = str5;
            }
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        ShippingAddress shippingAddress = (ShippingAddress) obj;
        Intrinsics.d(writer, "writer");
        if (shippingAddress == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(User.JsonKeys.ID);
        String str = shippingAddress.f26385a;
        r rVar = this.f26392o;
        rVar.toJson(writer, str);
        writer.g("first_name");
        rVar.toJson(writer, shippingAddress.firstName);
        writer.g("last_name");
        rVar.toJson(writer, shippingAddress.lastName);
        writer.g("company_name");
        this.f26393p.toJson(writer, shippingAddress.companyName);
        writer.g("phone");
        this.f26394q.toJson(writer, shippingAddress.f26389e);
        writer.g("address");
        this.f26395r.toJson(writer, shippingAddress.f26390f);
        writer.g("is_default_shipping_address");
        this.f26396s.toJson(writer, Boolean.valueOf(shippingAddress.isDefaultShippingAddress));
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(37, "GeneratedJsonAdapter(ShippingAddress)");
    }
}
