package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1340n {
    public static EnumC1342p a(EnumC1343q state) {
        Intrinsics.d(state, "state");
        int ordinal = state.ordinal();
        if (ordinal == 2) {
            return EnumC1342p.ON_DESTROY;
        }
        if (ordinal == 3) {
            return EnumC1342p.ON_STOP;
        }
        if (ordinal != 4) {
            return null;
        }
        return EnumC1342p.ON_PAUSE;
    }
}
