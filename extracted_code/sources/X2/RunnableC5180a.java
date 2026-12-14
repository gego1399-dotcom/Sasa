package x2;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.internal.b;
import java.util.concurrent.atomic.AtomicBoolean;
import oj.RunnableC4532c;
import wb.j;

/* renamed from: x2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC5180a implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public static Handler f57375f;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f57380e;

    /* renamed from: b, reason: collision with root package name */
    public volatile int f57377b = 1;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f57378c = new AtomicBoolean();

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f57379d = new AtomicBoolean();

    /* renamed from: a, reason: collision with root package name */
    public final j f57376a = new j(this, new A6.a(6, this));

    public RunnableC5180a(b bVar) {
        this.f57380e = bVar;
    }

    public final void a(Object obj) {
        Handler handler;
        synchronized (RunnableC5180a.class) {
            try {
                if (f57375f == null) {
                    f57375f = new Handler(Looper.getMainLooper());
                }
                handler = f57375f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        handler.post(new RunnableC4532c(11, this, obj));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f57380e.b();
    }
}
