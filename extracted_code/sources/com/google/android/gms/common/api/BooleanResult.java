package com.google.android.gms.common.api;

import Fb.k;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public class BooleanResult implements k {

    /* renamed from: a, reason: collision with root package name */
    public final Status f28711a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f28712b;

    public BooleanResult(Status status, boolean z5) {
        this.f28711a = (Status) Preconditions.checkNotNull(status, "Status must not be null");
        this.f28712b = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BooleanResult)) {
            return false;
        }
        BooleanResult booleanResult = (BooleanResult) obj;
        return this.f28711a.equals(booleanResult.f28711a) && this.f28712b == booleanResult.f28712b;
    }

    @Override // Fb.k
    public final Status getStatus() {
        return this.f28711a;
    }

    public final int hashCode() {
        return ((this.f28711a.hashCode() + 527) * 31) + (this.f28712b ? 1 : 0);
    }
}
