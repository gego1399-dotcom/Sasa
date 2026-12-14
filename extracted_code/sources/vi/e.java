package Vi;

import Wi.f;
import Wi.g;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class e extends g {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f17057a;

    public e(Handler handler) {
        this.f17057a = handler;
    }

    @Override // Wi.g
    public final f a() {
        return new c(this.f17057a);
    }

    @Override // Wi.g
    public final Xi.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        Handler handler = this.f17057a;
        d dVar = new d(handler, runnable);
        Message obtain = Message.obtain(handler, dVar);
        obtain.setAsynchronous(true);
        handler.sendMessageDelayed(obtain, timeUnit.toMillis(j10));
        return dVar;
    }
}
