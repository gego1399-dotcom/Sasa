package dl;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Ldl/Q;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Q extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f42963a;

    public Q(Throwable th2, AbstractC3026C abstractC3026C, Aj.k kVar) {
        super("Coroutine dispatcher " + abstractC3026C + " threw an exception, context = " + kVar, th2);
        this.f42963a = th2;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f42963a;
    }
}
