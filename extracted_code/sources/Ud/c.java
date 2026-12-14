package Ud;

import A2.d;
import B.V0;
import B5.K;
import Bd.o;
import He.E;
import He.W;
import He.f0;
import He.j0;
import I3.k;
import Ke.l;
import Kl.q;
import Na.C0625v;
import Od.i;
import Od.u;
import Od.v;
import Od.x;
import Qd.e;
import Qd.f;
import Qd.h;
import Qd.p;
import Rd.A;
import Rd.B;
import Rd.C0792b0;
import Rd.C0802g0;
import Rd.J0;
import Rd.P;
import Rd.Q;
import Rd.Q0;
import Rd.S;
import Rd.T;
import Rd.U0;
import Rd.Z;
import Rh.J;
import Sh.r;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.appcompat.widget.C1243n0;
import androidx.core.app.FrameMetricsAggregator;
import androidx.fragment.app.N;
import androidx.room.I;
import b2.InterfaceC1445h;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import io.sentry.SentryLevel;
import io.sentry.android.core.C3807c;
import io.sentry.android.core.RunnableC3805b;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import io.sentry.util.g;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import kb.C4030e;
import nc.C4417u;
import nc.C4419v;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import tc.C4874j;
import tc.C4881q;
import wj.InterfaceC5121a;

/* loaded from: classes.dex */
public final class c implements Je.b, ActivityPluginBinding, lb.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16222a;

    /* renamed from: b, reason: collision with root package name */
    public Object f16223b;

    /* renamed from: c, reason: collision with root package name */
    public Object f16224c;

    /* renamed from: d, reason: collision with root package name */
    public Object f16225d;

    /* renamed from: e, reason: collision with root package name */
    public Object f16226e;

    /* renamed from: f, reason: collision with root package name */
    public Object f16227f;

    /* renamed from: g, reason: collision with root package name */
    public Object f16228g;

    /* renamed from: h, reason: collision with root package name */
    public Object f16229h;

    public /* synthetic */ c() {
        this.f16222a = 5;
    }

    public static Q h(Q q5, f fVar, c cVar, Map map) {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        Map unmodifiableMap3;
        P p10 = new P(q5);
        String d7 = fVar.f12850b.d();
        if (d7 != null) {
            D2.a aVar = new D2.a(2);
            aVar.t(d7);
            p10.d(aVar.m());
        } else {
            Log.isLoggable("FirebaseCrashlytics", 2);
        }
        d dVar = (d) cVar.f16226e;
        if (map.isEmpty()) {
            e eVar = (e) ((AtomicMarkableReference) dVar.f527b).getReference();
            synchronized (eVar) {
                unmodifiableMap2 = Collections.unmodifiableMap(new HashMap(eVar.f12845a));
            }
        } else {
            e eVar2 = (e) ((AtomicMarkableReference) dVar.f527b).getReference();
            synchronized (eVar2) {
                unmodifiableMap = Collections.unmodifiableMap(new HashMap(eVar2.f12845a));
            }
            HashMap hashMap = new HashMap(unmodifiableMap);
            int i10 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String a2 = e.a(1024, (String) entry.getKey());
                if (hashMap.size() < 64 || hashMap.containsKey(a2)) {
                    hashMap.put(a2, e.a(1024, (String) entry.getValue()));
                } else {
                    i10++;
                }
            }
            if (i10 > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i10 + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap2 = Collections.unmodifiableMap(hashMap);
        }
        List o3 = o(unmodifiableMap2);
        e eVar3 = (e) ((AtomicMarkableReference) ((d) cVar.f16227f).f527b).getReference();
        synchronized (eVar3) {
            unmodifiableMap3 = Collections.unmodifiableMap(new HashMap(eVar3.f12845a));
        }
        List o10 = o(unmodifiableMap3);
        if (!o3.isEmpty() || !o10.isEmpty()) {
            T t9 = (T) q5.f14042c;
            t9.getClass();
            S s6 = new S(t9);
            s6.e(o3);
            s6.g(o10);
            p10.b(s6.a());
        }
        return p10.a();
    }

    public static Q0 i(Q q5, c cVar) {
        List unmodifiableList;
        q qVar = (q) cVar.f16228g;
        synchronized (qVar) {
            unmodifiableList = Collections.unmodifiableList(new ArrayList(qVar.f9352a));
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < unmodifiableList.size(); i10++) {
            arrayList.add(((p) unmodifiableList.get(i10)).b());
        }
        if (arrayList.isEmpty()) {
            return q5;
        }
        P p10 = new P(q5);
        k kVar = new k();
        kVar.d(arrayList);
        p10.e(kVar.a());
        return p10.a();
    }

    public static String l(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read == -1) {
                        String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return byteArrayOutputStream2;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th2) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static c m(Context context, v vVar, c cVar, Od.a aVar, f fVar, c cVar2, J j10, Wd.d dVar, Ae.d dVar2, i iVar, Pd.e eVar) {
        Od.q qVar = new Od.q(context, vVar, aVar, j10, dVar);
        a aVar2 = new a(cVar, dVar, iVar);
        Sd.c cVar3 = Vd.a.f17010b;
        jb.p.b(context);
        return new c(qVar, aVar2, new Vd.a(new Vd.c(jb.p.a().c(new hb.a(Vd.a.f17011c, Vd.a.f17012d)).a("FIREBASE_CRASHLYTICS_REPORT", new gb.c("json"), Vd.a.f17013e), dVar.b(), dVar2)), fVar, cVar2, vVar, eVar, 3);
    }

    public static List o(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            C0625v c0625v = new C0625v();
            c0625v.f((String) entry.getKey());
            c0625v.g((String) entry.getValue());
            arrayList.add(c0625v.a());
        }
        Collections.sort(arrayList, new I3.d(4));
        return Collections.unmodifiableList(arrayList);
    }

    public static synchronized void r(File file) {
        synchronized (c.class) {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        return;
                    }
                    file.toString();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    file.delete();
                }
                if (!file.mkdirs()) {
                    Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean s(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                s(file2);
            }
        }
        return file.delete();
    }

    public static List u(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public void a(r rVar) {
        ((HashSet) this.f16225d).add(rVar);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public void b(Sh.p pVar) {
        ((HashSet) this.f16226e).remove(pVar);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public void c(Sh.q qVar) {
        ((HashSet) this.f16227f).add(qVar);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public void d(Sh.p pVar) {
        ((HashSet) this.f16226e).add(pVar);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public void e(r rVar) {
        ((HashSet) this.f16225d).remove(rVar);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public void f(Sh.q qVar) {
        ((HashSet) this.f16227f).remove(qVar);
    }

    public void g(Activity activity) {
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f16228g;
        autoClosableReentrantLock.a();
        try {
            if (!p()) {
                autoClosableReentrantLock.close();
                return;
            }
            t(new RunnableC3805b(this, activity, 0), "FrameMetricsAggregator.add");
            C3807c j10 = j();
            if (j10 != null) {
                ((WeakHashMap) this.f16226e).put(activity, j10);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f16222a) {
            case 1:
                return new f0((l) ((Je.d) this.f16223b).get(), (W) ((Je.d) this.f16224c).get(), (He.S) ((Je.d) this.f16225d).get(), (j0) ((Je.d) this.f16226e).get(), (InterfaceC1445h) ((Je.d) this.f16227f).get(), (E) ((Je.d) this.f16228g).get(), (Aj.k) ((Je.d) this.f16229h).get());
            default:
                int i10 = 9;
                return new Wd.d((Context) ((InterfaceC5121a) this.f16223b).get(), (C4030e) ((InterfaceC5121a) this.f16224c).get(), (rb.d) ((InterfaceC5121a) this.f16225d).get(), (o) ((o) this.f16226e).get(), (Executor) ((InterfaceC5121a) this.f16227f).get(), (sb.c) ((InterfaceC5121a) this.f16228g).get(), new C4419v(i10), new C4417u(i10), (rb.c) ((InterfaceC5121a) this.f16229h).get());
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public Activity getActivity() {
        return (N) this.f16223b;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
    public HiddenLifecycleReference getLifecycle() {
        return (HiddenLifecycleReference) this.f16224c;
    }

    public C3807c j() {
        int i10;
        int i11;
        SparseIntArray sparseIntArray;
        if (!p() || !((Boolean) ((LazyEvaluator) this.f16229h).a()).booleanValue()) {
            return null;
        }
        SparseIntArray[] a2 = ((FrameMetricsAggregator) ((LazyEvaluator) this.f16223b).a()).a();
        int i12 = 0;
        if (a2.length <= 0 || (sparseIntArray = a2[0]) == null) {
            i10 = 0;
            i11 = 0;
        } else {
            int i13 = 0;
            i10 = 0;
            i11 = 0;
            while (i12 < sparseIntArray.size()) {
                int keyAt = sparseIntArray.keyAt(i12);
                int valueAt = sparseIntArray.valueAt(i12);
                i13 += valueAt;
                if (keyAt > 700) {
                    i11 += valueAt;
                } else if (keyAt > 16) {
                    i10 += valueAt;
                }
                i12++;
            }
            i12 = i13;
        }
        return new C3807c(i12, i10, i11);
    }

    public void k(String str) {
        File file = new File((File) this.f16224c, str);
        if (file.exists() && s(file)) {
            file.getPath();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
    }

    public File n(String str, String str2) {
        File file = new File((File) this.f16226e, str);
        file.mkdirs();
        return new File(file, str2);
    }

    public boolean p() {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f16224c;
        return ((Boolean) ((LazyEvaluator) this.f16229h).a()).booleanValue() && sentryAndroidOptions.isEnableFramesTracking() && !sentryAndroidOptions.isEnablePerformanceV2();
    }

    public void q(Throwable th2, Thread thread, String str, Qd.c cVar, boolean z5) {
        boolean equals = str.equals("crash");
        Od.q qVar = (Od.q) this.f16223b;
        long c2 = cVar.c();
        Context context = qVar.f11365a;
        int i10 = context.getResources().getConfiguration().orientation;
        J j10 = qVar.f11368d;
        V0 G5 = V0.G(th2, j10);
        P p10 = new P();
        p10.g(str);
        p10.f(c2);
        J0 b7 = Ld.d.f9828a.b(context);
        int i11 = ((C0802g0) b7).f14162c;
        Boolean valueOf = i11 > 0 ? Boolean.valueOf(i11 != 100) : null;
        S s6 = new S();
        s6.c(valueOf);
        s6.d(b7);
        s6.b(Ld.d.a(context));
        s6.h(i10);
        Km.f fVar = new Km.f(2);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) G5.f1078c;
        C0792b0 c0792b0 = new C0792b0();
        c0792b0.d(thread.getName());
        c0792b0.c(4);
        c0792b0.b(Od.q.d(stackTraceElementArr, 4));
        arrayList.add(c0792b0.a());
        if (z5) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    StackTraceElement[] x10 = j10.x(entry.getValue());
                    C0792b0 c0792b02 = new C0792b0();
                    c0792b02.d(key.getName());
                    c0792b02.c(0);
                    c0792b02.b(Od.q.d(x10, 0));
                    arrayList.add(c0792b02.a());
                }
            }
        }
        fVar.Q(Collections.unmodifiableList(arrayList));
        fVar.O(Od.q.c(G5, 0));
        Z z6 = new Z();
        z6.d("0");
        z6.c("0");
        z6.b(0L);
        fVar.P(z6.a());
        fVar.N(qVar.a());
        s6.f(fVar.s());
        p10.b(s6.a());
        p10.c(qVar.b(i10));
        Q a2 = p10.a();
        Map a10 = cVar.a();
        f fVar2 = (f) this.f16226e;
        c cVar2 = (c) this.f16227f;
        Q0 i12 = i(h(a2, fVar2, cVar2, a10), cVar2);
        if (z5) {
            ((a) this.f16224c).d(i12, cVar.b(), equals);
        } else {
            ((Pd.e) this.f16229h).f12447b.a(new x(0, this, i12, cVar, equals));
        }
    }

    public void t(Runnable runnable, String str) {
        try {
            if (io.sentry.android.core.internal.util.f.f48521a.a()) {
                runnable.run();
                return;
            }
            io.sentry.android.core.N n = (io.sentry.android.core.N) this.f16227f;
            ((Handler) n.f48192a).post(new Ch.b(this, runnable, str, 22));
        } catch (Throwable unused) {
            if (str != null) {
                ((SentryAndroidOptions) this.f16224c).getLogger().n(SentryLevel.WARNING, "Failed to execute ".concat(str), new Object[0]);
            }
        }
    }

    public C4881q v(String str, Executor executor) {
        C4874j c4874j;
        ArrayList b7 = ((a) this.f16224c).b();
        ArrayList arrayList = new ArrayList();
        Iterator it = b7.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            try {
                Sd.c cVar = a.f16213g;
                String e10 = a.e(file);
                cVar.getClass();
                arrayList.add(Od.b.a(Sd.c.i(e10), file.getName(), file));
            } catch (IOException e11) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e11);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Od.b bVar = (Od.b) it2.next();
            if (str == null || str.equals(bVar.d())) {
                Vd.a aVar = (Vd.a) this.f16225d;
                if (((B) bVar.b()).f13946f == null || ((B) bVar.b()).f13947g == null) {
                    u b8 = ((v) this.f16228g).b(true);
                    U0 b10 = bVar.b();
                    String str2 = b8.f11379a;
                    A a2 = b10.a();
                    a2.f13933e = str2;
                    B a10 = a2.a();
                    String str3 = b8.f11380b;
                    A a11 = a10.a();
                    a11.f13934f = str3;
                    bVar = Od.b.a(a11.a(), bVar.d(), bVar.c());
                }
                boolean z5 = str != null;
                Vd.c cVar2 = aVar.f17014a;
                synchronized (cVar2.f17024f) {
                    try {
                        c4874j = new C4874j();
                        if (z5) {
                            ((AtomicInteger) cVar2.f17027i.f803a).getAndIncrement();
                            if (cVar2.f17024f.size() < cVar2.f17023e) {
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                cVar2.f17024f.size();
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                cVar2.f17025g.execute(new Ac.d(cVar2, bVar, c4874j, 3));
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                c4874j.d(bVar);
                            } else {
                                cVar2.a();
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                ((AtomicInteger) cVar2.f17027i.f804b).getAndIncrement();
                                c4874j.d(bVar);
                            }
                        } else {
                            cVar2.b(bVar, c4874j);
                        }
                    } finally {
                    }
                }
                arrayList2.add(c4874j.f55147a.g(executor, new Ch.d(19, this)));
            }
        }
        return I.W1(arrayList2);
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i10) {
        this.f16222a = i10;
        this.f16223b = obj;
        this.f16224c = obj2;
        this.f16225d = obj3;
        this.f16226e = obj4;
        this.f16227f = obj5;
        this.f16228g = obj6;
        this.f16229h = obj7;
    }

    public c(g gVar, SentryAndroidOptions sentryAndroidOptions) {
        this.f16222a = 6;
        io.sentry.android.core.N n = new io.sentry.android.core.N();
        this.f16225d = new ConcurrentHashMap();
        this.f16226e = new WeakHashMap();
        this.f16228g = new AutoClosableReentrantLock();
        this.f16229h = new LazyEvaluator(new K(gVar, sentryAndroidOptions.getLogger()));
        this.f16223b = new LazyEvaluator(new C1243n0(20));
        this.f16224c = sentryAndroidOptions;
        this.f16227f = n;
    }

    public c(Context context) {
        String str;
        String replaceAll;
        this.f16222a = 0;
        String str2 = ((C0802g0) Ld.d.f9828a.b(context)).f14160a;
        this.f16223b = str2;
        File filesDir = context.getFilesDir();
        this.f16224c = filesDir;
        if (!str2.isEmpty()) {
            StringBuilder sb2 = new StringBuilder(".crashlytics.v3");
            sb2.append(File.separator);
            if (str2.length() > 40) {
                replaceAll = Od.g.h(str2);
            } else {
                replaceAll = str2.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb2.append(replaceAll);
            str = sb2.toString();
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File file = new File(filesDir, str);
        r(file);
        this.f16225d = file;
        File file2 = new File(file, "open-sessions");
        r(file2);
        this.f16226e = file2;
        File file3 = new File(file, "reports");
        r(file3);
        this.f16227f = file3;
        File file4 = new File(file, "priority-reports");
        r(file4);
        this.f16228g = file4;
        File file5 = new File(file, "native-reports");
        r(file5);
        this.f16229h = file5;
    }

    public c(String str, c cVar, Pd.e eVar) {
        this.f16222a = 4;
        this.f16226e = new d(this, false);
        this.f16227f = new d(this, true);
        this.f16228g = new q();
        this.f16229h = new AtomicMarkableReference(null, false);
        this.f16223b = str;
        this.f16224c = new h(cVar);
        this.f16225d = eVar;
    }

    public c(N n, androidx.lifecycle.r rVar) {
        this.f16222a = 2;
        this.f16225d = new HashSet();
        this.f16226e = new HashSet();
        this.f16227f = new HashSet();
        this.f16228g = new HashSet();
        new HashSet();
        this.f16229h = new HashSet();
        this.f16223b = n;
        this.f16224c = new HiddenLifecycleReference(rVar);
    }
}
