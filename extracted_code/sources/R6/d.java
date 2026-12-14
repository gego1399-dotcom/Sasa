package R6;

import android.view.View;
import android.view.ViewTreeObserver;
import md.K;

/* loaded from: classes3.dex */
public final class d implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13757a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final View f13758b;

    /* renamed from: c, reason: collision with root package name */
    public Object f13759c;

    public d(e eVar, View view) {
        this.f13759c = eVar;
        this.f13758b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        switch (this.f13757a) {
            case 0:
                Y6.m.f().post(new K(13, this, this, false));
                break;
            default:
                g3.n nVar = (g3.n) this.f13759c;
                if (nVar != null) {
                    nVar.run();
                    this.f13759c = null;
                    this.f13758b.post(new g3.n(2, this));
                    break;
                }
                break;
        }
    }

    public d(View view, g3.n nVar) {
        this.f13758b = view;
        this.f13759c = nVar;
    }
}
