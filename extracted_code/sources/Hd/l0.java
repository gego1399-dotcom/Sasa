package hd;

import java.util.Objects;

/* loaded from: classes.dex */
public final class l0 extends J {

    /* renamed from: e, reason: collision with root package name */
    public static final l0 f46302e = new l0(0, new Object[0]);

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f46303c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f46304d;

    public l0(int i10, Object[] objArr) {
        this.f46303c = objArr;
        this.f46304d = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        P4.y.n(i10, this.f46304d);
        Object obj = this.f46303c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // hd.J, hd.C
    public final int n(int i10, Object[] objArr) {
        Object[] objArr2 = this.f46303c;
        int i11 = this.f46304d;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // hd.C
    public final Object[] r() {
        return this.f46303c;
    }

    @Override // hd.C
    public final int s() {
        return this.f46304d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46304d;
    }

    @Override // hd.C
    public final int t() {
        return 0;
    }

    @Override // hd.C
    public final boolean w() {
        return false;
    }

    @Override // hd.J, hd.C
    public Object writeReplace() {
        return super.writeReplace();
    }
}
