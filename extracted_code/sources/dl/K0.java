package dl;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003¨\u0006\u0004"}, d2 = {"Ldl/K0;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Ldl/z;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class K0 extends CancellationException implements InterfaceC3073z {

    /* renamed from: a, reason: collision with root package name */
    public final transient InterfaceC3061p0 f42953a;

    public K0(String str, InterfaceC3061p0 interfaceC3061p0) {
        super(str);
        this.f42953a = interfaceC3061p0;
    }

    @Override // dl.InterfaceC3073z
    public final Throwable a() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        K0 k02 = new K0(message, this.f42953a);
        k02.initCause(this);
        return k02;
    }
}
