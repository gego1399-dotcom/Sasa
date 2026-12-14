package dc;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.adjust.sdk.Constants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;

/* loaded from: classes3.dex */
public final class J0 implements InterfaceC2945y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41946a;

    /* renamed from: b, reason: collision with root package name */
    public Context f41947b;

    public /* synthetic */ J0(int i10) {
        this.f41946a = i10;
    }

    @Override // dc.InterfaceC2945y0
    public final j1 a(I7 i72, j1... j1VarArr) {
        String networkOperatorName;
        j1 j1Var;
        switch (this.f41946a) {
            case 0:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return new s1(this.f41947b.getPackageName());
            case 1:
                Context context = this.f41947b;
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                try {
                    PackageManager packageManager = context.getPackageManager();
                    return new s1(packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0)).toString());
                } catch (PackageManager.NameNotFoundException unused) {
                    return new s1("");
                }
            case 2:
                Context context2 = this.f41947b;
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                try {
                    return new m1(Double.valueOf(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode));
                } catch (PackageManager.NameNotFoundException e10) {
                    String packageName = context2.getPackageName();
                    String message = e10.getMessage();
                    StringBuilder sb2 = new StringBuilder(Rh.C.f(Rh.C.f(25, packageName), message));
                    sb2.append("Package name ");
                    sb2.append(packageName);
                    sb2.append(" not found. ");
                    sb2.append(message);
                    AbstractC2931r0.t(sb2.toString());
                    return o1.f42197h;
                }
            case 3:
                Context context3 = this.f41947b;
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                try {
                    return new s1(context3.getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName);
                } catch (PackageManager.NameNotFoundException e11) {
                    String packageName2 = context3.getPackageName();
                    String valueOf = String.valueOf(e11);
                    StringBuilder sb3 = new StringBuilder(valueOf.length() + Rh.C.f(25, packageName2));
                    sb3.append("Package name ");
                    sb3.append(packageName2);
                    sb3.append(" not found. ");
                    sb3.append(valueOf);
                    AbstractC2931r0.t(sb3.toString());
                    return o1.f42197h;
                }
            case 4:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                TelephonyManager telephonyManager = (TelephonyManager) this.f41947b.getSystemService("phone");
                o1 o1Var = o1.f42197h;
                return (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null) ? o1Var : new s1(networkOperatorName);
            case 5:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                String string = Settings.Secure.getString(this.f41947b.getContentResolver(), "android_id");
                if (string == null) {
                    string = "";
                }
                return new s1(string);
            case 6:
                Preconditions.checkArgument(j1VarArr != null);
                String D10 = (j1VarArr.length <= 0 || (j1Var = j1VarArr[0]) == o1.f42197h) ? null : AbstractC2931r0.D(AbstractC2931r0.f(i72, j1Var));
                Context context4 = this.f41947b;
                if (Z.f42032a == null) {
                    synchronized (Z.class) {
                        try {
                            if (Z.f42032a == null) {
                                SharedPreferences sharedPreferences = context4.getSharedPreferences("gtm_install_referrer", 0);
                                if (sharedPreferences != null) {
                                    Z.f42032a = sharedPreferences.getString(Constants.REFERRER, "");
                                } else {
                                    Z.f42032a = "";
                                }
                            }
                        } finally {
                        }
                    }
                }
                String a2 = Z.a(Z.f42032a, D10);
                return a2 != null ? new s1(a2) : o1.f42197h;
            default:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                String string2 = Settings.Secure.getString(this.f41947b.getContentResolver(), "android_id");
                return string2 != null ? new s1(string2) : o1.f42197h;
        }
    }

    public /* synthetic */ J0(Context context, int i10, boolean z5) {
        this.f41946a = i10;
        this.f41947b = context;
    }

    public J0(Context context, int i10) {
        this.f41946a = i10;
        switch (i10) {
            case 3:
                this.f41947b = (Context) Preconditions.checkNotNull(context);
                break;
            case 4:
                this.f41947b = (Context) Preconditions.checkNotNull(context);
                break;
            case 5:
            case 6:
            default:
                this.f41947b = (Context) Preconditions.checkNotNull(context);
                break;
            case 7:
                this.f41947b = (Context) Preconditions.checkNotNull(context);
                break;
        }
    }
}
