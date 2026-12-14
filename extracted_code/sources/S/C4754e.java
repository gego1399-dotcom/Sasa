package s;

import java.util.Iterator;

/* renamed from: s.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4754e extends AbstractC4756g implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public C4753d f54707a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f54708b = true;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4757h f54709c;

    public C4754e(C4757h c4757h) {
        this.f54709c = c4757h;
    }

    @Override // s.AbstractC4756g
    public final void a(C4753d c4753d) {
        C4753d c4753d2 = this.f54707a;
        if (c4753d == c4753d2) {
            C4753d c4753d3 = c4753d2.f54706d;
            this.f54707a = c4753d3;
            this.f54708b = c4753d3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f54708b) {
            return this.f54709c.f54712a != null;
        }
        C4753d c4753d = this.f54707a;
        return (c4753d == null || c4753d.f54705c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f54708b) {
            this.f54708b = false;
            this.f54707a = this.f54709c.f54712a;
        } else {
            C4753d c4753d = this.f54707a;
            this.f54707a = c4753d != null ? c4753d.f54705c : null;
        }
        return this.f54707a;
    }
}
