package nc;

import java.util.concurrent.Callable;

/* renamed from: nc.l0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class CallableC4399l0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52729a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f52730b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f52731c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f52732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BinderC4405n0 f52733e;

    public /* synthetic */ CallableC4399l0(BinderC4405n0 binderC4405n0, String str, String str2, String str3, int i10) {
        this.f52729a = i10;
        this.f52730b = str;
        this.f52731c = str2;
        this.f52732d = str3;
        this.f52733e = binderC4405n0;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f52729a) {
            case 0:
                BinderC4405n0 binderC4405n0 = this.f52733e;
                binderC4405n0.f52753a.W();
                C4395k c4395k = binderC4405n0.f52753a.f52282d;
                E1.U(c4395k);
                return c4395k.z0(this.f52730b, this.f52731c, this.f52732d);
            case 1:
                BinderC4405n0 binderC4405n02 = this.f52733e;
                binderC4405n02.f52753a.W();
                C4395k c4395k2 = binderC4405n02.f52753a.f52282d;
                E1.U(c4395k2);
                return c4395k2.z0(this.f52730b, this.f52731c, this.f52732d);
            case 2:
                BinderC4405n0 binderC4405n03 = this.f52733e;
                binderC4405n03.f52753a.W();
                C4395k c4395k3 = binderC4405n03.f52753a.f52282d;
                E1.U(c4395k3);
                return c4395k3.D0(this.f52730b, this.f52731c, this.f52732d);
            default:
                BinderC4405n0 binderC4405n04 = this.f52733e;
                binderC4405n04.f52753a.W();
                C4395k c4395k4 = binderC4405n04.f52753a.f52282d;
                E1.U(c4395k4);
                return c4395k4.D0(this.f52730b, this.f52731c, this.f52732d);
        }
    }
}
