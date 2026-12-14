package com.checkout.components.rememberme.model.authentication;

import A.B;
import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/checkout/components/rememberme/model/authentication/RespondChallengeRequest;", "", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RespondChallengeRequest {

    /* renamed from: a, reason: collision with root package name */
    public final String f26426a;

    public RespondChallengeRequest(String response) {
        Intrinsics.d(response, "response");
        this.f26426a = response;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RespondChallengeRequest) && Intrinsics.areEqual(this.f26426a, ((RespondChallengeRequest) obj).f26426a);
    }

    public final int hashCode() {
        return this.f26426a.hashCode();
    }

    public final String toString() {
        return B.m("RespondChallengeRequest(response=", this.f26426a, ")");
    }
}
