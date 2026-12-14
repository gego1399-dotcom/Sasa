package hl;

import fl.EnumC3320a;
import gl.C3438Z;
import gl.a0;
import gl.j0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class C extends C3438Z implements j0 {
    public C(int i10) {
        super(1, Integer.MAX_VALUE, EnumC3320a.f44790b);
        b(Integer.valueOf(i10));
    }

    @Override // gl.j0
    public final Object getValue() {
        Integer valueOf;
        synchronized (this) {
            Object[] objArr = this.f45579h;
            Intrinsics.checkNotNull(objArr);
            valueOf = Integer.valueOf(((Number) a0.d(objArr, (this.f45580i + ((int) ((n() + this.f45582k) - this.f45580i))) - 1)).intValue());
        }
        return valueOf;
    }

    public final void u(int i10) {
        synchronized (this) {
            Object[] objArr = this.f45579h;
            Intrinsics.checkNotNull(objArr);
            b(Integer.valueOf(((Number) a0.d(objArr, (this.f45580i + ((int) ((n() + this.f45582k) - this.f45580i))) - 1)).intValue() + i10));
        }
    }
}
