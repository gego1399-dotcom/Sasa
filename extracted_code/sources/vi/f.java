package vi;

import Aj.k;
import dl.G;
import kotlin.jvm.internal.Intrinsics;
import ui.U;

/* loaded from: classes4.dex */
public final class f implements G {

    /* renamed from: a, reason: collision with root package name */
    public final U f56865a;

    /* renamed from: b, reason: collision with root package name */
    public final k f56866b;

    public f(U httpSendSender, k coroutineContext) {
        Intrinsics.d(httpSendSender, "httpSendSender");
        Intrinsics.d(coroutineContext, "coroutineContext");
        this.f56865a = httpSendSender;
        this.f56866b = coroutineContext;
    }

    @Override // dl.G
    public final k getCoroutineContext() {
        return this.f56866b;
    }
}
