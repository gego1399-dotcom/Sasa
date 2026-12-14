package nc;

/* renamed from: nc.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4382f1 extends AbstractC4398l {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f52618e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C4394j1 f52619f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4382f1(C4394j1 c4394j1, C4390i0 c4390i0, int i10) {
        super(c4390i0);
        this.f52618e = i10;
        this.f52619f = c4394j1;
    }

    @Override // nc.AbstractC4398l
    public final void a() {
        switch (this.f52618e) {
            case 0:
                C4394j1 c4394j1 = this.f52619f;
                c4394j1.B();
                if (c4394j1.S()) {
                    S s6 = ((C4390i0) c4394j1.f50144b).f52673g;
                    C4390i0.m(s6);
                    s6.f52434o.b("Inactivity, disconnecting from the service");
                    c4394j1.J();
                    break;
                }
                break;
            default:
                S s10 = ((C4390i0) this.f52619f.f50144b).f52673g;
                C4390i0.m(s10);
                s10.f52431j.b("Tasks have been queued for a long time");
                break;
        }
    }
}
