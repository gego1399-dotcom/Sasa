package dc;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;

/* loaded from: classes3.dex */
public final class R0 extends AbstractC2947z0 {

    /* renamed from: a, reason: collision with root package name */
    public final sc.n f41984a;

    /* renamed from: b, reason: collision with root package name */
    public final C2906e0 f41985b;

    public R0(sc.n nVar, C2906e0 c2906e0) {
        this.f41984a = nVar;
        this.f41985b = c2906e0;
    }

    @Override // dc.AbstractC2947z0
    public final j1 b(I7 i72, j1... j1VarArr) {
        boolean z5 = true;
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(j1VarArr.length == 1 || j1VarArr.length == 2);
        Preconditions.checkArgument(j1VarArr[0] instanceof s1);
        int length = j1VarArr.length;
        o1 o1Var = o1.f42197h;
        j1 j1Var = length > 1 ? j1VarArr[1] : o1Var;
        if (j1Var != o1Var && !(j1Var instanceof q1)) {
            z5 = false;
        }
        Preconditions.checkArgument(z5);
        C2894M c2894m = (C2894M) this.f41985b.f42074b.f22497k;
        try {
            this.f41984a.k(c2894m.f41963d, ((s1) j1VarArr[0]).f42259b, j1Var != o1Var ? AbstractC2931r0.L(((q1) j1Var).f42138a) : null, c2894m.f41962c.getTime());
            return o1Var;
        } catch (RemoteException e10) {
            String valueOf = String.valueOf(e10.getMessage());
            AbstractC2931r0.t(valueOf.length() != 0 ? "Error calling measurement proxy:".concat(valueOf) : new String("Error calling measurement proxy:"));
            return o1Var;
        }
    }
}
