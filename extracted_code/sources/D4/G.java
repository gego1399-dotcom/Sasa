package D4;

import android.webkit.WebViewRenderProcess;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;

/* loaded from: classes3.dex */
public final class G extends C4.y {

    /* renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f3298c = new WeakHashMap();

    /* renamed from: a, reason: collision with root package name */
    public WebViewRendererBoundaryInterface f3299a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f3300b;

    @Override // C4.y
    public final boolean a() {
        C0254b c0254b = z.f3365t;
        if (c0254b.a()) {
            WebViewRenderProcess webViewRenderProcess = (WebViewRenderProcess) this.f3300b.get();
            return webViewRenderProcess != null && webViewRenderProcess.terminate();
        }
        if (c0254b.b()) {
            return this.f3299a.terminate();
        }
        throw z.a();
    }
}
