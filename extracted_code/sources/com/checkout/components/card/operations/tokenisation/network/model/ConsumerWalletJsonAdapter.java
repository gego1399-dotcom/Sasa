package com.checkout.components.card.operations.tokenisation.network.model;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/card/operations/tokenisation/network/model/ConsumerWalletJsonAdapter;", "LIg/r;", "Lcom/checkout/components/card/operations/tokenisation/network/model/ConsumerWallet;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "card_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ConsumerWalletJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25683o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25684p;

    /* renamed from: q, reason: collision with root package name */
    public volatile Constructor f25685q;

    public ConsumerWalletJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("set_as_default_payment_method", "shipping");
        Class cls = Boolean.TYPE;
        u uVar = u.f50854a;
        this.f25683o = moshi.b(cls, uVar, "setAsDefaultPaymentMethod");
        this.f25684p = moshi.b(Shipping.class, uVar, "shipping");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        Boolean bool = null;
        Shipping shipping = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                bool = (Boolean) this.f25683o.fromJson(reader);
                if (bool == null) {
                    throw f.m("setAsDefaultPaymentMethod", "set_as_default_payment_method", reader);
                }
            } else if (h6 == 1) {
                shipping = (Shipping) this.f25684p.fromJson(reader);
                i10 = -3;
            }
        }
        reader.F();
        if (i10 == -3) {
            if (bool != null) {
                return new ConsumerWallet(bool.booleanValue(), shipping);
            }
            throw f.g("setAsDefaultPaymentMethod", "set_as_default_payment_method", reader);
        }
        Constructor constructor = this.f25685q;
        if (constructor == null) {
            constructor = ConsumerWallet.class.getDeclaredConstructor(Boolean.TYPE, Shipping.class, Integer.TYPE, f.f9238c);
            this.f25685q = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        if (bool == null) {
            throw f.g("setAsDefaultPaymentMethod", "set_as_default_payment_method", reader);
        }
        Object newInstance = constructor.newInstance(bool, shipping, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (ConsumerWallet) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        ConsumerWallet consumerWallet = (ConsumerWallet) obj;
        Intrinsics.d(writer, "writer");
        if (consumerWallet == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("set_as_default_payment_method");
        this.f25683o.toJson(writer, Boolean.valueOf(consumerWallet.setAsDefaultPaymentMethod));
        writer.g("shipping");
        this.f25684p.toJson(writer, consumerWallet.f25682b);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(36, "GeneratedJsonAdapter(ConsumerWallet)");
    }
}
