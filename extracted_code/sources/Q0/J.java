package Q0;

import S0.C0;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class J extends a0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12575b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12576c;

    public /* synthetic */ J(int i10, Object obj) {
        this.f12575b = i10;
        this.f12576c = obj;
    }

    @Override // Q0.a0
    public float b(C0709o c0709o) {
        float intBitsToFloat;
        int P5;
        switch (this.f12575b) {
            case 0:
                Function2 function2 = c0709o.f12644a;
                if (function2 != null) {
                    return ((Number) function2.invoke(this, Float.valueOf(Float.NaN))).floatValue();
                }
                androidx.compose.ui.node.c cVar = (androidx.compose.ui.node.c) this.f12576c;
                if (cVar.f21012k) {
                    return Float.NaN;
                }
                androidx.compose.ui.node.c cVar2 = cVar;
                while (true) {
                    C0 c0 = cVar2.m;
                    if (!Float.isNaN((c0 == null || (P5 = ArraysKt.P((C0709o[]) c0.f14637b, c0709o)) < 0) ? Float.NaN : ((float[]) c0.f14638c)[P5])) {
                        cVar2.h0(cVar.q0(), c0709o);
                        InterfaceC0716w s02 = cVar2.s0();
                        InterfaceC0716w s03 = cVar.s0();
                        switch (c0709o.f12645b) {
                            case 0:
                                intBitsToFloat = Float.intBitsToFloat((int) (s03.c(s02, (Float.floatToRawIntBits(r3) & 4294967295L) | (Float.floatToRawIntBits(((int) (s02.g() >> 32)) / 2.0f) << 32)) & 4294967295L));
                                break;
                            default:
                                intBitsToFloat = Float.intBitsToFloat((int) (s03.c(s02, (Float.floatToRawIntBits(r3) << 32) | (Float.floatToRawIntBits(((int) (s02.g() & 4294967295L)) / 2.0f) & 4294967295L)) >> 32));
                                break;
                        }
                        return intBitsToFloat;
                    }
                    androidx.compose.ui.node.c y02 = cVar2.y0();
                    if (y02 == null) {
                        cVar2.h0(cVar.q0(), c0709o);
                        return Float.NaN;
                    }
                    cVar2 = y02;
                }
                break;
            default:
                return super.b(c0709o);
        }
    }

    @Override // Q0.a0
    public final q1.t c() {
        switch (this.f12575b) {
            case 0:
                return ((androidx.compose.ui.node.c) this.f12576c).getLayoutDirection();
            default:
                return ((AndroidComposeView) this.f12576c).getLayoutDirection();
        }
    }

    @Override // Q0.a0
    public final int e() {
        switch (this.f12575b) {
            case 0:
                return ((androidx.compose.ui.node.c) this.f12576c).X();
            default:
                return ((AndroidComposeView) this.f12576c).getRoot().y();
        }
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        switch (this.f12575b) {
            case 0:
                return ((androidx.compose.ui.node.c) this.f12576c).f0();
            default:
                return ((AndroidComposeView) this.f12576c).getDensity().f0();
        }
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        switch (this.f12575b) {
            case 0:
                return ((androidx.compose.ui.node.c) this.f12576c).getDensity();
            default:
                return ((AndroidComposeView) this.f12576c).getDensity().getDensity();
        }
    }
}
