package D4;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class x extends AbstractC0255c {

    /* renamed from: d, reason: collision with root package name */
    public final Pattern f3335d;

    public x() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f3335d = Pattern.compile("\\A\\d+");
    }

    @Override // D4.AbstractC0255c
    public final boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // D4.AbstractC0255c
    public final boolean b() {
        boolean b7 = super.b();
        if (!b7 || Build.VERSION.SDK_INT >= 29) {
            return b7;
        }
        Uri uri = C4.x.f2570a;
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage == null) {
            return false;
        }
        Matcher matcher = this.f3335d.matcher(currentWebViewPackage.versionName);
        return matcher.find() && Integer.parseInt(currentWebViewPackage.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
