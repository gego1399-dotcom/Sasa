package q;

import android.view.ActionProvider;
import o2.C4479d;

/* loaded from: classes3.dex */
public final class n implements ActionProvider.VisibilityListener {

    /* renamed from: a, reason: collision with root package name */
    public C4479d f54193a;

    /* renamed from: b, reason: collision with root package name */
    public final ActionProvider f54194b;

    public n(r rVar, ActionProvider actionProvider) {
        this.f54194b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z5) {
        C4479d c4479d = this.f54193a;
        if (c4479d != null) {
            k kVar = ((m) c4479d.f53358b).n;
            kVar.f54149h = true;
            kVar.p(true);
        }
    }
}
