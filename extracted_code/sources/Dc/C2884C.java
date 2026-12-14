package dc;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.util.Locale;

/* renamed from: dc.C, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2884C extends AbstractC2903d {

    /* renamed from: c, reason: collision with root package name */
    public String f41895c;

    /* renamed from: d, reason: collision with root package name */
    public String f41896d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f41897e;

    /* renamed from: f, reason: collision with root package name */
    public int f41898f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f41899g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f41900h;

    @Override // dc.AbstractC2903d
    public final void c3() {
        ApplicationInfo applicationInfo;
        int i10;
        C2907f c2907f = (C2907f) this.f1059a;
        Context context = (Context) c2907f.f42076a;
        C2936u c2936u = null;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e10) {
            W2("PackageManager doesn't know about the app package", e10);
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            Z2("Couldn't get ApplicationInfo to load global config");
            return;
        }
        Bundle bundle = applicationInfo.metaData;
        if (bundle == null || (i10 = bundle.getInt("com.google.android.gms.analytics.globalConfigResource")) <= 0) {
            return;
        }
        V2.r rVar = new V2.r(c2907f);
        C2934t c2934t = new C2934t(c2907f);
        c2934t.f42260b = rVar;
        try {
            c2936u = c2934t.b3(((Context) ((C2907f) c2934t.f1059a).f42077b).getResources().getXml(i10));
        } catch (Resources.NotFoundException e11) {
            c2934t.W2("inflate() called with unknown resourceId", e11);
        }
        if (c2936u != null) {
            Y2("Loading global XML config values");
            String str = (String) c2936u.f42265c;
            if (str != null) {
                this.f41896d = str;
                P2(str, "XML config - app name");
            }
            String str2 = (String) c2936u.f42266d;
            if (str2 != null) {
                this.f41895c = str2;
                P2(str2, "XML config - app version");
            }
            String str3 = (String) c2936u.f42267e;
            if (str3 != null) {
                String lowerCase = str3.toLowerCase(Locale.US);
                int i11 = "verbose".equals(lowerCase) ? 0 : "info".equals(lowerCase) ? 1 : "warning".equals(lowerCase) ? 2 : UiComponentContainer.RESULT_ERROR.equals(lowerCase) ? 3 : -1;
                if (i11 >= 0) {
                    N2(Integer.valueOf(i11), "XML config - log level");
                }
            }
            int i12 = c2936u.f42263a;
            if (i12 >= 0) {
                this.f41898f = i12;
                this.f41897e = true;
                P2(Integer.valueOf(i12), "XML config - dispatch period (sec)");
            }
            int i13 = c2936u.f42264b;
            if (i13 != -1) {
                boolean z5 = i13 == 1;
                this.f41900h = z5;
                this.f41899g = true;
                P2(Boolean.valueOf(z5), "XML config - dry run");
            }
        }
    }
}
