package com.checkout.components.core.network.model.request;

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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/CardCvvTokenPayloadJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/CardCvvTokenPayload;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CardCvvTokenPayloadJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25720o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25721p;

    /* renamed from: q, reason: collision with root package name */
    public volatile Constructor f25722q;

    public CardCvvTokenPayloadJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("token_data", "type");
        u uVar = u.f50854a;
        this.f25720o = moshi.b(CardCvvTokenData.class, uVar, "tokenData");
        this.f25721p = moshi.b(String.class, uVar, "type");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        CardCvvTokenData cardCvvTokenData = null;
        String str = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                cardCvvTokenData = (CardCvvTokenData) this.f25720o.fromJson(reader);
                if (cardCvvTokenData == null) {
                    throw f.m("tokenData", "token_data", reader);
                }
            } else if (h6 == 1) {
                str = (String) this.f25721p.fromJson(reader);
                if (str == null) {
                    throw f.m("type", "type", reader);
                }
                i10 = -3;
            } else {
                continue;
            }
        }
        reader.F();
        if (i10 == -3) {
            if (cardCvvTokenData == null) {
                throw f.g("tokenData", "token_data", reader);
            }
            Intrinsics.b(str, "null cannot be cast to non-null type kotlin.String");
            return new CardCvvTokenPayload(cardCvvTokenData, str);
        }
        Constructor constructor = this.f25722q;
        if (constructor == null) {
            constructor = CardCvvTokenPayload.class.getDeclaredConstructor(CardCvvTokenData.class, String.class, Integer.TYPE, f.f9238c);
            this.f25722q = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        if (cardCvvTokenData == null) {
            throw f.g("tokenData", "token_data", reader);
        }
        Object newInstance = constructor.newInstance(cardCvvTokenData, str, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (CardCvvTokenPayload) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        CardCvvTokenPayload cardCvvTokenPayload = (CardCvvTokenPayload) obj;
        Intrinsics.d(writer, "writer");
        if (cardCvvTokenPayload == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("token_data");
        this.f25720o.toJson(writer, cardCvvTokenPayload.tokenData);
        writer.g("type");
        this.f25721p.toJson(writer, cardCvvTokenPayload.type);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(41, "GeneratedJsonAdapter(CardCvvTokenPayload)");
    }
}
