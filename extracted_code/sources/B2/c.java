package B2;

import C2.I;
import E3.x;
import k3.n;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements gd.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1460a;

    public /* synthetic */ c(int i10) {
        this.f1460a = i10;
    }

    @Override // gd.e
    public final Object apply(Object obj) {
        switch (this.f1460a) {
            case 0:
                return Integer.valueOf(((b) obj).f1459r);
            case 1:
                return (x) obj;
            case 2:
                return new J2.d((I) obj);
            default:
                n nVar = (n) obj;
                nVar.getClass();
                return nVar.getClass().getSimpleName();
        }
    }
}
