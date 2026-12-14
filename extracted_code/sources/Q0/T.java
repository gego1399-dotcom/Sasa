package Q0;

import S0.AbstractC0882q;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4632d;
import y.C5268k;

/* loaded from: classes3.dex */
public final class T implements M {

    /* renamed from: a, reason: collision with root package name */
    public final I.L f12587a;

    public T(I.L l10) {
        this.f12587a = l10;
    }

    @Override // Q0.M
    public final int c(r rVar, List list, int i10) {
        ArrayList g8 = AbstractC0882q.g(rVar);
        I.L l10 = this.f12587a;
        I.J j10 = l10.f6750f;
        List list2 = (List) CollectionsKt.P(1, g8);
        L l11 = list2 != null ? (L) CollectionsKt.L(list2) : null;
        List list3 = (List) CollectionsKt.P(2, g8);
        j10.a(l11, list3 != null ? (L) CollectionsKt.L(list3) : null, AbstractC4632d.b(i10, 0, 13));
        List list4 = (List) CollectionsKt.L(g8);
        if (list4 == null) {
            list4 = CollectionsKt.emptyList();
        }
        return I.L.c(list4, i10, rVar.F(l10.f6747c), rVar.F(l10.f6749e), l10.f6750f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Q0.M
    public final int d(r rVar, List list, int i10) {
        int i11;
        int[] iArr;
        List list2;
        long j10;
        int i12;
        long a2;
        int i13;
        C5268k c5268k;
        ArrayList g8 = AbstractC0882q.g(rVar);
        I.L l10 = this.f12587a;
        I.J j11 = l10.f6750f;
        int i14 = 1;
        List list3 = (List) CollectionsKt.P(1, g8);
        L l11 = list3 != null ? (L) CollectionsKt.L(list3) : null;
        char c2 = 2;
        List list4 = (List) CollectionsKt.P(2, g8);
        j11.a(l11, list4 != null ? (L) CollectionsKt.L(list4) : null, AbstractC4632d.b(0, i10, 7));
        List list5 = (List) CollectionsKt.L(g8);
        if (list5 == null) {
            list5 = CollectionsKt.emptyList();
        }
        int F5 = rVar.F(l10.f6747c);
        int F8 = rVar.F(l10.f6749e);
        I.J j12 = l10.f6750f;
        long a10 = C5268k.a(0, 0);
        if (list5.isEmpty()) {
            return 0;
        }
        int size = list5.size();
        int[] iArr2 = new int[size];
        int size2 = list5.size();
        int[] iArr3 = new int[size2];
        List list6 = list5;
        int size3 = list6.size();
        int i15 = 0;
        while (i15 < size3) {
            L l12 = (L) list5.get(i15);
            char c4 = c2;
            int E10 = l12.E(i10);
            iArr2[i15] = E10;
            iArr3[i15] = l12.x(E10);
            i15++;
            c2 = c4;
        }
        if (Integer.MAX_VALUE < list5.size()) {
            j12.getClass();
            I.H h6 = I.H.f6731a;
        }
        if (Integer.MAX_VALUE >= list5.size()) {
            j12.getClass();
            I.H h10 = I.H.f6731a;
        }
        int min = Math.min(Integer.MAX_VALUE, list5.size());
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            i16 += iArr2[i17];
        }
        int size4 = ((list5.size() - 1) * F5) + i16;
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i18 = iArr3[0];
        int i19 = size2 - 1;
        if (1 <= i19) {
            int i20 = 1;
            i11 = 0;
            while (true) {
                int i21 = iArr3[i20];
                if (i18 < i21) {
                    i18 = i21;
                }
                if (i20 == i19) {
                    break;
                }
                i20++;
            }
        } else {
            i11 = 0;
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i22 = iArr2[i11];
        int i23 = size - 1;
        if (1 <= i23) {
            int i24 = 1;
            while (true) {
                int i25 = iArr2[i24];
                if (i22 < i25) {
                    i22 = i25;
                }
                if (i24 == i23) {
                    break;
                }
                i24++;
            }
        }
        int i26 = size4;
        while (i22 <= i26 && i18 != i10) {
            int i27 = (i22 + i26) / 2;
            if (list5.isEmpty()) {
                list2 = list5;
                a2 = a10;
                j10 = a2;
                iArr = iArr2;
            } else {
                int i28 = i11;
                com.google.android.gms.internal.measurement.P p10 = new com.google.android.gms.internal.measurement.P(j12, AbstractC4632d.a(i28, i27, i28, Integer.MAX_VALUE), F5, F8);
                L l13 = (L) CollectionsKt.P(i28, list5);
                int i29 = l13 != null ? iArr3[i28] : i28;
                if (l13 != null) {
                    i28 = iArr2[i28];
                }
                iArr = iArr2;
                int i30 = 0;
                if (p10.b(list5.size() > i14 ? i14 : 0, 0, C5268k.a(i27, Integer.MAX_VALUE), l13 == null ? null : new C5268k(C5268k.a(i28, i29)), 0, 0, 0, false, false).f6713b) {
                    j12.getClass();
                    I.H h11 = I.H.f6731a;
                    list2 = list5;
                    a2 = a10;
                    j10 = a2;
                } else {
                    int size5 = list6.size();
                    int i31 = i27;
                    int i32 = 0;
                    int i33 = 0;
                    int i34 = 0;
                    int i35 = 0;
                    int i36 = 0;
                    while (true) {
                        if (i34 >= size5) {
                            list2 = list5;
                            j10 = a10;
                            i12 = i35;
                            break;
                        }
                        int i37 = i31 - i28;
                        int i38 = i34 + 1;
                        int max = Math.max(i33, i29);
                        L l14 = (L) CollectionsKt.P(i38, list5);
                        i29 = l14 != null ? iArr3[i38] : 0;
                        if (l14 != null) {
                            list2 = list5;
                            i13 = iArr[i38] + F5;
                        } else {
                            list2 = list5;
                            i13 = 0;
                        }
                        boolean z5 = i34 + 2 < list2.size();
                        int i39 = i38 - i36;
                        int i40 = i32;
                        long a11 = C5268k.a(i37, Integer.MAX_VALUE);
                        if (l14 == null) {
                            j10 = a10;
                            c5268k = null;
                        } else {
                            j10 = a10;
                            c5268k = new C5268k(C5268k.a(i13, i29));
                        }
                        I.C b7 = p10.b(z5, i39, a11, c5268k, i40, i30, max, false, false);
                        if (b7.f6712a) {
                            int i41 = max + F8 + i30;
                            p10.a(b7, l14 != null, i40, i41, i37, i39);
                            i13 -= F5;
                            i32 = i40 + 1;
                            if (b7.f6713b) {
                                i30 = i41;
                                i12 = i38;
                                break;
                            }
                            i31 = i27;
                            i30 = i41;
                            i36 = i38;
                            i33 = 0;
                        } else {
                            i31 = i37;
                            i32 = i40;
                            i33 = max;
                        }
                        i28 = i13;
                        list5 = list2;
                        i34 = i38;
                        i35 = i34;
                        a10 = j10;
                    }
                    a2 = C5268k.a(i30 - F8, i12);
                }
            }
            i18 = (int) (a2 >> 32);
            int i42 = (int) (a2 & 4294967295L);
            if (i18 > i10 || i42 < min) {
                i22 = i27 + 1;
                if (i22 > i26) {
                    return i22;
                }
            } else {
                if (i18 >= i10) {
                    return i27;
                }
                i26 = i27 - 1;
            }
            size4 = i27;
            iArr2 = iArr;
            list5 = list2;
            a10 = j10;
            i14 = 1;
            i11 = 0;
        }
        return size4;
    }

    @Override // Q0.M
    public final int e(r rVar, List list, int i10) {
        ArrayList g8 = AbstractC0882q.g(rVar);
        I.L l10 = this.f12587a;
        I.J j10 = l10.f6750f;
        List list2 = (List) CollectionsKt.P(1, g8);
        L l11 = list2 != null ? (L) CollectionsKt.L(list2) : null;
        List list3 = (List) CollectionsKt.P(2, g8);
        j10.a(l11, list3 != null ? (L) CollectionsKt.L(list3) : null, AbstractC4632d.b(i10, 0, 13));
        List list4 = (List) CollectionsKt.L(g8);
        if (list4 == null) {
            list4 = CollectionsKt.emptyList();
        }
        return I.L.c(list4, i10, rVar.F(l10.f6747c), rVar.F(l10.f6749e), l10.f6750f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof T) && Intrinsics.areEqual(this.f12587a, ((T) obj).f12587a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027a  */
    @Override // Q0.M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Q0.N f(Q0.O r54, java.util.List r55, long r56) {
        /*
            Method dump skipped, instructions count: 1119
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Q0.T.f(Q0.O, java.util.List, long):Q0.N");
    }

    public final int hashCode() {
        return this.f12587a.hashCode();
    }

    @Override // Q0.M
    public final int j(r rVar, List list, int i10) {
        ArrayList g8 = AbstractC0882q.g(rVar);
        I.L l10 = this.f12587a;
        I.J j10 = l10.f6750f;
        List list2 = (List) CollectionsKt.P(1, g8);
        L l11 = list2 != null ? (L) CollectionsKt.L(list2) : null;
        List list3 = (List) CollectionsKt.P(2, g8);
        j10.a(l11, list3 != null ? (L) CollectionsKt.L(list3) : null, AbstractC4632d.b(0, i10, 7));
        List list4 = (List) CollectionsKt.L(g8);
        if (list4 == null) {
            list4 = CollectionsKt.emptyList();
        }
        int F5 = rVar.F(l10.f6747c);
        int size = list4.size();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i11 < size) {
            int I10 = ((L) list4.get(i11)).I(i10) + F5;
            int i15 = i11 + 1;
            if (i15 - i13 == Integer.MAX_VALUE || i15 == list4.size()) {
                i12 = Math.max(i12, (i14 + I10) - F5);
                i13 = i11;
                i14 = 0;
            } else {
                i14 += I10;
            }
            i11 = i15;
        }
        return i12;
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f12587a + ')';
    }
}
