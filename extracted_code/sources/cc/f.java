package cc;

import Rd.A0;

/* loaded from: classes3.dex */
public final class f extends g {

    /* renamed from: c, reason: collision with root package name */
    public final transient int f23675c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f23676d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f23677e;

    public f(g gVar, int i10, int i11) {
        this.f23677e = gVar;
        this.f23675c = i10;
        this.f23676d = i11;
    }

    @Override // cc.b
    public final Object[] f() {
        return this.f23677e.f();
    }

    @Override // java.util.List
    public final Object get(int i10) {
        A0.V(i10, this.f23676d);
        return this.f23677e.get(i10 + this.f23675c);
    }

    @Override // cc.b
    public final int n() {
        return this.f23677e.n() + this.f23675c;
    }

    @Override // cc.b
    public final int r() {
        return this.f23677e.n() + this.f23675c + this.f23676d;
    }

    @Override // cc.b
    public final boolean s() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23676d;
    }

    @Override // cc.g, java.util.List
    /* renamed from: x */
    public final g subList(int i10, int i11) {
        A0.X(i10, i11, this.f23676d);
        int i12 = this.f23675c;
        return this.f23677e.subList(i10 + i12, i11 + i12);
    }
}
