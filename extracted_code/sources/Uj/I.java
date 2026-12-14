package Uj;

import Rj.InterfaceC0853i;
import kotlin.Unit;

/* loaded from: classes4.dex */
public final class I extends j0 implements InterfaceC0853i {

    /* renamed from: i, reason: collision with root package name */
    public final J f16259i;

    public I(J j10) {
        this.f16259i = j10;
    }

    @Override // Rj.p
    public final Rj.x d() {
        return this.f16259i;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((I) this.f16259i.f16260o.getValue()).call(obj);
        return Unit.INSTANCE;
    }

    @Override // Uj.f0
    public final l0 x() {
        return this.f16259i;
    }
}
