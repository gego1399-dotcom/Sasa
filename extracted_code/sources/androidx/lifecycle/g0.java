package androidx.lifecycle;

import Rd.A0;
import android.os.Bundle;
import dl.G0;
import java.util.concurrent.atomic.AtomicReference;
import kl.C4061e;
import kotlin.NotImplementedError;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import nc.C4413s;
import v2.C5015a;
import xj.C5222f;

/* loaded from: classes3.dex */
public abstract class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C4413s f21726a = new C4413s(10);

    public static final void a(f0 viewModel, m4.d registry, r lifecycle) {
        Intrinsics.d(viewModel, "viewModel");
        Intrinsics.d(registry, "registry");
        Intrinsics.d(lifecycle, "lifecycle");
        X x10 = (X) viewModel.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (x10 == null || x10.f21696c) {
            return;
        }
        x10.b(lifecycle, registry);
        f(lifecycle, registry);
    }

    public static final X b(m4.d registry, r lifecycle, String str, Bundle bundle) {
        V v10;
        Intrinsics.d(registry, "registry");
        Intrinsics.d(lifecycle, "lifecycle");
        Intrinsics.checkNotNull(str);
        Bundle a2 = registry.a(str);
        if (a2 != null) {
            bundle = a2;
        }
        if (bundle == null) {
            v10 = new V();
        } else {
            ClassLoader classLoader = V.class.getClassLoader();
            Intrinsics.checkNotNull(classLoader);
            bundle.setClassLoader(classLoader);
            C5222f c5222f = new C5222f(bundle.size());
            for (String str2 : bundle.keySet()) {
                Intrinsics.checkNotNull(str2);
                c5222f.put(str2, bundle.get(str2));
            }
            v10 = new V(c5222f.b());
        }
        X x10 = new X(str, v10);
        x10.b(lifecycle, registry);
        f(lifecycle, registry);
        return x10;
    }

    public static V c(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            return new V();
        }
        ClassLoader classLoader = V.class.getClassLoader();
        Intrinsics.checkNotNull(classLoader);
        bundle.setClassLoader(classLoader);
        C5222f c5222f = new C5222f(bundle.size());
        for (String str : bundle.keySet()) {
            Intrinsics.checkNotNull(str);
            c5222f.put(str, bundle.get(str));
        }
        return new V(c5222f.b());
    }

    public static final C1344s d(InterfaceC1349x interfaceC1349x) {
        r lifecycle = interfaceC1349x.getLifecycle();
        Intrinsics.d(lifecycle, "<this>");
        C1328b c1328b = lifecycle.f21746a;
        while (true) {
            C1344s c1344s = (C1344s) ((AtomicReference) c1328b.f21704a).get();
            if (c1344s != null) {
                return c1344s;
            }
            G0 d7 = dl.J.d();
            C4061e c4061e = dl.W.f42970a;
            el.c cVar = il.o.f47249a;
            C1344s c1344s2 = new C1344s(lifecycle, A0.L(d7, cVar.f44245e));
            AtomicReference atomicReference = (AtomicReference) c1328b.f21704a;
            do {
                Continuation continuation = null;
                if (atomicReference.compareAndSet(null, c1344s2)) {
                    dl.J.x(c1344s2, cVar.f44245e, null, new Qg.g(c1344s2, continuation, 4), 2);
                    return c1344s2;
                }
            } while (atomicReference.get() == null);
        }
    }

    public static final C5015a e(f0 f0Var) {
        C5015a c5015a;
        Intrinsics.d(f0Var, "<this>");
        synchronized (f21726a) {
            c5015a = (C5015a) f0Var.getCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c5015a == null) {
                Aj.k kVar = Aj.l.f841a;
                try {
                    C4061e c4061e = dl.W.f42970a;
                    kVar = il.o.f47249a.f44245e;
                } catch (IllegalStateException | NotImplementedError unused) {
                }
                C5015a c5015a2 = new C5015a(kVar.plus(dl.J.d()));
                f0Var.addCloseable("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c5015a2);
                c5015a = c5015a2;
            }
        }
        return c5015a;
    }

    public static void f(r rVar, m4.d dVar) {
        EnumC1343q b7 = rVar.b();
        if (b7 == EnumC1343q.f21741b || b7.compareTo(EnumC1343q.f21743d) >= 0) {
            dVar.d();
        } else {
            rVar.a(new C1339m(rVar, dVar));
        }
    }
}
