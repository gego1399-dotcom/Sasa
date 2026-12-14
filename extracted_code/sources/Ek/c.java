package Ek;

import Qk.AbstractC0744z;
import ak.InterfaceC1206y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c extends g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4295b = 1;

    public /* synthetic */ c(Object obj) {
        super(obj);
    }

    @Override // Ek.g
    public final AbstractC0744z a(InterfaceC1206y module) {
        switch (this.f4295b) {
            case 0:
                Intrinsics.d(module, "module");
                Xj.h i10 = module.i();
                i10.getClass();
                return i10.r(Xj.j.BOOLEAN);
            case 1:
                Intrinsics.d(module, "module");
                Xj.h i11 = module.i();
                i11.getClass();
                return i11.r(Xj.j.DOUBLE);
            default:
                Intrinsics.d(module, "module");
                Xj.h i12 = module.i();
                i12.getClass();
                return i12.r(Xj.j.FLOAT);
        }
    }

    @Override // Ek.g
    public String toString() {
        switch (this.f4295b) {
            case 1:
                return ((Number) this.f4298a).doubleValue() + ".toDouble()";
            case 2:
                return ((Number) this.f4298a).floatValue() + ".toFloat()";
            default:
                return super.toString();
        }
    }

    public c(double d7) {
        super(Double.valueOf(d7));
    }

    public c(float f6) {
        super(Float.valueOf(f6));
    }
}
