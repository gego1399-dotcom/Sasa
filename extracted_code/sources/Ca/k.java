package Ca;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.concurrent.RejectedExecutionException;
import ya.o;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: e, reason: collision with root package name */
    public static final String f2679e;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f2681b;

    /* renamed from: c, reason: collision with root package name */
    public Timer f2682c;

    /* renamed from: d, reason: collision with root package name */
    public String f2683d = null;

    /* renamed from: a, reason: collision with root package name */
    public final Handler f2680a = new Handler(Looper.getMainLooper());

    static {
        String canonicalName = k.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        f2679e = canonicalName;
    }

    public k(Activity activity) {
        this.f2681b = new WeakReference(activity);
    }

    public final void a() {
        try {
            o.c().execute(new Aa.c(6, this, new j(0, this)));
        } catch (RejectedExecutionException e10) {
            Log.e(f2679e, "Error scheduling indexing job", e10);
        }
    }

    public final void b() {
        if (((Activity) this.f2681b.get()) == null) {
            return;
        }
        try {
            Timer timer = this.f2682c;
            if (timer != null) {
                timer.cancel();
            }
            this.f2682c = null;
        } catch (Exception e10) {
            Log.e(f2679e, "Error unscheduling indexing job", e10);
        }
    }
}
