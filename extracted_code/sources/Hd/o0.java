package hd;

/* loaded from: classes.dex */
public final class o0 extends S {

    /* renamed from: d, reason: collision with root package name */
    public final transient N f46312d;

    /* renamed from: e, reason: collision with root package name */
    public final transient p0 f46313e;

    public o0(N n, p0 p0Var) {
        this.f46312d = n;
        this.f46313e = p0Var;
    }

    @Override // hd.C, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f46312d.get(obj) != null;
    }

    @Override // hd.S, hd.C
    public final J f() {
        return this.f46313e;
    }

    @Override // hd.C
    public final int n(int i10, Object[] objArr) {
        return this.f46313e.n(i10, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((q0) this.f46312d).f46324f;
    }

    @Override // hd.C
    public final boolean w() {
        return true;
    }

    @Override // hd.S, hd.C
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // hd.C
    /* renamed from: x */
    public final cc.i iterator() {
        return this.f46313e.listIterator(0);
    }
}
