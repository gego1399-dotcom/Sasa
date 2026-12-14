package I2;

import P4.C0686e;
import P4.C0692k;
import P4.InterfaceC0683b;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import c3.C1550C;
import com.google.android.gms.internal.measurement.C2297s3;
import com.google.android.gms.internal.measurement.F3;
import com.google.android.gms.internal.measurement.M3;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.EnhancedIntentService;
import io.sentry.ndk.NativeScope;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;
import tc.C4874j;

/* loaded from: classes.dex */
public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7151a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7152b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7153c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7154d;

    public /* synthetic */ a0(Object obj, Object obj2, Object obj3, int i10) {
        this.f7151a = i10;
        this.f7152b = obj;
        this.f7153c = obj2;
        this.f7154d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        boolean z6;
        switch (this.f7151a) {
            case 0:
                b0 b0Var = (b0) this.f7152b;
                hd.E e10 = (hd.E) this.f7153c;
                C1550C c1550c = (C1550C) this.f7154d;
                J2.d dVar = b0Var.f7158c;
                hd.l0 g8 = e10.g();
                vd.l lVar = dVar.f8147d;
                z2.M m = dVar.f8150g;
                m.getClass();
                lVar.getClass();
                lVar.f56807b = hd.J.D(g8);
                if (!g8.isEmpty()) {
                    lVar.f56810e = (C1550C) g8.get(0);
                    c1550c.getClass();
                    lVar.f56811f = c1550c;
                }
                if (((C1550C) lVar.f56809d) == null) {
                    lVar.f56809d = vd.l.h(m, (hd.J) lVar.f56807b, (C1550C) lVar.f56810e, (z2.O) lVar.f56806a);
                }
                lVar.p(m.getCurrentTimeline());
                return;
            case 1:
                Od.p pVar = (Od.p) this.f7152b;
                String str = (String) this.f7153c;
                String str2 = (String) this.f7154d;
                Od.l lVar2 = pVar.f11356h;
                lVar2.getClass();
                try {
                    ((A2.d) lVar2.f11328d.f16226e).b(str, str2);
                    return;
                } catch (IllegalArgumentException e11) {
                    Context context = lVar2.f11325a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e11;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 2:
                C0686e c0686e = (C0686e) this.f7152b;
                v1.m mVar = (v1.m) this.f7153c;
                P4.K k10 = (P4.K) this.f7154d;
                c0686e.getClass();
                try {
                    z5 = ((Boolean) mVar.f56605b.get()).booleanValue();
                } catch (InterruptedException | ExecutionException unused) {
                    z5 = true;
                }
                synchronized (c0686e.f12287k) {
                    try {
                        W4.i v10 = Vb.c.v(k10.f12246a);
                        String str3 = v10.f17570a;
                        if (c0686e.c(str3) == k10) {
                            c0686e.b(str3);
                        }
                        O4.y.c().getClass();
                        Iterator it = c0686e.f12286j.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC0683b) it.next()).e(v10, z5);
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                Ae.d dVar2 = (Ae.d) this.f7152b;
                C0692k c0692k = (C0692k) this.f7153c;
                Bd.o oVar = (Bd.o) this.f7154d;
                final C0686e c0686e2 = (C0686e) dVar2.f803a;
                c0686e2.getClass();
                W4.i iVar = c0692k.f12300a;
                final String str4 = iVar.f17570a;
                final ArrayList arrayList = new ArrayList();
                W4.o oVar2 = (W4.o) c0686e2.f12281e.runInTransaction(new Callable() { // from class: P4.d
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        WorkDatabase workDatabase = C0686e.this.f12281e;
                        W4.w h6 = workDatabase.h();
                        h6.getClass();
                        String id2 = str4;
                        Intrinsics.d(id2, "id");
                        arrayList.addAll((List) A2.k.O(h6.f17619a, true, false, new C5.g(id2, 23)));
                        return workDatabase.g().c(id2);
                    }
                });
                if (oVar2 == null) {
                    O4.y.c().e(C0686e.f12276l, "Didn't find WorkSpec for id " + iVar);
                    c0686e2.e(iVar);
                    return;
                }
                synchronized (c0686e2.f12287k) {
                    try {
                        synchronized (c0686e2.f12287k) {
                            z6 = c0686e2.c(str4) != null;
                        }
                        if (z6) {
                            Set set = (Set) c0686e2.f12284h.get(str4);
                            if (((C0692k) set.iterator().next()).f12300a.f17571b == iVar.f17571b) {
                                set.add(c0692k);
                                O4.y c2 = O4.y.c();
                                iVar.toString();
                                c2.getClass();
                            } else {
                                c0686e2.e(iVar);
                            }
                            return;
                        }
                        if (oVar2.f17600t != iVar.f17571b) {
                            c0686e2.e(iVar);
                            return;
                        }
                        P4.D d7 = new P4.D(c0686e2.f12278b, c0686e2.f12279c, c0686e2.f12280d, c0686e2, c0686e2.f12281e, oVar2, arrayList);
                        if (oVar != null) {
                            d7.f12236h = oVar;
                        }
                        P4.K k11 = new P4.K(d7);
                        v1.m l02 = za.f.l0(k11.f12250e.f18633b.plus(dl.J.c()), new P4.I(k11, null, 1));
                        l02.f56605b.z(new a0(c0686e2, l02, k11, 2), c0686e2.f12280d.f18635d);
                        c0686e2.f12283g.put(str4, k11);
                        HashSet hashSet = new HashSet();
                        hashSet.add(c0692k);
                        c0686e2.f12284h.put(str4, hashSet);
                        O4.y c4 = O4.y.c();
                        iVar.toString();
                        c4.getClass();
                        return;
                    } finally {
                    }
                }
            case 4:
                WorkDatabase workDatabase = (WorkDatabase) this.f7152b;
                String name = (String) this.f7153c;
                P4.w wVar = (P4.w) this.f7154d;
                W4.u g9 = workDatabase.g();
                g9.getClass();
                Intrinsics.d(name, "name");
                Iterator it2 = ((List) A2.k.O(g9.f17614a, true, false, new C5.g(name, 18))).iterator();
                while (it2.hasNext()) {
                    X4.h.a(wVar, (String) it2.next());
                }
                return;
            case 5:
                Xh.l lVar3 = (Xh.l) this.f7152b;
                String str5 = (String) this.f7153c;
                C4874j c4874j = (C4874j) this.f7154d;
                try {
                    FirebaseAnalytics firebaseAnalytics = lVar3.f18383a;
                    if (firebaseAnalytics == null) {
                        Intrinsics.k("analytics");
                        throw null;
                    }
                    M3 m32 = firebaseAnalytics.f33015a;
                    m32.getClass();
                    m32.c(new C2297s3(m32, str5));
                    c4874j.b(null);
                    return;
                } catch (Exception e12) {
                    c4874j.a(e12);
                    return;
                }
            case 6:
                Map map = (Map) this.f7152b;
                Xh.l lVar4 = (Xh.l) this.f7153c;
                C4874j c4874j2 = (C4874j) this.f7154d;
                try {
                    Object obj = map.get("eventName");
                    Objects.requireNonNull(obj);
                    String str6 = (String) obj;
                    Map map2 = (Map) map.get("parameters");
                    lVar4.getClass();
                    Bundle a2 = Xh.l.a(map2);
                    FirebaseAnalytics firebaseAnalytics2 = lVar4.f18383a;
                    if (firebaseAnalytics2 == null) {
                        Intrinsics.k("analytics");
                        throw null;
                    }
                    M3 m33 = firebaseAnalytics2.f33015a;
                    m33.getClass();
                    m33.c(new F3(m33, null, null, null, str6, a2, false, true));
                    c4874j2.b(null);
                    return;
                } catch (Exception e13) {
                    c4874j2.a(e13);
                    return;
                }
            case 7:
                Zh.c cVar = (Zh.c) this.f7152b;
                C4874j c4874j3 = (C4874j) this.f7153c;
                FirebaseApp firebaseApp = (FirebaseApp) this.f7154d;
                try {
                    Hh.F f6 = new Hh.F();
                    firebaseApp.a();
                    if (firebaseApp.f32991b.equals("[DEFAULT]")) {
                        f6.put("isCrashlyticsCollectionEnabled", Boolean.valueOf(Zh.c.a(cVar, FirebaseApp.d())));
                    }
                    c4874j3.b(f6);
                    return;
                } catch (Exception e14) {
                    c4874j3.a(e14);
                    return;
                }
            case 8:
                EnhancedIntentService enhancedIntentService = (EnhancedIntentService) this.f7152b;
                Intent intent = (Intent) this.f7153c;
                C4874j c4874j4 = (C4874j) this.f7154d;
                enhancedIntentService.getClass();
                try {
                    enhancedIntentService.handleIntent(intent);
                    return;
                } finally {
                    c4874j4.b(null);
                }
            case 9:
                Eg.b bVar = (Eg.b) this.f7152b;
                za.f fVar = (za.f) this.f7153c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f7154d;
                try {
                    h2.r a02 = androidx.room.I.a0(bVar.f4282a);
                    if (a02 == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    h2.q qVar = (h2.q) a02.f46111a;
                    synchronized (qVar.f46105d) {
                        qVar.f46107f = threadPoolExecutor;
                    }
                    a02.f46111a.b(new h2.l(fVar, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    fVar.o0(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            default:
                io.sentry.android.ndk.c cVar2 = (io.sentry.android.ndk.c) this.f7152b;
                String str7 = (String) this.f7153c;
                String str8 = (String) this.f7154d;
                cVar2.f48713b.getClass();
                NativeScope.nativeSetTag(str7, str8);
                return;
        }
    }
}
