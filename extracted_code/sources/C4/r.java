package C4;

import D4.E;
import android.content.Context;
import android.util.Log;
import android.webkit.WebResourceResponse;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* loaded from: classes3.dex */
public final class r implements t {

    /* renamed from: a, reason: collision with root package name */
    public final E f2561a;

    public r(Context context) {
        this.f2561a = new E(1, context);
    }

    @Override // C4.t
    public final WebResourceResponse handle(String str) {
        try {
            E e10 = this.f2561a;
            String substring = (str.length() <= 1 || str.charAt(0) != '/') ? str : str.substring(1);
            InputStream open = ((Context) e10.f3296b).getAssets().open(substring, 2);
            if (substring.endsWith(".svgz")) {
                open = new GZIPInputStream(open);
            }
            return new WebResourceResponse(E.j(str), null, open);
        } catch (IOException e11) {
            Log.e("WebViewAssetLoader", "Error opening asset path: " + str, e11);
            return new WebResourceResponse(null, null, null);
        }
    }
}
