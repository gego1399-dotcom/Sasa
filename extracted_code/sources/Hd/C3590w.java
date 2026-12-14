package hd;

import java.util.Comparator;

/* renamed from: hd.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3590w extends AbstractC3592y {
    public static AbstractC3592y f(int i10) {
        return i10 < 0 ? AbstractC3592y.f46358b : i10 > 0 ? AbstractC3592y.f46359c : AbstractC3592y.f46357a;
    }

    @Override // hd.AbstractC3592y
    public final AbstractC3592y a(int i10, int i11) {
        return f(Integer.compare(i10, i11));
    }

    @Override // hd.AbstractC3592y
    public final AbstractC3592y b(Object obj, Object obj2, Comparator comparator) {
        return f(comparator.compare(obj, obj2));
    }

    @Override // hd.AbstractC3592y
    public final AbstractC3592y c(boolean z5, boolean z6) {
        return f(Boolean.compare(z5, z6));
    }

    @Override // hd.AbstractC3592y
    public final AbstractC3592y d(boolean z5, boolean z6) {
        return f(Boolean.compare(z6, z5));
    }

    @Override // hd.AbstractC3592y
    public final int e() {
        return 0;
    }
}
