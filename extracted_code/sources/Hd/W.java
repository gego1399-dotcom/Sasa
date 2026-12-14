package hd;

import g0.AbstractC3328c;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class W extends cc.i {

    /* renamed from: b, reason: collision with root package name */
    public int f46250b;

    /* renamed from: c, reason: collision with root package name */
    public Object f46251c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46252d;

    /* renamed from: e, reason: collision with root package name */
    public final Iterator f46253e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f46254f;

    public W() {
        super(1);
        this.f46250b = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        P4.y.x(this.f46250b != 4);
        int d7 = AbstractC3328c.d(this.f46250b);
        if (d7 == 0) {
            return true;
        }
        if (d7 != 2) {
            this.f46250b = 4;
            switch (this.f46252d) {
                case 0:
                    do {
                        Iterator it = this.f46253e;
                        if (!it.hasNext()) {
                            this.f46250b = 3;
                            next = null;
                            break;
                        } else {
                            next = it.next();
                        }
                    } while (!((gd.h) this.f46254f).apply(next));
                default:
                    do {
                        Iterator it2 = this.f46253e;
                        if (!it2.hasNext()) {
                            this.f46250b = 3;
                            next = null;
                            break;
                        } else {
                            next = it2.next();
                        }
                    } while (!((w0) this.f46254f).f46353b.contains(next));
            }
            this.f46251c = next;
            if (this.f46250b != 3) {
                this.f46250b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f46250b = 2;
        Object obj = this.f46251c;
        this.f46251c = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public W(Iterator it, gd.h hVar) {
        this();
        this.f46252d = 0;
        this.f46253e = it;
        this.f46254f = hVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public W(w0 w0Var) {
        this();
        this.f46252d = 1;
        this.f46254f = w0Var;
        this.f46253e = w0Var.f46352a.iterator();
    }
}
