package androidx.lifecycle;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a0 implements m4.c {

    /* renamed from: a, reason: collision with root package name */
    public final m4.d f21700a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f21701b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f21702c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f21703d;

    public a0(m4.d savedStateRegistry, n0 n0Var) {
        Intrinsics.d(savedStateRegistry, "savedStateRegistry");
        this.f21700a = savedStateRegistry;
        this.f21703d = LazyKt.lazy(new B5.Y(13, n0Var));
    }

    @Override // m4.c
    public final Bundle a() {
        Bundle f6 = A2.k.f((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.f21702c;
        if (bundle != null) {
            f6.putAll(bundle);
        }
        for (Map.Entry entry : ((b0) this.f21703d.getValue()).f21705y.entrySet()) {
            String key = (String) entry.getKey();
            Bundle a2 = ((V) entry.getValue()).c().a();
            Mj.a.s(a2);
            if (!Mj.a.G(a2)) {
                Intrinsics.d(key, "key");
                f6.putBundle(key, a2);
            }
        }
        this.f21701b = false;
        return f6;
    }

    public final void b() {
        if (this.f21701b) {
            return;
        }
        Bundle a2 = this.f21700a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle f6 = A2.k.f((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.f21702c;
        if (bundle != null) {
            f6.putAll(bundle);
        }
        if (a2 != null) {
            f6.putAll(a2);
        }
        this.f21702c = f6;
        this.f21701b = true;
    }
}
