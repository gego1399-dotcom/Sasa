package Jl;

import com.huawei.hms.android.HwBuildEx;
import j0.f;
import java.util.ArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: h, reason: collision with root package name */
    public static final e f8617h;

    /* renamed from: i, reason: collision with root package name */
    public static final Logger f8618i;

    /* renamed from: a, reason: collision with root package name */
    public final C3.c f8619a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8621c;

    /* renamed from: d, reason: collision with root package name */
    public long f8622d;

    /* renamed from: b, reason: collision with root package name */
    public int f8620b = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f8623e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f8624f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final d f8625g = new d(0, this);

    static {
        String name = Hl.b.f6709g + " TaskRunner";
        Intrinsics.d(name, "name");
        Hl.a aVar = new Hl.a(name, true);
        C3.c cVar = new C3.c();
        cVar.f2418a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), aVar);
        f8617h = new e(cVar);
        Logger logger = Logger.getLogger(e.class.getName());
        Intrinsics.c(logger, "getLogger(TaskRunner::class.java.name)");
        f8618i = logger;
    }

    public e(C3.c cVar) {
        this.f8619a = cVar;
    }

    public static final void a(e eVar, a aVar) {
        byte[] bArr = Hl.b.f6703a;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(aVar.f8603a);
        try {
            long a2 = aVar.a();
            synchronized (eVar) {
                eVar.b(aVar, a2);
                Unit unit = Unit.INSTANCE;
            }
            currentThread.setName(name);
        } catch (Throwable th2) {
            synchronized (eVar) {
                eVar.b(aVar, -1L);
                Unit unit2 = Unit.INSTANCE;
                currentThread.setName(name);
                throw th2;
            }
        }
    }

    public final void b(a aVar, long j10) {
        byte[] bArr = Hl.b.f6703a;
        c cVar = aVar.f8605c;
        Intrinsics.checkNotNull(cVar);
        if (cVar.f8612d != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z5 = cVar.f8614f;
        cVar.f8614f = false;
        cVar.f8612d = null;
        this.f8623e.remove(cVar);
        if (j10 != -1 && !z5 && !cVar.f8611c) {
            cVar.d(aVar, j10, true);
        }
        if (cVar.f8613e.isEmpty()) {
            return;
        }
        this.f8624f.add(cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0093, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Jl.a c() {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Jl.e.c():Jl.a");
    }

    public final void d(c taskQueue) {
        Intrinsics.d(taskQueue, "taskQueue");
        byte[] bArr = Hl.b.f6703a;
        if (taskQueue.f8612d == null) {
            boolean isEmpty = taskQueue.f8613e.isEmpty();
            ArrayList arrayList = this.f8624f;
            if (isEmpty) {
                arrayList.remove(taskQueue);
            } else {
                Intrinsics.d(arrayList, "<this>");
                if (!arrayList.contains(taskQueue)) {
                    arrayList.add(taskQueue);
                }
            }
        }
        if (this.f8621c) {
            notify();
            return;
        }
        d runnable = this.f8625g;
        Intrinsics.d(runnable, "runnable");
        ((ThreadPoolExecutor) this.f8619a.f2418a).execute(runnable);
    }

    public final c e() {
        int i10;
        synchronized (this) {
            i10 = this.f8620b;
            this.f8620b = i10 + 1;
        }
        return new c(this, f.f(i10, "Q"));
    }
}
