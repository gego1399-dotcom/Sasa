package com.checkout.risk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/checkout/risk/r;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "deviceSessionId", "Risk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class r {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Ne.c("device_session_id")
    private final String deviceSessionId;

    /* renamed from: a, reason: from getter */
    public final String getDeviceSessionId() {
        return this.deviceSessionId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Intrinsics.areEqual(this.deviceSessionId, ((r) obj).deviceSessionId);
    }

    public final int hashCode() {
        return this.deviceSessionId.hashCode();
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("PersistFingerprintDataResponse(deviceSessionId="), this.deviceSessionId, ')');
    }
}
