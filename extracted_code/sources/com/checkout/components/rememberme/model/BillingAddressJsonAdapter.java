package com.checkout.components.rememberme.model;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/rememberme/model/BillingAddressJsonAdapter;", "LIg/r;", "Lcom/checkout/components/rememberme/model/BillingAddress;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BillingAddressJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f26337o;

    /* renamed from: p, reason: collision with root package name */
    public final r f26338p;

    /* renamed from: q, reason: collision with root package name */
    public final r f26339q;

    public BillingAddressJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("first_name", "last_name", "phone", "address");
        u uVar = u.f50854a;
        this.f26337o = moshi.b(String.class, uVar, "firstName");
        this.f26338p = moshi.b(PhoneNetworkEntity.class, uVar, "phone");
        this.f26339q = moshi.b(BillingAddressNetworkEntity.class, uVar, "address");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        PhoneNetworkEntity phoneNetworkEntity = null;
        BillingAddressNetworkEntity billingAddressNetworkEntity = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 != -1) {
                r rVar = this.f26337o;
                if (h6 == 0) {
                    str = (String) rVar.fromJson(reader);
                } else if (h6 == 1) {
                    str2 = (String) rVar.fromJson(reader);
                } else if (h6 == 2) {
                    phoneNetworkEntity = (PhoneNetworkEntity) this.f26338p.fromJson(reader);
                } else if (h6 == 3) {
                    billingAddressNetworkEntity = (BillingAddressNetworkEntity) this.f26339q.fromJson(reader);
                }
            } else {
                reader.j();
                reader.N();
            }
        }
        reader.F();
        return new BillingAddress(str, str2, phoneNetworkEntity, billingAddressNetworkEntity);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        BillingAddress billingAddress = (BillingAddress) obj;
        Intrinsics.d(writer, "writer");
        if (billingAddress == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("first_name");
        String str = billingAddress.firstName;
        r rVar = this.f26337o;
        rVar.toJson(writer, str);
        writer.g("last_name");
        rVar.toJson(writer, billingAddress.lastName);
        writer.g("phone");
        this.f26338p.toJson(writer, billingAddress.f26335c);
        writer.g("address");
        this.f26339q.toJson(writer, billingAddress.f26336d);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(36, "GeneratedJsonAdapter(BillingAddress)");
    }
}
