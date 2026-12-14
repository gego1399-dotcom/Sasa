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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest_RememberMeJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$RememberMe;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PayPaymentSessionRequest_RememberMeJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25770o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25771p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25772q;

    /* renamed from: r, reason: collision with root package name */
    public final r f25773r;

    /* renamed from: s, reason: collision with root package name */
    public final r f25774s;

    /* renamed from: t, reason: collision with root package name */
    public final r f25775t;
    public volatile Constructor u;

    public PayPaymentSessionRequest_RememberMeJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("card_metadata", "processing", "session_metadata", "source", "type", "risk");
        u uVar = u.f50854a;
        this.f25770o = moshi.b(CardMetadata.class, uVar, "cardMetadata");
        this.f25771p = moshi.b(Processing.class, uVar, "processing");
        this.f25772q = moshi.b(SessionMetaData.class, uVar, "sessionMetaData");
        this.f25773r = moshi.b(RememberMeSource.class, uVar, "source");
        this.f25774s = moshi.b(String.class, uVar, "type");
        this.f25775t = moshi.b(Risk.class, uVar, "risk");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        int i10 = -1;
        CardMetadata cardMetadata = null;
        Processing processing = null;
        SessionMetaData sessionMetaData = null;
        RememberMeSource rememberMeSource = null;
        String str = null;
        Risk risk = null;
        while (reader.hasNext()) {
            switch (reader.h(this.n)) {
                case -1:
                    reader.j();
                    reader.N();
                    break;
                case 0:
                    cardMetadata = (CardMetadata) this.f25770o.fromJson(reader);
                    break;
                case 1:
                    processing = (Processing) this.f25771p.fromJson(reader);
                    i10 &= -3;
                    break;
                case 2:
                    sessionMetaData = (SessionMetaData) this.f25772q.fromJson(reader);
                    if (sessionMetaData == null) {
                        throw f.m("sessionMetaData", "session_metadata", reader);
                    }
                    break;
                case 3:
                    rememberMeSource = (RememberMeSource) this.f25773r.fromJson(reader);
                    if (rememberMeSource == null) {
                        throw f.m("source", "source", reader);
                    }
                    break;
                case 4:
                    str = (String) this.f25774s.fromJson(reader);
                    if (str == null) {
                        throw f.m("type", "type", reader);
                    }
                    i10 &= -17;
                    break;
                case 5:
                    risk = (Risk) this.f25775t.fromJson(reader);
                    i10 &= -33;
                    break;
            }
        }
        reader.F();
        if (i10 == -51) {
            RememberMeSource rememberMeSource2 = rememberMeSource;
            SessionMetaData sessionMetaData2 = sessionMetaData;
            Processing processing2 = processing;
            CardMetadata cardMetadata2 = cardMetadata;
            if (sessionMetaData2 == null) {
                throw f.g("sessionMetaData", "session_metadata", reader);
            }
            if (rememberMeSource2 == null) {
                throw f.g("source", "source", reader);
            }
            Intrinsics.b(str, "null cannot be cast to non-null type kotlin.String");
            return new PayPaymentSessionRequest$RememberMe(cardMetadata2, processing2, sessionMetaData2, rememberMeSource2, str, risk);
        }
        RememberMeSource rememberMeSource3 = rememberMeSource;
        SessionMetaData sessionMetaData3 = sessionMetaData;
        Processing processing3 = processing;
        CardMetadata cardMetadata3 = cardMetadata;
        Constructor constructor = this.u;
        if (constructor == null) {
            constructor = PayPaymentSessionRequest$RememberMe.class.getDeclaredConstructor(CardMetadata.class, Processing.class, SessionMetaData.class, RememberMeSource.class, String.class, Risk.class, Integer.TYPE, f.f9238c);
            this.u = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Constructor constructor2 = constructor;
        if (sessionMetaData3 == null) {
            throw f.g("sessionMetaData", "session_metadata", reader);
        }
        if (rememberMeSource3 == null) {
            throw f.g("source", "source", reader);
        }
        Object newInstance = constructor2.newInstance(cardMetadata3, processing3, sessionMetaData3, rememberMeSource3, str, risk, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (PayPaymentSessionRequest$RememberMe) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        PayPaymentSessionRequest$RememberMe payPaymentSessionRequest$RememberMe = (PayPaymentSessionRequest$RememberMe) obj;
        Intrinsics.d(writer, "writer");
        if (payPaymentSessionRequest$RememberMe == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("card_metadata");
        this.f25770o.toJson(writer, payPaymentSessionRequest$RememberMe.cardMetadata);
        writer.g("processing");
        this.f25771p.toJson(writer, payPaymentSessionRequest$RememberMe.f25747c);
        writer.g("session_metadata");
        this.f25772q.toJson(writer, payPaymentSessionRequest$RememberMe.sessionMetaData);
        writer.g("source");
        this.f25773r.toJson(writer, payPaymentSessionRequest$RememberMe.f25749e);
        writer.g("type");
        this.f25774s.toJson(writer, payPaymentSessionRequest$RememberMe.f25750f);
        writer.g("risk");
        this.f25775t.toJson(writer, payPaymentSessionRequest$RememberMe.f25751g);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(57, "GeneratedJsonAdapter(PayPaymentSessionRequest.RememberMe)");
    }
}
