package U;

import B.C0136g;
import D.f0;
import D.j0;
import android.view.ActionMode;
import android.view.View;
import dl.J;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class g implements W.f {

    /* renamed from: a, reason: collision with root package name */
    public final View f15918a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f15919b;

    /* renamed from: c, reason: collision with root package name */
    public final Function0 f15920c;

    /* renamed from: d, reason: collision with root package name */
    public final j0 f15921d = new j0();

    /* renamed from: e, reason: collision with root package name */
    public final r0.t f15922e = new r0.t(new a(this, 0));

    /* renamed from: f, reason: collision with root package name */
    public final a f15923f = new a(this, 1);

    /* renamed from: g, reason: collision with root package name */
    public final a f15924g = new a(this, 2);

    /* renamed from: h, reason: collision with root package name */
    public ActionMode f15925h;

    /* renamed from: i, reason: collision with root package name */
    public Ch.b f15926i;

    public g(View view, Function1 function1, Function0 function0) {
        this.f15918a = view;
        this.f15919b = function1;
        this.f15920c = function0;
    }

    @Override // W.f
    public final Object a(W.e eVar, Cj.i iVar) {
        f fVar = new f(this, eVar, null, 0);
        f0 f0Var = f0.f2907a;
        j0 j0Var = this.f15921d;
        j0Var.getClass();
        Object k10 = J.k(new C0136g(j0Var, fVar, (Continuation) null), iVar);
        return k10 == Bj.h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }
}
