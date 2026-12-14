package m0;

import G0.H;

/* renamed from: m0.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4192m extends AbstractC4190k {

    /* renamed from: d, reason: collision with root package name */
    public final H f51594d;

    public C4192m(H h6) {
        this.f51594d = h6;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f51592c;
        this.f51592c = i10 + 2;
        Object[] objArr = this.f51590a;
        return new C4180a(this.f51594d, objArr[i10], objArr[i10 + 1]);
    }
}
