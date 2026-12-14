package io.sentry;

/* loaded from: classes4.dex */
public final /* synthetic */ class t1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49538a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1 f49539b;

    public /* synthetic */ t1(v1 v1Var, int i10) {
        this.f49538a = i10;
        this.f49539b = v1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f49538a) {
            case 0:
                v1 v1Var = this.f49539b;
                B1 status = v1Var.getStatus();
                if (status == null) {
                    status = B1.OK;
                }
                v1Var.t(status, null);
                v1Var.f49649l.set(false);
                break;
            default:
                v1 v1Var2 = this.f49539b;
                B1 status2 = v1Var2.getStatus();
                if (status2 == null) {
                    status2 = B1.DEADLINE_EXCEEDED;
                }
                v1Var2.d(status2, v1Var2.f49653r.f48023g != null, null);
                v1Var2.m.set(false);
                break;
        }
    }
}
