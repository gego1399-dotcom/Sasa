package Ek;

import Qk.AbstractC0744z;
import Rh.C;
import ak.InterfaceC1206y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w extends g {
    @Override // Ek.g
    public final AbstractC0744z a(InterfaceC1206y module) {
        Intrinsics.d(module, "module");
        return module.i().t();
    }

    @Override // Ek.g
    public final String toString() {
        return C.s(new StringBuilder("\""), (String) this.f4298a, '\"');
    }
}
