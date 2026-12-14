package ci;

import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class S0 {
    public static final void a(Function1 callback, C1628i c1628i) {
        Intrinsics.d(callback, "callback");
        Result.Companion companion = Result.INSTANCE;
        callback.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(c1628i))));
    }

    public static final void b(Function1 callback, Serializable serializable) {
        Intrinsics.d(callback, "callback");
        callback.invoke(Result.m65boximpl(Result.m66constructorimpl(serializable)));
    }
}
