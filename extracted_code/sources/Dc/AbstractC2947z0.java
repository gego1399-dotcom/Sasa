package dc;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;

/* renamed from: dc.z0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2947z0 implements InterfaceC2945y0 {
    @Override // dc.InterfaceC2945y0
    public final j1 a(I7 i72, j1... j1VarArr) {
        Preconditions.checkArgument(i72 != null);
        Preconditions.checkArgument(j1VarArr != null);
        j1[] j1VarArr2 = new j1[j1VarArr.length];
        for (int i10 = 0; i10 < j1VarArr.length; i10++) {
            Preconditions.checkArgument(j1VarArr[i10] != null);
            j1 j1Var = j1VarArr[i10];
            o1 o1Var = o1.f42194e;
            Preconditions.checkArgument(j1Var != o1Var);
            j1 j1Var2 = j1VarArr[i10];
            o1 o1Var2 = o1.f42195f;
            Preconditions.checkArgument(j1Var2 != o1Var2);
            j1VarArr2[i10] = AbstractC2931r0.f(i72, j1VarArr[i10]);
            Preconditions.checkArgument(true);
            Preconditions.checkArgument(j1VarArr2[i10] != o1Var);
            Preconditions.checkArgument(j1VarArr2[i10] != o1Var2);
        }
        j1 b7 = b(i72, j1VarArr2);
        Preconditions.checkState(b7 != null);
        return b7;
    }

    public abstract j1 b(I7 i72, j1... j1VarArr);
}
