package Od;

import A.C0052v;
import C2.P;
import I2.C;
import I2.I;
import K2.C0557w;
import android.content.res.Configuration;
import com.google.android.gms.internal.measurement.C2327v3;
import com.google.android.gms.internal.measurement.M3;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.AppComponentsBreadcrumbsIntegration;
import io.sentry.android.replay.ReplayCache;
import io.sentry.rrweb.RRWebEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import tc.C4874j;

/* loaded from: classes3.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11342a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f11343b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11344c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11345d;

    public /* synthetic */ m(int i10, long j10, Object obj, Object obj2) {
        this.f11342a = i10;
        this.f11344c = obj;
        this.f11343b = j10;
        this.f11345d = obj2;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f11342a;
        long j10 = this.f11343b;
        Object obj = this.f11345d;
        Object obj2 = this.f11344c;
        switch (i10) {
            case 0:
                String str = (String) obj;
                l lVar = ((p) obj2).f11356h;
                r rVar = lVar.n;
                if (rVar == null || !rVar.f11374e.get()) {
                    lVar.f11333i.f12850b.f(j10, str);
                    return;
                }
                return;
            case 1:
                C4874j c4874j = (C4874j) obj;
                try {
                    FirebaseAnalytics firebaseAnalytics = ((Xh.l) obj2).f18383a;
                    if (firebaseAnalytics == null) {
                        Intrinsics.k("analytics");
                        throw null;
                    }
                    M3 m32 = firebaseAnalytics.f33015a;
                    m32.getClass();
                    m32.c(new C2327v3(m32, j10));
                    c4874j.b(null);
                    return;
                } catch (Exception e10) {
                    c4874j.a(e10);
                    return;
                }
            case 2:
                C c2 = ((C0557w) obj2).f9056b;
                String str2 = P.f2293a;
                I i11 = c2.f6940a;
                J2.d dVar = i11.f7011t;
                J2.a k10 = dVar.k();
                dVar.l(k10, 26, new Ch.d(k10, obj, j10));
                if (i11.f6976X == obj) {
                    i11.n.e(26, new A0.x(16));
                    return;
                }
                return;
            case 3:
                AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = (AppComponentsBreadcrumbsIntegration) obj2;
                Configuration configuration = (Configuration) obj;
                if (appComponentsBreadcrumbsIntegration.f48116b != null) {
                    io.sentry.protocol.e s6 = Qb.a.s(appComponentsBreadcrumbsIntegration.f48115a.getResources().getConfiguration().orientation);
                    String lowerCase = s6 != null ? s6.name().toLowerCase(Locale.ROOT) : "undefined";
                    Breadcrumb breadcrumb = new Breadcrumb(j10);
                    breadcrumb.setType("navigation");
                    breadcrumb.setCategory("device.orientation");
                    breadcrumb.setData(Param.POSITION, lowerCase);
                    breadcrumb.setLevel(SentryLevel.INFO);
                    Hint hint = new Hint();
                    hint.set("android:configuration", configuration);
                    appComponentsBreadcrumbsIntegration.f48116b.addBreadcrumb(breadcrumb, hint);
                    return;
                }
                return;
            default:
                io.sentry.android.replay.capture.h hVar = (io.sentry.android.replay.capture.h) obj2;
                ?? r42 = (Lambda) obj;
                ReplayCache replayCache = hVar.f48775i;
                if (replayCache != null) {
                    r42.invoke(replayCache, Long.valueOf(j10));
                }
                long b7 = hVar.f48799y.b() - hVar.f48797w.getSessionReplay().getErrorReplayDuration();
                ReplayCache replayCache2 = hVar.f48775i;
                String e11 = replayCache2 != null ? replayCache2.e(b7) : null;
                io.sentry.android.replay.capture.b bVar = hVar.m;
                Rj.x property = io.sentry.android.replay.capture.d.f48766v[2];
                bVar.getClass();
                Intrinsics.d(property, "property");
                Object andSet = bVar.f48759b.getAndSet(e11);
                if (!Intrinsics.areEqual(andSet, e11)) {
                    io.sentry.android.replay.capture.a aVar = new io.sentry.android.replay.capture.a(andSet, e11, bVar.f48761d, 3);
                    io.sentry.android.replay.capture.d dVar2 = bVar.f48760c;
                    SentryOptions sentryOptions = dVar2.f48767a;
                    if (sentryOptions.getThreadChecker().a()) {
                        dVar2.f48771e.submit(new io.sentry.android.replay.util.d(new g3.n(11, aVar), "CaptureStrategy.runInBackground"));
                    } else {
                        try {
                            aVar.invoke();
                        } catch (Throwable th2) {
                            sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th2);
                        }
                    }
                }
                ArrayList arrayList = hVar.f48800z;
                kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
                CollectionsKt.k0(arrayList, new C0052v(b7, hVar, sVar));
                if (sVar.f50898a) {
                    Iterator it = arrayList.iterator();
                    int i12 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        io.sentry.android.replay.capture.m mVar = (io.sentry.android.replay.capture.m) next;
                        mVar.f48805a.setSegmentId(i12);
                        List<? extends RRWebEvent> payload = mVar.f48806b.getPayload();
                        if (payload != null) {
                            for (RRWebEvent rRWebEvent : payload) {
                                if (rRWebEvent instanceof io.sentry.rrweb.p) {
                                    ((io.sentry.rrweb.p) rRWebEvent).f49506b = i12;
                                }
                            }
                        }
                        i12 = i13;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ m(C0557w c0557w, Object obj, long j10) {
        this.f11342a = 2;
        this.f11344c = c0557w;
        this.f11345d = obj;
        this.f11343b = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m(io.sentry.android.replay.capture.h hVar, Function2 function2, long j10) {
        this.f11342a = 4;
        this.f11344c = hVar;
        this.f11345d = (Lambda) function2;
        this.f11343b = j10;
    }
}
