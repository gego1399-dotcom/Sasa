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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest_StoredCardJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$StoredCard;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PayPaymentSessionRequest_StoredCardJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25776o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25777p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25778q;

    /* renamed from: r, reason: collision with root package name */
    public final r f25779r;

    /* renamed from: s, reason: collision with root package name */
    public final r f25780s;

    /* renamed from: t, reason: collision with root package name */
    public volatile Constructor f25781t;

    public PayPaymentSessionRequest_StoredCardJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("card_metadata", "session_metadata", "source", "type", "risk");
        u uVar = u.f50854a;
        this.f25776o = moshi.b(CardMetadata.class, uVar, "cardMetadata");
        this.f25777p = moshi.b(SessionMetaData.class, uVar, "sessionMetaData");
        this.f25778q = moshi.b(StoredCardSource.class, uVar, "source");
        this.f25779r = moshi.b(String.class, uVar, "type");
        this.f25780s = moshi.b(Risk.class, uVar, "risk");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        CardMetadata cardMetadata = null;
        SessionMetaData sessionMetaData = null;
        StoredCardSource storedCardSource = null;
        String str = null;
        Risk risk = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                cardMetadata = (CardMetadata) this.f25776o.fromJson(reader);
            } else if (h6 == 1) {
                sessionMetaData = (SessionMetaData) this.f25777p.fromJson(reader);
                if (sessionMetaData == null) {
                    throw f.m("sessionMetaData", "session_metadata", reader);
                }
            } else if (h6 == 2) {
                storedCardSource = (StoredCardSource) this.f25778q.fromJson(reader);
                if (storedCardSource == null) {
                    throw f.m("source", "source", reader);
                }
            } else if (h6 == 3) {
                str = (String) this.f25779r.fromJson(reader);
                if (str == null) {
                    throw f.m("type", "type", reader);
                }
                i10 &= -9;
            } else if (h6 == 4) {
                risk = (Risk) this.f25780s.fromJson(reader);
                i10 &= -17;
            }
        }
        reader.F();
        if (i10 == -25) {
            StoredCardSource storedCardSource2 = storedCardSource;
            SessionMetaData sessionMetaData2 = sessionMetaData;
            CardMetadata cardMetadata2 = cardMetadata;
            if (sessionMetaData2 == null) {
                throw f.g("sessionMetaData", "session_metadata", reader);
            }
            if (storedCardSource2 == null) {
                throw f.g("source", "source", reader);
            }
            Intrinsics.b(str, "null cannot be cast to non-null type kotlin.String");
            return new PayPaymentSessionRequest$StoredCard(cardMetadata2, sessionMetaData2, storedCardSource2, str, risk);
        }
        StoredCardSource storedCardSource3 = storedCardSource;
        SessionMetaData sessionMetaData3 = sessionMetaData;
        CardMetadata cardMetadata3 = cardMetadata;
        Constructor constructor = this.f25781t;
        if (constructor == null) {
            constructor = PayPaymentSessionRequest$StoredCard.class.getDeclaredConstructor(CardMetadata.class, SessionMetaData.class, StoredCardSource.class, String.class, Risk.class, Integer.TYPE, f.f9238c);
            this.f25781t = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Constructor constructor2 = constructor;
        if (sessionMetaData3 == null) {
            throw f.g("sessionMetaData", "session_metadata", reader);
        }
        if (storedCardSource3 == null) {
            throw f.g("source", "source", reader);
        }
        Object newInstance = constructor2.newInstance(cardMetadata3, sessionMetaData3, storedCardSource3, str, risk, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (PayPaymentSessionRequest$StoredCard) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        PayPaymentSessionRequest$StoredCard payPaymentSessionRequest$StoredCard = (PayPaymentSessionRequest$StoredCard) obj;
        Intrinsics.d(writer, "writer");
        if (payPaymentSessionRequest$StoredCard == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("card_metadata");
        this.f25776o.toJson(writer, payPaymentSessionRequest$StoredCard.cardMetadata);
        writer.g("session_metadata");
        this.f25777p.toJson(writer, payPaymentSessionRequest$StoredCard.sessionMetaData);
        writer.g("source");
        this.f25778q.toJson(writer, payPaymentSessionRequest$StoredCard.f25754d);
        writer.g("type");
        this.f25779r.toJson(writer, payPaymentSessionRequest$StoredCard.f25755e);
        writer.g("risk");
        this.f25780s.toJson(writer, payPaymentSessionRequest$StoredCard.f25756f);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(57, "GeneratedJsonAdapter(PayPaymentSessionRequest.StoredCard)");
    }
}
