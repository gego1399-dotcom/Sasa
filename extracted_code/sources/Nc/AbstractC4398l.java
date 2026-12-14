package nc;

import ac.HandlerC1144e;
import android.os.Handler;
import com.google.android.gms.common.internal.Preconditions;

/* renamed from: nc.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4398l {

    /* renamed from: d, reason: collision with root package name */
    public static volatile HandlerC1144e f52725d;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4409p0 f52726a;

    /* renamed from: b, reason: collision with root package name */
    public final Eb.h f52727b;

    /* renamed from: c, reason: collision with root package name */
    public volatile long f52728c;

    public AbstractC4398l(InterfaceC4409p0 interfaceC4409p0) {
        Preconditions.checkNotNull(interfaceC4409p0);
        this.f52726a = interfaceC4409p0;
        this.f52727b = new Eb.h(7, this, interfaceC4409p0, false);
    }

    public abstract void a();

    public final void b(long j10) {
        c();
        if (j10 >= 0) {
            InterfaceC4409p0 interfaceC4409p0 = this.f52726a;
            this.f52728c = interfaceC4409p0.e().currentTimeMillis();
            if (d().postDelayed(this.f52727b, j10)) {
                return;
            }
            interfaceC4409p0.b().f52428g.c(Long.valueOf(j10), "Failed to schedule delayed post. time");
        }
    }

    public final void c() {
        this.f52728c = 0L;
        d().removeCallbacks(this.f52727b);
    }

    public final Handler d() {
        HandlerC1144e handlerC1144e;
        if (f52725d != null) {
            return f52725d;
        }
        synchronized (AbstractC4398l.class) {
            try {
                if (f52725d == null) {
                    f52725d = new HandlerC1144e(this.f52726a.d().getMainLooper(), 3);
                }
                handlerC1144e = f52725d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handlerC1144e;
    }
}
