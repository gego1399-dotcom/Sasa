package D4;

import android.webkit.SafeBrowsingResponse;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;

/* loaded from: classes3.dex */
public final class m extends C4.f {

    /* renamed from: a, reason: collision with root package name */
    public SafeBrowsingResponse f3313a;

    /* renamed from: b, reason: collision with root package name */
    public SafeBrowsingResponseBoundaryInterface f3314b;

    @Override // C4.f
    public final void a(boolean z5) {
        C0254b c0254b = z.f3360o;
        if (c0254b.a()) {
            AbstractC0256d.f(c(), z5);
        } else {
            if (!c0254b.b()) {
                throw z.a();
            }
            b().showInterstitial(z5);
        }
    }

    public final SafeBrowsingResponseBoundaryInterface b() {
        if (this.f3314b == null) {
            H h6 = A.f3291a;
            this.f3314b = (SafeBrowsingResponseBoundaryInterface) Zl.b.m(SafeBrowsingResponseBoundaryInterface.class, h6.f3301a.convertSafeBrowsingResponse(this.f3313a));
        }
        return this.f3314b;
    }

    public final SafeBrowsingResponse c() {
        if (this.f3313a == null) {
            this.f3313a = A.f3291a.a(Proxy.getInvocationHandler(this.f3314b));
        }
        return this.f3313a;
    }
}
