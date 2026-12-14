package dl;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class Z extends AbstractC3066s0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f42972e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f42973f;

    public /* synthetic */ Z(int i10, Object obj) {
        this.f42972e = i10;
        this.f42973f = obj;
    }

    @Override // dl.AbstractC3066s0
    public final boolean j() {
        switch (this.f42972e) {
        }
        return false;
    }

    @Override // dl.AbstractC3066s0
    public final void k(Throwable th2) {
        int i10 = this.f42972e;
        Object obj = this.f42973f;
        switch (i10) {
            case 0:
                ((Y) obj).dispose();
                break;
            case 1:
                ((Function1) obj).invoke(th2);
                break;
            default:
                t0 t0Var = (t0) obj;
                Object obj2 = w0.f43044a.get(h());
                if (!(obj2 instanceof C3070w)) {
                    Result.Companion companion = Result.INSTANCE;
                    t0Var.resumeWith(Result.m66constructorimpl(J.B(obj2)));
                    break;
                } else {
                    Result.Companion companion2 = Result.INSTANCE;
                    t0Var.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(((C3070w) obj2).f43043a)));
                    break;
                }
        }
    }
}
