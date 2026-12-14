package l;

import android.view.MenuItem;
import android.view.Window;
import androidx.appcompat.widget.g1;

/* renamed from: l.H, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4089H implements g1, q.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4090I f51022a;

    public /* synthetic */ C4089H(C4090I c4090i) {
        this.f51022a = c4090i;
    }

    @Override // q.i
    public boolean a(q.k kVar, MenuItem menuItem) {
        return false;
    }

    @Override // q.i
    public void b(q.k kVar) {
        C4090I c4090i = this.f51022a;
        Window.Callback callback = c4090i.f51024b;
        if (c4090i.f51023a.f20532a.isOverflowMenuShowing()) {
            callback.onPanelClosed(108, kVar);
        } else if (callback.onPreparePanel(0, null, kVar)) {
            callback.onMenuOpened(108, kVar);
        }
    }
}
