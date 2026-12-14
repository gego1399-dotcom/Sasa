package androidx.lifecycle;

import android.os.Bundle;
import android.view.View;
import com.talabat.R;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;
import xe.C5200d;

/* loaded from: classes.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    public static final x5.f f21697a;

    /* renamed from: b, reason: collision with root package name */
    public static final C5200d f21698b;

    /* renamed from: c, reason: collision with root package name */
    public static final W4.f f21699c = new W4.f(9);

    static {
        int i10 = 8;
        f21697a = new x5.f(i10);
        f21698b = new C5200d(i10);
    }

    public static final V a(AbstractC4845c abstractC4845c) {
        Intrinsics.d(abstractC4845c, "<this>");
        m4.f fVar = (m4.f) abstractC4845c.a(f21697a);
        if (fVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        n0 n0Var = (n0) abstractC4845c.a(f21698b);
        if (n0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) abstractC4845c.a(f21699c);
        String str = (String) abstractC4845c.a(l0.f21733b);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        m4.c b7 = fVar.getSavedStateRegistry().b();
        Bundle bundle2 = null;
        a0 a0Var = b7 instanceof a0 ? (a0) b7 : null;
        if (a0Var == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap = e(n0Var).f21705y;
        V v10 = (V) linkedHashMap.get(str);
        if (v10 != null) {
            return v10;
        }
        a0Var.b();
        Bundle bundle3 = a0Var.f21702c;
        if (bundle3 != null) {
            Mj.a.s(bundle3);
            if (Mj.a.t(bundle3, str)) {
                Mj.a.s(bundle3);
                Bundle C9 = Mj.a.C(bundle3, str);
                if (C9 == null) {
                    C9 = A2.k.f((Pair[]) Arrays.copyOf(new Pair[0], 0));
                }
                bundle3.remove(str);
                Mj.a.s(bundle3);
                if (Mj.a.G(bundle3)) {
                    a0Var.f21702c = null;
                }
                bundle2 = C9;
            }
        }
        V c2 = g0.c(bundle2, bundle);
        linkedHashMap.put(str, c2);
        return c2;
    }

    public static final void b(m4.f fVar) {
        EnumC1343q b7 = fVar.getLifecycle().b();
        if (b7 != EnumC1343q.f21741b && b7 != EnumC1343q.f21742c) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (fVar.getSavedStateRegistry().b() == null) {
            a0 a0Var = new a0(fVar.getSavedStateRegistry(), (n0) fVar);
            fVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", a0Var);
            fVar.getLifecycle().a(new W(a0Var));
        }
    }

    public static final InterfaceC1349x c(View view) {
        Intrinsics.d(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            InterfaceC1349x interfaceC1349x = tag instanceof InterfaceC1349x ? (InterfaceC1349x) tag : null;
            if (interfaceC1349x != null) {
                return interfaceC1349x;
            }
            Object y6 = Zl.b.y(view);
            view = y6 instanceof View ? (View) y6 : null;
        }
        return null;
    }

    public static final n0 d(View view) {
        Intrinsics.d(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            n0 n0Var = tag instanceof n0 ? (n0) tag : null;
            if (n0Var != null) {
                return n0Var;
            }
            Object y6 = Zl.b.y(view);
            view = y6 instanceof View ? (View) y6 : null;
        }
        return null;
    }

    public static final b0 e(n0 n0Var) {
        return (b0) io.sentry.util.g.g(n0Var, new Y(), 4).a(kotlin.jvm.internal.w.f50902a.b(b0.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final void f(View view, InterfaceC1349x interfaceC1349x) {
        Intrinsics.d(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, interfaceC1349x);
    }

    public static final void g(View view, n0 n0Var) {
        Intrinsics.d(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, n0Var);
    }
}
