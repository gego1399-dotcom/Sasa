package ed;

/* loaded from: classes3.dex */
public final class g extends h {

    /* renamed from: c, reason: collision with root package name */
    public final transient int f44041c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f44042d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f44043e;

    public g(h hVar, int i10, int i11) {
        this.f44043e = hVar;
        this.f44041c = i10;
        this.f44042d = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        K0.c.g(i10, this.f44042d);
        return this.f44043e.get(i10 + this.f44041c);
    }

    @Override // ed.AbstractC3202e
    public final int n() {
        return this.f44043e.r() + this.f44041c + this.f44042d;
    }

    @Override // ed.AbstractC3202e
    public final int r() {
        return this.f44043e.r() + this.f44041c;
    }

    @Override // ed.AbstractC3202e
    public final Object[] s() {
        return this.f44043e.s();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f44042d;
    }

    @Override // ed.h, java.util.List
    /* renamed from: t */
    public final h subList(int i10, int i11) {
        K0.c.r(i10, i11, this.f44042d);
        int i12 = this.f44041c;
        return this.f44043e.subList(i10 + i12, i11 + i12);
    }
}
