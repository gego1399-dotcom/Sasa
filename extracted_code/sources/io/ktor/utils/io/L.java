package io.ktor.utils.io;

import dl.InterfaceC3073z;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f47652a;

    public L(Throwable th2) {
        this.f47652a = th2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Throwable a(Function1 function1) {
        Throwable th2 = this.f47652a;
        if (th2 == 0) {
            return null;
        }
        return th2 instanceof InterfaceC3073z ? ((InterfaceC3073z) th2).a() : th2 instanceof CancellationException ? kotlin.jvm.internal.k.a(((CancellationException) th2).getMessage(), th2) : (Throwable) function1.invoke(th2);
    }
}
