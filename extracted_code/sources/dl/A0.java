package dl;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final class A0 extends Aj.a implements InterfaceC3061p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final A0 f42924a = new A0(C3059o0.f43021a);

    @Override // dl.InterfaceC3061p0
    public final void b(CancellationException cancellationException) {
    }

    @Override // dl.InterfaceC3061p0
    public final al.k d() {
        return al.d.f20061a;
    }

    @Override // dl.InterfaceC3061p0
    public final Y e(boolean z5, boolean z6, Function1 function1) {
        return B0.f42927a;
    }

    @Override // dl.InterfaceC3061p0
    public final CancellationException f() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // dl.InterfaceC3061p0
    public final boolean i() {
        return true;
    }

    @Override // dl.InterfaceC3061p0
    public final boolean isCancelled() {
        return false;
    }

    @Override // dl.InterfaceC3061p0
    public final Y l(Function1 function1) {
        return B0.f42927a;
    }

    @Override // dl.InterfaceC3061p0
    public final Object p(Continuation continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // dl.InterfaceC3061p0
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // dl.InterfaceC3061p0
    public final InterfaceC3062q u(w0 w0Var) {
        return B0.f42927a;
    }
}
