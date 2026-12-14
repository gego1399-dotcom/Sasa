package dc;

import android.os.Build;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;

/* loaded from: classes3.dex */
public final class L0 implements InterfaceC2945y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41958a;

    /* renamed from: b, reason: collision with root package name */
    public final String f41959b;

    public L0(int i10) {
        this.f41958a = i10;
        switch (i10) {
            case 1:
                this.f41959b = Build.MODEL;
                break;
            default:
                this.f41959b = Build.BRAND;
                break;
        }
    }

    @Override // dc.InterfaceC2945y0
    public final j1 a(I7 i72, j1... j1VarArr) {
        switch (this.f41958a) {
            case 0:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                break;
            default:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                break;
        }
        return new s1(this.f41959b);
    }
}
