package i4;

import dl.J;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import q4.InterfaceC4643a;
import q4.InterfaceC4644b;

/* loaded from: classes.dex */
public final class s implements InterfaceC3683b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4644b f46915a;

    /* renamed from: b, reason: collision with root package name */
    public final String f46916b;

    /* renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.internal.i f46917c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f46918d = LazyKt.lazy(new q(0, this));

    /* JADX WARN: Multi-variable type inference failed */
    public s(InterfaceC4644b interfaceC4644b, String str, Function2 function2) {
        this.f46915a = interfaceC4644b;
        this.f46916b = str;
        this.f46917c = (kotlin.jvm.internal.i) function2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.i] */
    @Override // i4.InterfaceC3683b
    public final Object V(boolean z5, Function2 function2, Continuation continuation) {
        r rVar = (r) continuation.getContext().get(r.f46913b);
        C3697p c3697p = rVar != null ? rVar.f46914a : null;
        if (c3697p != null) {
            return function2.invoke(c3697p, continuation);
        }
        C3697p c3697p2 = new C3697p(this.f46917c, (InterfaceC4643a) this.f46918d.getValue());
        return J.C(new r(c3697p2), new G4.b(function2, c3697p2, null, 13), continuation);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Lazy lazy = this.f46918d;
        if (lazy.isInitialized()) {
            ((InterfaceC4643a) lazy.getValue()).close();
        }
    }
}
