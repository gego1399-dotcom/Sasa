package com.checkout.components.card.operations.network.model;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/card/operations/network/model/CardMetaDataRequestJsonAdapter;", "LIg/r;", "Lcom/checkout/components/card/operations/network/model/CardMetaDataRequest;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "card_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CardMetaDataRequestJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25658o;

    public CardMetaDataRequestJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("bin");
        this.f25658o = moshi.b(String.class, u.f50854a, "bin");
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
            } else if (h6 == 0 && (str = (String) this.f25658o.fromJson(reader)) == null) {
                throw f.m("bin", "bin", reader);
            }
        }
        reader.F();
        if (str != null) {
            return new CardMetaDataRequest(str);
        }
        throw f.g("bin", "bin", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        CardMetaDataRequest cardMetaDataRequest = (CardMetaDataRequest) obj;
        Intrinsics.d(writer, "writer");
        if (cardMetaDataRequest == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("bin");
        this.f25658o.toJson(writer, cardMetaDataRequest.f25657a);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(41, "GeneratedJsonAdapter(CardMetaDataRequest)");
    }
}
