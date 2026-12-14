package m0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: m0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4182c implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC4190k[] f51572a;

    /* renamed from: b, reason: collision with root package name */
    public int f51573b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f51574c = true;

    public AbstractC4182c(C4189j c4189j, AbstractC4190k[] abstractC4190kArr) {
        this.f51572a = abstractC4190kArr;
        abstractC4190kArr[0].a(Integer.bitCount(c4189j.f51586a) * 2, 0, c4189j.f51589d);
        this.f51573b = 0;
        a();
    }

    public final void a() {
        int i10 = this.f51573b;
        AbstractC4190k[] abstractC4190kArr = this.f51572a;
        AbstractC4190k abstractC4190k = abstractC4190kArr[i10];
        if (abstractC4190k.f51592c < abstractC4190k.f51591b) {
            return;
        }
        while (-1 < i10) {
            int b7 = b(i10);
            if (b7 == -1) {
                AbstractC4190k abstractC4190k2 = abstractC4190kArr[i10];
                int i11 = abstractC4190k2.f51592c;
                Object[] objArr = abstractC4190k2.f51590a;
                if (i11 < objArr.length) {
                    int length = objArr.length;
                    abstractC4190k2.f51592c = i11 + 1;
                    b7 = b(i10);
                }
            }
            if (b7 != -1) {
                this.f51573b = b7;
                return;
            }
            if (i10 > 0) {
                AbstractC4190k abstractC4190k3 = abstractC4190kArr[i10 - 1];
                int i12 = abstractC4190k3.f51592c;
                int length2 = abstractC4190k3.f51590a.length;
                abstractC4190k3.f51592c = i12 + 1;
            }
            abstractC4190kArr[i10].a(0, 0, C4189j.f51585e.f51589d);
            i10--;
        }
        this.f51574c = false;
    }

    public final int b(int i10) {
        AbstractC4190k[] abstractC4190kArr = this.f51572a;
        AbstractC4190k abstractC4190k = abstractC4190kArr[i10];
        int i11 = abstractC4190k.f51592c;
        if (i11 < abstractC4190k.f51591b) {
            return i10;
        }
        Object[] objArr = abstractC4190k.f51590a;
        if (i11 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i11];
        Intrinsics.b(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        C4189j c4189j = (C4189j) obj;
        if (i10 == 6) {
            AbstractC4190k abstractC4190k2 = abstractC4190kArr[i10 + 1];
            Object[] objArr2 = c4189j.f51589d;
            abstractC4190k2.a(objArr2.length, 0, objArr2);
        } else {
            abstractC4190kArr[i10 + 1].a(Integer.bitCount(c4189j.f51586a) * 2, 0, c4189j.f51589d);
        }
        return b(i10 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f51574c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f51574c) {
            throw new NoSuchElementException();
        }
        Object next = this.f51572a[this.f51573b].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
