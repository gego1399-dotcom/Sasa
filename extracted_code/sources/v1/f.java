package v1;

import Rd.A0;

/* loaded from: classes3.dex */
public final class f extends A0 {
    @Override // Rd.A0
    public final void M(g gVar, g gVar2) {
        gVar.f56591b = gVar2;
    }

    @Override // Rd.A0
    public final void N(g gVar, Thread thread) {
        gVar.f56590a = thread;
    }

    @Override // Rd.A0
    public final boolean d(h hVar, d dVar, d dVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f56597b != dVar) {
                    return false;
                }
                hVar.f56597b = dVar2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Rd.A0
    public final boolean e(h hVar, Object obj, Object obj2) {
        synchronized (hVar) {
            try {
                if (hVar.f56596a != obj) {
                    return false;
                }
                hVar.f56596a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Rd.A0
    public final boolean f(h hVar, g gVar, g gVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f56598c != gVar) {
                    return false;
                }
                hVar.f56598c = gVar2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
