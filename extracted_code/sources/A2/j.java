package A2;

import C2.AbstractC0226t;
import C2.C0210c;
import C2.C0213f;
import C2.InterfaceC0214g;
import C2.T;
import P4.C0686e;
import P4.C0692k;
import P4.InterfaceC0683b;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import androidx.room.I;
import c3.W;
import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustConfig;
import com.braze.brazeplugin.BrazePlugin;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.incognia.internal.Dl;
import com.incognia.internal.hm;
import com.incognia.internal.zZG;
import com.oppwa.mobile.connect.BuildConfig;
import e.C3077C;
import e.C3082c;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.SentryOptions;
import io.sentry.android.core.G;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import k3.y;
import kotlin.jvm.functions.Function1;
import tc.C4874j;
import ye.InterfaceC5343a;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f553a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f554b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f555c;

    public /* synthetic */ j(int i10, Object obj, Object obj2) {
        this.f553a = i10;
        this.f554b = obj;
        this.f555c = obj2;
    }

    private final void a() {
        ArrayList arrayList;
        Yh.c cVar = (Yh.c) this.f554b;
        C4874j c4874j = (C4874j) this.f555c;
        HashMap hashMap = Yh.c.f18910c;
        cVar.getClass();
        try {
            if (cVar.f18912b) {
                I.J(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
            } else {
                cVar.f18912b = true;
            }
            synchronized (FirebaseApp.f32988k) {
                arrayList = new ArrayList(FirebaseApp.f32989l.values());
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FirebaseApp firebaseApp = (FirebaseApp) it.next();
                C4874j c4874j2 = new C4874j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Yh.b(cVar, firebaseApp, c4874j2));
                arrayList2.add((Yh.e) I.J(c4874j2.f55147a));
            }
            c4874j.b(arrayList2);
        } catch (Exception e10) {
            c4874j.a(e10);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC5343a interfaceC5343a;
        switch (this.f553a) {
            case 0:
                Context context = (Context) this.f554b;
                C0213f c0213f = (C0213f) this.f555c;
                k.f556a = (AudioManager) context.getSystemService("audio");
                c0213f.d();
                return;
            case 1:
                C0210c c0210c = (C0210c) this.f554b;
                Object obj = this.f555c;
                if (c0210c.f2322a == 0) {
                    c0210c.f(obj);
                    return;
                }
                return;
            case 2:
                C2.w wVar = (C2.w) this.f555c;
                Context context2 = (Context) this.f554b;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context2.registerReceiver(new C2.v(0, wVar), intentFilter);
                return;
            case 3:
                C2.v vVar = (C2.v) this.f555c;
                Context context3 = (Context) this.f554b;
                C2.w wVar2 = (C2.w) vVar.f2383b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context3.getSystemService("connectivity");
                int i10 = 0;
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            i10 = type != 9 ? 8 : 7;
                                        }
                                        i10 = 5;
                                    }
                                }
                                i10 = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i10 = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    i10 = 4;
                                    break;
                                case 13:
                                    i10 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i10 = 6;
                                    break;
                                case 18:
                                    i10 = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i10 = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i10 = 1;
                        }
                    } catch (SecurityException unused) {
                    }
                }
                if (Build.VERSION.SDK_INT < 31 || i10 != 5) {
                    wVar2.c(i10);
                    return;
                } else {
                    AbstractC0226t.b(context3, wVar2);
                    return;
                }
            case 4:
                T t9 = (T) this.f554b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f555c;
                Ae.d dVar = (Ae.d) t9.f2314c;
                dVar.getClass();
                if (atomicBoolean.get()) {
                    new Thread(new Aa.c(4, dVar, atomicBoolean), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 5:
                ((Function1) this.f554b).invoke((BrazePlugin) this.f555c);
                return;
            case 6:
                Id.r rVar = (Id.r) this.f554b;
                InterfaceC5344b interfaceC5344b = (InterfaceC5344b) this.f555c;
                if (rVar.f7913b != Id.r.f7911d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (rVar) {
                    interfaceC5343a = rVar.f7912a;
                    rVar.f7912a = null;
                    rVar.f7913b = interfaceC5344b;
                }
                interfaceC5343a.b(interfaceC5344b);
                return;
            case 7:
                Id.p pVar = (Id.p) this.f554b;
                InterfaceC5344b interfaceC5344b2 = (InterfaceC5344b) this.f555c;
                synchronized (pVar) {
                    try {
                        if (pVar.f7909b == null) {
                            pVar.f7908a.add(interfaceC5344b2);
                        } else {
                            pVar.f7909b.add(interfaceC5344b2.get());
                        }
                    } finally {
                    }
                }
                return;
            case 8:
                ((J2.g) this.f554b).f8174d.reportNetworkEvent((NetworkEvent) this.f555c);
                return;
            case 9:
                ((J2.g) this.f554b).f8174d.reportPlaybackErrorEvent((PlaybackErrorEvent) this.f555c);
                return;
            case 10:
                ((J2.g) this.f554b).f8174d.reportPlaybackMetrics((PlaybackMetrics) this.f555c);
                return;
            case 11:
                ((J2.g) this.f554b).f8174d.reportPlaybackStateEvent((PlaybackStateEvent) this.f555c);
                return;
            case 12:
                Jd.a aVar = (Jd.a) this.f554b;
                Runnable runnable = (Runnable) this.f555c;
                Process.setThreadPriority(aVar.f8446c);
                StrictMode.ThreadPolicy threadPolicy = aVar.f8447d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 13:
                ((Od.l) this.f554b).c((String) this.f555c, Boolean.FALSE);
                return;
            case 14:
                ((Od.p) this.f554b).a((Wd.d) this.f555c);
                return;
            case 15:
                Od.p pVar2 = (Od.p) this.f554b;
                String str = (String) this.f555c;
                Ud.c cVar = pVar2.f11356h.f11328d;
                cVar.getClass();
                String a2 = Qd.e.a(1024, str);
                synchronized (((AtomicMarkableReference) cVar.f16229h)) {
                    try {
                        String str2 = (String) ((AtomicMarkableReference) cVar.f16229h).getReference();
                        if (a2 == null ? str2 == null : a2.equals(str2)) {
                            return;
                        }
                        ((AtomicMarkableReference) cVar.f16229h).set(a2, true);
                        ((Pd.e) cVar.f16225d).f12447b.a(new a(7, cVar));
                        return;
                    } finally {
                    }
                }
            case 16:
                C0686e c0686e = (C0686e) this.f554b;
                W4.i iVar = (W4.i) this.f555c;
                synchronized (c0686e.f12287k) {
                    try {
                        Iterator it = c0686e.f12286j.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC0683b) it.next()).e(iVar, false);
                        }
                    } finally {
                    }
                }
                return;
            case 17:
                ((Ae.d) ((Q4.d) this.f554b).f12783c).z((C0692k) this.f555c, 3);
                return;
            case 18:
                a();
                return;
            case 19:
                Runnable runnable2 = (Runnable) this.f554b;
                X4.k kVar = (X4.k) this.f555c;
                try {
                    runnable2.run();
                    return;
                } finally {
                    kVar.a();
                }
            case 20:
                ((InterfaceC0214g) this.f554b).accept(this.f555c);
                return;
            case 21:
                ((W) this.f554b).E((y) this.f555c);
                return;
            case 22:
                ((ActivityHandler) this.f554b).lambda$new$2((AdjustConfig) this.f555c);
                return;
            case 23:
                ((FirebaseMessaging) this.f554b).lambda$getToken$7((C4874j) this.f555c);
                return;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                Dl.b((Function1) this.f554b, (Dl) this.f555c);
                return;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                hm.b((Function1) this.f554b, (hm) this.f555c);
                return;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                zZG.b((zZG) this.f554b, (Function1) this.f555c);
                return;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                e.n nVar = (e.n) this.f554b;
                nVar.getLifecycle().a(new C3082c((C3077C) this.f555c, nVar));
                return;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                ((IScopes) this.f554b).flush(((SentryOptions) this.f555c).getFlushTimeoutMillis());
                return;
            default:
                ((G) this.f554b).b((ILogger) this.f555c);
                return;
        }
    }

    public /* synthetic */ j(Context context, int i10, Object obj) {
        this.f553a = i10;
        this.f555c = obj;
        this.f554b = context;
    }
}
