package ed;

import tc.C4874j;

/* loaded from: classes3.dex */
public abstract class y implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final C4874j f44062a;

    public y() {
        this.f44062a = null;
    }

    public void a(Exception exc) {
        C4874j c4874j = this.f44062a;
        if (c4874j != null) {
            c4874j.c(exc);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e10) {
            a(e10);
        }
    }

    public y(C4874j c4874j) {
        this.f44062a = c4874j;
    }
}
