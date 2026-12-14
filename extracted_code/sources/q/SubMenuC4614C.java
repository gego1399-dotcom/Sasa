package q;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: q.C, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class SubMenuC4614C extends k implements SubMenu {

    /* renamed from: A, reason: collision with root package name */
    public final k f54084A;

    /* renamed from: B, reason: collision with root package name */
    public final m f54085B;

    public SubMenuC4614C(Context context, k kVar, m mVar) {
        super(context);
        this.f54084A = kVar;
        this.f54085B = mVar;
    }

    @Override // q.k
    public final boolean d(m mVar) {
        return this.f54084A.d(mVar);
    }

    @Override // q.k
    public final boolean e(k kVar, MenuItem menuItem) {
        return super.e(kVar, menuItem) || this.f54084A.e(kVar, menuItem);
    }

    @Override // q.k
    public final boolean f(m mVar) {
        return this.f54084A.f(mVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f54085B;
    }

    @Override // q.k
    public final String j() {
        m mVar = this.f54085B;
        int i10 = mVar != null ? mVar.f54170a : 0;
        if (i10 == 0) {
            return null;
        }
        return j0.f.f(i10, "android:menu:actionviewstates:");
    }

    @Override // q.k
    public final k k() {
        return this.f54084A.k();
    }

    @Override // q.k
    public final boolean m() {
        return this.f54084A.m();
    }

    @Override // q.k
    public final boolean n() {
        return this.f54084A.n();
    }

    @Override // q.k
    public final boolean o() {
        return this.f54084A.o();
    }

    @Override // q.k, android.view.Menu
    public final void setGroupDividerEnabled(boolean z5) {
        this.f54084A.setGroupDividerEnabled(z5);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f54085B.setIcon(drawable);
        return this;
    }

    @Override // q.k, android.view.Menu
    public final void setQwertyMode(boolean z5) {
        this.f54084A.setQwertyMode(z5);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i10) {
        u(0, null, i10, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i10) {
        u(i10, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i10) {
        this.f54085B.setIcon(i10);
        return this;
    }
}
