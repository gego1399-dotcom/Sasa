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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest_CardJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$Card;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PayPaymentSessionRequest_CardJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25757o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25758p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25759q;

    /* renamed from: r, reason: collision with root package name */
    public final r f25760r;

    /* renamed from: s, reason: collision with root package name */
    public final r f25761s;

    /* renamed from: t, reason: collision with root package name */
    public final r f25762t;
    public volatile Constructor u;

    public PayPaymentSessionRequest_CardJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("card_metadata", "session_metadata", "processing", "source", "type", "risk");
        u uVar = u.f50854a;
        this.f25757o = moshi.b(CardMetadata.class, uVar, "cardMetadata");
        this.f25758p = moshi.b(SessionMetaData.class, uVar, "sessionMetaData");
        this.f25759q = moshi.b(Processing.class, uVar, "processing");
        this.f25760r = moshi.b(Source.class, uVar, "source");
        this.f25761s = moshi.b(String.class, uVar, "type");
        this.f25762t = moshi.b(Risk.class, uVar, "risk");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        int i10 = -1;
        CardMetadata cardMetadata = null;
        SessionMetaData sessionMetaData = null;
        Processing processing = null;
        Source source = null;
        String str = null;
        Risk risk = null;
        while (reader.hasNext()) {
            switch (reader.h(this.n)) {
                case -1:
                    reader.j();
                    reader.N();
                    break;
                case 0:
                    cardMetadata = (CardMetadata) this.f25757o.fromJson(reader);
                    if (cardMetadata == null) {
                        throw f.m("cardMetadata", "card_metadata", reader);
                    }
                    break;
                case 1:
                    sessionMetaData = (SessionMetaData) this.f25758p.fromJson(reader);
                    if (sessionMetaData == null) {
                        throw f.m("sessionMetaData", "session_metadata", reader);
                    }
                    break;
                case 2:
                    processing = (Processing) this.f25759q.fromJson(reader);
                    i10 &= -5;
                    break;
                case 3:
                    source = (Source) this.f25760r.fromJson(reader);
                    if (source == null) {
                        throw f.m("source", "source", reader);
                    }
                    break;
                case 4:
                    str = (String) this.f25761s.fromJson(reader);
                    if (str == null) {
                        throw f.m("type", "type", reader);
                    }
                    i10 &= -17;
                    break;
                case 5:
                    risk = (Risk) this.f25762t.fromJson(reader);
                    i10 &= -33;
                    break;
            }
        }
        reader.F();
        if (i10 == -53) {
            Source source2 = source;
            Processing processing2 = processing;
            SessionMetaData sessionMetaData2 = sessionMetaData;
            CardMetadata cardMetadata2 = cardMetadata;
            if (cardMetadata2 == null) {
                throw f.g("cardMetadata", "card_metadata", reader);
            }
            if (sessionMetaData2 == null) {
                throw f.g("sessionMetaData", "session_metadata", reader);
            }
            if (source2 == null) {
                throw f.g("source", "source", reader);
            }
            Intrinsics.b(str, "null cannot be cast to non-null type kotlin.String");
            return new PayPaymentSessionRequest$Card(cardMetadata2, sessionMetaData2, processing2, source2, str, risk);
        }
        Source source3 = source;
        Processing processing3 = processing;
        SessionMetaData sessionMetaData3 = sessionMetaData;
        CardMetadata cardMetadata3 = cardMetadata;
        Constructor constructor = this.u;
        if (constructor == null) {
            constructor = PayPaymentSessionRequest$Card.class.getDeclaredConstructor(CardMetadata.class, SessionMetaData.class, Processing.class, Source.class, String.class, Risk.class, Integer.TYPE, f.f9238c);
            this.u = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Constructor constructor2 = constructor;
        if (cardMetadata3 == null) {
            throw f.g("cardMetadata", "card_metadata", reader);
        }
        if (sessionMetaData3 == null) {
            throw f.g("sessionMetaData", "session_metadata", reader);
        }
        if (source3 == null) {
            throw f.g("source", "source", reader);
        }
        Object newInstance = constructor2.newInstance(cardMetadata3, sessionMetaData3, processing3, source3, str, risk, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (PayPaymentSessionRequest$Card) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        PayPaymentSessionRequest$Card payPaymentSessionRequest$Card = (PayPaymentSessionRequest$Card) obj;
        Intrinsics.d(writer, "writer");
        if (payPaymentSessionRequest$Card == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("card_metadata");
        this.f25757o.toJson(writer, payPaymentSessionRequest$Card.cardMetadata);
        writer.g("session_metadata");
        this.f25758p.toJson(writer, payPaymentSessionRequest$Card.sessionMetaData);
        writer.g("processing");
        this.f25759q.toJson(writer, payPaymentSessionRequest$Card.f25735d);
        writer.g("source");
        this.f25760r.toJson(writer, payPaymentSessionRequest$Card.f25736e);
        writer.g("type");
        this.f25761s.toJson(writer, payPaymentSessionRequest$Card.f25737f);
        writer.g("risk");
        this.f25762t.toJson(writer, payPaymentSessionRequest$Card.f25738g);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(51, "GeneratedJsonAdapter(PayPaymentSessionRequest.Card)");
    }
}
