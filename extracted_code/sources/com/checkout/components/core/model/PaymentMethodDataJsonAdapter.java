package com.checkout.components.core.model;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/model/PaymentMethodDataJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/model/PaymentMethodData;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentMethodDataJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25713o;

    public PaymentMethodDataJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("tokenizationData");
        this.f25713o = moshi.b(TokenizationData.class, u.f50854a, "tokenizationData");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        TokenizationData tokenizationData = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0 && (tokenizationData = (TokenizationData) this.f25713o.fromJson(reader)) == null) {
                throw f.m("tokenizationData", "tokenizationData", reader);
            }
        }
        reader.F();
        if (tokenizationData != null) {
            return new PaymentMethodData(tokenizationData);
        }
        throw f.g("tokenizationData", "tokenizationData", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        PaymentMethodData paymentMethodData = (PaymentMethodData) obj;
        Intrinsics.d(writer, "writer");
        if (paymentMethodData == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("tokenizationData");
        this.f25713o.toJson(writer, paymentMethodData.f25712a);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(39, "GeneratedJsonAdapter(PaymentMethodData)");
    }
}
