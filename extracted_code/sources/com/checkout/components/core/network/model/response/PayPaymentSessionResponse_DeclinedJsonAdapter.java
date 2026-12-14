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
import l8.EnumC4145a;
import l8.e;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/response/PayPaymentSessionResponse_DeclinedJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/response/PayPaymentSessionResponse$Declined;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PayPaymentSessionResponse_DeclinedJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25850o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25851p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25852q;

    /* renamed from: r, reason: collision with root package name */
    public final r f25853r;

    public PayPaymentSessionResponse_DeclinedJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a(User.JsonKeys.ID, "type", "decline_reason", "status");
        u uVar = u.f50854a;
        this.f25850o = moshi.b(String.class, uVar, User.JsonKeys.ID);
        this.f25851p = moshi.b(PaymentMethodName.class, uVar, "type");
        this.f25852q = moshi.b(EnumC4145a.class, uVar, "declineReason");
        this.f25853r = moshi.b(e.class, uVar, "status");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        PaymentMethodName paymentMethodName = null;
        EnumC4145a enumC4145a = null;
        e eVar = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f25850o.fromJson(reader);
                if (str == null) {
                    throw f.m(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                }
            } else if (h6 == 1) {
                paymentMethodName = (PaymentMethodName) this.f25851p.fromJson(reader);
                if (paymentMethodName == null) {
                    throw f.m("type", "type", reader);
                }
            } else if (h6 == 2) {
                enumC4145a = (EnumC4145a) this.f25852q.fromJson(reader);
                if (enumC4145a == null) {
                    throw f.m("declineReason", "decline_reason", reader);
                }
            } else if (h6 == 3 && (eVar = (e) this.f25853r.fromJson(reader)) == null) {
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
        if (enumC4145a == null) {
            throw f.g("declineReason", "decline_reason", reader);
        }
        if (eVar != null) {
            return new PayPaymentSessionResponse$Declined(str, paymentMethodName, enumC4145a, eVar);
        }
        throw f.g("status", "status", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        PayPaymentSessionResponse$Declined payPaymentSessionResponse$Declined = (PayPaymentSessionResponse$Declined) obj;
        Intrinsics.d(writer, "writer");
        if (payPaymentSessionResponse$Declined == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(User.JsonKeys.ID);
        this.f25850o.toJson(writer, payPaymentSessionResponse$Declined.f25839a);
        writer.g("type");
        this.f25851p.toJson(writer, payPaymentSessionResponse$Declined.f25840b);
        writer.g("decline_reason");
        this.f25852q.toJson(writer, payPaymentSessionResponse$Declined.declineReason);
        writer.g("status");
        this.f25853r.toJson(writer, payPaymentSessionResponse$Declined.f25842d);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(56, "GeneratedJsonAdapter(PayPaymentSessionResponse.Declined)");
    }
}
