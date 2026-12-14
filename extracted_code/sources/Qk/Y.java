package Qk;

import kotlin.jvm.functions.Function1;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class Y implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (((C5432c) obj) != null) {
            return Boolean.valueOf(!r2.equals(Xj.m.f18473y));
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
    }
}
