package com.checkout.components.core.network.model.request;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/checkout/components/core/network/model/request/Risk;", "", "", "deviceSessionId", "<init>", "(Ljava/lang/String;)V", "copy", "(Ljava/lang/String;)Lcom/checkout/components/core/network/model/request/Risk;", "a", "Ljava/lang/String;", "getDeviceSessionId", "()Ljava/lang/String;", "getDeviceSessionId$annotations", "()V", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Risk {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String deviceSessionId;

    public Risk(@InterfaceC0529o(name = "device_session_id") String deviceSessionId) {
        Intrinsics.d(deviceSessionId, "deviceSessionId");
        this.deviceSessionId = deviceSessionId;
    }

    @InterfaceC0529o(name = "device_session_id")
    public static /* synthetic */ void getDeviceSessionId$annotations() {
    }

    public final Risk copy(@InterfaceC0529o(name = "device_session_id") String deviceSessionId) {
        Intrinsics.d(deviceSessionId, "deviceSessionId");
        return new Risk(deviceSessionId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Risk) && Intrinsics.areEqual(this.deviceSessionId, ((Risk) obj).deviceSessionId);
    }

    public final int hashCode() {
        return this.deviceSessionId.hashCode();
    }

    public final String toString() {
        return B.m("Risk(deviceSessionId=", this.deviceSessionId, ")");
    }
}
