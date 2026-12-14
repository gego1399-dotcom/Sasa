package hd;

import java.util.Objects;

/* loaded from: classes.dex */
public final class p0 extends J {

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f46316c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f46317d;

    /* renamed from: e, reason: collision with root package name */
    public final transient int f46318e;

    public p0(int i10, int i11, Object[] objArr) {
        this.f46316c = objArr;
        this.f46317d = i10;
        this.f46318e = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        P4.y.n(i10, this.f46318e);
        Object obj = this.f46316c[(i10 * 2) + this.f46317d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46318e;
    }

    @Override // hd.C
    public final boolean w() {
        return true;
    }

    @Override // hd.J, hd.C
    public Object writeReplace() {
        return super.writeReplace();
    }
}
