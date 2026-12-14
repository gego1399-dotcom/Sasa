package p;

import Rh.C;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import q.n;
import q.r;

/* renamed from: p.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4550h {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f53737A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f53738B;

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ C4551i f53741E;

    /* renamed from: a, reason: collision with root package name */
    public final Menu f53742a;

    /* renamed from: h, reason: collision with root package name */
    public boolean f53749h;

    /* renamed from: i, reason: collision with root package name */
    public int f53750i;

    /* renamed from: j, reason: collision with root package name */
    public int f53751j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f53752k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f53753l;
    public int m;
    public char n;

    /* renamed from: o, reason: collision with root package name */
    public int f53754o;

    /* renamed from: p, reason: collision with root package name */
    public char f53755p;

    /* renamed from: q, reason: collision with root package name */
    public int f53756q;

    /* renamed from: r, reason: collision with root package name */
    public int f53757r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f53758s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f53759t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public int f53760v;

    /* renamed from: w, reason: collision with root package name */
    public int f53761w;

    /* renamed from: x, reason: collision with root package name */
    public String f53762x;

    /* renamed from: y, reason: collision with root package name */
    public String f53763y;

    /* renamed from: z, reason: collision with root package name */
    public n f53764z;

    /* renamed from: C, reason: collision with root package name */
    public ColorStateList f53739C = null;

    /* renamed from: D, reason: collision with root package name */
    public PorterDuff.Mode f53740D = null;

    /* renamed from: b, reason: collision with root package name */
    public int f53743b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f53744c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f53745d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f53746e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f53747f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f53748g = true;

    public C4550h(C4551i c4551i, Menu menu) {
        this.f53741E = c4551i;
        this.f53742a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f53741E.f53769c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e10) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        C4551i c4551i = this.f53741E;
        Context context = c4551i.f53769c;
        boolean z5 = false;
        menuItem.setChecked(this.f53758s).setVisible(this.f53759t).setEnabled(this.u).setCheckable(this.f53757r >= 1).setTitleCondensed(this.f53753l).setIcon(this.m);
        int i10 = this.f53760v;
        if (i10 >= 0) {
            menuItem.setShowAsAction(i10);
        }
        if (this.f53763y != null) {
            if (context.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c4551i.f53770d == null) {
                c4551i.f53770d = C4551i.a(context);
            }
            Object obj = c4551i.f53770d;
            String str = this.f53763y;
            MenuItemOnMenuItemClickListenerC4549g menuItemOnMenuItemClickListenerC4549g = new MenuItemOnMenuItemClickListenerC4549g();
            menuItemOnMenuItemClickListenerC4549g.f53735a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC4549g.f53736b = cls.getMethod(str, MenuItemOnMenuItemClickListenerC4549g.f53734c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC4549g);
            } catch (Exception e10) {
                StringBuilder v10 = C.v("Couldn't resolve menu item onClick handler ", str, " in class ");
                v10.append(cls.getName());
                InflateException inflateException = new InflateException(v10.toString());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }
        if (this.f53757r >= 2) {
            if (menuItem instanceof q.m) {
                q.m mVar = (q.m) menuItem;
                mVar.f54190x = (mVar.f54190x & (-5)) | 4;
            } else if (menuItem instanceof r) {
                r rVar = (r) menuItem;
                K1.a aVar = rVar.f54200d;
                try {
                    if (rVar.f54201e == null) {
                        rVar.f54201e = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    rVar.f54201e.invoke(aVar, Boolean.TRUE);
                } catch (Exception e11) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e11);
                }
            }
        }
        String str2 = this.f53762x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, C4551i.f53765e, c4551i.f53767a));
            z5 = true;
        }
        int i11 = this.f53761w;
        if (i11 > 0) {
            if (z5) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i11);
            }
        }
        n nVar = this.f53764z;
        if (nVar != null) {
            if (menuItem instanceof K1.a) {
                ((K1.a) menuItem).b(nVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f53737A;
        boolean z6 = menuItem instanceof K1.a;
        if (z6) {
            ((K1.a) menuItem).setContentDescription(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f53738B;
        if (z6) {
            ((K1.a) menuItem).setTooltipText(charSequence2);
        } else {
            menuItem.setTooltipText(charSequence2);
        }
        char c2 = this.n;
        int i12 = this.f53754o;
        if (z6) {
            ((K1.a) menuItem).setAlphabeticShortcut(c2, i12);
        } else {
            menuItem.setAlphabeticShortcut(c2, i12);
        }
        char c4 = this.f53755p;
        int i13 = this.f53756q;
        if (z6) {
            ((K1.a) menuItem).setNumericShortcut(c4, i13);
        } else {
            menuItem.setNumericShortcut(c4, i13);
        }
        PorterDuff.Mode mode = this.f53740D;
        if (mode != null) {
            if (z6) {
                ((K1.a) menuItem).setIconTintMode(mode);
            } else {
                menuItem.setIconTintMode(mode);
            }
        }
        ColorStateList colorStateList = this.f53739C;
        if (colorStateList != null) {
            if (z6) {
                ((K1.a) menuItem).setIconTintList(colorStateList);
            } else {
                menuItem.setIconTintList(colorStateList);
            }
        }
    }
}
