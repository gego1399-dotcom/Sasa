package com.checkout.components.core.network.model.response;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/response/PaymentAction_RedirectJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/response/PaymentAction$Redirect;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentAction_RedirectJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25858o;

    public PaymentAction_RedirectJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("url");
        this.f25858o = moshi.b(String.class, u.f50854a, "url");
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
            } else if (h6 == 0 && (str = (String) this.f25858o.fromJson(reader)) == null) {
                throw f.m("url", "url", reader);
            }
        }
        reader.F();
        if (str != null) {
            return new PaymentAction$Redirect(str);
        }
        throw f.g("url", "url", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        PaymentAction$Redirect paymentAction$Redirect = (PaymentAction$Redirect) obj;
        Intrinsics.d(writer, "writer");
        if (paymentAction$Redirect == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("url");
        this.f25858o.toJson(writer, paymentAction$Redirect.f25854a);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(44, "GeneratedJsonAdapter(PaymentAction.Redirect)");
    }
}
