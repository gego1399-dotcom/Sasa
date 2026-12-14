package B0;

import androidx.room.I;

/* loaded from: classes3.dex */
public final /* synthetic */ class m implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f1378b;

    public /* synthetic */ m(q qVar, int i10) {
        this.f1377a = i10;
        this.f1378b = qVar;
    }

    @Override // B0.i
    public final double b(double d7) {
        switch (this.f1377a) {
            case 0:
                return I.S(this.f1378b.f1393k.b(d7), r10.f1387e, r10.f1388f);
            default:
                return this.f1378b.n.b(I.S(d7, r0.f1387e, r0.f1388f));
        }
    }
}
