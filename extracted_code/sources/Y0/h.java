package y0;

import androidx.compose.ui.platform.AndroidComposeView;
import y.C5248F;
import y.C5253K;
import y.T;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final l f57986a;

    /* renamed from: b, reason: collision with root package name */
    public final AndroidComposeView f57987b;

    /* renamed from: c, reason: collision with root package name */
    public final C5253K f57988c;

    /* renamed from: d, reason: collision with root package name */
    public final C5253K f57989d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f57990e;

    public h(l lVar, AndroidComposeView androidComposeView) {
        this.f57986a = lVar;
        this.f57987b = androidComposeView;
        C5253K c5253k = T.f57899a;
        this.f57988c = new C5253K();
        this.f57989d = new C5253K();
    }

    public final void a() {
        if (this.f57990e) {
            return;
        }
        v9.x xVar = new v9.x(0, this, h.class, "invalidateNodes", "invalidateNodes()V", 0, 4);
        C5248F c5248f = this.f57987b.f21074k1;
        if (c5248f.c(xVar) < 0) {
            c5248f.g(xVar);
        }
        this.f57990e = true;
    }
}
