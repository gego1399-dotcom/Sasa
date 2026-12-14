package md;

/* renamed from: md.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4234j extends P4.y {
    public C4234j() {
        super(23);
    }

    @Override // P4.y
    public final C4231g U(AbstractC4242s abstractC4242s) {
        C4231g c4231g;
        C4231g c4231g2 = C4231g.f51836d;
        synchronized (abstractC4242s) {
            try {
                c4231g = abstractC4242s.f51857b;
                if (c4231g != c4231g2) {
                    abstractC4242s.f51857b = c4231g2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4231g;
    }

    @Override // P4.y
    public final r V(AbstractC4242s abstractC4242s) {
        r rVar;
        r rVar2 = r.f51849c;
        synchronized (abstractC4242s) {
            try {
                rVar = abstractC4242s.f51858c;
                if (rVar != rVar2) {
                    abstractC4242s.f51858c = rVar2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rVar;
    }

    @Override // P4.y
    public final boolean c(AbstractC4242s abstractC4242s, C4231g c4231g, C4231g c4231g2) {
        synchronized (abstractC4242s) {
            try {
                if (abstractC4242s.f51857b != c4231g) {
                    return false;
                }
                abstractC4242s.f51857b = c4231g2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // P4.y
    public final boolean d(AbstractC4242s abstractC4242s, Object obj, Object obj2) {
        synchronized (abstractC4242s) {
            try {
                if (abstractC4242s.f51856a != obj) {
                    return false;
                }
                abstractC4242s.f51856a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // P4.y
    public final boolean e(AbstractC4242s abstractC4242s, r rVar, r rVar2) {
        synchronized (abstractC4242s) {
            try {
                if (abstractC4242s.f51858c != rVar) {
                    return false;
                }
                abstractC4242s.f51858c = rVar2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // P4.y
    public final void y0(r rVar, r rVar2) {
        rVar.f51851b = rVar2;
    }

    @Override // P4.y
    public final void z0(r rVar, Thread thread) {
        rVar.f51850a = thread;
    }
}
