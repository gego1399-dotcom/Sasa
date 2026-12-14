package dc;

import R1.RunnableC0756f0;
import android.content.Context;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import mi.AbstractC4307q;

/* loaded from: classes3.dex */
public final class V0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f42015a;

    /* renamed from: b, reason: collision with root package name */
    public final C2914i0 f42016b;

    /* renamed from: c, reason: collision with root package name */
    public final Clock f42017c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f42018d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f42019e;

    public V0(Context context) {
        HashMap hashMap = new HashMap();
        C2914i0 c2914i0 = new C2914i0(context);
        Clock defaultClock = DefaultClock.getInstance();
        this.f42018d = new HashMap();
        this.f42015a = context.getApplicationContext();
        this.f42017c = defaultClock;
        this.f42016b = c2914i0;
        this.f42019e = hashMap;
    }

    public final void a(Z0 z02, List list, int i10, RunnableC2891J runnableC2891J, C2892K c2892k) {
        T0 t02;
        long lastModified;
        int i11 = i10;
        while (true) {
            if (i11 == 0) {
                AbstractC2931r0.c(2);
            }
            if (i11 < list.size()) {
                int intValue = ((Integer) list.get(i11)).intValue();
                if (intValue == 0) {
                    t02 = z02.f42033a;
                    X0 x02 = (X0) this.f42018d.get(t02.f42009a);
                    if (z02.f42033a.f42012d) {
                        break;
                    }
                    if (x02 != null) {
                        lastModified = x02.f42030a;
                    } else {
                        File z5 = this.f42016b.z(t02.f42009a);
                        lastModified = z5.exists() ? z5.lastModified() : 0L;
                    }
                    if (lastModified + 900000 < this.f42017c.currentTimeMillis()) {
                        break;
                    } else {
                        i11++;
                    }
                } else {
                    if (intValue == 1) {
                        T0 t03 = z02.f42033a;
                        AbstractC1704b.h(Rh.C.f(52, t03.f42009a), 2);
                        C2914i0 c2914i0 = this.f42016b;
                        ((ExecutorService) c2914i0.f42132d).execute(new Ac.d(c2914i0, t03.a(), new W0(this, 1, z02, list, i11, runnableC2891J, null), 11));
                        return;
                    }
                    if (intValue != 2) {
                        throw new UnsupportedOperationException(AbstractC4307q.e(36, i11, "Unknown fetching source: "));
                    }
                    T0 t04 = z02.f42033a;
                    AbstractC1704b.h(Rh.C.f(56, t04.f42009a), 2);
                    C2914i0 c2914i02 = this.f42016b;
                    ((ExecutorService) c2914i02.f42132d).execute(new RunnableC0756f0(c2914i02, t04.a(), t04.f42010b, new W0(this, 2, z02, list, i11, runnableC2891J, null), 4, false));
                    return;
                }
            } else {
                String valueOf = String.valueOf(z02.f42033a.f42009a);
                String concat = valueOf.length() != 0 ? "There is no valid resource for the container: ".concat(valueOf) : new String("There is no valid resource for the container: ");
                AbstractC2931r0.c(2);
                runnableC2891J.a(new C2898a1(new Status(16, concat, null, null), ((Integer) list.get(i11 - 1)).intValue(), null, null));
                return;
            }
        }
        HashMap hashMap = this.f42019e;
        T0 t05 = z02.f42033a;
        d1 d1Var = (d1) hashMap.get(t05 == null ? "" : t05.f42009a);
        if (d1Var == null) {
            d1Var = new d1();
            HashMap hashMap2 = this.f42019e;
            T0 t06 = z02.f42033a;
            hashMap2.put(t06 == null ? "" : t06.f42009a, d1Var);
        }
        d1 d1Var2 = d1Var;
        AbstractC1704b.h(Rh.C.f(43, t02.f42009a), 2);
        Context context = this.f42015a;
        W0 w02 = new W0(this, 0, z02, list, i11, runnableC2891J, c2892k);
        synchronized (d1Var2) {
            try {
                ScheduledFuture scheduledFuture = d1Var2.f42070b;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                d1Var2.f42070b = d1Var2.f42069a.schedule(new RunnableC0756f0(context, z02, w02), 0L, TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(String str, String str2, String str3, ArrayList arrayList, RunnableC2891J runnableC2891J, C2892K c2892k) {
        Preconditions.checkArgument(!arrayList.isEmpty());
        Z0 z02 = new Z0();
        C2904d0 b7 = C2904d0.b();
        T0 t02 = new T0(str, str2, str3, C2904d0.b().f42068c, b7.f42066a == 2 && str.equals(b7.f42067b));
        Preconditions.checkNotNull(t02);
        z02.f42033a = t02;
        a(z02, Collections.unmodifiableList(arrayList), 0, runnableC2891J, c2892k);
    }
}
