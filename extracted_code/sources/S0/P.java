package S0;

import Q0.C0709o;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class P implements InterfaceC4633e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f14692a;

    /* renamed from: b, reason: collision with root package name */
    public long f14693b = 9223372034707292159L;

    /* renamed from: c, reason: collision with root package name */
    public long f14694c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.node.c f14695d;

    public P(androidx.compose.ui.node.c cVar) {
        this.f14695d = cVar;
    }

    public final void a(C0709o c0709o, float f6) {
        androidx.compose.ui.node.c cVar = this.f14695d;
        C0 c0 = cVar.m;
        if (c0 == null) {
            c0 = new C0();
            cVar.m = c0;
        }
        int P5 = ArraysKt.P((C0709o[]) c0.f14637b, c0709o);
        if (P5 >= 0) {
            float[] fArr = (float[]) c0.f14638c;
            if (fArr[P5] != f6) {
                fArr[P5] = f6;
                ((byte[]) c0.f14639d)[P5] = 1;
                return;
            } else {
                byte[] bArr = (byte[]) c0.f14639d;
                if (bArr[P5] == 2) {
                    bArr[P5] = 0;
                    return;
                }
                return;
            }
        }
        int i10 = c0.f14636a;
        C0709o[] c0709oArr = (C0709o[]) c0.f14637b;
        if (i10 == c0709oArr.length) {
            int i11 = i10 * 2;
            Object[] copyOf = Arrays.copyOf(c0709oArr, i11);
            Intrinsics.c(copyOf, "copyOf(...)");
            c0.f14637b = (C0709o[]) copyOf;
            float[] copyOf2 = Arrays.copyOf((float[]) c0.f14638c, i11);
            Intrinsics.c(copyOf2, "copyOf(...)");
            c0.f14638c = copyOf2;
            byte[] copyOf3 = Arrays.copyOf((byte[]) c0.f14639d, i11);
            Intrinsics.c(copyOf3, "copyOf(...)");
            c0.f14639d = copyOf3;
        }
        ((C0709o[]) c0.f14637b)[i10] = c0709o;
        ((byte[]) c0.f14639d)[i10] = 3;
        ((float[]) c0.f14638c)[i10] = f6;
        c0.f14636a++;
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f14695d.f0();
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f14695d.getDensity();
    }
}
