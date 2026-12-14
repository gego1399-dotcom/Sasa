package q;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class q implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f54198a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f54199b;

    public q(r rVar, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f54199b = rVar;
        this.f54198a = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f54198a.onMenuItemClick(this.f54199b.k(menuItem));
    }
}
