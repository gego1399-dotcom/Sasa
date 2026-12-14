package Vj;

import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class m extends o implements d {
    @Override // Vj.o, Vj.e
    public final Object call(Object[] args) {
        Intrinsics.d(args, "args");
        c(args);
        ((Field) this.f17083a).set(null, ArraysKt.T(args));
        return Unit.INSTANCE;
    }
}
