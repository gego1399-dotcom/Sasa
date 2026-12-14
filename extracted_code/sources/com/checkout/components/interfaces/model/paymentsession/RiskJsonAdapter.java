package com.checkout.components.interfaces.model.paymentsession;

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

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/RiskJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/paymentsession/Risk;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/paymentsession/Risk;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/paymentsession/Risk;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RiskJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26220a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26221b;

    public RiskJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26220a = w.a("enabled");
        this.f26221b = moshi.b(Boolean.TYPE, u.f50854a, "enabled");
    }

    public final String toString() {
        return AbstractC4307q.f(26, "GeneratedJsonAdapter(Risk)");
    }

    @Override // Ig.r
    public final Risk fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        Boolean bool = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.f26220a);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0 && (bool = (Boolean) this.f26221b.fromJson(reader)) == null) {
                throw f.m("enabled", "enabled", reader);
            }
        }
        reader.F();
        if (bool != null) {
            return new Risk(bool.booleanValue());
        }
        throw f.g("enabled", "enabled", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Risk value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("enabled");
        this.f26221b.toJson(writer, Boolean.valueOf(value_.getEnabled()));
        writer.e();
    }
}
