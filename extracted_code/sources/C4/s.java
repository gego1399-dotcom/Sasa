package C4;

import D4.E;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.webkit.WebResourceResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* loaded from: classes3.dex */
public final class s implements t {

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f2562c = {"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2563a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2564b;

    public s(Context context) {
        this.f2564b = new E(1, context);
    }

    public boolean a(Context context) {
        String f6 = E.f((File) this.f2564b);
        String f10 = E.f(context.getCacheDir());
        String f11 = E.f(context.getDataDir());
        if ((!f6.startsWith(f10) && !f6.startsWith(f11)) || f6.equals(f10) || f6.equals(f11)) {
            return false;
        }
        for (int i10 = 0; i10 < 5; i10++) {
            if (f6.startsWith(f11 + f2562c[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // C4.t
    public final WebResourceResponse handle(String str) {
        File file;
        switch (this.f2563a) {
            case 0:
                File file2 = (File) this.f2564b;
                try {
                    String f6 = E.f(file2);
                    String canonicalPath = new File(file2, str).getCanonicalPath();
                    file = canonicalPath.startsWith(f6) ? new File(canonicalPath) : null;
                } catch (IOException e10) {
                    Log.e("WebViewAssetLoader", "Error opening the requested path: " + str, e10);
                }
                if (file == null) {
                    Log.e("WebViewAssetLoader", String.format("The requested file: %s is outside the mounted directory: %s", str, file2));
                    break;
                } else {
                    InputStream fileInputStream = new FileInputStream(file);
                    if (file.getPath().endsWith(".svgz")) {
                        fileInputStream = new GZIPInputStream(fileInputStream);
                    }
                    break;
                }
            default:
                try {
                    break;
                } catch (Resources.NotFoundException e11) {
                    Log.e("WebViewAssetLoader", "Resource not found from the path: " + str, e11);
                    return new WebResourceResponse(null, null, null);
                } catch (IOException e12) {
                    Log.e("WebViewAssetLoader", "Error opening resource from the path: " + str, e12);
                    return new WebResourceResponse(null, null, null);
                }
        }
        return new WebResourceResponse(null, null, null);
    }

    public s(Context context, File file) {
        try {
            this.f2564b = new File(E.f(file));
            if (a(context)) {
                return;
            }
            throw new IllegalArgumentException("The given directory \"" + file + "\" doesn't exist under an allowed app internal storage directory");
        } catch (IOException e10) {
            throw new IllegalArgumentException("Failed to resolve the canonical path for the given directory: " + file.getPath(), e10);
        }
    }
}
