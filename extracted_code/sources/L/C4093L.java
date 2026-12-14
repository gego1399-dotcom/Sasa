package l;

import R1.C0748b0;
import R1.W;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.InterfaceC1224e;
import androidx.appcompat.widget.InterfaceC1241m0;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.j1;
import androidx.appcompat.widget.k1;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k.AbstractC3997a;
import p.AbstractC4544b;
import p.C4552j;
import p.InterfaceC4543a;

/* renamed from: l.L, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4093L extends AbstractC4094a implements InterfaceC1224e {

    /* renamed from: a, reason: collision with root package name */
    public Context f51040a;

    /* renamed from: b, reason: collision with root package name */
    public Context f51041b;

    /* renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f51042c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContainer f51043d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC1241m0 f51044e;

    /* renamed from: f, reason: collision with root package name */
    public ActionBarContextView f51045f;

    /* renamed from: g, reason: collision with root package name */
    public final View f51046g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f51047h;

    /* renamed from: i, reason: collision with root package name */
    public C4092K f51048i;

    /* renamed from: j, reason: collision with root package name */
    public C4092K f51049j;

    /* renamed from: k, reason: collision with root package name */
    public I7 f51050k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f51051l;
    public final ArrayList m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f51052o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f51053p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f51054q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f51055r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f51056s;

    /* renamed from: t, reason: collision with root package name */
    public C4552j f51057t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f51058v;

    /* renamed from: w, reason: collision with root package name */
    public final C4091J f51059w;

    /* renamed from: x, reason: collision with root package name */
    public final C4091J f51060x;

    /* renamed from: y, reason: collision with root package name */
    public final io.flutter.plugin.platform.y f51061y;

    /* renamed from: z, reason: collision with root package name */
    public static final AccelerateInterpolator f51039z = new AccelerateInterpolator();

    /* renamed from: A, reason: collision with root package name */
    public static final DecelerateInterpolator f51038A = new DecelerateInterpolator();

    public C4093L(Activity activity, boolean z5) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.f51052o = true;
        this.f51056s = true;
        this.f51059w = new C4091J(this, 0);
        this.f51060x = new C4091J(this, 1);
        this.f51061y = new io.flutter.plugin.platform.y(18, this);
        View decorView = activity.getWindow().getDecorView();
        y(decorView);
        if (z5) {
            return;
        }
        this.f51046g = decorView.findViewById(R.id.content);
    }

    public final void A(boolean z5) {
        if (z5) {
            this.f51043d.setTabContainer(null);
            ((k1) this.f51044e).getClass();
        } else {
            ((k1) this.f51044e).getClass();
            this.f51043d.setTabContainer(null);
        }
        this.f51044e.getClass();
        ((k1) this.f51044e).f20532a.setCollapsible(false);
        this.f51042c.setHasNonEmbeddedTabs(false);
    }

    public final void B(boolean z5) {
        boolean z6 = this.f51053p;
        boolean z10 = this.f51054q;
        boolean z11 = this.f51055r;
        io.flutter.plugin.platform.y yVar = this.f51061y;
        View view = this.f51046g;
        int i10 = 1;
        if (!z11 && (z6 || z10)) {
            if (this.f51056s) {
                this.f51056s = false;
                C4552j c4552j = this.f51057t;
                if (c4552j != null) {
                    c4552j.a();
                }
                int i11 = this.n;
                C4091J c4091j = this.f51059w;
                if (i11 != 0 || (!this.u && !z5)) {
                    c4091j.onAnimationEnd();
                    return;
                }
                this.f51043d.setAlpha(1.0f);
                this.f51043d.setTransitioning(true);
                C4552j c4552j2 = new C4552j();
                float f6 = -this.f51043d.getHeight();
                if (z5) {
                    this.f51043d.getLocationInWindow(new int[]{0, 0});
                    f6 -= r12[1];
                }
                C0748b0 a2 = W.a(this.f51043d);
                a2.e(f6);
                View view2 = (View) a2.f13133a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(yVar != null ? new Ac.b(i10, yVar, view2) : null);
                }
                boolean z12 = c4552j2.f53775e;
                ArrayList arrayList = c4552j2.f53771a;
                if (!z12) {
                    arrayList.add(a2);
                }
                if (this.f51052o && view != null) {
                    C0748b0 a10 = W.a(view);
                    a10.e(f6);
                    if (!c4552j2.f53775e) {
                        arrayList.add(a10);
                    }
                }
                boolean z13 = c4552j2.f53775e;
                if (!z13) {
                    c4552j2.f53773c = f51039z;
                }
                if (!z13) {
                    c4552j2.f53772b = 250L;
                }
                if (!z13) {
                    c4552j2.f53774d = c4091j;
                }
                this.f51057t = c4552j2;
                c4552j2.b();
                return;
            }
            return;
        }
        if (this.f51056s) {
            return;
        }
        this.f51056s = true;
        C4552j c4552j3 = this.f51057t;
        if (c4552j3 != null) {
            c4552j3.a();
        }
        this.f51043d.setVisibility(0);
        int i12 = this.n;
        C4091J c4091j2 = this.f51060x;
        if (i12 == 0 && (this.u || z5)) {
            this.f51043d.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            float f10 = -this.f51043d.getHeight();
            if (z5) {
                this.f51043d.getLocationInWindow(new int[]{0, 0});
                f10 -= r12[1];
            }
            this.f51043d.setTranslationY(f10);
            C4552j c4552j4 = new C4552j();
            C0748b0 a11 = W.a(this.f51043d);
            a11.e(BitmapDescriptorFactory.HUE_RED);
            View view3 = (View) a11.f13133a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(yVar != null ? new Ac.b(i10, yVar, view3) : null);
            }
            boolean z14 = c4552j4.f53775e;
            ArrayList arrayList2 = c4552j4.f53771a;
            if (!z14) {
                arrayList2.add(a11);
            }
            if (this.f51052o && view != null) {
                view.setTranslationY(f10);
                C0748b0 a12 = W.a(view);
                a12.e(BitmapDescriptorFactory.HUE_RED);
                if (!c4552j4.f53775e) {
                    arrayList2.add(a12);
                }
            }
            boolean z15 = c4552j4.f53775e;
            if (!z15) {
                c4552j4.f53773c = f51038A;
            }
            if (!z15) {
                c4552j4.f53772b = 250L;
            }
            if (!z15) {
                c4552j4.f53774d = c4091j2;
            }
            this.f51057t = c4552j4;
            c4552j4.b();
        } else {
            this.f51043d.setAlpha(1.0f);
            this.f51043d.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            if (this.f51052o && view != null) {
                view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            }
            c4091j2.onAnimationEnd();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f51042c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = W.f13115a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    @Override // l.AbstractC4094a
    public final boolean b() {
        InterfaceC1241m0 interfaceC1241m0 = this.f51044e;
        if (interfaceC1241m0 == null || !((k1) interfaceC1241m0).f20532a.hasExpandedActionView()) {
            return false;
        }
        ((k1) this.f51044e).f20532a.collapseActionView();
        return true;
    }

    @Override // l.AbstractC4094a
    public final void c(boolean z5) {
        if (z5 == this.f51051l) {
            return;
        }
        this.f51051l = z5;
        ArrayList arrayList = this.m;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // l.AbstractC4094a
    public final int d() {
        return ((k1) this.f51044e).f20533b;
    }

    @Override // l.AbstractC4094a
    public final Context e() {
        if (this.f51041b == null) {
            TypedValue typedValue = new TypedValue();
            this.f51040a.getTheme().resolveAttribute(com.talabat.R.attr.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f51041b = new ContextThemeWrapper(this.f51040a, i10);
            } else {
                this.f51041b = this.f51040a;
            }
        }
        return this.f51041b;
    }

    @Override // l.AbstractC4094a
    public final void f() {
        if (this.f51053p) {
            return;
        }
        this.f51053p = true;
        B(false);
    }

    @Override // l.AbstractC4094a
    public final boolean h() {
        int height = this.f51043d.getHeight();
        if (this.f51056s) {
            return height == 0 || this.f51042c.getActionBarHideOffset() < height;
        }
        return false;
    }

    @Override // l.AbstractC4094a
    public final void i() {
        A(this.f51040a.getResources().getBoolean(com.talabat.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // l.AbstractC4094a
    public final boolean k(int i10, KeyEvent keyEvent) {
        q.k kVar;
        C4092K c4092k = this.f51048i;
        if (c4092k == null || (kVar = c4092k.f51034d) == null) {
            return false;
        }
        kVar.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return kVar.performShortcut(i10, keyEvent, 0);
    }

    @Override // l.AbstractC4094a
    public final void n(ColorDrawable colorDrawable) {
        this.f51043d.setPrimaryBackground(colorDrawable);
    }

    @Override // l.AbstractC4094a
    public final void o(boolean z5) {
        if (this.f51047h) {
            return;
        }
        p(z5);
    }

    @Override // l.AbstractC4094a
    public final void p(boolean z5) {
        z(z5 ? 4 : 0, 4);
    }

    @Override // l.AbstractC4094a
    public final void q() {
        z(2, 2);
    }

    @Override // l.AbstractC4094a
    public final void r(boolean z5) {
        z(z5 ? 8 : 0, 8);
    }

    @Override // l.AbstractC4094a
    public final void s(boolean z5) {
        C4552j c4552j;
        this.u = z5;
        if (z5 || (c4552j = this.f51057t) == null) {
            return;
        }
        c4552j.a();
    }

    @Override // l.AbstractC4094a
    public final void t(CharSequence charSequence) {
        k1 k1Var = (k1) this.f51044e;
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
        k1 k1Var = (k1) this.f51044e;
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
        if (this.f51053p) {
            this.f51053p = false;
            B(false);
        }
    }

    @Override // l.AbstractC4094a
    public final AbstractC4544b w(I7 i72) {
        C4092K c4092k = this.f51048i;
        if (c4092k != null) {
            c4092k.c();
        }
        this.f51042c.setHideOnContentScrollEnabled(false);
        this.f51045f.e();
        C4092K c4092k2 = new C4092K(this, this.f51045f.getContext(), i72);
        q.k kVar = c4092k2.f51034d;
        kVar.w();
        try {
            if (!((InterfaceC4543a) c4092k2.f51035e.f31782a).o(c4092k2, kVar)) {
                return null;
            }
            this.f51048i = c4092k2;
            c4092k2.i();
            this.f51045f.c(c4092k2);
            x(true);
            return c4092k2;
        } finally {
            kVar.v();
        }
    }

    public final void x(boolean z5) {
        C0748b0 i10;
        C0748b0 c0748b0;
        if (z5) {
            if (!this.f51055r) {
                this.f51055r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f51042c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                B(false);
            }
        } else if (this.f51055r) {
            this.f51055r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f51042c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            B(false);
        }
        if (!this.f51043d.isLaidOut()) {
            if (z5) {
                ((k1) this.f51044e).f20532a.setVisibility(4);
                this.f51045f.setVisibility(0);
                return;
            } else {
                ((k1) this.f51044e).f20532a.setVisibility(0);
                this.f51045f.setVisibility(8);
                return;
            }
        }
        if (z5) {
            k1 k1Var = (k1) this.f51044e;
            i10 = W.a(k1Var.f20532a);
            i10.a(BitmapDescriptorFactory.HUE_RED);
            i10.c(100L);
            i10.d(new j1(k1Var, 4));
            c0748b0 = this.f51045f.i(0, 200L);
        } else {
            k1 k1Var2 = (k1) this.f51044e;
            C0748b0 a2 = W.a(k1Var2.f20532a);
            a2.a(1.0f);
            a2.c(200L);
            a2.d(new j1(k1Var2, 0));
            i10 = this.f51045f.i(8, 100L);
            c0748b0 = a2;
        }
        C4552j c4552j = new C4552j();
        ArrayList arrayList = c4552j.f53771a;
        arrayList.add(i10);
        View view = (View) i10.f13133a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) c0748b0.f13133a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(c0748b0);
        c4552j.b();
    }

    public final void y(View view) {
        InterfaceC1241m0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.talabat.R.id.decor_content_parent);
        this.f51042c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(com.talabat.R.id.action_bar);
        if (findViewById instanceof InterfaceC1241m0) {
            wrapper = (InterfaceC1241m0) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.f51044e = wrapper;
        this.f51045f = (ActionBarContextView) view.findViewById(com.talabat.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.talabat.R.id.action_bar_container);
        this.f51043d = actionBarContainer;
        InterfaceC1241m0 interfaceC1241m0 = this.f51044e;
        if (interfaceC1241m0 == null || this.f51045f == null || actionBarContainer == null) {
            throw new IllegalStateException(C4093L.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((k1) interfaceC1241m0).f20532a.getContext();
        this.f51040a = context;
        if ((((k1) this.f51044e).f20533b & 4) != 0) {
            this.f51047h = true;
        }
        int i10 = context.getApplicationInfo().targetSdkVersion;
        this.f51044e.getClass();
        A(context.getResources().getBoolean(com.talabat.R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.f51040a.obtainStyledAttributes(null, AbstractC3997a.f50280a, com.talabat.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f51042c;
            if (!actionBarOverlayLayout2.f20292g) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f51058v = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f51043d;
            WeakHashMap weakHashMap = W.f13115a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void z(int i10, int i11) {
        k1 k1Var = (k1) this.f51044e;
        int i12 = k1Var.f20533b;
        if ((i11 & 4) != 0) {
            this.f51047h = true;
        }
        k1Var.a((i10 & i11) | ((~i11) & i12));
    }

    public C4093L(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.f51052o = true;
        this.f51056s = true;
        this.f51059w = new C4091J(this, 0);
        this.f51060x = new C4091J(this, 1);
        this.f51061y = new io.flutter.plugin.platform.y(18, this);
        y(dialog.getWindow().getDecorView());
    }
}
