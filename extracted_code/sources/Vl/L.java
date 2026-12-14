package Vl;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class L extends M {
    @Override // Vl.M
    public final M d(long j10) {
        return this;
    }

    @Override // Vl.M
    public final void f() {
    }

    @Override // Vl.M
    public final M g(long j10, TimeUnit unit) {
        Intrinsics.d(unit, "unit");
        return this;
    }
}
