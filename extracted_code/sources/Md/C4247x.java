package md;

import java.util.Set;

/* renamed from: md.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4247x extends Ol.d {
    @Override // Ol.d
    public final void n(C c2, Set set) {
        synchronized (c2) {
            try {
                if (c2.f51866h == null) {
                    c2.f51866h = set;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ol.d
    public final int p(C c2) {
        int i10;
        synchronized (c2) {
            i10 = c2.f51867i - 1;
            c2.f51867i = i10;
        }
        return i10;
    }
}
