package dl;

import kotlin.jvm.functions.Function1;

/* renamed from: dl.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3050k implements InterfaceC3052l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43009a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f43010b;

    public /* synthetic */ C3050k(int i10, Object obj) {
        this.f43009a = i10;
        this.f43010b = obj;
    }

    @Override // dl.InterfaceC3052l
    public final void a(Throwable th2) {
        switch (this.f43009a) {
            case 0:
                ((Function1) this.f43010b).invoke(th2);
                break;
            default:
                ((Y) this.f43010b).dispose();
                break;
        }
    }

    public final String toString() {
        switch (this.f43009a) {
            case 0:
                return "CancelHandler.UserSupplied[" + ((Function1) this.f43010b).getClass().getSimpleName() + '@' + J.p(this) + ']';
            default:
                return "DisposeOnCancel[" + ((Y) this.f43010b) + ']';
        }
    }
}
