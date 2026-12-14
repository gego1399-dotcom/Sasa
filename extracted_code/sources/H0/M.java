package h0;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class M implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45740a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f45741b;

    /* renamed from: c, reason: collision with root package name */
    public final int f45742c;

    /* renamed from: d, reason: collision with root package name */
    public int f45743d;

    /* renamed from: e, reason: collision with root package name */
    public int f45744e;

    public M(x0 x0Var, int i10, int i11) {
        this.f45741b = x0Var;
        this.f45742c = i11;
        this.f45743d = i10;
        this.f45744e = x0Var.f45986h;
        if (x0Var.f45985g) {
            z0.f();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f45740a) {
            case 0:
                return this.f45743d < this.f45742c;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f45740a) {
            case 0:
                x0 x0Var = this.f45741b;
                int i10 = x0Var.f45986h;
                int i11 = this.f45744e;
                if (i10 != i11) {
                    z0.f();
                }
                int i12 = this.f45743d;
                this.f45743d = z0.a(i12, x0Var.f45979a) + i12;
                return new y0(x0Var, i12, i11);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f45740a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public M(x0 x0Var, int i10, N n, C3474b c3474b) {
        this.f45741b = x0Var;
        this.f45742c = i10;
        this.f45743d = x0Var.f45986h;
    }
}
