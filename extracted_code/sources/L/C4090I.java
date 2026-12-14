package l;

import R1.W;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.k1;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: l.I, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4090I extends AbstractC4094a {

    /* renamed from: a, reason: collision with root package name */
    public final k1 f51023a;

    /* renamed from: b, reason: collision with root package name */
    public final Window.Callback f51024b;

    /* renamed from: c, reason: collision with root package name */
    public final C4089H f51025c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f51026d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f51027e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f51028f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f51029g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final g3.n f51030h = new g3.n(14, this);

    public C4090I(Toolbar toolbar, CharSequence charSequence, WindowCallbackC4116w windowCallbackC4116w) {
        C4089H c4089h = new C4089H(this);
        k1 k1Var = new k1(toolbar, false);
        this.f51023a = k1Var;
        windowCallbackC4116w.getClass();
        this.f51024b = windowCallbackC4116w;
        k1Var.f20542k = windowCallbackC4116w;
        toolbar.setOnMenuItemClickListener(c4089h);
        if (!k1Var.f20538g) {
            k1Var.f20539h = charSequence;
            if ((k1Var.f20533b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (k1Var.f20538g) {
                    W.m(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.f51025c = new C4089H(this);
    }

    @Override // l.AbstractC4094a
    public final boolean a() {
        return this.f51023a.f20532a.hideOverflowMenu();
    }

    @Override // l.AbstractC4094a
    public final boolean b() {
        k1 k1Var = this.f51023a;
        if (!k1Var.f20532a.hasExpandedActionView()) {
            return false;
        }
        k1Var.f20532a.collapseActionView();
        return true;
    }

    @Override // l.AbstractC4094a
    public final void c(boolean z5) {
        if (z5 == this.f51028f) {
            return;
        }
        this.f51028f = z5;
        ArrayList arrayList = this.f51029g;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // l.AbstractC4094a
    public final int d() {
        return this.f51023a.f20533b;
    }

    @Override // l.AbstractC4094a
    public final Context e() {
        return this.f51023a.f20532a.getContext();
    }

    @Override // l.AbstractC4094a
    public final void f() {
        this.f51023a.f20532a.setVisibility(8);
    }

    @Override // l.AbstractC4094a
    public final boolean g() {
        k1 k1Var = this.f51023a;
        Toolbar toolbar = k1Var.f20532a;
        g3.n nVar = this.f51030h;
        toolbar.removeCallbacks(nVar);
        Toolbar toolbar2 = k1Var.f20532a;
        WeakHashMap weakHashMap = W.f13115a;
        toolbar2.postOnAnimation(nVar);
        return true;
    }

    @Override // l.AbstractC4094a
    public final boolean h() {
        return this.f51023a.f20532a.getVisibility() == 0;
    }

    @Override // l.AbstractC4094a
    public final void i() {
    }

    @Override // l.AbstractC4094a
    public final void j() {
        this.f51023a.f20532a.removeCallbacks(this.f51030h);
    }

    @Override // l.AbstractC4094a
    public final boolean k(int i10, KeyEvent keyEvent) {
        Menu x10 = x();
        if (x10 == null) {
            return false;
        }
        x10.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return x10.performShortcut(i10, keyEvent, 0);
    }

    @Override // l.AbstractC4094a
    public final boolean l(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            m();
        }
        return true;
    }

    @Override // l.AbstractC4094a
    public final boolean m() {
        return this.f51023a.f20532a.showOverflowMenu();
    }

    @Override // l.AbstractC4094a
    public final void n(ColorDrawable colorDrawable) {
        this.f51023a.f20532a.setBackground(colorDrawable);
    }

    @Override // l.AbstractC4094a
    public final void o(boolean z5) {
    }

    @Override // l.AbstractC4094a
    public final void p(boolean z5) {
        y(4, 4);
    }

    @Override // l.AbstractC4094a
    public final void q() {
        y(2, 2);
    }

    @Override // l.AbstractC4094a
    public final void r(boolean z5) {
        y(z5 ? 8 : 0, 8);
    }

    @Override // l.AbstractC4094a
    public final void s(boolean z5) {
    }

    @Override // l.AbstractC4094a
    public final void t(CharSequence charSequence) {
        k1 k1Var = this.f51023a;
        k1Var.f20538g = true;
        Toolbar toolbar = k1Var.f20532a;
        k1Var.f20539h = charSequence;
        if ((k1Var.f20533b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (k1Var.f20538g) {
                W.m(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // l.AbstractC4094a
    public final void u(CharSequence charSequence) {
        k1 k1Var = this.f51023a;
        if (k1Var.f20538g) {
            return;
        }
        Toolbar toolbar = k1Var.f20532a;
        k1Var.f20539h = charSequence;
        if ((k1Var.f20533b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (k1Var.f20538g) {
                W.m(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // l.AbstractC4094a
    public final void v() {
        this.f51023a.f20532a.setVisibility(0);
    }

    public final Menu x() {
        boolean z5 = this.f51027e;
        k1 k1Var = this.f51023a;
        if (!z5) {
            k1Var.f20532a.setMenuCallbacks(new Dc.c(13, this), new C4089H(this));
            this.f51027e = true;
        }
        return k1Var.f20532a.getMenu();
    }

    public final void y(int i10, int i11) {
        k1 k1Var = this.f51023a;
        k1Var.a((i10 & i11) | ((~i11) & k1Var.f20533b));
    }
}
