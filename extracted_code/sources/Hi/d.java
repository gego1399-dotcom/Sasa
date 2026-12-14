package Hi;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d implements Ui.c {
    @Override // Ui.c
    public final void c2(Object instance) {
        Intrinsics.d(instance, "instance");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    @Override // Ui.c
    public final Object k1() {
        return new char[2048];
    }
}
