package com.checkout.components.insight.data.dto;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/insight/data/dto/AccessibilityJsonAdapter;", "LIg/r;", "Lcom/checkout/components/insight/data/dto/Accessibility;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilityJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25870o;

    public AccessibilityJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("large_text");
        this.f25870o = moshi.b(Boolean.TYPE, u.f50854a, "largeText");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        Boolean bool = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0 && (bool = (Boolean) this.f25870o.fromJson(reader)) == null) {
                throw f.m("largeText", "large_text", reader);
            }
        }
        reader.F();
        if (bool != null) {
            return new Accessibility(bool.booleanValue());
        }
        throw f.g("largeText", "large_text", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        Accessibility accessibility = (Accessibility) obj;
        Intrinsics.d(writer, "writer");
        if (accessibility == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("large_text");
        this.f25870o.toJson(writer, Boolean.valueOf(accessibility.largeText));
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(35, "GeneratedJsonAdapter(Accessibility)");
    }
}
