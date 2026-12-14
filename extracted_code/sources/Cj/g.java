package Cj;

import Aj.k;
import Aj.l;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public abstract class g extends a {
    public g(Continuation continuation) {
        super(continuation);
        if (continuation != null && continuation.getContext() != l.f841a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final k getContext() {
        return l.f841a;
    }
}
