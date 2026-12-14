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

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/LinksJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/paymentsession/Links;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/paymentsession/Links;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/paymentsession/Links;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LinksJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26155a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26156b;

    public LinksJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26155a = w.a("self");
        this.f26156b = moshi.b(Self.class, u.f50854a, "self");
    }

    public final String toString() {
        return AbstractC4307q.f(27, "GeneratedJsonAdapter(Links)");
    }

    @Override // Ig.r
    public final Links fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        Self self = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.f26155a);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0 && (self = (Self) this.f26156b.fromJson(reader)) == null) {
                throw f.m("self", "self", reader);
            }
        }
        reader.F();
        if (self != null) {
            return new Links(self);
        }
        throw f.g("self", "self", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Links value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("self");
        this.f26156b.toJson(writer, value_.getSelf());
        writer.e();
    }
}
