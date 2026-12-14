package Dc;

import android.view.View;

/* loaded from: classes3.dex */
public final class k extends e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f3513a;

    public k(m mVar) {
        this.f3513a = mVar;
    }

    @Override // Dc.e
    public final void b(View view) {
    }

    @Override // Dc.e
    public final void c(View view, int i10) {
        if (i10 == 5) {
            this.f3513a.cancel();
        }
    }
}
