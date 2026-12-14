package com.checkout.components.core.network.model.response;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.checkout.components.interfaces.model.PaymentMethodName;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import l8.c;
import l8.e;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/response/PayPaymentSessionResponse_ActionRequiredJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/response/PayPaymentSessionResponse$ActionRequired;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PayPaymentSessionResponse_ActionRequiredJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25843o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25844p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25845q;

    /* renamed from: r, reason: collision with root package name */
    public final r f25846r;

    public PayPaymentSessionResponse_ActionRequiredJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a(User.JsonKeys.ID, "type", "action", "status");
        u uVar = u.f50854a;
        this.f25843o = moshi.b(String.class, uVar, User.JsonKeys.ID);
        this.f25844p = moshi.b(PaymentMethodName.class, uVar, "type");
        this.f25845q = moshi.b(c.class, uVar, "action");
        this.f25846r = moshi.b(e.class, uVar, "status");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        PaymentMethodName paymentMethodName = null;
        c cVar = null;
        e eVar = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f25843o.fromJson(reader);
                if (str == null) {
                    throw f.m(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                }
            } else if (h6 == 1) {
                paymentMethodName = (PaymentMethodName) this.f25844p.fromJson(reader);
                if (paymentMethodName == null) {
                    throw f.m("type", "type", reader);
                }
            } else if (h6 == 2) {
                cVar = (c) this.f25845q.fromJson(reader);
                if (cVar == null) {
                    throw f.m("action", "action", reader);
                }
            } else if (h6 == 3 && (eVar = (e) this.f25846r.fromJson(reader)) == null) {
                throw f.m("status", "status", reader);
            }
        }
        reader.F();
        if (str == null) {
            throw f.g(User.JsonKeys.ID, User.JsonKeys.ID, reader);
        }
        if (paymentMethodName == null) {
            throw f.g("type", "type", reader);
        }
        if (cVar == null) {
            throw f.g("action", "action", reader);
        }
        if (eVar != null) {
            return new PayPaymentSessionResponse$ActionRequired(str, paymentMethodName, cVar, eVar);
        }
        throw f.g("status", "status", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        PayPaymentSessionResponse$ActionRequired payPaymentSessionResponse$ActionRequired = (PayPaymentSessionResponse$ActionRequired) obj;
        Intrinsics.d(writer, "writer");
        if (payPaymentSessionResponse$ActionRequired == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(User.JsonKeys.ID);
        this.f25843o.toJson(writer, payPaymentSessionResponse$ActionRequired.f25832a);
        writer.g("type");
        this.f25844p.toJson(writer, payPaymentSessionResponse$ActionRequired.f25833b);
        writer.g("action");
        this.f25845q.toJson(writer, payPaymentSessionResponse$ActionRequired.f25834c);
        writer.g("status");
        this.f25846r.toJson(writer, payPaymentSessionResponse$ActionRequired.f25835d);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(62, "GeneratedJsonAdapter(PayPaymentSessionResponse.ActionRequired)");
    }
}
