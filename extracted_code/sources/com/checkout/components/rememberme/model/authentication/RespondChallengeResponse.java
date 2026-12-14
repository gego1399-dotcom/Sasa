package com.checkout.components.rememberme.model.authentication;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ8\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/checkout/components/rememberme/model/authentication/RespondChallengeResponse;", "", "Lcom/checkout/components/rememberme/model/authentication/CreateChallengeResponse;", "Lcom/checkout/components/rememberme/model/authentication/Challenge;", "challenge", "", "success", "", "clientToken", "<init>", "(Lcom/checkout/components/rememberme/model/authentication/CreateChallengeResponse;ZLjava/lang/String;)V", "copy", "(Lcom/checkout/components/rememberme/model/authentication/CreateChallengeResponse;ZLjava/lang/String;)Lcom/checkout/components/rememberme/model/authentication/RespondChallengeResponse;", "c", "Ljava/lang/String;", "getClientToken", "()Ljava/lang/String;", "getClientToken$annotations", "()V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RespondChallengeResponse {

    /* renamed from: a, reason: collision with root package name */
    public final CreateChallengeResponse f26428a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f26429b;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String clientToken;

    public RespondChallengeResponse(CreateChallengeResponse createChallengeResponse, boolean z5, @InterfaceC0529o(name = "client_token") String str) {
        this.f26428a = createChallengeResponse;
        this.f26429b = z5;
        this.clientToken = str;
    }

    @InterfaceC0529o(name = "client_token")
    public static /* synthetic */ void getClientToken$annotations() {
    }

    public final RespondChallengeResponse copy(CreateChallengeResponse challenge, boolean success, @InterfaceC0529o(name = "client_token") String clientToken) {
        return new RespondChallengeResponse(challenge, success, clientToken);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RespondChallengeResponse)) {
            return false;
        }
        RespondChallengeResponse respondChallengeResponse = (RespondChallengeResponse) obj;
        return Intrinsics.areEqual(this.f26428a, respondChallengeResponse.f26428a) && this.f26429b == respondChallengeResponse.f26429b && Intrinsics.areEqual(this.clientToken, respondChallengeResponse.clientToken);
    }

    public final int hashCode() {
        CreateChallengeResponse createChallengeResponse = this.f26428a;
        int h6 = B.h((createChallengeResponse == null ? 0 : createChallengeResponse.hashCode()) * 31, 31, this.f26429b);
        String str = this.clientToken;
        return h6 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RespondChallengeResponse(challenge=");
        sb2.append(this.f26428a);
        sb2.append(", success=");
        sb2.append(this.f26429b);
        sb2.append(", clientToken=");
        return B.q(sb2, this.clientToken, ")");
    }
}
