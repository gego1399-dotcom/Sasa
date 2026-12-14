package Rk;

import Qk.AbstractC0722c;
import Qk.F;
import Qk.P;
import Qk.a0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a extends AbstractC0722c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f14584a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f14585b;

    public a(b bVar, a0 a0Var) {
        this.f14584a = bVar;
        this.f14585b = a0Var;
    }

    @Override // Qk.AbstractC0722c
    public final Tk.d y(P state, Tk.c type) {
        Intrinsics.d(state, "state");
        Intrinsics.d(type, "type");
        b bVar = this.f14584a;
        F R5 = bVar.R(type);
        Intrinsics.b(R5, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
        F u = bVar.u(this.f14585b.g(1, R5));
        Intrinsics.checkNotNull(u);
        return u;
    }
}
