package dc;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.recaptcha.internal.I7;

/* loaded from: classes3.dex */
public final class K0 implements InterfaceC2945y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41951a = 1;

    /* renamed from: b, reason: collision with root package name */
    public Object f41952b;

    public /* synthetic */ K0() {
    }

    @Override // dc.InterfaceC2945y0
    public final j1 a(I7 i72, j1... j1VarArr) {
        switch (this.f41951a) {
            case 0:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return (j1) this.f41952b;
            default:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return new m1(Double.valueOf(((Clock) this.f41952b).currentTimeMillis()));
        }
    }

    public K0(s1 s1Var) {
        this.f41952b = (j1) Preconditions.checkNotNull(s1Var);
    }
}
