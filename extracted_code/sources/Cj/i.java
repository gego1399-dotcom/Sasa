package Cj;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;

/* loaded from: classes.dex */
public abstract class i extends c implements kotlin.jvm.internal.g {
    private final int arity;

    public i(int i10, Continuation continuation) {
        super(continuation);
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.g
    public int getArity() {
        return this.arity;
    }

    @Override // Cj.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String j10 = w.f50902a.j(this);
        Intrinsics.c(j10, "renderLambdaToString(...)");
        return j10;
    }
}
