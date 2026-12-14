package com.checkout.components.core.network.model.request;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/ProcessingJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/Processing;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ProcessingJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25783o;

    public ProcessingJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("preferred_scheme");
        this.f25783o = moshi.b(String.class, u.f50854a, "preferredScheme");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0 && (str = (String) this.f25783o.fromJson(reader)) == null) {
                throw f.m("preferredScheme", "preferred_scheme", reader);
            }
        }
        reader.F();
        if (str != null) {
            return new Processing(str);
        }
        throw f.g("preferredScheme", "preferred_scheme", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        Processing processing = (Processing) obj;
        Intrinsics.d(writer, "writer");
        if (processing == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("preferred_scheme");
        this.f25783o.toJson(writer, processing.preferredScheme);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(32, "GeneratedJsonAdapter(Processing)");
    }
}
