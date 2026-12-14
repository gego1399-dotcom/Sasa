package yl;

import java.util.Iterator;
import sl.InterfaceC4815a;
import xl.AbstractC5236d;

/* loaded from: classes4.dex */
public final class q implements Iterator, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC5236d f58623a;

    /* renamed from: b, reason: collision with root package name */
    public final C5354A f58624b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4815a f58625c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f58626d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f58627e;

    public q(AbstractC5236d abstractC5236d, C5354A c5354a, InterfaceC4815a interfaceC4815a) {
        this.f58623a = abstractC5236d;
        this.f58624b = c5354a;
        this.f58625c = interfaceC4815a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f58627e) {
            return false;
        }
        C5354A c5354a = this.f58624b;
        if (c5354a.w() == 9) {
            this.f58627e = true;
            c5354a.g((byte) 9);
            if (c5354a.w() == 10) {
                return false;
            }
            if (c5354a.w() != 8) {
                c5354a.p();
                return false;
            }
            AbstractC5355a.r(c5354a, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6);
            throw null;
        }
        if (c5354a.w() != 10 || this.f58627e) {
            return true;
        }
        String h6 = s.h((byte) 9);
        int i10 = c5354a.f58595a;
        int i11 = i10 - 1;
        C5357c c5357c = c5354a.f58565g;
        AbstractC5355a.r(c5354a, A.B.o("Expected ", h6, ", but had '", (i10 == c5357c.f58605b || i11 < 0) ? "EOF" : String.valueOf(c5357c.f58604a[i11]), "' instead"), i11, null, 4);
        throw null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        boolean z5 = this.f58626d;
        C5354A c5354a = this.f58624b;
        if (z5) {
            this.f58626d = false;
        } else {
            c5354a.h(',');
        }
        G g8 = G.f58587c;
        InterfaceC4815a interfaceC4815a = this.f58625c;
        return new B(this.f58623a, g8, c5354a, interfaceC4815a.getDescriptor(), null).A(interfaceC4815a);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
