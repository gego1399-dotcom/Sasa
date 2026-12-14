package androidx.appcompat.widget;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class K implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20398a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20399b;

    public /* synthetic */ K(int i10, Object obj) {
        this.f20398a = i10;
        this.f20399b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f20398a) {
            case 0:
                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) this.f20399b;
                if (!appCompatSpinner.getInternalPopup().a()) {
                    appCompatSpinner.f20331f.j(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            default:
                Q q5 = (Q) this.f20399b;
                AppCompatSpinner appCompatSpinner2 = q5.f20430G;
                q5.getClass();
                if (!appCompatSpinner2.isAttachedToWindow() || !appCompatSpinner2.getGlobalVisibleRect(q5.f20428E)) {
                    q5.dismiss();
                    break;
                } else {
                    q5.s();
                    q5.b();
                    break;
                }
                break;
        }
    }
}
