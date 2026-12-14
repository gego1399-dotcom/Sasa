package q;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class p implements MenuItem.OnActionExpandListener {

    /* renamed from: a, reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f54196a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f54197b;

    public p(r rVar, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f54197b = rVar;
        this.f54196a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f54196a.onMenuItemActionCollapse(this.f54197b.k(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f54196a.onMenuItemActionExpand(this.f54197b.k(menuItem));
    }
}
