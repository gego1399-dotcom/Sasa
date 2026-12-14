package yl;

import java.util.Iterator;
import sl.InterfaceC4815a;
import xl.AbstractC5236d;

/* loaded from: classes4.dex */
public final class r implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC5236d f58628a;

    /* renamed from: b, reason: collision with root package name */
    public final C5354A f58629b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4815a f58630c;

    public r(AbstractC5236d abstractC5236d, C5354A c5354a, InterfaceC4815a interfaceC4815a) {
        this.f58628a = abstractC5236d;
        this.f58629b = c5354a;
        this.f58630c = interfaceC4815a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f58629b.w() != 10;
    }

    @Override // java.util.Iterator
    public final Object next() {
        G g8 = G.f58587c;
        InterfaceC4815a interfaceC4815a = this.f58630c;
        return new B(this.f58628a, g8, this.f58629b, interfaceC4815a.getDescriptor(), null).A(interfaceC4815a);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
