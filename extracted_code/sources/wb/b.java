package wb;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.recaptcha.internal.I7;
import dc.AbstractC2932s;
import dc.C2907f;
import dc.C2914i0;
import dc.C2944y;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class b extends C2914i0 {

    /* renamed from: h, reason: collision with root package name */
    public static ArrayList f56982h = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f56983e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f56984f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f56985g;

    public static b B(Context context) {
        Preconditions.checkNotNull(context);
        if (C2907f.f42075p == null) {
            synchronized (C2907f.class) {
                if (C2907f.f42075p == null) {
                    Clock defaultClock = DefaultClock.getInstance();
                    long elapsedRealtime = defaultClock.elapsedRealtime();
                    I7 i72 = new I7();
                    Preconditions.checkNotNull(context);
                    Context applicationContext = context.getApplicationContext();
                    Preconditions.checkNotNull(applicationContext, "Application context can't be null");
                    i72.f31782a = applicationContext;
                    i72.f31783b = applicationContext;
                    C2907f c2907f = new C2907f(i72);
                    C2907f.f42075p = c2907f;
                    synchronized (b.class) {
                        try {
                            ArrayList arrayList = f56982h;
                            if (arrayList != null) {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                f56982h = null;
                            }
                        } finally {
                        }
                    }
                    long elapsedRealtime2 = defaultClock.elapsedRealtime() - elapsedRealtime;
                    Long l10 = (Long) AbstractC2932s.f42232D.f17009a;
                    if (elapsedRealtime2 > l10.longValue()) {
                        C2944y c2944y = (C2944y) c2907f.f42080e;
                        C2907f.a(c2944y);
                        c2944y.R2("Slow initialization (ms)", Long.valueOf(elapsedRealtime2), l10);
                    }
                }
            }
        }
        return C2907f.f42075p.b();
    }
}
