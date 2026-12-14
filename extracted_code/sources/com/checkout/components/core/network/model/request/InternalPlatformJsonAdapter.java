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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/InternalPlatformJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/InternalPlatform;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InternalPlatformJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25732o;

    public InternalPlatformJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("name", "version");
        this.f25732o = moshi.b(String.class, u.f50854a, "name");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 != -1) {
                r rVar = this.f25732o;
                if (h6 == 0) {
                    str = (String) rVar.fromJson(reader);
                    if (str == null) {
                        throw f.m("name", "name", reader);
                    }
                } else if (h6 == 1 && (str2 = (String) rVar.fromJson(reader)) == null) {
                    throw f.m("version", "version", reader);
                }
            } else {
                reader.j();
                reader.N();
            }
        }
        reader.F();
        if (str == null) {
            throw f.g("name", "name", reader);
        }
        if (str2 != null) {
            return new InternalPlatform(str, str2);
        }
        throw f.g("version", "version", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        InternalPlatform internalPlatform = (InternalPlatform) obj;
        Intrinsics.d(writer, "writer");
        if (internalPlatform == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("name");
        String str = internalPlatform.f25730a;
        r rVar = this.f25732o;
        rVar.toJson(writer, str);
        writer.g("version");
        rVar.toJson(writer, internalPlatform.f25731b);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(38, "GeneratedJsonAdapter(InternalPlatform)");
    }
}
