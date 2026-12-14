package dc;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;

/* loaded from: classes3.dex */
public final class O0 extends AbstractC2947z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final m1 f41979a = new m1(Double.valueOf(0.0d));

    /* renamed from: b, reason: collision with root package name */
    public static final m1 f41980b = new m1(Double.valueOf(2.147483647E9d));

    @Override // dc.AbstractC2947z0
    public final j1 b(I7 i72, j1... j1VarArr) {
        double d7;
        double d8;
        Preconditions.checkArgument(true);
        j1 j1Var = j1VarArr.length > 0 ? j1VarArr[0] : f41979a;
        j1 j1Var2 = j1VarArr.length > 1 ? j1VarArr[1] : f41980b;
        if ((j1Var instanceof m1) && !Double.isNaN(((m1) j1Var).f42179b.doubleValue()) && (j1Var2 instanceof m1) && !Double.isNaN(((m1) j1Var2).f42179b.doubleValue()) && AbstractC2931r0.y(j1Var, j1Var2)) {
            d7 = ((m1) j1Var).f42179b.doubleValue();
            d8 = ((m1) j1Var2).f42179b.doubleValue();
        } else {
            d7 = 0.0d;
            d8 = 2.147483647E9d;
        }
        return new m1(Double.valueOf(Math.round(((d8 - d7) * Math.random()) + d7)));
    }
}
