package Eb;

import P4.y;
import android.content.Context;
import android.os.HandlerThread;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import tc.C4881q;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static n f4198e;

    /* renamed from: a, reason: collision with root package name */
    public int f4199a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4200b;

    /* renamed from: c, reason: collision with root package name */
    public Object f4201c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4202d;

    public n(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f4202d = new k(this);
        this.f4199a = 1;
        this.f4201c = scheduledExecutorService;
        this.f4200b = context.getApplicationContext();
    }

    public static synchronized n b(Context context) {
        n nVar;
        synchronized (n.class) {
            try {
                if (f4198e == null) {
                    f4198e = new n(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new NamedThreadFactory("MessengerIpcClient"))));
                }
                nVar = f4198e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nVar;
    }

    public void a() {
        HandlerThread handlerThread;
        synchronized (this.f4200b) {
            try {
                y.x(this.f4199a > 0);
                int i10 = this.f4199a - 1;
                this.f4199a = i10;
                if (i10 == 0 && (handlerThread = (HandlerThread) this.f4202d) != null) {
                    handlerThread.quit();
                    this.f4202d = null;
                    this.f4201c = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized C4881q c(l lVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Queueing ".concat(lVar.toString());
            }
            if (!((k) this.f4202d).d(lVar)) {
                k kVar = new k(this);
                this.f4202d = kVar;
                kVar.d(lVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return lVar.f4194b.f55147a;
    }

    public n() {
        this.f4200b = new Object();
        this.f4201c = null;
        this.f4202d = null;
        this.f4199a = 0;
    }
}
