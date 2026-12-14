package zf;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Af.d f59181a = new Af.d();

    public final Af.d a() {
        return this.f59181a;
    }

    public final void b(Exception exc) {
        Af.d dVar = this.f59181a;
        synchronized (dVar.f818a) {
            try {
                if (!dVar.f819b) {
                    dVar.f819b = true;
                    dVar.f821d = exc;
                    dVar.f818a.notifyAll();
                    dVar.e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(Object obj) {
        Af.d dVar = this.f59181a;
        synchronized (dVar.f818a) {
            try {
                if (!dVar.f819b) {
                    dVar.f819b = true;
                    dVar.f820c = obj;
                    dVar.f818a.notifyAll();
                    dVar.e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
