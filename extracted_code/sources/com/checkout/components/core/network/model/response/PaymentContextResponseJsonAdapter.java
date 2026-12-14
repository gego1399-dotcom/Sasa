package com.checkout.components.core.network.model.response;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import io.sentry.protocol.User;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/core/network/model/response/PaymentContextResponseJsonAdapter;", "LIg/r;", "Lcom/checkout/components/core/network/model/response/PaymentContextResponse;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentContextResponseJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25865o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25866p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25867q;

    /* renamed from: r, reason: collision with root package name */
    public volatile Constructor f25868r;

    public PaymentContextResponseJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a(User.JsonKeys.ID, "status", "type", "decline_reason", "partner_metadata");
        u uVar = u.f50854a;
        this.f25865o = moshi.b(String.class, uVar, User.JsonKeys.ID);
        this.f25866p = moshi.b(String.class, uVar, "declineReason");
        this.f25867q = moshi.b(PartnerMetadata.class, uVar, "partnerMetadata");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        PartnerMetadata partnerMetadata = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f25865o.fromJson(reader);
                if (str == null) {
                    throw f.m(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                }
            } else if (h6 == 1) {
                str2 = (String) this.f25865o.fromJson(reader);
                if (str2 == null) {
                    throw f.m("status", "status", reader);
                }
            } else if (h6 == 2) {
                str3 = (String) this.f25865o.fromJson(reader);
                if (str3 == null) {
                    throw f.m("type", "type", reader);
                }
            } else if (h6 == 3) {
                str4 = (String) this.f25866p.fromJson(reader);
                i10 &= -9;
            } else if (h6 == 4) {
                partnerMetadata = (PartnerMetadata) this.f25867q.fromJson(reader);
                i10 &= -17;
            }
        }
        reader.F();
        if (i10 == -25) {
            PartnerMetadata partnerMetadata2 = partnerMetadata;
            String str5 = str4;
            String str6 = str3;
            String str7 = str2;
            String str8 = str;
            if (str8 == null) {
                throw f.g(User.JsonKeys.ID, User.JsonKeys.ID, reader);
            }
            if (str7 == null) {
                throw f.g("status", "status", reader);
            }
            if (str6 != null) {
                return new PaymentContextResponse(str8, str7, str6, str5, partnerMetadata2);
            }
            throw f.g("type", "type", reader);
        }
        PartnerMetadata partnerMetadata3 = partnerMetadata;
        String str9 = str4;
        String str10 = str3;
        String str11 = str2;
        String str12 = str;
        Constructor constructor = this.f25868r;
        if (constructor == null) {
            constructor = PaymentContextResponse.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, PartnerMetadata.class, Integer.TYPE, f.f9238c);
            this.f25868r = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        if (str12 == null) {
            throw f.g(User.JsonKeys.ID, User.JsonKeys.ID, reader);
        }
        if (str11 == null) {
            throw f.g("status", "status", reader);
        }
        if (str10 == null) {
            throw f.g("type", "type", reader);
        }
        Object newInstance = constructor.newInstance(str12, str11, str10, str9, partnerMetadata3, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (PaymentContextResponse) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        PaymentContextResponse paymentContextResponse = (PaymentContextResponse) obj;
        Intrinsics.d(writer, "writer");
        if (paymentContextResponse == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(User.JsonKeys.ID);
        String str = paymentContextResponse.f25860a;
        r rVar = this.f25865o;
        rVar.toJson(writer, str);
        writer.g("status");
        rVar.toJson(writer, paymentContextResponse.f25861b);
        writer.g("type");
        rVar.toJson(writer, paymentContextResponse.f25862c);
        writer.g("decline_reason");
        this.f25866p.toJson(writer, paymentContextResponse.declineReason);
        writer.g("partner_metadata");
        this.f25867q.toJson(writer, paymentContextResponse.partnerMetadata);
        writer.e();
    }

    public final String toString() {
        return V7.y.a(44, "GeneratedJsonAdapter(PaymentContextResponse)");
    }
}
