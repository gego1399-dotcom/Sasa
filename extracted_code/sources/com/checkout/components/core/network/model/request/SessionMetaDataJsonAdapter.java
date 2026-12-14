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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/SessionMetaDataJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/SessionMetaData;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SessionMetaDataJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25802o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25803p;

    /* renamed from: q, reason: collision with root package name */
    public volatile Constructor f25804q;

    public SessionMetaDataJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("internal_platform", "redirect_context");
        u uVar = u.f50854a;
        this.f25802o = moshi.b(InternalPlatform.class, uVar, "internalPlatform");
        this.f25803p = moshi.b(RedirectContext.class, uVar, "redirectContext");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        InternalPlatform internalPlatform = null;
        RedirectContext redirectContext = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                internalPlatform = (InternalPlatform) this.f25802o.fromJson(reader);
                if (internalPlatform == null) {
                    throw f.m("internalPlatform", "internal_platform", reader);
                }
            } else if (h6 == 1) {
                redirectContext = (RedirectContext) this.f25803p.fromJson(reader);
                i10 = -3;
            }
        }
        reader.F();
        if (i10 == -3) {
            if (internalPlatform != null) {
                return new SessionMetaData(internalPlatform, redirectContext);
            }
            throw f.g("internalPlatform", "internal_platform", reader);
        }
        Constructor constructor = this.f25804q;
        if (constructor == null) {
            constructor = SessionMetaData.class.getDeclaredConstructor(InternalPlatform.class, RedirectContext.class, Integer.TYPE, f.f9238c);
            this.f25804q = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        if (internalPlatform == null) {
            throw f.g("internalPlatform", "internal_platform", reader);
        }
        Object newInstance = constructor.newInstance(internalPlatform, redirectContext, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (SessionMetaData) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        SessionMetaData sessionMetaData = (SessionMetaData) obj;
        Intrinsics.d(writer, "writer");
        if (sessionMetaData == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("internal_platform");
        this.f25802o.toJson(writer, sessionMetaData.internalPlatform);
        writer.g("redirect_context");
        this.f25803p.toJson(writer, sessionMetaData.redirectContext);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(37, "GeneratedJsonAdapter(SessionMetaData)");
    }
}
