package be;

import A.B;
import C2.C0216i;
import dc.C2914i0;
import java.io.IOException;
import java.net.URI;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import me.C4252c;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: k, reason: collision with root package name */
    public static long f23083k;

    /* renamed from: a, reason: collision with root package name */
    public V2.r f23084a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f23085b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f23086c = false;

    /* renamed from: d, reason: collision with root package name */
    public long f23087d = 0;

    /* renamed from: e, reason: collision with root package name */
    public ce.b f23088e;

    /* renamed from: f, reason: collision with root package name */
    public final C0216i f23089f;

    /* renamed from: g, reason: collision with root package name */
    public ScheduledFuture f23090g;

    /* renamed from: h, reason: collision with root package name */
    public ScheduledFuture f23091h;

    /* renamed from: i, reason: collision with root package name */
    public final ScheduledExecutorService f23092i;

    /* renamed from: j, reason: collision with root package name */
    public final C2914i0 f23093j;

    public x(C1519a c1519a, R6.p pVar, String str, String str2, C0216i c0216i, String str3) {
        this.f23092i = c1519a.f22990a;
        this.f23089f = c0216i;
        long j10 = f23083k;
        f23083k = 1 + j10;
        this.f23093j = new C2914i0(10, c1519a.f22993d, B.k(j10, "ws_"), "WebSocket");
        str = str == null ? (String) pVar.f13781c : str;
        boolean z5 = pVar.f13780b;
        String str4 = (String) pVar.f13782d;
        String str5 = (z5 ? "wss" : "ws") + "://" + str + "/.ws?ns=" + str4 + "&v=5";
        URI create = URI.create(str3 != null ? j0.f.i(str5, "&ls=", str3) : str5);
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", c1519a.f22995f);
        hashMap.put("X-Firebase-GMPID", c1519a.f22996g);
        hashMap.put("X-Firebase-AppCheck", str2);
        this.f23084a = new V2.r(this, new C4252c(c1519a, create, hashMap));
    }

    public static void a(x xVar) {
        C2914i0 c2914i0 = xVar.f23093j;
        if (!xVar.f23086c) {
            if (c2914i0.p()) {
                c2914i0.i("closing itself", null, new Object[0]);
            }
            xVar.f();
        }
        xVar.f23084a = null;
        ScheduledFuture scheduledFuture = xVar.f23090g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    public final void b(String str) {
        C2914i0 c2914i0 = this.f23093j;
        ce.b bVar = this.f23088e;
        if (bVar.f23729g) {
            throw new IllegalStateException("Trying to add string after reading");
        }
        if (str.length() > 0) {
            bVar.f23723a.add(str);
        }
        long j10 = this.f23087d - 1;
        this.f23087d = j10;
        if (j10 == 0) {
            try {
                ce.b bVar2 = this.f23088e;
                if (bVar2.f23729g) {
                    throw new IllegalStateException("Trying to freeze frozen StringListReader");
                }
                bVar2.f23729g = true;
                HashMap H4 = kc.d.H(bVar2.toString());
                this.f23088e = null;
                if (c2914i0.p()) {
                    c2914i0.i("handleIncomingFrame complete frame: " + H4, null, new Object[0]);
                }
                this.f23089f.j(H4);
            } catch (IOException e10) {
                c2914i0.j("Error parsing frame: " + this.f23088e.toString(), e10);
                c();
                f();
            } catch (ClassCastException e11) {
                c2914i0.j("Error parsing frame (cast error): " + this.f23088e.toString(), e11);
                c();
                f();
            }
        }
    }

    public final void c() {
        C2914i0 c2914i0 = this.f23093j;
        if (c2914i0.p()) {
            c2914i0.i("websocket is being closed", null, new Object[0]);
        }
        this.f23086c = true;
        ((C4252c) this.f23084a.f16520b).a();
        ScheduledFuture scheduledFuture = this.f23091h;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledFuture scheduledFuture2 = this.f23090g;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
        }
    }

    public final void d(int i10) {
        this.f23087d = i10;
        this.f23088e = new ce.b();
        C2914i0 c2914i0 = this.f23093j;
        if (c2914i0.p()) {
            c2914i0.i("HandleNewFrameCount: " + this.f23087d, null, new Object[0]);
        }
    }

    public final void e() {
        if (this.f23086c) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f23090g;
        C2914i0 c2914i0 = this.f23093j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            if (c2914i0.p()) {
                c2914i0.i("Reset keepAlive. Remaining: " + this.f23090g.getDelay(TimeUnit.MILLISECONDS), null, new Object[0]);
            }
        } else if (c2914i0.p()) {
            c2914i0.i("Reset keepAlive", null, new Object[0]);
        }
        this.f23090g = this.f23092i.schedule(new v(this, 1), 45000L, TimeUnit.MILLISECONDS);
    }

    public final void f() {
        this.f23086c = true;
        boolean z5 = this.f23085b;
        C0216i c0216i = this.f23089f;
        C2914i0 c2914i0 = (C2914i0) c0216i.f2349e;
        c0216i.f2347c = null;
        if (z5 || c0216i.f2345a != 1) {
            if (c2914i0.p()) {
                c2914i0.i("Realtime connection lost", null, new Object[0]);
            }
        } else if (c2914i0.p()) {
            c2914i0.i("Realtime connection failed", null, new Object[0]);
        }
        c0216i.e(2);
    }
}
