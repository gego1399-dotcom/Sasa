package mi;

import android.webkit.JavascriptInterface;
import i3.RunnableC3658B;

/* renamed from: mi.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4324z {

    /* renamed from: a, reason: collision with root package name */
    public final String f52075a;

    /* renamed from: b, reason: collision with root package name */
    public final C4258A f52076b;

    public C4324z(String str, C4258A c4258a) {
        this.f52075a = str;
        this.f52076b = c4258a;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        this.f52076b.f51967a.k(new RunnableC3658B(22, this, str));
    }
}
