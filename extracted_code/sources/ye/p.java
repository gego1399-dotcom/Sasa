package Ye;

import A0.C0065i;
import E1.WindowOnFrameMetricsAvailableListenerC0269i;
import Rh.C;
import android.app.Activity;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.app.FrameMetricsAggregator;
import androidx.fragment.app.C1315n;
import androidx.fragment.app.C1316o;
import androidx.fragment.app.k0;
import androidx.fragment.app.v0;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.incognia.internal.Lsv;
import com.incognia.internal.PIe;
import com.oppwa.mobile.connect.BuildConfig;
import com.shakebugs.shake.internal.p3;
import d0.C2824i;
import dc.C2914i0;
import i1.C3642E;
import i1.y;
import i1.z;
import i3.C3667c;
import i3.s;
import io.flutter.plugin.platform.r;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.ShutdownHookIntegration;
import io.sentry.android.core.C3803a;
import io.sentry.android.core.C3817h;
import io.sentry.android.core.C3829t;
import io.sentry.android.core.F;
import io.sentry.android.core.G;
import io.sentry.android.core.InternalSentrySdk;
import io.sentry.android.core.N;
import io.sentry.android.core.Y;
import io.sentry.android.core.i0;
import io.sentry.android.core.t0;
import io.sentry.android.core.u0;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18811a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18812b;

    public /* synthetic */ p(int i10, Object obj) {
        this.f18811a = i10;
        this.f18812b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.lang.Object, kotlin.Lazy] */
    @Override // java.lang.Runnable
    public final void run() {
        View findFocus;
        switch (this.f18811a) {
            case 0:
                ((j) this.f18812b).sendEmptyMessage(1);
                return;
            case 1:
                ((Z2.c) this.f18812b).y();
                return;
            case 2:
                Ref.ObjectRef seekCancelLambda = (Ref.ObjectRef) this.f18812b;
                Intrinsics.d(seekCancelLambda, "$seekCancelLambda");
                Function0 function0 = (Function0) seekCancelLambda.f50892a;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 3:
                v0.b(4, (ArrayList) this.f18812b);
                return;
            case 4:
                C1315n c1315n = (C1315n) this.f18812b;
                k0.L(2);
                Iterator it = c1315n.f21563c.iterator();
                while (it.hasNext()) {
                    ((C1316o) it.next()).f21510a.c(c1315n);
                }
                return;
            case 5:
                Iterator it2 = ((k0) this.f18812b).f21544o.iterator();
                if (it2.hasNext()) {
                    throw C.h(it2);
                }
                return;
            case 6:
                ((com.google.android.material.timepicker.e) this.f18812b).e();
                return;
            case 7:
                Gl.C c2 = (Gl.C) this.f18812b;
                synchronized (((ArrayDeque) c2.f5827e)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) c2.f5824b).edit();
                    String str = (String) c2.f5825c;
                    StringBuilder sb2 = new StringBuilder();
                    Iterator it3 = ((ArrayDeque) c2.f5827e).iterator();
                    while (it3.hasNext()) {
                        sb2.append((String) it3.next());
                        sb2.append((String) c2.f5826d);
                    }
                    edit.putString(str, sb2.toString()).commit();
                }
                return;
            case 8:
                p3.c((p3) this.f18812b);
                return;
            case 9:
                C2824i.setRippleState$lambda$2((C2824i) this.f18812b);
                return;
            case 10:
                Lsv.W((PIe) this.f18812b);
                return;
            case 11:
                Lsv.b((List) this.f18812b);
                return;
            case 12:
                e.k kVar = (e.k) this.f18812b;
                Runnable runnable = kVar.f43077b;
                if (runnable != null) {
                    Intrinsics.checkNotNull(runnable);
                    runnable.run();
                    kVar.f43077b = null;
                    return;
                }
                return;
            case 13:
                e.p.a((e.p) this.f18812b);
                return;
            case 14:
                z zVar = (z) this.f18812b;
                C2914i0 c2914i0 = zVar.f46648b;
                zVar.n = null;
                j0.e eVar = zVar.m;
                View view = zVar.f46647a;
                if (!view.isFocused() && (findFocus = view.getRootView().findFocus()) != null && findFocus.onCheckIsTextEditor()) {
                    eVar.g();
                    return;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                Object[] objArr = eVar.f49735a;
                int i10 = eVar.f49737c;
                for (int i11 = 0; i11 < i10; i11++) {
                    y yVar = (y) objArr[i11];
                    int ordinal = yVar.ordinal();
                    if (ordinal == 0) {
                        Boolean bool = Boolean.TRUE;
                        objectRef.f50892a = bool;
                        objectRef2.f50892a = bool;
                    } else if (ordinal == 1) {
                        Boolean bool2 = Boolean.FALSE;
                        objectRef.f50892a = bool2;
                        objectRef2.f50892a = bool2;
                    } else {
                        if (ordinal != 2 && ordinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!Intrinsics.areEqual(objectRef.f50892a, Boolean.FALSE)) {
                            objectRef2.f50892a = Boolean.valueOf(yVar == y.f46644c);
                        }
                    }
                }
                eVar.g();
                if (Intrinsics.areEqual(objectRef.f50892a, Boolean.TRUE)) {
                    ((InputMethodManager) c2914i0.f42130b.getValue()).restartInput((View) c2914i0.f42131c);
                }
                Boolean bool3 = (Boolean) objectRef2.f50892a;
                if (bool3 != null) {
                    if (bool3.booleanValue()) {
                        ((C3.c) ((C3.c) c2914i0.f42132d).f2418a).q();
                    } else {
                        ((C3.c) ((C3.c) c2914i0.f42132d).f2418a).m();
                    }
                }
                if (Intrinsics.areEqual(objectRef.f50892a, Boolean.FALSE)) {
                    ((InputMethodManager) c2914i0.f42130b.getValue()).restartInput((View) c2914i0.f42131c);
                    return;
                }
                return;
            case 15:
                ((C3667c) this.f18812b).f46696h.c();
                return;
            case 16:
                s sVar = (s) this.f18812b;
                sVar.m--;
                return;
            case 17:
                r0.f46818a.postVsyncCallback((i3.y) this.f18812b);
                return;
            case 18:
                ((r) this.f18812b).f(false);
                return;
            case 19:
                ShutdownHookIntegration shutdownHookIntegration = (ShutdownHookIntegration) this.f18812b;
                shutdownHookIntegration.f47994a.removeShutdownHook(shutdownHookIntegration.f47995b);
                return;
            case 20:
                C3803a c3803a = (C3803a) this.f18812b;
                c3803a.f48287h = SystemClock.uptimeMillis();
                c3803a.f48288i.set(false);
                return;
            case 21:
                C0065i c0065i = ((FrameMetricsAggregator) ((LazyEvaluator) ((Ud.c) this.f18812b).f16223b).a()).f21151a;
                ArrayList arrayList = (ArrayList) c0065i.f305c;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference weakReference = (WeakReference) arrayList.get(size);
                    Activity activity = (Activity) weakReference.get();
                    if (weakReference.get() != null) {
                        activity.getWindow().removeOnFrameMetricsAvailableListener((WindowOnFrameMetricsAvailableListenerC0269i) c0065i.f306d);
                        arrayList.remove(size);
                    }
                }
                return;
            case 22:
                ((C3817h) this.f18812b).i(true);
                return;
            case 23:
                ((C3829t) this.f18812b).a(null, true);
                return;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                F f6 = (F) this.f18812b;
                if (f6 != null) {
                    ProcessLifecycleOwner.f21678i.f21684f.c(f6);
                    return;
                }
                return;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                InternalSentrySdk.deleteCurrentSessionFile((SentryOptions) this.f18812b);
                return;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                Y y6 = (Y) this.f18812b;
                IScopes iScopes = y6.f48276e;
                if (y6.f48277f) {
                    iScopes.endSession();
                }
                iScopes.getOptions().getReplayController().onAppSessionEnded();
                iScopes.getOptions().getContinuousProfiler().close(false);
                return;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                i0 i0Var = (i0) this.f18812b;
                AutoClosableReentrantLock autoClosableReentrantLock = i0Var.f48416r;
                autoClosableReentrantLock.a();
                try {
                    i0Var.h(true);
                    autoClosableReentrantLock.close();
                    return;
                } catch (Throwable th2) {
                    try {
                        autoClosableReentrantLock.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                io.sentry.android.core.k0 k0Var = (io.sentry.android.core.k0) this.f18812b;
                synchronized (k0Var.f48564e) {
                    try {
                        if (k0Var.f48566g != null) {
                            k0Var.f48560a.n(SentryLevel.WARNING, "Timed out waiting for Perfetto profiling result.", new Object[0]);
                            k0Var.f48566g.accept(null);
                            k0Var.f48566g = new Cg.j(8, k0Var);
                        }
                    } finally {
                    }
                }
                return;
            default:
                u0 u0Var = ((io.sentry.android.core.v0) this.f18812b).f48669h;
                while (true) {
                    t0 t0Var = u0Var.f48657b;
                    if (t0Var == null) {
                        u0Var.f48658c = null;
                        u0Var.f48659d = 0;
                        u0Var.f48660e = 0;
                        return;
                    } else {
                        u0Var.f48657b = t0Var.f48652c;
                        N n = u0Var.f48656a;
                        t0Var.f48652c = (t0) n.f48192a;
                        n.f48192a = t0Var;
                    }
                }
        }
    }

    public /* synthetic */ p(C3803a c3803a, C3642E c3642e) {
        this.f18811a = 20;
        this.f18812b = c3803a;
    }

    public /* synthetic */ p(G g8, F f6) {
        this.f18811a = 24;
        this.f18812b = f6;
    }
}
