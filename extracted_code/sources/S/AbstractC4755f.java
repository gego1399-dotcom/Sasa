package s;

import java.util.Iterator;

/* renamed from: s.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4755f extends AbstractC4756g implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public C4753d f54710a;

    /* renamed from: b, reason: collision with root package name */
    public C4753d f54711b;

    public AbstractC4755f(C4753d c4753d, C4753d c4753d2) {
        this.f54710a = c4753d2;
        this.f54711b = c4753d;
    }

    @Override // s.AbstractC4756g
    public final void a(C4753d c4753d) {
        C4753d c4753d2 = null;
        if (this.f54710a == c4753d && c4753d == this.f54711b) {
            this.f54711b = null;
            this.f54710a = null;
        }
        C4753d c4753d3 = this.f54710a;
        if (c4753d3 == c4753d) {
            this.f54710a = b(c4753d3);
        }
        C4753d c4753d4 = this.f54711b;
        if (c4753d4 == c4753d) {
            C4753d c4753d5 = this.f54710a;
            if (c4753d4 != c4753d5 && c4753d5 != null) {
                c4753d2 = c(c4753d4);
            }
            this.f54711b = c4753d2;
        }
    }

    public abstract C4753d b(C4753d c4753d);

    public abstract C4753d c(C4753d c4753d);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f54711b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C4753d c4753d = this.f54711b;
        C4753d c4753d2 = this.f54710a;
        this.f54711b = (c4753d == c4753d2 || c4753d2 == null) ? null : c(c4753d);
        return c4753d;
    }
}
