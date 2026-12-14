package dc;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.flutter.map.constants.Param;

/* loaded from: classes3.dex */
public final class M0 implements InterfaceC2945y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41967a;

    /* renamed from: b, reason: collision with root package name */
    public Object f41968b;

    /* renamed from: c, reason: collision with root package name */
    public Object f41969c;

    public M0(int i10) {
        this.f41967a = i10;
        switch (i10) {
            case 1:
                break;
            default:
                this.f41968b = Build.MANUFACTURER;
                this.f41969c = Build.MODEL;
                break;
        }
    }

    @Override // dc.InterfaceC2945y0
    public final j1 a(I7 i72, j1... j1VarArr) {
        switch (this.f41967a) {
            case 0:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                String str = (String) this.f41968b;
                String str2 = (String) this.f41969c;
                if (!str2.startsWith(str) && !str.equals(SystemUtils.UNKNOWN)) {
                    str2 = AbstractC1704b.g(str, str2.length() + str.length() + 1, " ", str2);
                }
                return new s1(str2);
            default:
                DisplayMetrics displayMetrics = (DisplayMetrics) this.f41969c;
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                ((WindowManager) ((Context) this.f41968b).getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                return new s1(displayMetrics.widthPixels + Param.f34045X + displayMetrics.heightPixels);
        }
    }
}
