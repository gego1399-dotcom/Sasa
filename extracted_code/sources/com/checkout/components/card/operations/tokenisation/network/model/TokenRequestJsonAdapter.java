package com.checkout.components.card.operations.tokenisation.network.model;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/card/operations/tokenisation/network/model/TokenRequestJsonAdapter;", "LIg/r;", "Lcom/checkout/components/card/operations/tokenisation/network/model/TokenRequest;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "card_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TokenRequestJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25704o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25705p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25706q;

    /* renamed from: r, reason: collision with root package name */
    public final r f25707r;

    /* renamed from: s, reason: collision with root package name */
    public final r f25708s;

    /* renamed from: t, reason: collision with root package name */
    public final r f25709t;
    public volatile Constructor u;

    public TokenRequestJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("type", "number", "expiry_month", "expiry_year", "name", "cvv", "billing_address", "phone", "consumer_wallet");
        u uVar = u.f50854a;
        this.f25704o = moshi.b(String.class, uVar, "type");
        this.f25705p = moshi.b(Integer.TYPE, uVar, "expiryMonth");
        this.f25706q = moshi.b(String.class, uVar, "name");
        this.f25707r = moshi.b(BillingAddressNetworkEntity.class, uVar, "billingAddress");
        this.f25708s = moshi.b(PhoneNetworkEntity.class, uVar, "phone");
        this.f25709t = moshi.b(ConsumerWallet.class, uVar, "consumerWallet");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        int i10 = -1;
        String str = null;
        String str2 = null;
        Integer num = null;
        Integer num2 = null;
        String str3 = null;
        String str4 = null;
        BillingAddressNetworkEntity billingAddressNetworkEntity = null;
        PhoneNetworkEntity phoneNetworkEntity = null;
        ConsumerWallet consumerWallet = null;
        while (true) {
            String str5 = str;
            String str6 = str2;
            if (!reader.hasNext()) {
                Integer num3 = num;
                reader.F();
                if (i10 == -497) {
                    if (str5 == null) {
                        throw f.g("type", "type", reader);
                    }
                    if (str6 == null) {
                        throw f.g("number", "number", reader);
                    }
                    if (num3 == null) {
                        throw f.g("expiryMonth", "expiry_month", reader);
                    }
                    Integer num4 = num2;
                    int intValue = num3.intValue();
                    if (num4 == null) {
                        throw f.g("expiryYear", "expiry_year", reader);
                    }
                    ConsumerWallet consumerWallet2 = consumerWallet;
                    PhoneNetworkEntity phoneNetworkEntity2 = phoneNetworkEntity;
                    BillingAddressNetworkEntity billingAddressNetworkEntity2 = billingAddressNetworkEntity;
                    return new TokenRequest(str5, str6, intValue, num4.intValue(), str3, str4, billingAddressNetworkEntity2, phoneNetworkEntity2, consumerWallet2);
                }
                Integer num5 = num2;
                ConsumerWallet consumerWallet3 = consumerWallet;
                PhoneNetworkEntity phoneNetworkEntity3 = phoneNetworkEntity;
                BillingAddressNetworkEntity billingAddressNetworkEntity3 = billingAddressNetworkEntity;
                String str7 = str4;
                String str8 = str3;
                Constructor constructor = this.u;
                if (constructor == null) {
                    Class cls = f.f9238c;
                    Class cls2 = Integer.TYPE;
                    constructor = TokenRequest.class.getDeclaredConstructor(String.class, String.class, cls2, cls2, String.class, String.class, BillingAddressNetworkEntity.class, PhoneNetworkEntity.class, ConsumerWallet.class, cls2, cls);
                    this.u = constructor;
                    Intrinsics.c(constructor, "also(...)");
                }
                if (str5 == null) {
                    throw f.g("type", "type", reader);
                }
                if (str6 == null) {
                    throw f.g("number", "number", reader);
                }
                if (num3 == null) {
                    throw f.g("expiryMonth", "expiry_month", reader);
                }
                if (num5 == null) {
                    throw f.g("expiryYear", "expiry_year", reader);
                }
                Object newInstance = constructor.newInstance(str5, str6, num3, num5, str8, str7, billingAddressNetworkEntity3, phoneNetworkEntity3, consumerWallet3, Integer.valueOf(i10), null);
                Intrinsics.c(newInstance, "newInstance(...)");
                return (TokenRequest) newInstance;
            }
            Integer num6 = num;
            switch (reader.h(this.n)) {
                case -1:
                    reader.j();
                    reader.N();
                    num = num6;
                    str = str5;
                    str2 = str6;
                case 0:
                    String str9 = (String) this.f25704o.fromJson(reader);
                    if (str9 == null) {
                        throw f.m("type", "type", reader);
                    }
                    str = str9;
                    num = num6;
                    str2 = str6;
                case 1:
                    String str10 = (String) this.f25704o.fromJson(reader);
                    if (str10 == null) {
                        throw f.m("number", "number", reader);
                    }
                    str2 = str10;
                    num = num6;
                    str = str5;
                case 2:
                    num = (Integer) this.f25705p.fromJson(reader);
                    if (num == null) {
                        throw f.m("expiryMonth", "expiry_month", reader);
                    }
                    str = str5;
                    str2 = str6;
                case 3:
                    num2 = (Integer) this.f25705p.fromJson(reader);
                    if (num2 == null) {
                        throw f.m("expiryYear", "expiry_year", reader);
                    }
                    num = num6;
                    str = str5;
                    str2 = str6;
                case 4:
                    str3 = (String) this.f25706q.fromJson(reader);
                    i10 &= -17;
                    num = num6;
                    str = str5;
                    str2 = str6;
                case 5:
                    str4 = (String) this.f25706q.fromJson(reader);
                    i10 &= -33;
                    num = num6;
                    str = str5;
                    str2 = str6;
                case 6:
                    billingAddressNetworkEntity = (BillingAddressNetworkEntity) this.f25707r.fromJson(reader);
                    i10 &= -65;
                    num = num6;
                    str = str5;
                    str2 = str6;
                case 7:
                    phoneNetworkEntity = (PhoneNetworkEntity) this.f25708s.fromJson(reader);
                    i10 &= -129;
                    num = num6;
                    str = str5;
                    str2 = str6;
                case 8:
                    consumerWallet = (ConsumerWallet) this.f25709t.fromJson(reader);
                    i10 &= -257;
                    num = num6;
                    str = str5;
                    str2 = str6;
                default:
                    num = num6;
                    str = str5;
                    str2 = str6;
            }
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        TokenRequest tokenRequest = (TokenRequest) obj;
        Intrinsics.d(writer, "writer");
        if (tokenRequest == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("type");
        String str = tokenRequest.f25695a;
        r rVar = this.f25704o;
        rVar.toJson(writer, str);
        writer.g("number");
        rVar.toJson(writer, tokenRequest.f25696b);
        writer.g("expiry_month");
        Integer valueOf = Integer.valueOf(tokenRequest.expiryMonth);
        r rVar2 = this.f25705p;
        rVar2.toJson(writer, valueOf);
        writer.g("expiry_year");
        rVar2.toJson(writer, Integer.valueOf(tokenRequest.expiryYear));
        writer.g("name");
        String str2 = tokenRequest.f25699e;
        r rVar3 = this.f25706q;
        rVar3.toJson(writer, str2);
        writer.g("cvv");
        rVar3.toJson(writer, tokenRequest.f25700f);
        writer.g("billing_address");
        this.f25707r.toJson(writer, tokenRequest.billingAddress);
        writer.g("phone");
        this.f25708s.toJson(writer, tokenRequest.f25702h);
        writer.g("consumer_wallet");
        this.f25709t.toJson(writer, tokenRequest.consumerWallet);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(34, "GeneratedJsonAdapter(TokenRequest)");
    }
}
