package gl;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f0 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45609a;

    @Override // gl.e0
    public final InterfaceC3447i a(hl.C c2) {
        switch (this.f45609a) {
            case 0:
                return new O9.g(1, c0.f45596a);
            default:
                return new S4.j(new com.shakebugs.shake.internal.V(c2, (Continuation) null, 10));
        }
    }

    public final String toString() {
        switch (this.f45609a) {
            case 0:
                return "SharingStarted.Eagerly";
            default:
                return "SharingStarted.Lazily";
        }
    }
}
