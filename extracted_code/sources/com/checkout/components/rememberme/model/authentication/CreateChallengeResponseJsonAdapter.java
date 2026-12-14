package com.checkout.components.rememberme.model.authentication;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/rememberme/model/authentication/CreateChallengeResponseJsonAdapter;", "LIg/r;", "Lcom/checkout/components/rememberme/model/authentication/CreateChallengeResponse;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CreateChallengeResponseJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f26413o;

    /* renamed from: p, reason: collision with root package name */
    public final r f26414p;

    public CreateChallengeResponseJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a(User.JsonKeys.ID, "expires_at", "attempt_count", "max_attempt_count");
        u uVar = u.f50854a;
        this.f26413o = moshi.b(String.class, uVar, User.JsonKeys.ID);
        this.f26414p = moshi.b(Integer.TYPE, uVar, "attemptCount");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        Integer num = null;
        Integer num2 = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 != -1) {
                r rVar = this.f26413o;
                if (h6 == 0) {
                    str = (String) rVar.fromJson(reader);
                    if (str == null) {
                        throw f.m(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                    }
                } else if (h6 != 1) {
                    r rVar2 = this.f26414p;
                    if (h6 == 2) {
                        num = (Integer) rVar2.fromJson(reader);
                        if (num == null) {
                            throw f.m("attemptCount", "attempt_count", reader);
                        }
                    } else if (h6 == 3 && (num2 = (Integer) rVar2.fromJson(reader)) == null) {
                        throw f.m("maxAttemptCount", "max_attempt_count", reader);
                    }
                } else {
                    str2 = (String) rVar.fromJson(reader);
                    if (str2 == null) {
                        throw f.m("expiresAt", "expires_at", reader);
                    }
                }
            } else {
                reader.j();
                reader.N();
            }
        }
        reader.F();
        if (str == null) {
            throw f.g(User.JsonKeys.ID, User.JsonKeys.ID, reader);
        }
        if (str2 == null) {
            throw f.g("expiresAt", "expires_at", reader);
        }
        if (num == null) {
            throw f.g("attemptCount", "attempt_count", reader);
        }
        int intValue = num.intValue();
        if (num2 != null) {
            return new CreateChallengeResponse(str, str2, intValue, num2.intValue());
        }
        throw f.g("maxAttemptCount", "max_attempt_count", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        CreateChallengeResponse createChallengeResponse = (CreateChallengeResponse) obj;
        Intrinsics.d(writer, "writer");
        if (createChallengeResponse == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(User.JsonKeys.ID);
        String str = createChallengeResponse.f26409a;
        r rVar = this.f26413o;
        rVar.toJson(writer, str);
        writer.g("expires_at");
        rVar.toJson(writer, createChallengeResponse.expiresAt);
        writer.g("attempt_count");
        Integer valueOf = Integer.valueOf(createChallengeResponse.attemptCount);
        r rVar2 = this.f26414p;
        rVar2.toJson(writer, valueOf);
        writer.g("max_attempt_count");
        rVar2.toJson(writer, Integer.valueOf(createChallengeResponse.maxAttemptCount));
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(45, "GeneratedJsonAdapter(CreateChallengeResponse)");
    }
}
