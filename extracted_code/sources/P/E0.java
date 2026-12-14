package P;

import B.a1;
import d1.C2836g;
import i1.C3641D;
import i1.InterfaceC3644G;

/* loaded from: classes3.dex */
public abstract class E0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a1 f11624a = new a1(i1.p.f46622a, 0, 0);

    public static final C3641D a(InterfaceC3644G interfaceC3644G, C2836g c2836g) {
        C3641D s6 = interfaceC3644G.s(c2836g);
        int length = c2836g.f41673b.length();
        C2836g c2836g2 = s6.f46575a;
        i1.q qVar = s6.f46576b;
        int length2 = c2836g2.f41673b.length();
        int min = Math.min(length, 100);
        for (int i10 = 0; i10 < min; i10++) {
            b(qVar.r(i10), length2, i10);
        }
        b(qVar.r(length), length2, length);
        int min2 = Math.min(length2, 100);
        for (int i11 = 0; i11 < min2; i11++) {
            c(qVar.o(i11), length, i11);
        }
        c(qVar.o(length2), length, length2);
        return new C3641D(c2836g2, new a1(qVar, c2836g.f41673b.length(), c2836g2.f41673b.length()));
    }

    public static final void b(int i10, int i11, int i12) {
        boolean z5 = false;
        if (i10 >= 0 && i10 <= i11) {
            z5 = true;
        }
        if (z5) {
            return;
        }
        StringBuilder k10 = j0.f.k(i12, i10, "OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", " is not in range of transformed text [0, ");
        k10.append(i11);
        k10.append(']');
        H.b.c(k10.toString());
    }

    public static final void c(int i10, int i11, int i12) {
        boolean z5 = false;
        if (i10 >= 0 && i10 <= i11) {
            z5 = true;
        }
        if (z5) {
            return;
        }
        StringBuilder k10 = j0.f.k(i12, i10, "OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", " is not in range of original text [0, ");
        k10.append(i11);
        k10.append(']');
        H.b.c(k10.toString());
    }
}
