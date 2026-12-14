package dc;

import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.messaging.C2637g;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
public final class W0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f42020a;

    /* renamed from: b, reason: collision with root package name */
    public final Z0 f42021b;

    /* renamed from: c, reason: collision with root package name */
    public final Y0 f42022c;

    /* renamed from: d, reason: collision with root package name */
    public final Clock f42023d;

    /* renamed from: e, reason: collision with root package name */
    public final C2892K f42024e;

    /* renamed from: f, reason: collision with root package name */
    public final RunnableC2891J f42025f;

    /* renamed from: g, reason: collision with root package name */
    public final List f42026g;

    /* renamed from: h, reason: collision with root package name */
    public final int f42027h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ V0 f42028i;

    public W0(V0 v02, int i10, Z0 z02, List list, int i11, RunnableC2891J runnableC2891J, C2892K c2892k) {
        Y0 y02 = AbstractC2931r0.f42224c;
        this.f42028i = v02;
        Clock defaultClock = DefaultClock.getInstance();
        this.f42021b = (Z0) Preconditions.checkNotNull(z02);
        Preconditions.checkNotNull(z02.f42033a);
        this.f42020a = i10;
        this.f42022c = (Y0) Preconditions.checkNotNull(y02);
        this.f42023d = (Clock) Preconditions.checkNotNull(defaultClock);
        this.f42024e = c2892k;
        this.f42025f = runnableC2891J;
        this.f42026g = list;
        this.f42027h = i11;
    }

    public final void a(C2898a1 c2898a1) {
        Status status = c2898a1.f42048a;
        b1 b1Var = c2898a1.f42050c;
        Status status2 = Status.RESULT_SUCCESS;
        V0 v02 = this.f42028i;
        if (status == status2) {
            String a2 = c2898a1.a();
            if (a2.length() != 0) {
                "Container resource successfully loaded from ".concat(a2);
            }
            AbstractC2931r0.c(2);
            if (c2898a1.f42049b == 0) {
                T0 t02 = (T0) b1Var.f42059c;
                byte[] bArr = (byte[]) b1Var.f42058b;
                if (!t02.f42012d) {
                    Clock clock = v02.f42017c;
                    String str = t02.f42009a;
                    HashMap hashMap = v02.f42018d;
                    if (hashMap.containsKey(str)) {
                        ((X0) hashMap.get(str)).f42030a = clock.currentTimeMillis();
                    } else {
                        long currentTimeMillis = clock.currentTimeMillis();
                        X0 x02 = new X0();
                        x02.f42030a = currentTimeMillis;
                        hashMap.put(str, x02);
                    }
                    if (bArr != null && bArr.length > 0) {
                        C2914i0 c2914i0 = v02.f42016b;
                        ((ExecutorService) c2914i0.f42132d).execute(new Ac.d(c2914i0, ((T0) b1Var.f42059c).a(), bArr, 12));
                    }
                }
            }
            this.f42025f.a(c2898a1);
            return;
        }
        String a10 = c2898a1.a();
        new StringBuilder((status.f() ? "SUCCESS" : "FAILURE").length() + a10.length() + 54);
        AbstractC2931r0.c(2);
        if (status.f()) {
            String a11 = c2898a1.a();
            if (a11.length() != 0) {
                "Response source: ".concat(a11);
            }
            AbstractC2931r0.c(2);
            int length = ((byte[]) b1Var.f42058b).length;
            AbstractC2931r0.c(2);
        }
        v02.a(this.f42021b, this.f42026g, this.f42027h + 1, this.f42025f, this.f42024e);
    }

    public final void b(int i10, int i11) {
        C2892K c2892k = this.f42024e;
        if (c2892k != null && i11 == 0 && i10 == 3) {
            SharedPreferences b7 = c2892k.b();
            long j10 = b7.getLong("FORBIDDEN_COUNT", 0L);
            long j11 = b7.getLong("SUCCESSFUL_COUNT", 0L);
            SharedPreferences.Editor edit = b7.edit();
            long min = j10 == 0 ? 3L : Math.min(10L, j10 + 1);
            long max = Math.max(0L, Math.min(j11, 10 - min));
            edit.putLong("FORBIDDEN_COUNT", min);
            edit.putLong("SUCCESSFUL_COUNT", max);
            edit.apply();
        }
        new StringBuilder((i10 != 0 ? i10 != 1 ? i10 != 2 ? "Unknown reason" : "Server error" : "IOError" : "Resource not available").length() + Rh.C.f(61, this.f42021b.f42033a.f42009a));
        AbstractC2931r0.c(2);
        a(new C2898a1(Status.RESULT_INTERNAL_ERROR, i11, null, null));
    }

    public final void c(byte[] bArr) {
        C2898a1 c2898a1;
        C2898a1 c2898a12;
        try {
            c2898a1 = this.f42022c.a(bArr);
        } catch (U0 unused) {
            AbstractC2931r0.c(4);
            c2898a1 = null;
        }
        int i10 = this.f42020a;
        C2892K c2892k = this.f42024e;
        if (c2892k != null && i10 == 0) {
            SharedPreferences b7 = c2892k.b();
            long j10 = b7.getLong("SUCCESSFUL_COUNT", 0L);
            long j11 = b7.getLong("FORBIDDEN_COUNT", 0L);
            long min = Math.min(10L, j10 + 1);
            long max = Math.max(0L, Math.min(j11, 10 - min));
            SharedPreferences.Editor edit = b7.edit();
            edit.putLong("SUCCESSFUL_COUNT", min);
            edit.putLong("FORBIDDEN_COUNT", max);
            edit.apply();
        }
        if (c2898a1 != null) {
            Status status = c2898a1.f42048a;
            Status status2 = Status.RESULT_SUCCESS;
            if (status == status2) {
                c2898a12 = new C2898a1(status2, i10, new b1(this.f42021b.f42033a, bArr, (C2637g) c2898a1.f42050c.f42060d, this.f42023d.currentTimeMillis()), c2898a1.f42051d);
                a(c2898a12);
            }
        }
        c2898a12 = new C2898a1(Status.RESULT_INTERNAL_ERROR, i10, null, null);
        a(c2898a12);
    }
}
