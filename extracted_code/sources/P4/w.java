package P4;

import B5.Y;
import He.C0436q;
import O4.C0635b;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Trace;
import androidx.room.C1406k;
import androidx.room.C1410o;
import androidx.room.W;
import androidx.room.d0;
import androidx.work.impl.WorkDatabase;
import dl.AbstractC3026C;
import gl.AbstractC3418E;
import gl.C3460v;
import gl.InterfaceC3447i;
import gl.a0;
import i4.C3691j;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class w extends O4.L {

    /* renamed from: k, reason: collision with root package name */
    public static w f12328k;

    /* renamed from: l, reason: collision with root package name */
    public static w f12329l;
    public static final Object m;

    /* renamed from: a, reason: collision with root package name */
    public final Context f12330a;

    /* renamed from: b, reason: collision with root package name */
    public final C0635b f12331b;

    /* renamed from: c, reason: collision with root package name */
    public final WorkDatabase f12332c;

    /* renamed from: d, reason: collision with root package name */
    public final Y4.a f12333d;

    /* renamed from: e, reason: collision with root package name */
    public final List f12334e;

    /* renamed from: f, reason: collision with root package name */
    public final C0686e f12335f;

    /* renamed from: g, reason: collision with root package name */
    public final X4.d f12336g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f12337h = false;

    /* renamed from: i, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f12338i;

    /* renamed from: j, reason: collision with root package name */
    public final U4.j f12339j;

    static {
        O4.y.d("WorkManagerImpl");
        f12328k = null;
        f12329l = null;
        m = new Object();
    }

    public w(Context context, final C0635b c0635b, Y4.a aVar, final WorkDatabase workDatabase, final List list, C0686e c0686e, U4.j jVar) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        O4.y yVar = new O4.y(c0635b.f11106h);
        synchronized (O4.y.f11159b) {
            try {
                if (O4.y.f11160c == null) {
                    O4.y.f11160c = yVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f12330a = applicationContext;
        this.f12333d = aVar;
        this.f12332c = workDatabase;
        this.f12335f = c0686e;
        this.f12339j = jVar;
        this.f12331b = c0635b;
        this.f12334e = list;
        Y4.b bVar = (Y4.b) aVar;
        AbstractC3026C abstractC3026C = bVar.f18633b;
        Intrinsics.c(abstractC3026C, "getTaskCoroutineDispatcher(...)");
        il.d b7 = dl.J.b(abstractC3026C);
        this.f12336g = new X4.d(workDatabase, 1);
        final X4.k kVar = bVar.f18632a;
        int i10 = AbstractC0691j.f12299a;
        c0686e.a(new InterfaceC0683b() { // from class: P4.h
            @Override // P4.InterfaceC0683b
            public final void e(W4.i iVar, boolean z5) {
                kVar.execute(new RunnableC0690i(list, iVar, c0635b, workDatabase, 0));
            }
        });
        bVar.f18632a.execute(new X4.b(applicationContext, this));
        String str = o.f12308a;
        if (X4.j.a(applicationContext, c0635b)) {
            androidx.room.H h6 = workDatabase.g().f17614a;
            C0436q c0436q = new C0436q(5);
            C1406k invalidationTracker = h6.getInvalidationTracker();
            String[] tables = (String[]) Arrays.copyOf(new String[]{"workspec"}, 1);
            invalidationTracker.getClass();
            Intrinsics.d(tables, "tables");
            d0 d0Var = invalidationTracker.f22473c;
            Pair g8 = d0Var.g(tables);
            String[] resolvedTableNames = (String[]) g8.f50799a;
            int[] tableIds = (int[]) g8.f50800b;
            Intrinsics.d(resolvedTableNames, "resolvedTableNames");
            Intrinsics.d(tableIds, "tableIds");
            InterfaceC3447i jVar2 = new S4.j(new W(d0Var, tableIds, resolvedTableNames, null));
            C1410o c1410o = invalidationTracker.f22479i;
            O9.j a2 = c1410o != null ? c1410o.a(resolvedTableNames) : null;
            a0.r(new C3460v(a0.j(a0.g(new gi.u(new C3691j(a0.g(a2 != null ? AbstractC3418E.b(jVar2, a2) : jVar2, -1), h6, c0436q), new C0694m(4, null), 2), -1)), new n(applicationContext, null), 2), b7);
        }
    }

    public static w a(Context context) {
        w wVar;
        Object obj = m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    wVar = f12328k;
                    if (wVar == null) {
                        wVar = f12329l;
                    }
                }
                return wVar;
            } catch (Throwable th2) {
                throw th2;
            } finally {
            }
        }
        if (wVar != null) {
            return wVar;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    public final void b() {
        synchronized (m) {
            try {
                this.f12337h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f12338i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f12338i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        O4.A a2 = this.f12331b.m;
        Y y6 = new Y(10, this);
        Intrinsics.d(a2, "<this>");
        boolean H4 = A2.k.H();
        if (H4) {
            try {
                Trace.beginSection(A2.k.c0("ReschedulingWork"));
            } finally {
                if (H4) {
                    Trace.endSection();
                }
            }
        }
        y6.invoke();
    }
}
