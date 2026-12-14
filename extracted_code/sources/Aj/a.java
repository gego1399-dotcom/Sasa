package Aj;

import Rd.A0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class a implements i {
    private final j key;

    public a(j key) {
        Intrinsics.d(key, "key");
        this.key = key;
    }

    @Override // Aj.k
    public <R> R fold(R r5, Function2 operation) {
        Intrinsics.d(operation, "operation");
        return (R) operation.invoke(r5, this);
    }

    @Override // Aj.k
    public /* bridge */ <E extends i> E get(j jVar) {
        return (E) A0.u(this, jVar);
    }

    @Override // Aj.i
    public j getKey() {
        return this.key;
    }

    @Override // Aj.k
    public /* bridge */ k minusKey(j jVar) {
        return A0.G(this, jVar);
    }

    @Override // Aj.k
    public /* bridge */ k plus(k kVar) {
        return A0.L(this, kVar);
    }
}
