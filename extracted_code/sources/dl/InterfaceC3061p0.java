package dl;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: dl.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC3061p0 extends Aj.i {
    void b(CancellationException cancellationException);

    al.k d();

    Y e(boolean z5, boolean z6, Function1 function1);

    CancellationException f();

    boolean i();

    boolean isCancelled();

    Y l(Function1 function1);

    Object p(Continuation continuation);

    boolean start();

    InterfaceC3062q u(w0 w0Var);
}
