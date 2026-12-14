package D4;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;

/* loaded from: classes3.dex */
public final class y extends C0254b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3336e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(String str, String str2, int i10) {
        super(str, str2, 2);
        this.f3336e = i10;
    }

    @Override // D4.AbstractC0255c
    public final boolean b() {
        switch (this.f3336e) {
            case 0:
                if (!super.b()) {
                    return false;
                }
                Uri uri = C4.x.f2570a;
                PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
                return currentWebViewPackage != null && za.f.W(currentWebViewPackage) >= 636700000;
            case 1:
                if (super.b() && C4.d.b("MULTI_PROCESS")) {
                    return C4.x.h();
                }
                return false;
            default:
                if (C4.d.b("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
