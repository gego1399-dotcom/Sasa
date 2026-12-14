package com.checkout.components.rememberme.model;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/rememberme/model/PaymentMethodJsonAdapter;", "LIg/r;", "Lcom/checkout/components/rememberme/model/PaymentMethod;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentMethodJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f26377o;

    /* renamed from: p, reason: collision with root package name */
    public final r f26378p;

    /* renamed from: q, reason: collision with root package name */
    public final r f26379q;

    /* renamed from: r, reason: collision with root package name */
    public final r f26380r;

    /* renamed from: s, reason: collision with root package name */
    public final r f26381s;

    public PaymentMethodJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a(User.JsonKeys.ID, "type", "card_details", "is_default_payment_method", "is_verified_payment_method", "billing_address");
        u uVar = u.f50854a;
        this.f26377o = moshi.b(String.class, uVar, User.JsonKeys.ID);
        this.f26378p = moshi.b(Integer.TYPE, uVar, "type");
        this.f26379q = moshi.b(CardDetails.class, uVar, "cardDetails");
        this.f26380r = moshi.b(Boolean.TYPE, uVar, "isDefaultPaymentMethod");
        this.f26381s = moshi.b(BillingAddress.class, uVar, "billingAddress");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        Integer num = null;
        Boolean bool = null;
        String str = null;
        Boolean bool2 = null;
        CardDetails cardDetails = null;
        BillingAddress billingAddress = null;
        while (true) {
            Integer num2 = num;
            if (!reader.hasNext()) {
                Boolean bool3 = bool;
                reader.F();
                if (str == null) {
                    throw Kg.f.g(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                }
                if (num2 == null) {
                    throw Kg.f.g("type", "type", reader);
                }
                int intValue = num2.intValue();
                if (cardDetails == null) {
                    throw Kg.f.g("cardDetails", "card_details", reader);
                }
                if (bool3 == null) {
                    throw Kg.f.g("isDefaultPaymentMethod", "is_default_payment_method", reader);
                }
                boolean booleanValue = bool3.booleanValue();
                if (bool2 != null) {
                    return new PaymentMethod(str, intValue, cardDetails, booleanValue, bool2.booleanValue(), billingAddress);
                }
                throw Kg.f.g("isVerifiedPaymentMethod", "is_verified_payment_method", reader);
            }
            int h6 = reader.h(this.n);
            Boolean bool4 = bool;
            r rVar = this.f26380r;
            switch (h6) {
                case -1:
                    reader.j();
                    reader.N();
                    num = num2;
                    bool = bool4;
                case 0:
                    str = (String) this.f26377o.fromJson(reader);
                    if (str == null) {
                        throw Kg.f.m(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                    }
                    num = num2;
                    bool = bool4;
                case 1:
                    Integer num3 = (Integer) this.f26378p.fromJson(reader);
                    if (num3 == null) {
                        throw Kg.f.m("type", "type", reader);
                    }
                    num = num3;
                    bool = bool4;
                case 2:
                    cardDetails = (CardDetails) this.f26379q.fromJson(reader);
                    if (cardDetails == null) {
                        throw Kg.f.m("cardDetails", "card_details", reader);
                    }
                    num = num2;
                    bool = bool4;
                case 3:
                    bool = (Boolean) rVar.fromJson(reader);
                    if (bool == null) {
                        throw Kg.f.m("isDefaultPaymentMethod", "is_default_payment_method", reader);
                    }
                    num = num2;
                case 4:
                    bool2 = (Boolean) rVar.fromJson(reader);
                    if (bool2 == null) {
                        throw Kg.f.m("isVerifiedPaymentMethod", "is_verified_payment_method", reader);
                    }
                    num = num2;
                    bool = bool4;
                case 5:
                    billingAddress = (BillingAddress) this.f26381s.fromJson(reader);
                    num = num2;
                    bool = bool4;
                default:
                    num = num2;
                    bool = bool4;
            }
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        PaymentMethod paymentMethod = (PaymentMethod) obj;
        Intrinsics.d(writer, "writer");
        if (paymentMethod == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(User.JsonKeys.ID);
        this.f26377o.toJson(writer, paymentMethod.f26371a);
        writer.g("type");
        this.f26378p.toJson(writer, Integer.valueOf(paymentMethod.f26372b));
        writer.g("card_details");
        this.f26379q.toJson(writer, paymentMethod.cardDetails);
        writer.g("is_default_payment_method");
        Boolean valueOf = Boolean.valueOf(paymentMethod.isDefaultPaymentMethod);
        r rVar = this.f26380r;
        rVar.toJson(writer, valueOf);
        writer.g("is_verified_payment_method");
        rVar.toJson(writer, Boolean.valueOf(paymentMethod.isVerifiedPaymentMethod));
        writer.g("billing_address");
        this.f26381s.toJson(writer, paymentMethod.billingAddress);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(35, "GeneratedJsonAdapter(PaymentMethod)");
    }
}
