package Pi;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class k implements Cj.d, Continuation {

    /* renamed from: a, reason: collision with root package name */
    public static final k f12475a = new k();

    @Override // Cj.d
    public final Cj.d getCallerFrame() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final Aj.k getContext() {
        return Aj.l.f841a;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("Failed to capture stack frame. This is usually happens when a coroutine is running so the frame stack is changing quickly and the coroutine debug agent is unable to capture it concurrently. You may retry running your test to see this particular trace.");
    }
}
