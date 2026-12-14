package com.checkout.components.card.operations.tokenisation.network.model;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/card/operations/tokenisation/network/model/ShippingJsonAdapter;", "LIg/r;", "Lcom/checkout/components/card/operations/tokenisation/network/model/Shipping;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "card_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ShippingJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25691o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25692p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25693q;

    /* renamed from: r, reason: collision with root package name */
    public volatile Constructor f25694r;

    public ShippingJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("first_name", "last_name", "company_name", "phone", "address");
        u uVar = u.f50854a;
        this.f25691o = moshi.b(String.class, uVar, "firstName");
        this.f25692p = moshi.b(PhoneNetworkEntity.class, uVar, "phone");
        this.f25693q = moshi.b(BillingAddressNetworkEntity.class, uVar, "address");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        String str3 = null;
        PhoneNetworkEntity phoneNetworkEntity = null;
        BillingAddressNetworkEntity billingAddressNetworkEntity = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f25691o.fromJson(reader);
                i10 &= -2;
            } else if (h6 == 1) {
                str2 = (String) this.f25691o.fromJson(reader);
                i10 &= -3;
            } else if (h6 == 2) {
                str3 = (String) this.f25691o.fromJson(reader);
                i10 &= -5;
            } else if (h6 == 3) {
                phoneNetworkEntity = (PhoneNetworkEntity) this.f25692p.fromJson(reader);
            } else if (h6 == 4) {
                billingAddressNetworkEntity = (BillingAddressNetworkEntity) this.f25693q.fromJson(reader);
            }
        }
        reader.F();
        if (i10 == -8) {
            BillingAddressNetworkEntity billingAddressNetworkEntity2 = billingAddressNetworkEntity;
            PhoneNetworkEntity phoneNetworkEntity2 = phoneNetworkEntity;
            return new Shipping(str, str2, str3, phoneNetworkEntity2, billingAddressNetworkEntity2);
        }
        BillingAddressNetworkEntity billingAddressNetworkEntity3 = billingAddressNetworkEntity;
        PhoneNetworkEntity phoneNetworkEntity3 = phoneNetworkEntity;
        String str4 = str3;
        String str5 = str2;
        String str6 = str;
        Constructor constructor = this.f25694r;
        if (constructor == null) {
            constructor = Shipping.class.getDeclaredConstructor(String.class, String.class, String.class, PhoneNetworkEntity.class, BillingAddressNetworkEntity.class, Integer.TYPE, f.f9238c);
            this.f25694r = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Object newInstance = constructor.newInstance(str6, str5, str4, phoneNetworkEntity3, billingAddressNetworkEntity3, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (Shipping) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        Shipping shipping = (Shipping) obj;
        Intrinsics.d(writer, "writer");
        if (shipping == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("first_name");
        String str = shipping.firstName;
        r rVar = this.f25691o;
        rVar.toJson(writer, str);
        writer.g("last_name");
        rVar.toJson(writer, shipping.lastName);
        writer.g("company_name");
        rVar.toJson(writer, shipping.companyName);
        writer.g("phone");
        this.f25692p.toJson(writer, shipping.f25689d);
        writer.g("address");
        this.f25693q.toJson(writer, shipping.f25690e);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(30, "GeneratedJsonAdapter(Shipping)");
    }
}
