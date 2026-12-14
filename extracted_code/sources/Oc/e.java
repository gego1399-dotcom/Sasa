package Oc;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import e.C3080a;

/* loaded from: classes3.dex */
public final class e implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f11274a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f11275b;

    public e(f fVar, b bVar) {
        this.f11275b = fVar;
        this.f11274a = bVar;
    }

    public final void onBackCancelled() {
        if (this.f11275b.f11273a != null) {
            this.f11274a.b();
        }
    }

    public final void onBackInvoked() {
        this.f11274a.d();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.f11275b.f11273a != null) {
            this.f11274a.a(new C3080a(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.f11275b.f11273a != null) {
            this.f11274a.c(new C3080a(backEvent));
        }
    }
}
