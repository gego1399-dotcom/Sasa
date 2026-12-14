package h0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class B0 extends r0.x {

    /* renamed from: c, reason: collision with root package name */
    public float f45706c;

    public B0(float f6, long j10) {
        super(j10);
        this.f45706c = f6;
    }

    @Override // r0.x
    public final void a(r0.x xVar) {
        Intrinsics.b(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f45706c = ((B0) xVar).f45706c;
    }

    @Override // r0.x
    public final r0.x b(long j10) {
        return new B0(this.f45706c, j10);
    }
}
