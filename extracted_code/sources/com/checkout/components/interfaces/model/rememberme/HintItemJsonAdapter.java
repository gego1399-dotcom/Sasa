package com.checkout.components.interfaces.model.rememberme;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/rememberme/HintItemJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/rememberme/HintItem;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/rememberme/HintItem;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/rememberme/HintItem;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HintItemJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26265a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26266b;

    /* renamed from: c, reason: collision with root package name */
    private final r f26267c;

    /* renamed from: d, reason: collision with root package name */
    private final r f26268d;

    public HintItemJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26265a = w.a("ordinal", "type", AppMeasurementSdk.ConditionalUserProperty.VALUE);
        Class cls = Integer.TYPE;
        u uVar = u.f50854a;
        this.f26266b = moshi.b(cls, uVar, "ordinal");
        this.f26267c = moshi.b(HintType.class, uVar, "type");
        this.f26268d = moshi.b(String.class, uVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
    }

    public final String toString() {
        return AbstractC4307q.f(30, "GeneratedJsonAdapter(HintItem)");
    }

    @Override // Ig.r
    public final HintItem fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        Integer num = null;
        HintType hintType = null;
        String str = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.f26265a);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                num = (Integer) this.f26266b.fromJson(reader);
                if (num == null) {
                    throw f.m("ordinal", "ordinal", reader);
                }
            } else if (h6 == 1) {
                hintType = (HintType) this.f26267c.fromJson(reader);
            } else if (h6 == 2) {
                str = (String) this.f26268d.fromJson(reader);
            }
        }
        reader.F();
        if (num != null) {
            return new HintItem(num.intValue(), hintType, str);
        }
        throw f.g("ordinal", "ordinal", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, HintItem value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("ordinal");
        this.f26266b.toJson(writer, Integer.valueOf(value_.getOrdinal()));
        writer.g("type");
        this.f26267c.toJson(writer, value_.getType());
        writer.g(AppMeasurementSdk.ConditionalUserProperty.VALUE);
        this.f26268d.toJson(writer, value_.getValue());
        writer.e();
    }
}
