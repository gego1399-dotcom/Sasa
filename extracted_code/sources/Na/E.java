package Na;

import android.util.Log;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class E extends G {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10605b;

    public /* synthetic */ E(int i10) {
        this.f10605b = i10;
    }

    @Override // Na.G
    public final String b() {
        switch (this.f10605b) {
            case 0:
                return null;
            case 1:
                return "com.facebook.katana.ProxyAuth";
            case 2:
                return null;
            default:
                return "com.facebook.katana.ProxyAuth";
        }
    }

    @Override // Na.G
    public final String c() {
        switch (this.f10605b) {
            case 0:
                return "com.facebook.arstudio.player";
            case 1:
                return "com.facebook.katana";
            case 2:
                return "com.facebook.orca";
            default:
                return "com.facebook.wakizashi";
        }
    }

    @Override // Na.G
    public void e() {
        switch (this.f10605b) {
            case 1:
                if (ya.o.a().getApplicationInfo().targetSdkVersion >= 30) {
                    ArrayList arrayList = H.f10607a;
                    Log.w("Na.H", "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
                    break;
                }
                break;
        }
    }
}
