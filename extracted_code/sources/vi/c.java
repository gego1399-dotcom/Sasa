package Vi;

import Wi.f;
import aj.EnumC1156b;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class c extends f {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f17052a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f17053b;

    public c(Handler handler) {
        this.f17052a = handler;
    }

    @Override // Xi.b
    public final boolean a() {
        return this.f17053b;
    }

    @Override // Wi.f
    public final Xi.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        EnumC1156b enumC1156b = EnumC1156b.f19996a;
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        if (this.f17053b) {
            return enumC1156b;
        }
        Handler handler = this.f17052a;
        d dVar = new d(handler, runnable);
        Message obtain = Message.obtain(handler, dVar);
        obtain.obj = this;
        obtain.setAsynchronous(true);
        this.f17052a.sendMessageDelayed(obtain, timeUnit.toMillis(j10));
        if (!this.f17053b) {
            return dVar;
        }
        this.f17052a.removeCallbacks(dVar);
        return enumC1156b;
    }

    @Override // Xi.b
    public final void dispose() {
        this.f17053b = true;
        this.f17052a.removeCallbacksAndMessages(this);
    }
}
