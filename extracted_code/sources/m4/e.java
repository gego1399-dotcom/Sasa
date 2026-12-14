package m4;

import A2.k;
import android.os.Bundle;
import androidx.lifecycle.EnumC1343q;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import o4.C4488a;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final C4488a f51641a;

    /* renamed from: b, reason: collision with root package name */
    public final d f51642b;

    public e(C4488a c4488a) {
        this.f51641a = c4488a;
        this.f51642b = new d(c4488a);
    }

    public final void a() {
        this.f51641a.a();
    }

    public final void b(Bundle bundle) {
        C4488a c4488a = this.f51641a;
        f fVar = c4488a.f53392a;
        if (!c4488a.f53396e) {
            c4488a.a();
        }
        if (fVar.getLifecycle().b().compareTo(EnumC1343q.f21743d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + fVar.getLifecycle().b()).toString());
        }
        if (c4488a.f53398g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundle2 = null;
        if (bundle != null) {
            Mj.a.s(bundle);
            if (Mj.a.t(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundle2 = Mj.a.B(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        c4488a.f53397f = bundle2;
        c4488a.f53398g = true;
    }

    public final void c(Bundle bundle) {
        C4488a c4488a = this.f51641a;
        Bundle f6 = k.f((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle2 = c4488a.f53397f;
        if (bundle2 != null) {
            f6.putAll(bundle2);
        }
        synchronized (c4488a.f53394c) {
            try {
                for (Map.Entry entry : c4488a.f53395d.entrySet()) {
                    String key = (String) entry.getKey();
                    Bundle a2 = ((c) entry.getValue()).a();
                    Intrinsics.d(key, "key");
                    f6.putBundle(key, a2);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Mj.a.s(f6);
        if (Mj.a.G(f6)) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", f6);
    }
}
