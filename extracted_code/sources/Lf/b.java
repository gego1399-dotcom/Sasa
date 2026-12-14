package Lf;

import Kf.i;
import Kf.l;
import com.google.android.gms.internal.auth.AbstractC2083t;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final l f9832a;

    public b(l lVar) {
        this.f9832a = lVar;
    }

    public static b a(Kf.b bVar) {
        l lVar = (l) bVar;
        if (i.NATIVE != lVar.f9221b.f9181b) {
            throw new IllegalStateException("Cannot create MediaEvents for JavaScript AdSession");
        }
        if (lVar.f9225f) {
            throw new IllegalStateException("AdSession is started");
        }
        AbstractC2083t.k(lVar);
        Vf.a aVar = lVar.f9224e;
        if (aVar.f17039c != null) {
            throw new IllegalStateException("MediaEvents already exists for AdSession");
        }
        b bVar2 = new b(lVar);
        aVar.f17039c = bVar2;
        return bVar2;
    }
}
