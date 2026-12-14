package kotlin;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"kotlin/LazyKt__LazyJVMKt", "kotlin/LazyKt__LazyKt"}, k = 4, mv = {2, 3, 0}, xi = 49)
/* loaded from: classes.dex */
public final class LazyKt extends LazyKt__LazyJVMKt {
    private LazyKt() {
    }

    public static Lazy a(j jVar, Function0 initializer) {
        r rVar = r.f50914a;
        Intrinsics.d(initializer, "initializer");
        int ordinal = jVar.ordinal();
        if (ordinal == 0) {
            return new m(initializer);
        }
        if (ordinal == 1) {
            l lVar = new l();
            lVar.f50905a = initializer;
            lVar.f50906b = rVar;
            return lVar;
        }
        if (ordinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        v vVar = new v();
        vVar.f50955a = initializer;
        vVar.f50956b = rVar;
        return vVar;
    }
}
