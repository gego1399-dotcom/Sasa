package q;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: q.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4615a implements K1.a {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f54086a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f54087b;

    /* renamed from: c, reason: collision with root package name */
    public Intent f54088c;

    /* renamed from: d, reason: collision with root package name */
    public char f54089d;

    /* renamed from: e, reason: collision with root package name */
    public int f54090e;

    /* renamed from: f, reason: collision with root package name */
    public char f54091f;

    /* renamed from: g, reason: collision with root package name */
    public int f54092g;

    /* renamed from: h, reason: collision with root package name */
    public Drawable f54093h;

    /* renamed from: i, reason: collision with root package name */
    public Context f54094i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f54095j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f54096k;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f54097l;
    public PorterDuff.Mode m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f54098o;

    /* renamed from: p, reason: collision with root package name */
    public int f54099p;

    @Override // K1.a
    public final n a() {
        return null;
    }

    @Override // K1.a
    public final K1.a b(n nVar) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f54093h;
        if (drawable != null) {
            if (this.n || this.f54098o) {
                this.f54093h = drawable;
                Drawable mutate = drawable.mutate();
                this.f54093h = mutate;
                if (this.n) {
                    mutate.setTintList(this.f54097l);
                }
                if (this.f54098o) {
                    this.f54093h.setTintMode(this.m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // K1.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f54092g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f54091f;
    }

    @Override // K1.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f54095j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f54093h;
    }

    @Override // K1.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f54097l;
    }

    @Override // K1.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f54088c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // K1.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f54090e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f54089d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f54086a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f54087b;
        return charSequence != null ? charSequence : this.f54086a;
    }

    @Override // K1.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f54096k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f54099p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f54099p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f54099p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f54099p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2) {
        this.f54091f = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z5) {
        this.f54099p = (z5 ? 1 : 0) | (this.f54099p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z5) {
        this.f54099p = (z5 ? 2 : 0) | (this.f54099p & (-3));
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final K1.a setContentDescription(CharSequence charSequence) {
        this.f54095j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z5) {
        this.f54099p = (z5 ? 16 : 0) | (this.f54099p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f54093h = drawable;
        c();
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f54097l = colorStateList;
        this.n = true;
        c();
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.m = mode;
        this.f54098o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f54088c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2) {
        this.f54089d = c2;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c4) {
        this.f54089d = c2;
        this.f54091f = Character.toLowerCase(c4);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i10) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f54086a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f54087b = charSequence;
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final K1.a setTooltipText(CharSequence charSequence) {
        this.f54096k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z5) {
        this.f54099p = (this.f54099p & 8) | (z5 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // K1.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2, int i10) {
        this.f54091f = Character.toLowerCase(c2);
        this.f54092g = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f54095j = charSequence;
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2, int i10) {
        this.f54089d = c2;
        this.f54090e = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        this.f54086a = this.f54094i.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f54096k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f54093h = this.f54094i.getDrawable(i10);
        c();
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c4, int i10, int i11) {
        this.f54089d = c2;
        this.f54090e = KeyEvent.normalizeMetaState(i10);
        this.f54091f = Character.toLowerCase(c4);
        this.f54092g = KeyEvent.normalizeMetaState(i11);
        return this;
    }
}
