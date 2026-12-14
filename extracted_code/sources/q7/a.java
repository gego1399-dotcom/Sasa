package q7;

import Gl.A;
import Ig.M;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import v7.C5028a;

/* loaded from: classes3.dex */
public final class a implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54303a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4725d f54304b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4725d f54305c;

    /* renamed from: d, reason: collision with root package name */
    public final C4724c f54306d;

    /* renamed from: e, reason: collision with root package name */
    public final C4724c f54307e;

    public /* synthetic */ a(C4430a c4430a, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, C4724c c4724c, C4724c c4724c2, int i10) {
        this.f54303a = i10;
        this.f54304b = interfaceC4725d;
        this.f54305c = interfaceC4725d2;
        this.f54306d = c4724c;
        this.f54307e = c4724c2;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f54303a) {
            case 0:
                A okHttpClient = (A) this.f54304b.get();
                M moshi = (M) this.f54305c.get();
                String baseUrl = (String) this.f54306d.f54621a;
                String url = (String) this.f54307e.f54621a;
                Intrinsics.d(okHttpClient, "okHttpClient");
                Intrinsics.d(moshi, "moshi");
                Intrinsics.d(baseUrl, "baseUrl");
                Intrinsics.d(url, "url");
                return new C5028a(baseUrl, url, okHttpClient, moshi);
            default:
                A okHttpClient2 = (A) this.f54304b.get();
                M moshi2 = (M) this.f54305c.get();
                String baseUrl2 = (String) this.f54306d.f54621a;
                String url2 = (String) this.f54307e.f54621a;
                Intrinsics.d(okHttpClient2, "okHttpClient");
                Intrinsics.d(moshi2, "moshi");
                Intrinsics.d(baseUrl2, "baseUrl");
                Intrinsics.d(url2, "url");
                return new C5028a(baseUrl2, url2, okHttpClient2, moshi2);
        }
    }
}
