package hd;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class A0 extends S {

    /* renamed from: d, reason: collision with root package name */
    public final transient Object f46212d;

    public A0(Object obj) {
        obj.getClass();
        this.f46212d = obj;
    }

    @Override // hd.C, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f46212d.equals(obj);
    }

    @Override // hd.S, hd.C
    public final J f() {
        return J.H(this.f46212d);
    }

    @Override // hd.S, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f46212d.hashCode();
    }

    @Override // hd.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return AbstractC3588u.p(this.f46212d);
    }

    @Override // hd.C
    public final int n(int i10, Object[] objArr) {
        objArr[i10] = this.f46212d;
        return i10 + 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f46212d.toString() + ']';
    }

    @Override // hd.C
    public final boolean w() {
        return false;
    }

    @Override // hd.S, hd.C
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // hd.C
    /* renamed from: x */
    public final cc.i iterator() {
        return AbstractC3588u.p(this.f46212d);
    }
}
