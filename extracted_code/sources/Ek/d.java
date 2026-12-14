package Ek;

import Qk.AbstractC0744z;
import ak.InterfaceC1206y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d extends o {
    public d(byte b7) {
        super(Byte.valueOf(b7));
    }

    @Override // Ek.g
    public final AbstractC0744z a(InterfaceC1206y module) {
        Intrinsics.d(module, "module");
        Xj.h i10 = module.i();
        i10.getClass();
        return i10.r(Xj.j.BYTE);
    }

    @Override // Ek.g
    public final String toString() {
        return ((Number) this.f4298a).intValue() + ".toByte()";
    }
}
