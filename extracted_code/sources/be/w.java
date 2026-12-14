package be;

/* loaded from: classes3.dex */
public final class w implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23081a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V2.r f23082b;

    public /* synthetic */ w(V2.r rVar, int i10) {
        this.f23081a = i10;
        this.f23082b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23081a) {
            case 0:
                V2.r rVar = this.f23082b;
                ((x) rVar.f16521c).f23091h.cancel(false);
                x xVar = (x) rVar.f16521c;
                xVar.f23085b = true;
                if (xVar.f23093j.p()) {
                    ((x) rVar.f16521c).f23093j.i("websocket opened", null, new Object[0]);
                }
                ((x) rVar.f16521c).e();
                break;
            default:
                V2.r rVar2 = this.f23082b;
                if (((x) rVar2.f16521c).f23093j.p()) {
                    ((x) rVar2.f16521c).f23093j.i("closed", null, new Object[0]);
                }
                x.a((x) rVar2.f16521c);
                break;
        }
    }
}
