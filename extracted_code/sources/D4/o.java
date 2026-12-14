package D4;

import android.webkit.ServiceWorkerController;
import android.webkit.ServiceWorkerWebSettings;
import org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface;

/* loaded from: classes3.dex */
public final class o extends C4.j {

    /* renamed from: a, reason: collision with root package name */
    public ServiceWorkerController f3316a;

    /* renamed from: b, reason: collision with root package name */
    public final ServiceWorkerControllerBoundaryInterface f3317b;

    /* renamed from: c, reason: collision with root package name */
    public final E f3318c;

    public o() {
        z.f3354g.getClass();
        ServiceWorkerController serviceWorkerController = ServiceWorkerController.getInstance();
        this.f3316a = serviceWorkerController;
        this.f3317b = null;
        if (serviceWorkerController == null) {
            this.f3316a = ServiceWorkerController.getInstance();
        }
        ServiceWorkerWebSettings serviceWorkerWebSettings = this.f3316a.getServiceWorkerWebSettings();
        E e10 = new E();
        e10.f3296b = serviceWorkerWebSettings;
        this.f3318c = e10;
    }

    @Override // C4.j
    public final E b() {
        return this.f3318c;
    }

    @Override // C4.j
    public final void c(C4.h hVar) {
        z.f3354g.getClass();
        if (hVar == null) {
            if (this.f3316a == null) {
                this.f3316a = ServiceWorkerController.getInstance();
            }
            this.f3316a.setServiceWorkerClient(null);
        } else {
            if (this.f3316a == null) {
                this.f3316a = ServiceWorkerController.getInstance();
            }
            this.f3316a.setServiceWorkerClient(new C0260h(hVar));
        }
    }
}
