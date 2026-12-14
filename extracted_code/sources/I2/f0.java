package I2;

import android.util.Pair;
import c3.C1550C;
import c3.C1575t;
import c3.C1580y;

/* loaded from: classes3.dex */
public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7207a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f7208b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pair f7209c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1575t f7210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1580y f7211e;

    public /* synthetic */ f0(i0 i0Var, Pair pair, C1575t c1575t, C1580y c1580y, int i10) {
        this.f7207a = i10;
        this.f7208b = i0Var;
        this.f7209c = pair;
        this.f7210d = c1575t;
        this.f7211e = c1580y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7207a) {
            case 0:
                J2.d dVar = this.f7208b.f7251b.f7275h;
                Pair pair = this.f7209c;
                dVar.a(((Integer) pair.first).intValue(), (C1550C) pair.second, this.f7210d, this.f7211e);
                break;
            default:
                J2.d dVar2 = this.f7208b.f7251b.f7275h;
                Pair pair2 = this.f7209c;
                dVar2.b(((Integer) pair2.first).intValue(), (C1550C) pair2.second, this.f7210d, this.f7211e);
                break;
        }
    }
}
