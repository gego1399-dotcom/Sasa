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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/StoredCardSourceJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/StoredCardSource;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StoredCardSourceJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25816o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25817p;

    /* renamed from: q, reason: collision with root package name */
    public volatile Constructor f25818q;

    public StoredCardSourceJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("instrument_reference", "cvv");
        u uVar = u.f50854a;
        this.f25816o = moshi.b(String.class, uVar, "instrumentReference");
        this.f25817p = moshi.b(String.class, uVar, "cvvToken");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f25816o.fromJson(reader);
                if (str == null) {
                    throw f.m("instrumentReference", "instrument_reference", reader);
                }
            } else if (h6 == 1) {
                str2 = (String) this.f25817p.fromJson(reader);
                i10 = -3;
            }
        }
        reader.F();
        if (i10 == -3) {
            if (str != null) {
                return new StoredCardSource(str, str2);
            }
            throw f.g("instrumentReference", "instrument_reference", reader);
        }
        Constructor constructor = this.f25818q;
        if (constructor == null) {
            constructor = StoredCardSource.class.getDeclaredConstructor(String.class, String.class, Integer.TYPE, f.f9238c);
            this.f25818q = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        if (str == null) {
            throw f.g("instrumentReference", "instrument_reference", reader);
        }
        Object newInstance = constructor.newInstance(str, str2, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (StoredCardSource) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        StoredCardSource storedCardSource = (StoredCardSource) obj;
        Intrinsics.d(writer, "writer");
        if (storedCardSource == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("instrument_reference");
        this.f25816o.toJson(writer, storedCardSource.instrumentReference);
        writer.g("cvv");
        this.f25817p.toJson(writer, storedCardSource.cvvToken);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(38, "GeneratedJsonAdapter(StoredCardSource)");
    }
}
