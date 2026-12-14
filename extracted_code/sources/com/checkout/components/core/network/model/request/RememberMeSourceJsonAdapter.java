package com.checkout.components.core.network.model.request;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/RememberMeSourceJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/RememberMeSource;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RememberMeSourceJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25793o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25794p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25795q;

    /* renamed from: r, reason: collision with root package name */
    public final r f25796r;

    /* renamed from: s, reason: collision with root package name */
    public volatile Constructor f25797s;

    public RememberMeSourceJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("token", "token_reference", "store_for_future_use", "billingAddress", "cvv");
        u uVar = u.f50854a;
        this.f25793o = moshi.b(String.class, uVar, "token");
        this.f25794p = moshi.b(Boolean.TYPE, uVar, "storeForFutureUse");
        this.f25795q = moshi.b(BillingAddressNetworkEntity.class, uVar, "billingAddress");
        this.f25796r = moshi.b(String.class, uVar, "cvvToken");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        Boolean bool = null;
        BillingAddressNetworkEntity billingAddressNetworkEntity = null;
        String str3 = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f25793o.fromJson(reader);
                if (str == null) {
                    throw f.m("token", "token", reader);
                }
            } else if (h6 == 1) {
                str2 = (String) this.f25793o.fromJson(reader);
                if (str2 == null) {
                    throw f.m("tokenReference", "token_reference", reader);
                }
            } else if (h6 == 2) {
                bool = (Boolean) this.f25794p.fromJson(reader);
                if (bool == null) {
                    throw f.m("storeForFutureUse", "store_for_future_use", reader);
                }
            } else if (h6 == 3) {
                billingAddressNetworkEntity = (BillingAddressNetworkEntity) this.f25795q.fromJson(reader);
                i10 &= -9;
            } else if (h6 == 4) {
                str3 = (String) this.f25796r.fromJson(reader);
                i10 &= -17;
            }
        }
        reader.F();
        if (i10 == -25) {
            Boolean bool2 = bool;
            String str4 = str2;
            String str5 = str;
            if (str5 == null) {
                throw f.g("token", "token", reader);
            }
            if (str4 == null) {
                throw f.g("tokenReference", "token_reference", reader);
            }
            if (bool2 == null) {
                throw f.g("storeForFutureUse", "store_for_future_use", reader);
            }
            return new RememberMeSource(str5, str4, bool2.booleanValue(), billingAddressNetworkEntity, str3);
        }
        Boolean bool3 = bool;
        String str6 = str3;
        String str7 = str2;
        BillingAddressNetworkEntity billingAddressNetworkEntity2 = billingAddressNetworkEntity;
        String str8 = str;
        Constructor constructor = this.f25797s;
        if (constructor == null) {
            constructor = RememberMeSource.class.getDeclaredConstructor(String.class, String.class, Boolean.TYPE, BillingAddressNetworkEntity.class, String.class, Integer.TYPE, f.f9238c);
            this.f25797s = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Constructor constructor2 = constructor;
        if (str8 == null) {
            throw f.g("token", "token", reader);
        }
        if (str7 == null) {
            throw f.g("tokenReference", "token_reference", reader);
        }
        if (bool3 == null) {
            throw f.g("storeForFutureUse", "store_for_future_use", reader);
        }
        Object newInstance = constructor2.newInstance(str8, str7, bool3, billingAddressNetworkEntity2, str6, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (RememberMeSource) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        RememberMeSource rememberMeSource = (RememberMeSource) obj;
        Intrinsics.d(writer, "writer");
        if (rememberMeSource == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("token");
        String str = rememberMeSource.f25788a;
        r rVar = this.f25793o;
        rVar.toJson(writer, str);
        writer.g("token_reference");
        rVar.toJson(writer, rememberMeSource.tokenReference);
        writer.g("store_for_future_use");
        this.f25794p.toJson(writer, Boolean.valueOf(rememberMeSource.storeForFutureUse));
        writer.g("billingAddress");
        this.f25795q.toJson(writer, rememberMeSource.f25791d);
        writer.g("cvv");
        this.f25796r.toJson(writer, rememberMeSource.cvvToken);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(38, "GeneratedJsonAdapter(RememberMeSource)");
    }
}
