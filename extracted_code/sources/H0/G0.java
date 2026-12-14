package h0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class G0 extends r0.x {

    /* renamed from: c, reason: collision with root package name */
    public Object f45726c;

    public G0(long j10, Object obj) {
        super(j10);
        this.f45726c = obj;
    }

    @Override // r0.x
    public final void a(r0.x xVar) {
        Intrinsics.b(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f45726c = ((G0) xVar).f45726c;
    }

    @Override // r0.x
    public final r0.x b(long j10) {
        return new G0(r0.n.k().g(), this.f45726c);
    }
}
