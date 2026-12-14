package lj;

import java.util.Timer;

/* renamed from: lj.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4170e implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51488a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Timer f51489b;

    public /* synthetic */ C4170e(Timer timer, int i10) {
        this.f51488a = i10;
        this.f51489b = timer;
    }

    @Override // lj.j
    public final void destroy() {
        switch (this.f51488a) {
            case 0:
                this.f51489b.cancel();
                break;
            default:
                this.f51489b.cancel();
                break;
        }
    }
}
