package dl;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t0 extends C3056n {

    /* renamed from: i, reason: collision with root package name */
    public final w0 f43028i;

    public t0(Continuation continuation, w0 w0Var) {
        super(1, continuation);
        this.f43028i = w0Var;
    }

    @Override // dl.C3056n
    public final Throwable q(w0 w0Var) {
        Throwable c2;
        w0 w0Var2 = this.f43028i;
        w0Var2.getClass();
        Object obj = w0.f43044a.get(w0Var2);
        return (!(obj instanceof v0) || (c2 = ((v0) obj).c()) == null) ? obj instanceof C3070w ? ((C3070w) obj).f43043a : w0Var.f() : c2;
    }

    @Override // dl.C3056n
    public final String z() {
        return "AwaitContinuation";
    }
}
