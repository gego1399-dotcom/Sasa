package q;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import o2.C4479d;

/* loaded from: classes3.dex */
public final class m implements K1.a {

    /* renamed from: A, reason: collision with root package name */
    public n f54167A;

    /* renamed from: B, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f54168B;

    /* renamed from: a, reason: collision with root package name */
    public final int f54170a;

    /* renamed from: b, reason: collision with root package name */
    public final int f54171b;

    /* renamed from: c, reason: collision with root package name */
    public final int f54172c;

    /* renamed from: d, reason: collision with root package name */
    public final int f54173d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f54174e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f54175f;

    /* renamed from: g, reason: collision with root package name */
    public Intent f54176g;

    /* renamed from: h, reason: collision with root package name */
    public char f54177h;

    /* renamed from: j, reason: collision with root package name */
    public char f54179j;

    /* renamed from: l, reason: collision with root package name */
    public Drawable f54181l;
    public final k n;

    /* renamed from: o, reason: collision with root package name */
    public SubMenuC4614C f54182o;

    /* renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f54183p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f54184q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f54185r;

    /* renamed from: y, reason: collision with root package name */
    public int f54191y;

    /* renamed from: z, reason: collision with root package name */
    public View f54192z;

    /* renamed from: i, reason: collision with root package name */
    public int f54178i = 4096;

    /* renamed from: k, reason: collision with root package name */
    public int f54180k = 4096;
    public int m = 0;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f54186s = null;

    /* renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f54187t = null;
    public boolean u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f54188v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f54189w = false;

    /* renamed from: x, reason: collision with root package name */
    public int f54190x = 16;

    /* renamed from: C, reason: collision with root package name */
    public boolean f54169C = false;

    public m(k kVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.n = kVar;
        this.f54170a = i11;
        this.f54171b = i10;
        this.f54172c = i12;
        this.f54173d = i13;
        this.f54174e = charSequence;
        this.f54191y = i14;
    }

    public static void c(int i10, int i11, String str, StringBuilder sb2) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    @Override // K1.a
    public final n a() {
        return this.f54167A;
    }

    @Override // K1.a
    public final K1.a b(n nVar) {
        this.f54192z = null;
        this.f54167A = nVar;
        this.n.p(true);
        n nVar2 = this.f54167A;
        if (nVar2 != null) {
            nVar2.f54193a = new C4479d(7, this);
            nVar2.f54194b.setVisibilityListener(nVar2);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f54191y & 8) == 0) {
            return false;
        }
        if (this.f54192z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f54168B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f54189w && (this.u || this.f54188v)) {
            drawable = drawable.mutate();
            if (this.u) {
                drawable.setTintList(this.f54186s);
            }
            if (this.f54188v) {
                drawable.setTintMode(this.f54187t);
            }
            this.f54189w = false;
        }
        return drawable;
    }

    public final boolean e() {
        n nVar;
        if ((this.f54191y & 8) != 0) {
            if (this.f54192z == null && (nVar = this.f54167A) != null) {
                this.f54192z = nVar.f54194b.onCreateActionView(this);
            }
            if (this.f54192z != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f54168B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.n.f(this);
        }
        return false;
    }

    public final void f(boolean z5) {
        if (z5) {
            this.f54190x |= 32;
        } else {
            this.f54190x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f54192z;
        if (view != null) {
            return view;
        }
        n nVar = this.f54167A;
        if (nVar == null) {
            return null;
        }
        View onCreateActionView = nVar.f54194b.onCreateActionView(this);
        this.f54192z = onCreateActionView;
        return onCreateActionView;
    }

    @Override // K1.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f54180k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f54179j;
    }

    @Override // K1.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f54184q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f54171b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f54181l;
        if (drawable != null) {
            return d(drawable);
        }
        int i10 = this.m;
        if (i10 == 0) {
            return null;
        }
        Drawable D10 = Hf.c.D(this.n.f54142a, i10);
        this.m = 0;
        this.f54181l = D10;
        return d(D10);
    }

    @Override // K1.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f54186s;
    }

    @Override // K1.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f54187t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f54176g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f54170a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // K1.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f54178i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f54177h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f54172c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f54182o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f54174e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f54175f;
        return charSequence != null ? charSequence : this.f54174e;
    }

    @Override // K1.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f54185r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f54182o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f54169C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f54190x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f54190x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f54190x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        n nVar = this.f54167A;
        return (nVar == null || !nVar.f54194b.overridesItemVisibility()) ? (this.f54190x & 8) == 0 : (this.f54190x & 8) == 0 && this.f54167A.f54194b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i10;
        this.f54192z = view;
        this.f54167A = null;
        if (view != null && view.getId() == -1 && (i10 = this.f54170a) > 0) {
            view.setId(i10);
        }
        k kVar = this.n;
        kVar.f54152k = true;
        kVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2) {
        if (this.f54179j == c2) {
            return this;
        }
        this.f54179j = Character.toLowerCase(c2);
        this.n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z5) {
        int i10 = this.f54190x;
        int i11 = (z5 ? 1 : 0) | (i10 & (-2));
        this.f54190x = i11;
        if (i10 != i11) {
            this.n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z5) {
        int i10 = this.f54190x;
        int i11 = i10 & 4;
        k kVar = this.n;
        if (i11 == 0) {
            int i12 = (i10 & (-3)) | (z5 ? 2 : 0);
            this.f54190x = i12;
            if (i10 != i12) {
                kVar.p(false);
            }
            return this;
        }
        ArrayList arrayList = kVar.f54147f;
        int size = arrayList.size();
        kVar.w();
        for (int i13 = 0; i13 < size; i13++) {
            m mVar = (m) arrayList.get(i13);
            if (mVar.f54171b == this.f54171b && (mVar.f54190x & 4) != 0 && mVar.isCheckable()) {
                boolean z6 = mVar == this;
                int i14 = mVar.f54190x;
                int i15 = (z6 ? 2 : 0) | (i14 & (-3));
                mVar.f54190x = i15;
                if (i14 != i15) {
                    mVar.n.p(false);
                }
            }
        }
        kVar.v();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z5) {
        if (z5) {
            this.f54190x |= 16;
        } else {
            this.f54190x &= -17;
        }
        this.n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.m = 0;
        this.f54181l = drawable;
        this.f54189w = true;
        this.n.p(false);
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f54186s = colorStateList;
        this.u = true;
        this.f54189w = true;
        this.n.p(false);
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f54187t = mode;
        this.f54188v = true;
        this.f54189w = true;
        this.n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f54176g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2) {
        if (this.f54177h == c2) {
            return this;
        }
        this.f54177h = c2;
        this.n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f54168B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f54183p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c4) {
        this.f54177h = c2;
        this.f54179j = Character.toLowerCase(c4);
        this.n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f54191y = i10;
        k kVar = this.n;
        kVar.f54152k = true;
        kVar.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f54174e = charSequence;
        this.n.p(false);
        SubMenuC4614C subMenuC4614C = this.f54182o;
        if (subMenuC4614C != null) {
            subMenuC4614C.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f54175f = charSequence;
        this.n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z5) {
        int i10 = this.f54190x;
        int i11 = (z5 ? 0 : 8) | (i10 & (-9));
        this.f54190x = i11;
        if (i10 != i11) {
            k kVar = this.n;
            kVar.f54149h = true;
            kVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f54174e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // K1.a, android.view.MenuItem
    public final K1.a setContentDescription(CharSequence charSequence) {
        this.f54184q = charSequence;
        this.n.p(false);
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final K1.a setTooltipText(CharSequence charSequence) {
        this.f54185r = charSequence;
        this.n.p(false);
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2, int i10) {
        if (this.f54179j == c2 && this.f54180k == i10) {
            return this;
        }
        this.f54179j = Character.toLowerCase(c2);
        this.f54180k = KeyEvent.normalizeMetaState(i10);
        this.n.p(false);
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2, int i10) {
        if (this.f54177h == c2 && this.f54178i == i10) {
            return this;
        }
        this.f54177h = c2;
        this.f54178i = KeyEvent.normalizeMetaState(i10);
        this.n.p(false);
        return this;
    }

    @Override // K1.a, android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c4, int i10, int i11) {
        this.f54177h = c2;
        this.f54178i = KeyEvent.normalizeMetaState(i10);
        this.f54179j = Character.toLowerCase(c4);
        this.f54180k = KeyEvent.normalizeMetaState(i11);
        this.n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f54181l = null;
        this.m = i10;
        this.f54189w = true;
        this.n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        setTitle(this.n.f54142a.getString(i10));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        int i11;
        k kVar = this.n;
        Context context = kVar.f54142a;
        View inflate = LayoutInflater.from(context).inflate(i10, (ViewGroup) new LinearLayout(context), false);
        this.f54192z = inflate;
        this.f54167A = null;
        if (inflate != null && inflate.getId() == -1 && (i11 = this.f54170a) > 0) {
            inflate.setId(i11);
        }
        kVar.f54152k = true;
        kVar.p(true);
        return this;
    }
}
