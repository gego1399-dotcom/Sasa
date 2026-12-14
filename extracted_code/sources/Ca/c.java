package Ca;

import C2.InterfaceC0221n;
import Gl.q;
import I2.C0496n;
import I2.C0497o;
import I2.I;
import Mg.p;
import P4.y;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Trace;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.v;
import io.sentry.H;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.JsonObjectReader;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.android.core.internal.util.n;
import io.sentry.flutter.SentryFlutterPlugin;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import ji.z;
import kotlin.jvm.internal.Intrinsics;
import o2.r;
import tc.InterfaceC4867c;
import tc.InterfaceC4870f;
import v1.o;
import ye.InterfaceC5343a;
import ye.InterfaceC5344b;
import z2.C5386l;
import z2.M;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Id.e, InterfaceC5343a, InterfaceC0221n, InterfaceC4870f, InterfaceC4867c, H, Scope.IWithTransaction, ScopeCallback, Scope.IWithPropagationContext, z, v1.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2647a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2648b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2649c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f2647a = i10;
        this.f2649c = obj;
        this.f2648b = obj2;
    }

    @Override // C2.InterfaceC0221n
    public void a(Object obj, C5386l c5386l) {
        J2.d dVar = (J2.d) this.f2649c;
        M m = (M) this.f2648b;
        J2.b bVar = (J2.b) obj;
        SparseArray sparseArray = dVar.f8148e;
        Ae.d dVar2 = new Ae.d();
        dVar2.f803a = c5386l;
        SparseBooleanArray sparseBooleanArray = c5386l.f58900a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i10 = 0; i10 < sparseBooleanArray.size(); i10++) {
            y.n(i10, sparseBooleanArray.size());
            int keyAt = sparseBooleanArray.keyAt(i10);
            J2.a aVar = (J2.a) sparseArray.get(keyAt);
            aVar.getClass();
            sparseArray2.append(keyAt, aVar);
        }
        dVar2.f804b = sparseArray2;
        ((J2.g) bVar).k(m, dVar2);
    }

    @Override // io.sentry.Scope.IWithPropagationContext
    public void accept(PropagationContext propagationContext) {
        ((IScope) this.f2649c).setPropagationContext((PropagationContext) this.f2648b);
    }

    @Override // ye.InterfaceC5343a
    public void b(InterfaceC5344b interfaceC5344b) {
        InterfaceC5343a interfaceC5343a = (InterfaceC5343a) this.f2649c;
        InterfaceC5343a interfaceC5343a2 = (InterfaceC5343a) this.f2648b;
        interfaceC5343a.b(interfaceC5344b);
        interfaceC5343a2.b(interfaceC5344b);
    }

    @Override // io.sentry.H
    public Object c() {
        q qVar = (q) this.f2649c;
        JsonObjectReader jsonObjectReader = (JsonObjectReader) this.f2648b;
        qVar.getClass();
        double nextDouble = jsonObjectReader.nextDouble();
        int i10 = (int) nextDouble;
        return ((double) i10) == nextDouble ? Integer.valueOf(i10) : Double.valueOf(nextDouble);
    }

    @Override // tc.InterfaceC4867c
    public Object e(Task task) {
        v vVar = (v) this.f2649c;
        String str = (String) this.f2648b;
        synchronized (vVar) {
            vVar.f33158b.remove(str);
        }
        return task;
    }

    @Override // v1.k
    public Object f(v1.i iVar) {
        p pVar = (p) this.f2649c;
        Intent intent = (Intent) this.f2648b;
        o2.q qVar = new o2.q(pVar, iVar);
        AtomicBoolean atomicBoolean = r.f53380j;
        if (!atomicBoolean.compareAndSet(true, false)) {
            iVar.b(new IllegalStateException("Binding to already bound service"));
            return "JavaScriptSandbox Future";
        }
        try {
            if (pVar.bindService(intent, qVar, -2147483647)) {
                Executor f6 = F1.b.f(pVar);
                n nVar = new n(4, pVar, qVar);
                o oVar = iVar.f56601c;
                if (oVar != null) {
                    oVar.z(nVar, f6);
                }
            } else {
                pVar.unbindService(qVar);
                atomicBoolean.set(true);
                iVar.b(new RuntimeException("bindService() returned false " + intent));
            }
            return "JavaScriptSandbox Future";
        } catch (SecurityException e10) {
            pVar.unbindService(qVar);
            atomicBoolean.set(true);
            iVar.b(e10);
            return "JavaScriptSandbox Future";
        }
    }

    @Override // Id.e
    public Object g(Id.v vVar) {
        String valueOf;
        switch (this.f2647a) {
            case 1:
                String str = (String) this.f2648b;
                D3.d dVar = (D3.d) this.f2649c;
                Context context = (Context) vVar.a(Context.class);
                switch (dVar.f3247a) {
                    case 1:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            valueOf = String.valueOf(applicationInfo.targetSdkVersion);
                            break;
                        }
                        valueOf = "";
                        break;
                    case 2:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            valueOf = String.valueOf(applicationInfo2.minSdkVersion);
                            break;
                        }
                        valueOf = "";
                        break;
                    case 3:
                        if (!context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                                if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                                    if (context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                                        valueOf = "embedded";
                                        break;
                                    }
                                    valueOf = "";
                                    break;
                                } else {
                                    valueOf = "auto";
                                    break;
                                }
                            } else {
                                valueOf = "watch";
                                break;
                            }
                        } else {
                            valueOf = "tv";
                            break;
                        }
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            valueOf = FirebaseCommonRegistrar.a(installerPackageName);
                            break;
                        }
                        valueOf = "";
                        break;
                }
                return new Fe.a(str, valueOf);
            default:
                String str2 = (String) this.f2648b;
                Id.b bVar = (Id.b) this.f2649c;
                try {
                    Trace.beginSection(str2);
                    return bVar.f7881f.g(vVar);
                } finally {
                    Trace.endSection();
                }
        }
    }

    @Override // ji.z
    public I get() {
        Context context = (Context) this.f2649c;
        ji.y yVar = (ji.y) this.f2648b;
        f3.q qVar = new f3.q(context);
        C0497o c0497o = new C0497o(context);
        y.x(!c0497o.f7325z);
        c0497o.f7307e = new C0496n(1, qVar);
        c0497o.b(yVar.j(context));
        return c0497o.a();
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        switch (this.f2647a) {
            case 5:
                Xh.l lVar = (Xh.l) this.f2649c;
                Xh.d dVar = (Xh.d) this.f2648b;
                Intrinsics.d(task, "task");
                lVar.getClass();
                Xh.l.c(dVar, task);
                break;
            default:
                Xh.l lVar2 = (Xh.l) this.f2649c;
                Xh.d dVar2 = (Xh.d) this.f2648b;
                Intrinsics.d(task, "task");
                lVar2.getClass();
                Xh.l.c(dVar2, task);
                break;
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        SentryFlutterPlugin.Companion.setContextFromJsonBytes$lambda$3((String) this.f2648b, this.f2649c, iScope);
    }

    public /* synthetic */ c(int i10, String str, Object obj) {
        this.f2647a = i10;
        this.f2648b = str;
        this.f2649c = obj;
    }

    @Override // io.sentry.Scope.IWithTransaction
    public void accept(ITransaction iTransaction) {
        io.sentry.android.core.internal.gestures.g gVar = (io.sentry.android.core.internal.gestures.g) this.f2649c;
        IScope iScope = (IScope) this.f2648b;
        if (iTransaction == gVar.f48439e) {
            iScope.clearTransaction();
        }
    }
}
