package Ek;

import Qk.AbstractC0744z;
import ak.InterfaceC1206y;
import bk.InterfaceC1530b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(InterfaceC1530b value) {
        super(value);
        Intrinsics.d(value, "value");
    }

    @Override // Ek.g
    public final AbstractC0744z a(InterfaceC1206y module) {
        Intrinsics.d(module, "module");
        return ((InterfaceC1530b) this.f4298a).getType();
    }
}
