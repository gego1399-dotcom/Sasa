package com.checkout.components.insight.data.dto;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import java.lang.reflect.Constructor;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/insight/data/dto/FrameworkDataJsonAdapter;", "LIg/r;", "Lcom/checkout/components/insight/data/dto/FrameworkData;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FrameworkDataJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25946o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25947p;

    /* renamed from: q, reason: collision with root package name */
    public volatile Constructor f25948q;

    public FrameworkDataJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("name", "version", "details");
        u uVar = u.f50854a;
        this.f25946o = moshi.b(String.class, uVar, "name");
        this.f25947p = moshi.b(S.f(Map.class, String.class, Object.class), uVar, "details");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        Map map = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f25946o.fromJson(reader);
                if (str == null) {
                    throw f.m("name", "name", reader);
                }
            } else if (h6 == 1) {
                str2 = (String) this.f25946o.fromJson(reader);
                if (str2 == null) {
                    throw f.m("version", "version", reader);
                }
            } else if (h6 == 2) {
                map = (Map) this.f25947p.fromJson(reader);
                i10 = -5;
            }
        }
        reader.F();
        if (i10 == -5) {
            if (str == null) {
                throw f.g("name", "name", reader);
            }
            if (str2 != null) {
                return new FrameworkData(str, str2, map);
            }
            throw f.g("version", "version", reader);
        }
        Constructor constructor = this.f25948q;
        if (constructor == null) {
            constructor = FrameworkData.class.getDeclaredConstructor(String.class, String.class, Map.class, Integer.TYPE, f.f9238c);
            this.f25948q = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        if (str == null) {
            throw f.g("name", "name", reader);
        }
        if (str2 == null) {
            throw f.g("version", "version", reader);
        }
        Object newInstance = constructor.newInstance(str, str2, map, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (FrameworkData) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        FrameworkData frameworkData = (FrameworkData) obj;
        Intrinsics.d(writer, "writer");
        if (frameworkData == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("name");
        String str = frameworkData.f25943a;
        r rVar = this.f25946o;
        rVar.toJson(writer, str);
        writer.g("version");
        rVar.toJson(writer, frameworkData.f25944b);
        writer.g("details");
        this.f25947p.toJson(writer, frameworkData.f25945c);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(35, "GeneratedJsonAdapter(FrameworkData)");
    }
}
