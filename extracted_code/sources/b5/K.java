package B5;

import C2.InterfaceC0220m;
import android.util.Log;
import com.braze.IBrazeEndpointProvider;
import com.braze.managers.l0;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.incognia.internal.L8H;
import com.incognia.internal.YWS;
import com.incognia.internal.hIA;
import com.incognia.internal.k8E;
import com.oppwa.mobile.connect.BuildConfig;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.PropagationContext;
import io.sentry.ScopeCallback;
import io.sentry.SentryLevel;
import io.sentry.Session;
import io.sentry.android.core.SentryAndroid;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.cache.PersistingScopeObserver;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import k3.AbstractC4011b;
import kotlin.jvm.internal.Intrinsics;
import mi.C4258A;
import mi.C4279c;
import mi.C4310s;
import mi.C4324z;
import tc.InterfaceC4867c;
import tc.InterfaceC4870f;
import ye.InterfaceC5343a;
import ye.InterfaceC5344b;
import z2.C5373B;
import z2.C5379e;

/* loaded from: classes.dex */
public final /* synthetic */ class K implements IBrazeEndpointProvider, D2.t, InterfaceC0220m, Id.e, InterfaceC5343a, InterfaceC4870f, InterfaceC4867c, YWS, OnSuccessListener, ScopeCallback, io.sentry.util.f, Sh.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1508a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1509b;

    public /* synthetic */ K(int i10, Object obj) {
        this.f1508a = i10;
        this.f1509b = obj;
    }

    @Override // com.incognia.internal.YWS
    public void b(List list) {
        L8H.b((L8H) this.f1509b, list);
    }

    @Override // D2.t
    public void c(long j10, C2.y yVar) {
        AbstractC4011b.d(j10, yVar, ((E3.n) this.f1509b).f3843L);
    }

    @Override // Sh.b
    public void d(Object obj, Rh.J j10) {
        List J10;
        List J11;
        switch (this.f1508a) {
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                C4310s c4310s = (C4310s) this.f1509b;
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
                try {
                    ((C4279c) c4310s.f51959a.f5825c).a(((Long) obj2).longValue(), new mi.r(c4310s));
                    J10 = kotlin.collections.o.h(null);
                } catch (Throwable th2) {
                    J10 = Zl.b.J(th2);
                }
                j10.k(J10);
                break;
            default:
                C4258A c4258a = (C4258A) this.f1509b;
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj3 = list.get(0);
                Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                long longValue = ((Long) obj3).longValue();
                Object obj4 = list.get(1);
                Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                try {
                    ((C4279c) c4258a.f51967a.f5825c).a(longValue, new C4324z((String) obj4, c4258a));
                    J11 = kotlin.collections.o.h(null);
                } catch (Throwable th3) {
                    J11 = Zl.b.J(th3);
                }
                j10.k(J11);
                break;
        }
    }

    @Override // tc.InterfaceC4867c
    public Object e(Task task) {
        ((Runnable) this.f1509b).run();
        return androidx.room.I.Y0(null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:3|(1:5)(1:132)|6|7|(1:9)|(1:11)(1:131)|12|(2:129|130)(2:16|(2:127|128)(4:20|(2:23|21)|24|25))|26|(2:29|27)|30|31|(16:32|33|34|(1:36)|(1:38)(1:123)|39|(4:42|(2:44|45)(1:47)|46|40)|48|49|(2:52|50)|53|54|(1:56)(1:122)|57|(5:109|(1:111)|112|315|117)(1:61)|62)|(16:66|(1:68)(2:105|(1:107))|69|(1:71)(2:101|(2:103|104))|72|73|74|75|76|77|78|(2:95|96)(2:86|87)|88|89|(1:91)|92)|108|69|(0)(0)|72|73|74|75|76|77|78|(2:80|82)|95|96|88|89|(0)|92) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x04b8, code lost:
    
        android.util.Log.e("FirebaseCrashlytics", "Crashlytics was not started due to an exception during initialization", r0);
        r6.f11356h = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0453, code lost:
    
        r6.f11355g = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x04a6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0530  */
    @Override // Id.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(Id.v r45) {
        /*
            Method dump skipped, instructions count: 1342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B5.K.g(Id.v):java.lang.Object");
    }

    @Override // io.sentry.util.f
    public Object h() {
        io.sentry.cache.tape.h hVar;
        switch (this.f1508a) {
            case 23:
                return ((io.sentry.cache.a) this.f1509b).f49016a.getSerializer();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                PersistingScopeObserver persistingScopeObserver = (PersistingScopeObserver) this.f1509b;
                SentryAndroidOptions sentryAndroidOptions = persistingScopeObserver.f49010a;
                File b7 = io.sentry.cache.b.b(".scope-cache", sentryAndroidOptions);
                if (b7 == null) {
                    sentryAndroidOptions.getLogger().n(SentryLevel.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
                    return new io.sentry.cache.tape.b();
                }
                File file = new File(b7, "breadcrumbs.json");
                try {
                    int maxBreadcrumbs = sentryAndroidOptions.getMaxBreadcrumbs();
                    RandomAccessFile f6 = io.sentry.cache.tape.h.f(file, false);
                    try {
                        try {
                            hVar = new io.sentry.cache.tape.h(file, f6, maxBreadcrumbs, false);
                        } catch (IOException e10) {
                            sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Failed to create breadcrumbs queue", e10);
                            return new io.sentry.cache.tape.b();
                        }
                    } catch (Throwable th2) {
                        f6.close();
                        throw th2;
                    }
                } catch (IOException unused) {
                    file.delete();
                    int maxBreadcrumbs2 = sentryAndroidOptions.getMaxBreadcrumbs();
                    RandomAccessFile f10 = io.sentry.cache.tape.h.f(file, false);
                    try {
                        hVar = new io.sentry.cache.tape.h(file, f10, maxBreadcrumbs2, false);
                    } catch (Throwable th3) {
                        f10.close();
                        throw th3;
                    }
                }
                return new io.sentry.cache.tape.c(hVar, new Zg.a(22, persistingScopeObserver));
            default:
                return Boolean.valueOf(io.sentry.util.g.i("androidx.core.app.FrameMetricsAggregator", (ILogger) this.f1509b));
        }
    }

    @Override // C2.InterfaceC0220m
    public void invoke(Object obj) {
        switch (this.f1508a) {
            case 3:
                ((z2.K) obj).onMediaMetadataChanged((C5373B) this.f1509b);
                break;
            default:
                ((z2.K) obj).onAudioAttributesChanged((C5379e) this.f1509b);
                break;
        }
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        int i10 = this.f1508a;
        Object obj = this.f1509b;
        switch (i10) {
            case 10:
                l0.a((l0) obj, task);
                break;
            case 12:
                Yh.m mVar = (Yh.m) obj;
                HashMap hashMap = Yh.c.f18910c;
                if (!task.m()) {
                    mVar.b(task.i());
                    break;
                } else {
                    mVar.success(task.j());
                    break;
                }
            case 15:
                ((com.google.firebase.messaging.K) obj).f33081b.d(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        k8E.b((hIA) this.f1509b, obj);
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        Session session;
        Date date;
        switch (this.f1508a) {
            case 20:
                AtomicLong atomicLong = ((io.sentry.android.core.Y) this.f1509b).f48272a;
                if (atomicLong.get() == 0 && (session = iScope.getSession()) != null && (date = session.f47979a) != null) {
                    atomicLong.set(date.getTime());
                    break;
                }
                break;
            case 21:
                SentryAndroid.lambda$init$2((AtomicBoolean) this.f1509b, iScope);
                break;
            case 22:
                iScope.withTransaction(new Ca.c(9, (io.sentry.android.core.internal.gestures.g) this.f1509b, iScope));
                break;
            default:
                iScope.withPropagationContext(new Ca.c(11, iScope, (PropagationContext) this.f1509b));
                break;
        }
    }

    public /* synthetic */ K(io.sentry.util.g gVar, ILogger iLogger) {
        this.f1508a = 25;
        this.f1509b = iLogger;
    }

    @Override // ye.InterfaceC5343a
    public void b(InterfaceC5344b interfaceC5344b) {
        Ld.c cVar = (Ld.c) this.f1509b;
        Log.isLoggable("FirebaseCrashlytics", 3);
        cVar.f9827b.set((Ld.c) interfaceC5344b.get());
    }
}
