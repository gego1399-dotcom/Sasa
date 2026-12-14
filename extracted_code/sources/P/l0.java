package P;

import Q0.InterfaceC0716w;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import i1.C3640C;
import kotlin.jvm.internal.Intrinsics;
import z0.C5365c;

/* loaded from: classes3.dex */
public abstract class l0 {
    public static void a(i1.w wVar, h0 h0Var, d1.J j10, InterfaceC0716w interfaceC0716w, C3640C c3640c, boolean z5, i1.q qVar) {
        long a2;
        C5365c c5365c;
        if (z5) {
            int r5 = qVar.r(d1.L.e(wVar.f46638b));
            String str = m0.f11871a;
            if (r5 < j10.f41635a.f41625a.f41673b.length()) {
                c5365c = j10.b(r5);
            } else if (r5 != 0) {
                c5365c = j10.b(r5 - 1);
            } else {
                a2 = m0.a(h0Var.f11829b, h0Var.f11834g, h0Var.f11835h, m0.f11871a, 1);
                c5365c = new C5365c(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f, (int) (new q1.r(a2).f54258a & 4294967295L));
            }
            float f6 = c5365c.f58661b;
            float f10 = c5365c.f58660a;
            long O6 = interfaceC0716w.O((Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L));
            float intBitsToFloat = Float.intBitsToFloat((int) (O6 >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (O6 & 4294967295L));
            long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
            float f11 = c5365c.f58662c - f10;
            float f12 = c5365c.f58663d - f6;
            C5365c b7 = q1.o.b(floatToRawIntBits, (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f12) & 4294967295L));
            if (Intrinsics.areEqual((C3640C) c3640c.f46573a.f46641b.get(), c3640c)) {
                c3640c.f46574b.h(b7);
            }
        }
    }
}
