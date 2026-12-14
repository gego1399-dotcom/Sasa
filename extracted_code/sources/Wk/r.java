package Wk;

import Qk.C0730k;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class r extends AbstractC1040a {

    /* renamed from: a, reason: collision with root package name */
    public final C0730k f18071a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18072b;

    public r(int i10, C0730k c0730k) {
        this.f18071a = c0730k;
        this.f18072b = i10;
    }

    @Override // Wk.AbstractC1040a
    public final int f() {
        return 1;
    }

    @Override // Wk.AbstractC1040a
    public final Object get(int i10) {
        if (i10 == this.f18072b) {
            return this.f18071a;
        }
        return null;
    }

    @Override // Wk.AbstractC1040a, java.lang.Iterable
    public final Iterator iterator() {
        return new Zk.m(2, this);
    }

    @Override // Wk.AbstractC1040a
    public final void n(int i10, C0730k c0730k) {
        throw new IllegalStateException();
    }
}
