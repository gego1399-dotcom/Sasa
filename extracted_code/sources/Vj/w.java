package Vj;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w extends x {
    @Override // Vj.e
    public final Object call(Object[] args) {
        Intrinsics.d(args, "args");
        jc.g.i(this, args);
        Object obj = args[0];
        Object[] A9 = args.length <= 1 ? new Object[0] : ArraysKt.A(1, args.length, args);
        return this.f17091a.invoke(obj, Arrays.copyOf(A9, A9.length));
    }
}
