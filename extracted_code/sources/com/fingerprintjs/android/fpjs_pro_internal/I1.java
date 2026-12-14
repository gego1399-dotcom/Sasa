package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.copy$D8871;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes3.dex */
public final class I1 {

    /* renamed from: a, reason: collision with root package name */
    public final C1968l f27192a;

    public I1(C1968l c1968l) {
        this.f27192a = c1968l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized N14263A23323 a() {
        N14263A23323 b7 = this.f27192a.b();
        if (b7 instanceof component8) {
            return b7;
        }
        if (!(b7 instanceof setTopP6481)) {
            throw new NoWhenBranchMatchedException();
        }
        return new setTopP6481(copy$D8871.a.f28013c);
    }
}
