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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/response/CardCvvTokenResponseJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/response/CardCvvTokenResponse;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CardCvvTokenResponseJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25822o;

    public CardCvvTokenResponseJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("expires_on", "token", "type");
        this.f25822o = moshi.b(String.class, u.f50854a, "expiresOn");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        String str3 = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 != -1) {
                r rVar = this.f25822o;
                if (h6 == 0) {
                    str = (String) rVar.fromJson(reader);
                    if (str == null) {
                        throw f.m("expiresOn", "expires_on", reader);
                    }
                } else if (h6 == 1) {
                    str2 = (String) rVar.fromJson(reader);
                    if (str2 == null) {
                        throw f.m("token", "token", reader);
                    }
                } else if (h6 == 2 && (str3 = (String) rVar.fromJson(reader)) == null) {
                    throw f.m("type", "type", reader);
                }
            } else {
                reader.j();
                reader.N();
            }
        }
        reader.F();
        if (str == null) {
            throw f.g("expiresOn", "expires_on", reader);
        }
        if (str2 == null) {
            throw f.g("token", "token", reader);
        }
        if (str3 != null) {
            return new CardCvvTokenResponse(str, str2, str3);
        }
        throw f.g("type", "type", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        CardCvvTokenResponse cardCvvTokenResponse = (CardCvvTokenResponse) obj;
        Intrinsics.d(writer, "writer");
        if (cardCvvTokenResponse == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("expires_on");
        String str = cardCvvTokenResponse.expiresOn;
        r rVar = this.f25822o;
        rVar.toJson(writer, str);
        writer.g("token");
        rVar.toJson(writer, cardCvvTokenResponse.token);
        writer.g("type");
        rVar.toJson(writer, cardCvvTokenResponse.type);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(42, "GeneratedJsonAdapter(CardCvvTokenResponse)");
    }
}
