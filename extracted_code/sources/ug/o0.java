package ug;

/* loaded from: classes4.dex */
public final /* synthetic */ class o0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55726a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0 f55727b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f55728c;

    public /* synthetic */ o0(v0 v0Var, String str, int i10) {
        this.f55726a = i10;
        this.f55727b = v0Var;
        this.f55728c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f55726a) {
            case 0:
                N n = this.f55727b.f55793f;
                if (n != null) {
                    n.a(this.f55728c, false, null, new n0(4));
                    break;
                }
                break;
            default:
                N n3 = this.f55727b.f55793f;
                if (n3 != null) {
                    n3.a(this.f55728c, true, null, new n0(5));
                    break;
                }
                break;
        }
    }
}
