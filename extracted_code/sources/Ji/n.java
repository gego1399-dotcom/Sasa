package ji;

import Rh.J;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class n implements Sh.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50123a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f50124b;

    public /* synthetic */ n(int i10, Object obj) {
        this.f50123a = i10;
        this.f50124b = obj;
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        switch (this.f50123a) {
            case 0:
                J j10 = ((C3946B) this.f50124b).f50074a;
                j10.f14492b = null;
                j10.g0();
                break;
            default:
                ((tg.i) this.f50124b).f55219b.f55202i = null;
                break;
        }
    }

    @Override // Sh.i
    public final void onListen(Object obj, Sh.g gVar) {
        switch (this.f50123a) {
            case 0:
                Zg.a aVar = new Zg.a(25, (Sh.h) gVar);
                C3946B c3946b = (C3946B) this.f50124b;
                Intrinsics.checkNotNull(aVar);
                J j10 = c3946b.f50074a;
                j10.f14492b = aVar;
                j10.g0();
                break;
            default:
                ((tg.i) this.f50124b).f55219b.f55202i = (Sh.h) gVar;
                break;
        }
    }
}
