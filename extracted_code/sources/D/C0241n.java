package D;

import A0.C0076u;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;

/* renamed from: D.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0241n {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2967a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4633e f2968b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2969c;

    /* renamed from: d, reason: collision with root package name */
    public final I.b0 f2970d;

    public C0241n(Context context, InterfaceC4633e interfaceC4633e, long j10, I.b0 b0Var) {
        this.f2967a = context;
        this.f2968b = interfaceC4633e;
        this.f2969c = j10;
        this.f2970d = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C0241n.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory");
        C0241n c0241n = (C0241n) obj;
        return Intrinsics.areEqual(this.f2967a, c0241n.f2967a) && Intrinsics.areEqual(this.f2968b, c0241n.f2968b) && C0076u.c(this.f2969c, c0241n.f2969c) && Intrinsics.areEqual(this.f2970d, c0241n.f2970d);
    }

    public final int hashCode() {
        int hashCode = (this.f2968b.hashCode() + (this.f2967a.hashCode() * 31)) * 31;
        int i10 = C0076u.f327i;
        return this.f2970d.hashCode() + A.B.f(hashCode, 31, this.f2969c);
    }
}
