package D4;

import android.webkit.ServiceWorkerClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;

/* renamed from: D4.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0260h extends ServiceWorkerClient {

    /* renamed from: a, reason: collision with root package name */
    public final C4.h f3307a;

    public C0260h(C4.h hVar) {
        this.f3307a = hVar;
    }

    @Override // android.webkit.ServiceWorkerClient
    public final WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) {
        return this.f3307a.shouldInterceptRequest(webResourceRequest);
    }
}
