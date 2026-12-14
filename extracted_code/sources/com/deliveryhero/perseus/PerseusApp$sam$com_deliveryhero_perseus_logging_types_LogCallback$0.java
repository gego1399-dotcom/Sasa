package com.deliveryhero.perseus;

import Kj.n;
import com.deliveryhero.perseus.logging.types.LogCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusApp$sam$com_deliveryhero_perseus_logging_types_LogCallback$0 implements LogCallback, kotlin.jvm.internal.f {
    private final /* synthetic */ n function;

    public PerseusApp$sam$com_deliveryhero_perseus_logging_types_LogCallback$0(n function) {
        Intrinsics.d(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof LogCallback) && (obj instanceof kotlin.jvm.internal.f)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((kotlin.jvm.internal.f) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.f
    public final kotlin.e getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.deliveryhero.perseus.logging.types.LogCallback
    public final /* synthetic */ void invoke(String str, Throwable th2, int i10) {
        this.function.invoke(str, th2, Integer.valueOf(i10));
    }
}
