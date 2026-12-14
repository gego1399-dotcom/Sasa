package androidx.fragment.app;

import android.view.ViewGroup;
import e.C3080a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class G0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f21433a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f21434b;

    public final void a(ViewGroup container) {
        Intrinsics.d(container, "container");
        if (!this.f21434b) {
            c(container);
        }
        this.f21434b = true;
    }

    public boolean b() {
        return this instanceof C1304g;
    }

    public abstract void c(ViewGroup viewGroup);

    public abstract void d(ViewGroup viewGroup);

    public void e(C3080a c3080a, ViewGroup container) {
        Intrinsics.d(container, "container");
    }

    public void f(ViewGroup container) {
        Intrinsics.d(container, "container");
    }

    public final void g(ViewGroup container) {
        Intrinsics.d(container, "container");
        if (!this.f21433a) {
            f(container);
        }
        this.f21433a = true;
    }
}
