package com.checkout.components.core.network.model.request;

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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/ConfigurationOverridesJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/ConfigurationOverrides;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ConfigurationOverridesJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25727o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25728p;

    /* renamed from: q, reason: collision with root package name */
    public volatile Constructor f25729q;

    public ConfigurationOverridesJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("amount", "currency");
        Class cls = Integer.TYPE;
        u uVar = u.f50854a;
        this.f25727o = moshi.b(cls, uVar, "amount");
        this.f25728p = moshi.b(String.class, uVar, "currency");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        Integer num = null;
        String str = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                num = (Integer) this.f25727o.fromJson(reader);
                if (num == null) {
                    throw f.m("amount", "amount", reader);
                }
            } else if (h6 == 1) {
                str = (String) this.f25728p.fromJson(reader);
                i10 = -3;
            }
        }
        reader.F();
        if (i10 == -3) {
            if (num != null) {
                return new ConfigurationOverrides(num.intValue(), str);
            }
            throw f.g("amount", "amount", reader);
        }
        Constructor constructor = this.f25729q;
        if (constructor == null) {
            Class cls = f.f9238c;
            Class cls2 = Integer.TYPE;
            constructor = ConfigurationOverrides.class.getDeclaredConstructor(cls2, String.class, cls2, cls);
            this.f25729q = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        if (num == null) {
            throw f.g("amount", "amount", reader);
        }
        Object newInstance = constructor.newInstance(num, str, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (ConfigurationOverrides) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        ConfigurationOverrides configurationOverrides = (ConfigurationOverrides) obj;
        Intrinsics.d(writer, "writer");
        if (configurationOverrides == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("amount");
        this.f25727o.toJson(writer, Integer.valueOf(configurationOverrides.f25725a));
        writer.g("currency");
        this.f25728p.toJson(writer, configurationOverrides.f25726b);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(44, "GeneratedJsonAdapter(ConfigurationOverrides)");
    }
}
