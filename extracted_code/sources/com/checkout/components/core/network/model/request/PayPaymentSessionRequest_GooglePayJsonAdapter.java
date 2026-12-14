package com.checkout.components.core.network.model.request;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.checkout.components.core.network.model.request.PayPaymentSessionRequest$GooglePay;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest_GooglePayJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/request/PayPaymentSessionRequest$GooglePay;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PayPaymentSessionRequest_GooglePayJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25763o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25764p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25765q;

    /* renamed from: r, reason: collision with root package name */
    public final r f25766r;

    /* renamed from: s, reason: collision with root package name */
    public final r f25767s;

    /* renamed from: t, reason: collision with root package name */
    public final r f25768t;
    public volatile Constructor u;

    public PayPaymentSessionRequest_GooglePayJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("googlepay_metadata", "session_metadata", "configuration_overrides", "source", "type", "risk");
        u uVar = u.f50854a;
        this.f25763o = moshi.b(PayPaymentSessionRequest$GooglePay.GooglePayMetadata.class, uVar, "metadata");
        this.f25764p = moshi.b(SessionMetaData.class, uVar, "sessionMetaData");
        this.f25765q = moshi.b(ConfigurationOverrides.class, uVar, "configurationOverrides");
        this.f25766r = moshi.b(Source.class, uVar, "source");
        this.f25767s = moshi.b(String.class, uVar, "type");
        this.f25768t = moshi.b(Risk.class, uVar, "risk");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        int i10 = -1;
        PayPaymentSessionRequest$GooglePay.GooglePayMetadata googlePayMetadata = null;
        SessionMetaData sessionMetaData = null;
        ConfigurationOverrides configurationOverrides = null;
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
                    googlePayMetadata = (PayPaymentSessionRequest$GooglePay.GooglePayMetadata) this.f25763o.fromJson(reader);
                    if (googlePayMetadata == null) {
                        throw f.m("metadata", "googlepay_metadata", reader);
                    }
                    break;
                case 1:
                    sessionMetaData = (SessionMetaData) this.f25764p.fromJson(reader);
                    if (sessionMetaData == null) {
                        throw f.m("sessionMetaData", "session_metadata", reader);
                    }
                    break;
                case 2:
                    configurationOverrides = (ConfigurationOverrides) this.f25765q.fromJson(reader);
                    i10 &= -5;
                    break;
                case 3:
                    source = (Source) this.f25766r.fromJson(reader);
                    if (source == null) {
                        throw f.m("source", "source", reader);
                    }
                    break;
                case 4:
                    str = (String) this.f25767s.fromJson(reader);
                    if (str == null) {
                        throw f.m("type", "type", reader);
                    }
                    i10 &= -17;
                    break;
                case 5:
                    risk = (Risk) this.f25768t.fromJson(reader);
                    i10 &= -33;
                    break;
            }
        }
        reader.F();
        if (i10 == -53) {
            Source source2 = source;
            ConfigurationOverrides configurationOverrides2 = configurationOverrides;
            SessionMetaData sessionMetaData2 = sessionMetaData;
            PayPaymentSessionRequest$GooglePay.GooglePayMetadata googlePayMetadata2 = googlePayMetadata;
            if (googlePayMetadata2 == null) {
                throw f.g("metadata", "googlepay_metadata", reader);
            }
            if (sessionMetaData2 == null) {
                throw f.g("sessionMetaData", "session_metadata", reader);
            }
            if (source2 == null) {
                throw f.g("source", "source", reader);
            }
            Intrinsics.b(str, "null cannot be cast to non-null type kotlin.String");
            return new PayPaymentSessionRequest$GooglePay(googlePayMetadata2, sessionMetaData2, configurationOverrides2, source2, str, risk);
        }
        Source source3 = source;
        ConfigurationOverrides configurationOverrides3 = configurationOverrides;
        SessionMetaData sessionMetaData3 = sessionMetaData;
        PayPaymentSessionRequest$GooglePay.GooglePayMetadata googlePayMetadata3 = googlePayMetadata;
        Constructor constructor = this.u;
        if (constructor == null) {
            constructor = PayPaymentSessionRequest$GooglePay.class.getDeclaredConstructor(PayPaymentSessionRequest$GooglePay.GooglePayMetadata.class, SessionMetaData.class, ConfigurationOverrides.class, Source.class, String.class, Risk.class, Integer.TYPE, f.f9238c);
            this.u = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Constructor constructor2 = constructor;
        if (googlePayMetadata3 == null) {
            throw f.g("metadata", "googlepay_metadata", reader);
        }
        if (sessionMetaData3 == null) {
            throw f.g("sessionMetaData", "session_metadata", reader);
        }
        if (source3 == null) {
            throw f.g("source", "source", reader);
        }
        Object newInstance = constructor2.newInstance(googlePayMetadata3, sessionMetaData3, configurationOverrides3, source3, str, risk, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (PayPaymentSessionRequest$GooglePay) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        PayPaymentSessionRequest$GooglePay payPaymentSessionRequest$GooglePay = (PayPaymentSessionRequest$GooglePay) obj;
        Intrinsics.d(writer, "writer");
        if (payPaymentSessionRequest$GooglePay == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("googlepay_metadata");
        this.f25763o.toJson(writer, payPaymentSessionRequest$GooglePay.metadata);
        writer.g("session_metadata");
        this.f25764p.toJson(writer, payPaymentSessionRequest$GooglePay.sessionMetaData);
        writer.g("configuration_overrides");
        this.f25765q.toJson(writer, payPaymentSessionRequest$GooglePay.configurationOverrides);
        writer.g("source");
        this.f25766r.toJson(writer, payPaymentSessionRequest$GooglePay.f25742e);
        writer.g("type");
        this.f25767s.toJson(writer, payPaymentSessionRequest$GooglePay.f25743f);
        writer.g("risk");
        this.f25768t.toJson(writer, payPaymentSessionRequest$GooglePay.f25744g);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(56, "GeneratedJsonAdapter(PayPaymentSessionRequest.GooglePay)");
    }
}
