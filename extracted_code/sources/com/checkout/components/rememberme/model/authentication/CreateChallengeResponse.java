package com.checkout.components.rememberme.model.authentication;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import Rh.C;
import io.sentry.protocol.User;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u0012\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/checkout/components/rememberme/model/authentication/CreateChallengeResponse;", "", "", User.JsonKeys.ID, "expiresAt", "", "attemptCount", "maxAttemptCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "copy", "(Ljava/lang/String;Ljava/lang/String;II)Lcom/checkout/components/rememberme/model/authentication/CreateChallengeResponse;", "b", "Ljava/lang/String;", "getExpiresAt", "()Ljava/lang/String;", "getExpiresAt$annotations", "()V", "c", "I", "getAttemptCount", "()I", "getAttemptCount$annotations", "d", "getMaxAttemptCount", "getMaxAttemptCount$annotations", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CreateChallengeResponse {

    /* renamed from: a, reason: collision with root package name */
    public final String f26409a;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String expiresAt;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final int attemptCount;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final int maxAttemptCount;

    public CreateChallengeResponse(String id2, @InterfaceC0529o(name = "expires_at") String expiresAt, @InterfaceC0529o(name = "attempt_count") int i10, @InterfaceC0529o(name = "max_attempt_count") int i11) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(expiresAt, "expiresAt");
        this.f26409a = id2;
        this.expiresAt = expiresAt;
        this.attemptCount = i10;
        this.maxAttemptCount = i11;
    }

    @InterfaceC0529o(name = "attempt_count")
    public static /* synthetic */ void getAttemptCount$annotations() {
    }

    @InterfaceC0529o(name = "expires_at")
    public static /* synthetic */ void getExpiresAt$annotations() {
    }

    @InterfaceC0529o(name = "max_attempt_count")
    public static /* synthetic */ void getMaxAttemptCount$annotations() {
    }

    public final CreateChallengeResponse copy(String id2, @InterfaceC0529o(name = "expires_at") String expiresAt, @InterfaceC0529o(name = "attempt_count") int attemptCount, @InterfaceC0529o(name = "max_attempt_count") int maxAttemptCount) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(expiresAt, "expiresAt");
        return new CreateChallengeResponse(id2, expiresAt, attemptCount, maxAttemptCount);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateChallengeResponse)) {
            return false;
        }
        CreateChallengeResponse createChallengeResponse = (CreateChallengeResponse) obj;
        return Intrinsics.areEqual(this.f26409a, createChallengeResponse.f26409a) && Intrinsics.areEqual(this.expiresAt, createChallengeResponse.expiresAt) && this.attemptCount == createChallengeResponse.attemptCount && this.maxAttemptCount == createChallengeResponse.maxAttemptCount;
    }

    public final int hashCode() {
        return Integer.hashCode(this.maxAttemptCount) + B.e(this.attemptCount, C.e(this.f26409a.hashCode() * 31, 31, this.expiresAt), 31);
    }

    public final String toString() {
        StringBuilder p10 = f.p("CreateChallengeResponse(id=", this.f26409a, ", expiresAt=", this.expiresAt, ", attemptCount=");
        p10.append(this.attemptCount);
        p10.append(", maxAttemptCount=");
        p10.append(this.maxAttemptCount);
        p10.append(")");
        return p10.toString();
    }
}
