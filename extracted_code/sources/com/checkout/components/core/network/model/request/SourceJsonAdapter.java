package com.checkout.components.core.network.model.request;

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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/SourceJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/Source;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SourceJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25809o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25810p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25811q;

    /* renamed from: r, reason: collision with root package name */
    public final r f25812r;

    /* renamed from: s, reason: collision with root package name */
    public volatile Constructor f25813s;

    public SourceJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("token", "billing_address", "phone", "store_for_future_use");
        u uVar = u.f50854a;
        this.f25809o = moshi.b(String.class, uVar, "token");
        this.f25810p = moshi.b(BillingAddressNetworkEntity.class, uVar, "billingAddress");
        this.f25811q = moshi.b(PhoneNetworkEntity.class, uVar, "phone");
        this.f25812r = moshi.b(Boolean.class, uVar, "storeForFutureUse");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        BillingAddressNetworkEntity billingAddressNetworkEntity = null;
        PhoneNetworkEntity phoneNetworkEntity = null;
        Boolean bool = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f25809o.fromJson(reader);
                if (str == null) {
                    throw f.m("token", "token", reader);
                }
            } else if (h6 == 1) {
                billingAddressNetworkEntity = (BillingAddressNetworkEntity) this.f25810p.fromJson(reader);
                i10 &= -3;
            } else if (h6 == 2) {
                phoneNetworkEntity = (PhoneNetworkEntity) this.f25811q.fromJson(reader);
                i10 &= -5;
            } else if (h6 == 3) {
                bool = (Boolean) this.f25812r.fromJson(reader);
                i10 &= -9;
            }
        }
        reader.F();
        if (i10 == -15) {
            if (str != null) {
                return new Source(str, billingAddressNetworkEntity, phoneNetworkEntity, bool);
            }
            throw f.g("token", "token", reader);
        }
        Constructor constructor = this.f25813s;
        if (constructor == null) {
            constructor = Source.class.getDeclaredConstructor(String.class, BillingAddressNetworkEntity.class, PhoneNetworkEntity.class, Boolean.class, Integer.TYPE, f.f9238c);
            this.f25813s = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        if (str == null) {
            throw f.g("token", "token", reader);
        }
        Object newInstance = constructor.newInstance(str, billingAddressNetworkEntity, phoneNetworkEntity, bool, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (Source) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        Source source = (Source) obj;
        Intrinsics.d(writer, "writer");
        if (source == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("token");
        this.f25809o.toJson(writer, source.token);
        writer.g("billing_address");
        this.f25810p.toJson(writer, source.billingAddress);
        writer.g("phone");
        this.f25811q.toJson(writer, source.phone);
        writer.g("store_for_future_use");
        this.f25812r.toJson(writer, source.storeForFutureUse);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(28, "GeneratedJsonAdapter(Source)");
    }
}
