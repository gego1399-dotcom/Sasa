package com.checkout.risk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/checkout/risk/b;", "", "Lcom/checkout/risk/g;", "a", "Lcom/checkout/risk/g;", "()Lcom/checkout/risk/g;", "fingerprintIntegration", "Risk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.checkout.risk.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* data */ class C1698b {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Ne.c("fingerprint_integration")
    private final g fingerprintIntegration;

    /* renamed from: a, reason: from getter */
    public final g getFingerprintIntegration() {
        return this.fingerprintIntegration;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1698b) && Intrinsics.areEqual(this.fingerprintIntegration, ((C1698b) obj).fingerprintIntegration);
    }

    public final int hashCode() {
        return this.fingerprintIntegration.hashCode();
    }

    public final String toString() {
        return "DeviceDataConfiguration(fingerprintIntegration=" + this.fingerprintIntegration + ')';
    }
}
