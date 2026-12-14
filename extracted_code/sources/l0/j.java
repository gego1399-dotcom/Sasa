package l0;

import Ol.l;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class j extends AbstractC4120a {

    /* renamed from: c, reason: collision with root package name */
    public int f51183c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f51184d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f51185e;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public j(Object[] objArr, int i10, int i11, int i12) {
        super(i10, i11);
        this.f51183c = i12;
        Object[] objArr2 = new Object[i12];
        this.f51184d = objArr2;
        ?? r5 = i10 == i11 ? 1 : 0;
        this.f51185e = r5;
        objArr2[0] = objArr;
        b(i10 - r5, 1);
    }

    public final Object a() {
        int i10 = this.f51157a & 31;
        Object obj = this.f51184d[this.f51183c - 1];
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i10];
    }

    public final void b(int i10, int i11) {
        int i12 = (this.f51183c - i11) * 5;
        while (i11 < this.f51183c) {
            Object[] objArr = this.f51184d;
            Object obj = objArr[i11 - 1];
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i11] = ((Object[]) obj)[l.O(i10, i12)];
            i12 -= 5;
            i11++;
        }
    }

    public final void c(int i10) {
        int i11 = 0;
        while (l.O(this.f51157a, i11) == i10) {
            i11 += 5;
        }
        if (i11 > 0) {
            b(this.f51157a, ((this.f51183c - 1) - (i11 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object a2 = a();
        int i10 = this.f51157a + 1;
        this.f51157a = i10;
        if (i10 == this.f51158b) {
            this.f51185e = true;
            return a2;
        }
        c(0);
        return a2;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f51157a--;
        if (this.f51185e) {
            this.f51185e = false;
            return a();
        }
        c(31);
        return a();
    }
}
