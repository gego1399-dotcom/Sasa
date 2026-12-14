package j0;

import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import y.C5248F;
import y.C5252J;
import y.P;

/* renamed from: j0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3900a {

    /* renamed from: a, reason: collision with root package name */
    public final C5252J f49725a;

    public /* synthetic */ C3900a(C5252J c5252j) {
        this.f49725a = c5252j;
    }

    public static final Object a(C5252J c5252j) {
        Object g8 = c5252j.g(null);
        if (g8 == null) {
            return null;
        }
        if (!(g8 instanceof C5248F)) {
            c5252j.k(null);
            return g8;
        }
        C5248F c5248f = (C5248F) g8;
        if (c5248f.d()) {
            throw new NoSuchElementException("List is empty.");
        }
        int i10 = c5248f.f57894b - 1;
        Object b7 = c5248f.b(i10);
        c5248f.k(i10);
        Intrinsics.b(b7, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (c5248f.d()) {
            c5252j.k(null);
        }
        if (c5248f.f57894b == 1) {
            c5252j.m(null, c5248f.a());
        }
        return b7;
    }

    public static final C5248F b(C5252J c5252j) {
        if (c5252j.i()) {
            C5248F c5248f = P.f57896b;
            Intrinsics.b(c5248f, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
            return c5248f;
        }
        C5248F c5248f2 = new C5248F();
        Object[] objArr = c5252j.f57872c;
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
                            Object obj = objArr[(i10 << 3) + i12];
                            if (obj instanceof C5248F) {
                                C5248F c5248f3 = (C5248F) obj;
                                if (!c5248f3.d()) {
                                    int i13 = c5248f2.f57894b + c5248f3.f57894b;
                                    Object[] objArr2 = c5248f2.f57893a;
                                    if (objArr2.length < i13) {
                                        c5248f2.m(i13, objArr2);
                                    }
                                    ArraysKt.u(c5248f2.f57894b, 0, c5248f3.f57894b, c5248f3.f57893a, c5248f2.f57893a);
                                    c5248f2.f57894b += c5248f3.f57894b;
                                }
                            } else {
                                Intrinsics.b(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                                c5248f2.g(obj);
                            }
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
        return c5248f2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3900a) {
            return Intrinsics.areEqual(this.f49725a, ((C3900a) obj).f49725a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f49725a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.f49725a + ')';
    }
}
