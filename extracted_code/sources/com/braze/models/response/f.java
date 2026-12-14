package com.braze.models.response;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f implements d {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.requests.n f24899a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.communication.d f24900b;

    public f(com.braze.requests.n originalRequest, com.braze.communication.d connectionResult) {
        Intrinsics.d(originalRequest, "originalRequest");
        Intrinsics.d(connectionResult, "connectionResult");
        this.f24899a = originalRequest;
        this.f24900b = connectionResult;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return "An error occurred during request processing, resulting in no valid response being received. Check the error log for more details.";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f24899a, fVar.f24899a) && Intrinsics.areEqual("An error occurred during request processing, resulting in no valid response being received. Check the error log for more details.", "An error occurred during request processing, resulting in no valid response being received. Check the error log for more details.") && Intrinsics.areEqual(this.f24900b, fVar.f24900b);
    }

    public final int hashCode() {
        return this.f24900b.hashCode() + (((this.f24899a.hashCode() * 31) - 525898564) * 31);
    }

    public final String toString() {
        return "NetworkCommunicationFailureResponseError(originalRequest=" + this.f24899a + ", errorMessage=An error occurred during request processing, resulting in no valid response being received. Check the error log for more details., connectionResult=" + this.f24900b + ")";
    }
}
