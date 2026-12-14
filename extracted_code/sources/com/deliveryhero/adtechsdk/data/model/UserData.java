package com.deliveryhero.adtechsdk.data.model;

import A.B;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/UserData;", "", "externalReferenceId", "", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getExternalReferenceId", "()Ljava/lang/String;", "getSessionId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UserData {
    private final String externalReferenceId;
    private final String sessionId;

    public UserData(String externalReferenceId, String sessionId) {
        Intrinsics.d(externalReferenceId, "externalReferenceId");
        Intrinsics.d(sessionId, "sessionId");
        this.externalReferenceId = externalReferenceId;
        this.sessionId = sessionId;
    }

    public static /* synthetic */ UserData copy$default(UserData userData, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userData.externalReferenceId;
        }
        if ((i10 & 2) != 0) {
            str2 = userData.sessionId;
        }
        return userData.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getExternalReferenceId() {
        return this.externalReferenceId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final UserData copy(String externalReferenceId, String sessionId) {
        Intrinsics.d(externalReferenceId, "externalReferenceId");
        Intrinsics.d(sessionId, "sessionId");
        return new UserData(externalReferenceId, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserData)) {
            return false;
        }
        UserData userData = (UserData) other;
        return Intrinsics.areEqual(this.externalReferenceId, userData.externalReferenceId) && Intrinsics.areEqual(this.sessionId, userData.sessionId);
    }

    public final String getExternalReferenceId() {
        return this.externalReferenceId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return this.sessionId.hashCode() + (this.externalReferenceId.hashCode() * 31);
    }

    public String toString() {
        return B.o("UserData(externalReferenceId=", this.externalReferenceId, ", sessionId=", this.sessionId, ")");
    }
}
