package i0;

import h0.A0;
import h0.C3472a;
import h0.InterfaceC3476c;
import kotlin.collections.ArraysKt;

/* loaded from: classes3.dex */
public final class L extends Zl.b {

    /* renamed from: b, reason: collision with root package name */
    public int f46523b;

    /* renamed from: d, reason: collision with root package name */
    public int f46525d;

    /* renamed from: f, reason: collision with root package name */
    public int f46527f;

    /* renamed from: a, reason: collision with root package name */
    public J[] f46522a = new J[16];

    /* renamed from: c, reason: collision with root package name */
    public int[] f46524c = new int[16];

    /* renamed from: e, reason: collision with root package name */
    public Object[] f46526e = new Object[16];

    public final void R() {
        this.f46523b = 0;
        this.f46525d = 0;
        ArraysKt.E(0, this.f46527f, null, this.f46526e);
        this.f46527f = 0;
    }

    public final void S(InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        if (U()) {
            Ac.h hVar = new Ac.h(5, this);
            L l10 = (L) hVar.f749e;
            while (true) {
                J j10 = l10.f46522a[hVar.f746b];
                C3472a d7 = j10.d(hVar);
                InterfaceC3476c interfaceC3476c2 = interfaceC3476c;
                A0 a03 = a02;
                p0.i iVar2 = iVar;
                K k11 = k10;
                try {
                    j10.c(hVar, interfaceC3476c2, a03, iVar2, k11);
                    int i10 = hVar.f746b;
                    int i11 = l10.f46523b;
                    if (i10 < i11) {
                        J j11 = l10.f46522a[i10];
                        hVar.f747c += j11.f46520b;
                        hVar.f748d += j11.f46521c;
                        int i12 = i10 + 1;
                        hVar.f746b = i12;
                        if (i12 >= i11) {
                            break;
                        }
                        interfaceC3476c = interfaceC3476c2;
                        a02 = a03;
                        iVar = iVar2;
                        k10 = k11;
                    } else {
                        break;
                    }
                } finally {
                }
            }
        }
        R();
    }

    public final boolean T() {
        return this.f46523b == 0;
    }

    public final boolean U() {
        return this.f46523b != 0;
    }

    public final void V(J j10) {
        int i10 = this.f46523b;
        J[] jArr = this.f46522a;
        if (i10 == jArr.length) {
            J[] jArr2 = new J[(i10 > 1024 ? 1024 : i10) + i10];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f46522a = jArr2;
        }
        int i11 = this.f46525d;
        int i12 = j10.f46520b;
        int i13 = j10.f46521c;
        int i14 = i11 + i12;
        int[] iArr = this.f46524c;
        int length = iArr.length;
        if (i14 > length) {
            int i15 = (length > 1024 ? 1024 : length) + length;
            if (i15 >= i14) {
                i14 = i15;
            }
            int[] iArr2 = new int[i14];
            ArraysKt.v(0, 0, iArr, iArr2, length);
            this.f46524c = iArr2;
        }
        int i16 = this.f46527f + i13;
        Object[] objArr = this.f46526e;
        int length2 = objArr.length;
        if (i16 > length2) {
            int i17 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i17 >= i16) {
                i16 = i17;
            }
            Object[] objArr2 = new Object[i16];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f46526e = objArr2;
        }
        J[] jArr3 = this.f46522a;
        int i18 = this.f46523b;
        this.f46523b = i18 + 1;
        jArr3[i18] = j10;
        this.f46525d += j10.f46520b;
        this.f46527f += i13;
    }
}
