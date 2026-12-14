package dc;

import android.content.Context;
import android.os.Handler;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;

/* renamed from: dc.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2923n {

    /* renamed from: f, reason: collision with root package name */
    public static volatile HandlerC2887F f42180f;

    /* renamed from: a, reason: collision with root package name */
    public final C2907f f42181a;

    /* renamed from: b, reason: collision with root package name */
    public final Dc.f f42182b;

    /* renamed from: c, reason: collision with root package name */
    public volatile long f42183c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f42184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC2903d f42185e;

    public C2923n(AbstractC2903d abstractC2903d, C2907f c2907f, int i10) {
        this.f42184d = i10;
        this.f42185e = abstractC2903d;
        Preconditions.checkNotNull(c2907f);
        this.f42181a = c2907f;
        this.f42182b = new Dc.f(22, this);
    }

    public final Handler a() {
        HandlerC2887F handlerC2887F;
        if (f42180f != null) {
            return f42180f;
        }
        synchronized (C2923n.class) {
            try {
                if (f42180f == null) {
                    f42180f = new HandlerC2887F(((Context) this.f42181a.f42076a).getMainLooper());
                }
                handlerC2887F = f42180f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handlerC2887F;
    }

    public final void b(long j10) {
        this.f42183c = 0L;
        a().removeCallbacks(this.f42182b);
        if (j10 >= 0) {
            this.f42183c = ((Clock) this.f42181a.f42078c).currentTimeMillis();
            if (a().postDelayed(this.f42182b, j10)) {
                return;
            }
            C2944y c2944y = (C2944y) this.f42181a.f42080e;
            C2907f.a(c2944y);
            c2944y.X2(Long.valueOf(j10), "Failed to schedule delayed post. time");
        }
    }
}
