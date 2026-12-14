package Cj;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;

/* loaded from: classes4.dex */
public abstract class h extends g implements kotlin.jvm.internal.g {

    /* renamed from: j, reason: collision with root package name */
    public final int f2764j;

    public h(int i10, Continuation continuation) {
        super(continuation);
        this.f2764j = i10;
    }

    @Override // kotlin.jvm.internal.g
    public final int getArity() {
        return this.f2764j;
    }

    @Override // Cj.a
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String j10 = w.f50902a.j(this);
        Intrinsics.c(j10, "renderLambdaToString(...)");
        return j10;
    }
}
