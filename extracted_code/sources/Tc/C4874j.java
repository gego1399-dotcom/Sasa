package tc;

import com.google.android.gms.common.internal.Preconditions;
import nc.J0;

/* renamed from: tc.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4874j {

    /* renamed from: a, reason: collision with root package name */
    public final C4881q f55147a = new C4881q();

    public C4874j() {
    }

    public final void a(Exception exc) {
        this.f55147a.r(exc);
    }

    public final void b(Object obj) {
        this.f55147a.p(obj);
    }

    public final boolean c(Exception exc) {
        C4881q c4881q = this.f55147a;
        c4881q.getClass();
        Preconditions.checkNotNull(exc, "Exception must not be null");
        synchronized (c4881q.f55167a) {
            try {
                if (c4881q.f55169c) {
                    return false;
                }
                c4881q.f55169c = true;
                c4881q.f55172f = exc;
                c4881q.f55168b.g(c4881q);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(Object obj) {
        this.f55147a.q(obj);
    }

    public C4874j(AbstractC4865a abstractC4865a) {
        abstractC4865a.a(new J0(11, this));
    }
}
