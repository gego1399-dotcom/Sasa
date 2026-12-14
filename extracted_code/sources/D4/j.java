package D4;

import io.sentry.C3895y;
import java.net.InetAddress;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3309a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3310b;

    public /* synthetic */ j(int i10, Object obj) {
        this.f3309a = i10;
        this.f3310b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f3309a) {
            case 0:
                return new k((JsReplyProxyBoundaryInterface) this.f3310b);
            case 1:
                WebViewRendererBoundaryInterface webViewRendererBoundaryInterface = (WebViewRendererBoundaryInterface) this.f3310b;
                G g8 = new G();
                g8.f3299a = webViewRendererBoundaryInterface;
                return g8;
            case 2:
                C3895y c3895y = (C3895y) this.f3310b;
                try {
                    c3895y.f49698e.getClass();
                    c3895y.f49695b = InetAddress.getLocalHost().getCanonicalHostName();
                    c3895y.f49696c = System.currentTimeMillis() + c3895y.f49694a;
                    c3895y.f49697d.set(false);
                    return null;
                } catch (Throwable th2) {
                    c3895y.f49697d.set(false);
                    throw th2;
                }
            default:
                return (Integer) ((AtomicReference) this.f3310b).get();
        }
    }
}
