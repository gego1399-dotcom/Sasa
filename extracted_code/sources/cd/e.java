package cd;

import tc.C4874j;

/* loaded from: classes3.dex */
public abstract class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final C4874j f23695a;

    public e() {
        this.f23695a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e10) {
            C4874j c4874j = this.f23695a;
            if (c4874j != null) {
                c4874j.c(e10);
            }
        }
    }

    public e(C4874j c4874j) {
        this.f23695a = c4874j;
    }
}
