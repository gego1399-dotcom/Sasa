package xj;

import i2.AbstractC3656c;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: xj.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5221e extends AbstractC3656c implements Iterator, Lj.a {
    @Override // java.util.Iterator
    public final Object next() {
        b();
        int i10 = this.f46659a;
        C5222f c5222f = (C5222f) this.f46662d;
        if (i10 >= c5222f.f57673f) {
            throw new NoSuchElementException();
        }
        this.f46659a = i10 + 1;
        this.f46660b = i10;
        Object obj = c5222f.f57668a[i10];
        c();
        return obj;
    }
}
