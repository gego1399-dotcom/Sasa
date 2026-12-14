package com.checkout.components.rememberme.model.authentication;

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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/rememberme/model/authentication/RespondChallengeResponseJsonAdapter;", "LIg/r;", "Lcom/checkout/components/rememberme/model/authentication/RespondChallengeResponse;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RespondChallengeResponseJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f26431o;

    /* renamed from: p, reason: collision with root package name */
    public final r f26432p;

    /* renamed from: q, reason: collision with root package name */
    public final r f26433q;

    public RespondChallengeResponseJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("challenge", "success", "client_token");
        u uVar = u.f50854a;
        this.f26431o = moshi.b(CreateChallengeResponse.class, uVar, "challenge");
        this.f26432p = moshi.b(Boolean.TYPE, uVar, "success");
        this.f26433q = moshi.b(String.class, uVar, "clientToken");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        Boolean bool = null;
        CreateChallengeResponse createChallengeResponse = null;
        String str = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                createChallengeResponse = (CreateChallengeResponse) this.f26431o.fromJson(reader);
            } else if (h6 == 1) {
                bool = (Boolean) this.f26432p.fromJson(reader);
                if (bool == null) {
                    throw f.m("success", "success", reader);
                }
            } else if (h6 == 2) {
                str = (String) this.f26433q.fromJson(reader);
            }
        }
        reader.F();
        if (bool != null) {
            return new RespondChallengeResponse(createChallengeResponse, bool.booleanValue(), str);
        }
        throw f.g("success", "success", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        RespondChallengeResponse respondChallengeResponse = (RespondChallengeResponse) obj;
        Intrinsics.d(writer, "writer");
        if (respondChallengeResponse == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("challenge");
        this.f26431o.toJson(writer, respondChallengeResponse.f26428a);
        writer.g("success");
        this.f26432p.toJson(writer, Boolean.valueOf(respondChallengeResponse.f26429b));
        writer.g("client_token");
        this.f26433q.toJson(writer, respondChallengeResponse.clientToken);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(46, "GeneratedJsonAdapter(RespondChallengeResponse)");
    }
}
