package androidx.fragment.app;

import android.view.ViewGroup;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class H0 {

    /* renamed from: a, reason: collision with root package name */
    public int f21435a;

    /* renamed from: b, reason: collision with root package name */
    public int f21436b;

    /* renamed from: c, reason: collision with root package name */
    public final I f21437c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f21438d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f21439e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f21440f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f21441g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f21442h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f21443i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f21444j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f21445k;

    /* renamed from: l, reason: collision with root package name */
    public final r0 f21446l;

    public H0(int i10, int i11, r0 r0Var) {
        AbstractC3533l.p(i10, "finalState");
        AbstractC3533l.p(i11, "lifecycleImpact");
        I fragment = r0Var.f21598c;
        Intrinsics.c(fragment, "fragmentStateManager.fragment");
        AbstractC3533l.p(i10, "finalState");
        AbstractC3533l.p(i11, "lifecycleImpact");
        Intrinsics.d(fragment, "fragment");
        this.f21435a = i10;
        this.f21436b = i11;
        this.f21437c = fragment;
        this.f21438d = new ArrayList();
        this.f21443i = true;
        ArrayList arrayList = new ArrayList();
        this.f21444j = arrayList;
        this.f21445k = arrayList;
        this.f21446l = r0Var;
    }

    public final void a(ViewGroup container) {
        Intrinsics.d(container, "container");
        this.f21442h = false;
        if (this.f21439e) {
            return;
        }
        this.f21439e = true;
        if (this.f21444j.isEmpty()) {
            b();
            return;
        }
        Iterator it = CollectionsKt.G0(this.f21445k).iterator();
        while (it.hasNext()) {
            ((G0) it.next()).a(container);
        }
    }

    public final void b() {
        this.f21442h = false;
        if (!this.f21440f) {
            if (k0.L(2)) {
                toString();
            }
            this.f21440f = true;
            Iterator it = this.f21438d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f21437c.mTransitioning = false;
        this.f21446l.i();
    }

    public final void c(G0 effect) {
        Intrinsics.d(effect, "effect");
        ArrayList arrayList = this.f21444j;
        if (arrayList.remove(effect) && arrayList.isEmpty()) {
            b();
        }
    }

    public final void d(int i10, int i11) {
        AbstractC3533l.p(i10, "finalState");
        AbstractC3533l.p(i11, "lifecycleImpact");
        int d7 = AbstractC3328c.d(i11);
        I i12 = this.f21437c;
        if (d7 == 0) {
            if (this.f21435a != 1) {
                if (k0.L(2)) {
                    Objects.toString(i12);
                    Re.j.v(i10);
                }
                this.f21435a = i10;
                return;
            }
            return;
        }
        if (d7 != 1) {
            if (d7 != 2) {
                return;
            }
            if (k0.L(2)) {
                Objects.toString(i12);
            }
            this.f21435a = 1;
            this.f21436b = 3;
            this.f21443i = true;
            return;
        }
        if (this.f21435a == 1) {
            if (k0.L(2)) {
                Objects.toString(i12);
            }
            this.f21435a = 2;
            this.f21436b = 2;
            this.f21443i = true;
        }
    }

    public final String toString() {
        StringBuilder v10 = Rh.C.v("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        v10.append(Re.j.z(this.f21435a));
        v10.append(" lifecycleImpact = ");
        v10.append(Re.j.y(this.f21436b));
        v10.append(" fragment = ");
        v10.append(this.f21437c);
        v10.append('}');
        return v10.toString();
    }
}
