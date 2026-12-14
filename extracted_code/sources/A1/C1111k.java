package a1;

import T0.AbstractC0939y0;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import y.C5252J;
import y.C5265h;
import y.C5279w;
import y.S;

/* renamed from: a1.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1111k implements InterfaceC1098A, Iterable, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final C5252J f19655a;

    /* renamed from: b, reason: collision with root package name */
    public C5279w f19656b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f19657c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f19658d;

    public C1111k() {
        long[] jArr = S.f57898a;
        this.f19655a = new C5252J();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1111k)) {
            return false;
        }
        C1111k c1111k = (C1111k) obj;
        return Intrinsics.areEqual(this.f19655a, c1111k.f19655a) && this.f19657c == c1111k.f19657c && this.f19658d == c1111k.f19658d;
    }

    public final C1111k f() {
        C1111k c1111k = new C1111k();
        c1111k.f19657c = this.f19657c;
        c1111k.f19658d = this.f19658d;
        C5252J c5252j = c1111k.f19655a;
        c5252j.getClass();
        C5252J from = this.f19655a;
        Intrinsics.d(from, "from");
        Object[] objArr = from.f57871b;
        Object[] objArr2 = from.f57872c;
        long[] jArr = from.f57870a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            c5252j.m(objArr[i13], objArr2[i13]);
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        return c1111k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19658d) + A.B.h(this.f19655a.hashCode() * 31, 31, this.f19657c);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C5279w c5279w = this.f19656b;
        if (c5279w == null) {
            C5252J c5252j = this.f19655a;
            c5252j.getClass();
            C5279w c5279w2 = new C5279w(c5252j);
            this.f19656b = c5279w2;
            c5279w = c5279w2;
        }
        return ((C5265h) c5279w.entrySet()).iterator();
    }

    public final Object n(z zVar) {
        Object g8 = this.f19655a.g(zVar);
        if (g8 != null) {
            return g8;
        }
        throw new IllegalStateException("Key not present: " + zVar + " - consider getOrElse or getOrNull");
    }

    public final void r(C1111k c1111k) {
        C5252J c5252j = c1111k.f19655a;
        Object[] objArr = c5252j.f57871b;
        Object[] objArr2 = c5252j.f57872c;
        long[] jArr = c5252j.f57870a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        Object obj2 = objArr2[i13];
                        z zVar = (z) obj;
                        C5252J c5252j2 = this.f19655a;
                        Object g8 = c5252j2.g(zVar);
                        Intrinsics.b(zVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                        Object invoke = zVar.f19740b.invoke(g8, obj2);
                        if (invoke != null) {
                            c5252j2.m(zVar, invoke);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void s(z zVar, Object obj) {
        boolean z5 = obj instanceof C1101a;
        C5252J c5252j = this.f19655a;
        if (z5 && c5252j.c(zVar)) {
            Object g8 = c5252j.g(zVar);
            Intrinsics.b(g8, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
            C1101a c1101a = (C1101a) g8;
            C1101a c1101a2 = (C1101a) obj;
            String str = c1101a2.f19614a;
            if (str == null) {
                str = c1101a.f19614a;
            }
            kotlin.e eVar = c1101a2.f19615b;
            if (eVar == null) {
                eVar = c1101a.f19615b;
            }
            c5252j.m(zVar, new C1101a(str, eVar));
        } else {
            c5252j.m(zVar, obj);
        }
        zVar.getClass();
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f19657c) {
            sb2.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f19658d) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ", ";
        }
        C5252J c5252j = this.f19655a;
        Object[] objArr = c5252j.f57871b;
        Object[] objArr2 = c5252j.f57872c;
        long[] jArr = c5252j.f57870a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            sb2.append(str);
                            sb2.append(((z) obj).f19739a);
                            sb2.append(" : ");
                            sb2.append(obj2);
                            str = ", ";
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        return AbstractC0939y0.n(this) + "{ " + ((Object) sb2) + " }";
    }
}
