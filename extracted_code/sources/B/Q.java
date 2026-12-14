package B;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Q implements InterfaceC0169x {

    /* renamed from: a, reason: collision with root package name */
    public final P f1065a;

    public Q(P p10) {
        this.f1065a = p10;
    }

    @Override // B.InterfaceC0169x, B.InterfaceC0148m
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Y0 a(Q0 q02) {
        int[] iArr;
        Object[] objArr;
        int[] iArr2;
        Object[] objArr2;
        int i10;
        P p10 = this.f1065a;
        y.z zVar = p10.f1061b;
        y.y yVar = new y.y(zVar.f57938e + 2);
        y.z zVar2 = new y.z(zVar.f57938e);
        int[] iArr3 = zVar.f57935b;
        Object[] objArr3 = zVar.f57936c;
        long[] jArr = zVar.f57934a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8;
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j10 & 255) < 128) {
                            int i15 = (i11 << 3) + i14;
                            int i16 = iArr3[i15];
                            i10 = i12;
                            O o3 = (O) objArr3[i15];
                            yVar.c(i16);
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            zVar2.h(i16, new X0((AbstractC0159s) q02.f1066a.invoke(o3.f1057a), o3.f1058b));
                        } else {
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            i10 = i12;
                        }
                        j10 >>= i10;
                        i14++;
                        iArr3 = iArr2;
                        i12 = i10;
                        objArr3 = objArr2;
                    }
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i13 != i12) {
                        break;
                    }
                } else {
                    iArr = iArr3;
                    objArr = objArr3;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                iArr3 = iArr;
                objArr3 = objArr;
            }
        }
        if (!zVar.a(0)) {
            int i17 = yVar.f57932b;
            if (i17 < 0) {
                pj.c.h("Index must be between 0 and size");
                throw null;
            }
            yVar.d(i17 + 1);
            int[] iArr4 = yVar.f57931a;
            int i18 = yVar.f57932b;
            if (i18 != 0) {
                ArraysKt.v(1, 0, iArr4, iArr4, i18);
            }
            iArr4[0] = 0;
            yVar.f57932b++;
        }
        if (!zVar.a(p10.f1060a)) {
            yVar.c(p10.f1060a);
        }
        int i19 = yVar.f57932b;
        if (i19 != 0) {
            int[] iArr5 = yVar.f57931a;
            Intrinsics.d(iArr5, "<this>");
            Arrays.sort(iArr5, 0, i19);
        }
        return new Y0(yVar, zVar2, p10.f1060a, AbstractC0173z.f1322d);
    }
}
