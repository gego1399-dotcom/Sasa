package hl;

import gl.InterfaceC3448j;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lhl/a;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* renamed from: hl.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3611a extends CancellationException {

    /* renamed from: a, reason: collision with root package name */
    public final transient Object f46435a;

    public C3611a(InterfaceC3448j interfaceC3448j) {
        super("Flow was aborted, no more elements needed");
        this.f46435a = interfaceC3448j;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
