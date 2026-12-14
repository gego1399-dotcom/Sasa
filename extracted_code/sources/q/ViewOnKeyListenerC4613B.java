package q;

import A0.ViewOnAttachStateChangeListenerC0062f;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.C1262x0;
import androidx.appcompat.widget.O0;
import com.talabat.R;

/* renamed from: q.B, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewOnKeyListenerC4613B extends s implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: b, reason: collision with root package name */
    public final Context f54067b;

    /* renamed from: c, reason: collision with root package name */
    public final k f54068c;

    /* renamed from: d, reason: collision with root package name */
    public final h f54069d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f54070e;

    /* renamed from: f, reason: collision with root package name */
    public final int f54071f;

    /* renamed from: g, reason: collision with root package name */
    public final int f54072g;

    /* renamed from: h, reason: collision with root package name */
    public final O0 f54073h;

    /* renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f54076k;

    /* renamed from: l, reason: collision with root package name */
    public View f54077l;
    public View m;
    public v n;

    /* renamed from: o, reason: collision with root package name */
    public ViewTreeObserver f54078o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f54079p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f54080q;

    /* renamed from: r, reason: collision with root package name */
    public int f54081r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f54083t;

    /* renamed from: i, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC4617c f54074i = new ViewTreeObserverOnGlobalLayoutListenerC4617c(this, 1);

    /* renamed from: j, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0062f f54075j = new ViewOnAttachStateChangeListenerC0062f(7, this);

    /* renamed from: s, reason: collision with root package name */
    public int f54082s = 0;

    public ViewOnKeyListenerC4613B(Context context, k kVar, View view, int i10, boolean z5) {
        this.f54067b = context;
        this.f54068c = kVar;
        this.f54070e = z5;
        this.f54069d = new h(kVar, LayoutInflater.from(context), z5, R.layout.abc_popup_menu_item_layout);
        this.f54072g = i10;
        Resources resources = context.getResources();
        this.f54071f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f54077l = view;
        this.f54073h = new O0(context, null, i10, 0);
        kVar.b(this, context);
    }

    @Override // q.InterfaceC4612A
    public final boolean a() {
        return !this.f54079p && this.f54073h.f20397z.isShowing();
    }

    @Override // q.InterfaceC4612A
    public final void b() {
        View view;
        if (a()) {
            return;
        }
        if (this.f54079p || (view = this.f54077l) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.m = view;
        O0 o02 = this.f54073h;
        androidx.appcompat.widget.C c2 = o02.f20397z;
        androidx.appcompat.widget.C c4 = o02.f20397z;
        c2.setOnDismissListener(this);
        o02.f20388p = this;
        o02.f20396y = true;
        c4.setFocusable(true);
        View view2 = this.m;
        boolean z5 = this.f54078o == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f54078o = viewTreeObserver;
        if (z5) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f54074i);
        }
        view2.addOnAttachStateChangeListener(this.f54075j);
        o02.f20387o = view2;
        o02.f20386l = this.f54082s;
        boolean z6 = this.f54080q;
        Context context = this.f54067b;
        h hVar = this.f54069d;
        if (!z6) {
            this.f54081r = s.l(hVar, context, this.f54071f);
            this.f54080q = true;
        }
        o02.r(this.f54081r);
        c4.setInputMethodMode(2);
        Rect rect = this.f54202a;
        o02.f20395x = rect != null ? new Rect(rect) : null;
        o02.b();
        C1262x0 c1262x0 = o02.f20377c;
        c1262x0.setOnKeyListener(this);
        if (this.f54083t) {
            k kVar = this.f54068c;
            if (kVar.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1262x0, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(kVar.m);
                }
                frameLayout.setEnabled(false);
                c1262x0.addHeaderView(frameLayout, null, false);
            }
        }
        o02.l(hVar);
        o02.b();
    }

    @Override // q.w
    public final void c(k kVar, boolean z5) {
        if (kVar != this.f54068c) {
            return;
        }
        dismiss();
        v vVar = this.n;
        if (vVar != null) {
            vVar.c(kVar, z5);
        }
    }

    @Override // q.w
    public final boolean d(SubMenuC4614C subMenuC4614C) {
        boolean z5;
        if (subMenuC4614C.hasVisibleItems()) {
            u uVar = new u(this.f54067b, subMenuC4614C, this.m, this.f54070e, this.f54072g, 0);
            v vVar = this.n;
            uVar.f54211h = vVar;
            s sVar = uVar.f54212i;
            if (sVar != null) {
                sVar.j(vVar);
            }
            int size = subMenuC4614C.f54147f.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    z5 = false;
                    break;
                }
                MenuItem item = subMenuC4614C.getItem(i10);
                if (item.isVisible() && item.getIcon() != null) {
                    z5 = true;
                    break;
                }
                i10++;
            }
            uVar.f54210g = z5;
            s sVar2 = uVar.f54212i;
            if (sVar2 != null) {
                sVar2.o(z5);
            }
            uVar.f54213j = this.f54076k;
            this.f54076k = null;
            this.f54068c.c(false);
            O0 o02 = this.f54073h;
            int i11 = o02.f20380f;
            int k10 = o02.k();
            if ((Gravity.getAbsoluteGravity(this.f54082s, this.f54077l.getLayoutDirection()) & 7) == 5) {
                i11 += this.f54077l.getWidth();
            }
            if (!uVar.b()) {
                if (uVar.f54208e != null) {
                    uVar.d(i11, k10, true, true);
                }
            }
            v vVar2 = this.n;
            if (vVar2 != null) {
                vVar2.f(subMenuC4614C);
            }
            return true;
        }
        return false;
    }

    @Override // q.InterfaceC4612A
    public final void dismiss() {
        if (a()) {
            this.f54073h.dismiss();
        }
    }

    @Override // q.w
    public final void e() {
        this.f54080q = false;
        h hVar = this.f54069d;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    @Override // q.w
    public final boolean i() {
        return false;
    }

    @Override // q.w
    public final void j(v vVar) {
        this.n = vVar;
    }

    @Override // q.s
    public final void k(k kVar) {
    }

    @Override // q.s
    public final void m(View view) {
        this.f54077l = view;
    }

    @Override // q.InterfaceC4612A
    public final C1262x0 n() {
        return this.f54073h.f20377c;
    }

    @Override // q.s
    public final void o(boolean z5) {
        this.f54069d.f54137c = z5;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f54079p = true;
        this.f54068c.c(true);
        ViewTreeObserver viewTreeObserver = this.f54078o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f54078o = this.m.getViewTreeObserver();
            }
            this.f54078o.removeGlobalOnLayoutListener(this.f54074i);
            this.f54078o = null;
        }
        this.m.removeOnAttachStateChangeListener(this.f54075j);
        PopupWindow.OnDismissListener onDismissListener = this.f54076k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // q.s
    public final void p(int i10) {
        this.f54082s = i10;
    }

    @Override // q.s
    public final void q(int i10) {
        this.f54073h.f20380f = i10;
    }

    @Override // q.s
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f54076k = onDismissListener;
    }

    @Override // q.s
    public final void s(boolean z5) {
        this.f54083t = z5;
    }

    @Override // q.s
    public final void t(int i10) {
        this.f54073h.h(i10);
    }
}
