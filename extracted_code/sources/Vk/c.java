package Vk;

import Qk.Q;
import Qk.S;
import Qk.U;
import Qk.V;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c extends S {
    @Override // Qk.S
    public final U g(Q key) {
        Intrinsics.d(key, "key");
        Dk.b bVar = key instanceof Dk.b ? (Dk.b) key : null;
        if (bVar == null) {
            return null;
        }
        return bVar.getProjection().c() ? new V(3, bVar.getProjection().b()) : bVar.getProjection();
    }
}
