package V2;

import C2.P;
import Rh.C;
import S0.C0;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.media3.exoplayer.scheduler.Requirements;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: k, reason: collision with root package name */
    public static final Requirements f16506k = new Requirements(1);

    /* renamed from: a, reason: collision with root package name */
    public final C0969a f16507a;

    /* renamed from: b, reason: collision with root package name */
    public final l f16508b;

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArraySet f16509c;

    /* renamed from: d, reason: collision with root package name */
    public int f16510d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16511e;

    /* renamed from: f, reason: collision with root package name */
    public int f16512f;

    /* renamed from: g, reason: collision with root package name */
    public int f16513g;

    /* renamed from: h, reason: collision with root package name */
    public int f16514h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f16515i;

    /* renamed from: j, reason: collision with root package name */
    public List f16516j;

    public n(Context context, E2.c cVar, G2.w wVar, F2.o oVar, Executor executor) {
        C0969a c0969a = new C0969a(cVar);
        G2.e eVar = new G2.e();
        eVar.f5473a = wVar;
        eVar.f5476d = oVar;
        androidx.media3.exoplayer.offline.a aVar = new androidx.media3.exoplayer.offline.a(eVar, executor);
        context.getApplicationContext();
        this.f16507a = c0969a;
        this.f16512f = 3;
        this.f16513g = 5;
        this.f16511e = true;
        this.f16516j = Collections.EMPTY_LIST;
        this.f16509c = new CopyOnWriteArraySet();
        Handler r5 = P.r(new h(1, this));
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        l lVar = new l(handlerThread, c0969a, aVar, r5, this.f16512f, this.f16513g, this.f16511e);
        this.f16508b = lVar;
        Ch.d dVar = new Ch.d(28, this);
        C0 c0 = new C0();
        c0.f14637b = context.getApplicationContext();
        c0.f14638c = dVar;
        c0.f14639d = f16506k;
        c0.f14640e = P.r(null);
        Requirements requirements = (Requirements) c0.f14639d;
        Context context2 = (Context) c0.f14637b;
        c0.f14636a = requirements.a(context2);
        IntentFilter intentFilter = new IntentFilter();
        int i10 = requirements.f21858a;
        if ((i10 & 1) != 0) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
            connectivityManager.getClass();
            Y2.c cVar2 = new Y2.c(c0);
            c0.f14641f = cVar2;
            connectivityManager.registerDefaultNetworkCallback(cVar2);
        }
        if ((i10 & 8) != 0) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if ((i10 & 4) != 0) {
            intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        if ((i10 & 16) != 0) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        context2.registerReceiver(new Y2.a(0, c0), intentFilter, null, (Handler) c0.f14640e);
        int i11 = c0.f14636a;
        this.f16514h = i11;
        this.f16510d = 1;
        lVar.obtainMessage(1, i11, 0).sendToTarget();
    }

    public final void a() {
        Iterator it = this.f16509c.iterator();
        if (it.hasNext()) {
            throw C.h(it);
        }
    }

    public final void b() {
        if (this.f16512f == 1) {
            return;
        }
        this.f16512f = 1;
        this.f16510d++;
        this.f16508b.obtainMessage(5, 1, 0).sendToTarget();
    }

    public final void c() {
        if (this.f16513g == 3) {
            return;
        }
        this.f16513g = 3;
        this.f16510d++;
        this.f16508b.obtainMessage(6, 3, 0).sendToTarget();
    }

    public final boolean d() {
        boolean z5;
        if (!this.f16511e && this.f16514h != 0) {
            for (int i10 = 0; i10 < this.f16516j.size(); i10++) {
                if (((C0970b) this.f16516j.get(i10)).f16449b == 0) {
                    z5 = true;
                    break;
                }
            }
        }
        z5 = false;
        boolean z6 = this.f16515i != z5;
        this.f16515i = z5;
        return z6;
    }
}
