package I2;

import android.util.Pair;
import c3.C1550C;
import c3.C1580y;

/* loaded from: classes3.dex */
public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7191a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f7192b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pair f7193c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1580y f7194d;

    public /* synthetic */ e0(i0 i0Var, Pair pair, C1580y c1580y, int i10) {
        this.f7191a = i10;
        this.f7192b = i0Var;
        this.f7193c = pair;
        this.f7194d = c1580y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7191a) {
            case 0:
                J2.d dVar = this.f7192b.f7251b.f7275h;
                Pair pair = this.f7193c;
                int intValue = ((Integer) pair.first).intValue();
                C1550C c1550c = (C1550C) pair.second;
                c1550c.getClass();
                dVar.e(intValue, c1550c, this.f7194d);
                break;
            default:
                J2.d dVar2 = this.f7192b.f7251b.f7275h;
                Pair pair2 = this.f7193c;
                dVar2.d(((Integer) pair2.first).intValue(), (C1550C) pair2.second, this.f7194d);
                break;
        }
    }
}
