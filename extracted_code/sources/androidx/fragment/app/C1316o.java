package androidx.fragment.app;

import android.transition.Transition;

/* renamed from: androidx.fragment.app.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1316o extends AbstractC1310j {

    /* renamed from: b, reason: collision with root package name */
    public final Object f21583b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f21584c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f21585d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1316o(H0 h02, boolean z5, boolean z6) {
        super(h02);
        I i10 = h02.f21437c;
        this.f21583b = h02.f21435a == 2 ? z5 ? i10.getReenterTransition() : i10.getEnterTransition() : z5 ? i10.getReturnTransition() : i10.getExitTransition();
        this.f21584c = h02.f21435a == 2 ? z5 ? i10.getAllowReturnTransitionOverlap() : i10.getAllowEnterTransitionOverlap() : true;
        this.f21585d = z6 ? z5 ? i10.getSharedElementReturnTransition() : i10.getSharedElementEnterTransition() : null;
    }

    public final C0 c() {
        Object obj = this.f21583b;
        C0 d7 = d(obj);
        Object obj2 = this.f21585d;
        C0 d8 = d(obj2);
        if (d7 == null || d8 == null || d7 == d8) {
            return d7 == null ? d8 : d7;
        }
        throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f21510a.f21437c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
    }

    public final C0 d(Object obj) {
        if (obj == null) {
            return null;
        }
        A0 a02 = v0.f21635a;
        if (obj instanceof Transition) {
            return a02;
        }
        C0 c0 = v0.f21636b;
        if (c0 != null && c0.g(obj)) {
            return c0;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f21510a.f21437c + " is not a valid framework Transition or AndroidX Transition");
    }

    public final Object e() {
        return this.f21585d;
    }

    public final Object f() {
        return this.f21583b;
    }

    public final boolean g() {
        return this.f21585d != null;
    }
}
