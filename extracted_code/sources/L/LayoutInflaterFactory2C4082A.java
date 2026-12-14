package l;

import E1.AbstractC0265e;
import Fi.AbstractC0388m;
import R1.C0748b0;
import R1.N;
import R1.W;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.C1255u;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.InterfaceC1239l0;
import androidx.appcompat.widget.k1;
import androidx.appcompat.widget.p1;
import com.google.firebase.messaging.C2637g;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h1.AbstractC3533l;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import k.AbstractC3997a;
import p.AbstractC4544b;
import p.C4546d;
import p.C4551i;
import y.U;

/* renamed from: l.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class LayoutInflaterFactory2C4082A extends AbstractC4109p implements q.i, LayoutInflater.Factory2 {

    /* renamed from: W0, reason: collision with root package name */
    public static final U f50957W0 = new U(0);

    /* renamed from: X0, reason: collision with root package name */
    public static final int[] f50958X0 = {R.attr.windowBackground};

    /* renamed from: Y0, reason: collision with root package name */
    public static final boolean f50959Y0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: A, reason: collision with root package name */
    public ViewGroup f50960A;

    /* renamed from: B, reason: collision with root package name */
    public TextView f50961B;

    /* renamed from: C, reason: collision with root package name */
    public View f50962C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f50963D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f50964E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f50965F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f50966G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f50967H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f50968I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f50969J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f50970K;

    /* renamed from: L, reason: collision with root package name */
    public C4119z[] f50971L;

    /* renamed from: M, reason: collision with root package name */
    public C4119z f50972M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f50973N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f50974O;

    /* renamed from: O0, reason: collision with root package name */
    public int f50975O0;

    /* renamed from: P, reason: collision with root package name */
    public boolean f50976P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f50978Q;

    /* renamed from: Q0, reason: collision with root package name */
    public boolean f50979Q0;

    /* renamed from: R, reason: collision with root package name */
    public Configuration f50980R;

    /* renamed from: R0, reason: collision with root package name */
    public Rect f50981R0;

    /* renamed from: S, reason: collision with root package name */
    public final int f50982S;

    /* renamed from: S0, reason: collision with root package name */
    public Rect f50983S0;

    /* renamed from: T, reason: collision with root package name */
    public int f50984T;

    /* renamed from: T0, reason: collision with root package name */
    public C4086E f50985T0;

    /* renamed from: U0, reason: collision with root package name */
    public OnBackInvokedDispatcher f50986U0;

    /* renamed from: V, reason: collision with root package name */
    public int f50987V;
    public OnBackInvokedCallback V0;

    /* renamed from: W, reason: collision with root package name */
    public boolean f50988W;

    /* renamed from: X, reason: collision with root package name */
    public C4117x f50989X;

    /* renamed from: Y, reason: collision with root package name */
    public C4117x f50990Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f50991Z;

    /* renamed from: j, reason: collision with root package name */
    public final Object f50992j;

    /* renamed from: k, reason: collision with root package name */
    public final Context f50993k;

    /* renamed from: l, reason: collision with root package name */
    public Window f50994l;
    public WindowCallbackC4116w m;
    public final Object n;

    /* renamed from: o, reason: collision with root package name */
    public AbstractC4094a f50995o;

    /* renamed from: p, reason: collision with root package name */
    public C4551i f50996p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f50997q;

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC1239l0 f50998r;

    /* renamed from: s, reason: collision with root package name */
    public C4111r f50999s;

    /* renamed from: t, reason: collision with root package name */
    public C4111r f51000t;
    public AbstractC4544b u;

    /* renamed from: v, reason: collision with root package name */
    public ActionBarContextView f51001v;

    /* renamed from: w, reason: collision with root package name */
    public PopupWindow f51002w;

    /* renamed from: x, reason: collision with root package name */
    public RunnableC4110q f51003x;

    /* renamed from: z, reason: collision with root package name */
    public boolean f51005z;

    /* renamed from: y, reason: collision with root package name */
    public C0748b0 f51004y = null;

    /* renamed from: P0, reason: collision with root package name */
    public final RunnableC4110q f50977P0 = new RunnableC4110q(this, 0);

    public LayoutInflaterFactory2C4082A(Context context, Window window, InterfaceC4105l interfaceC4105l, Object obj) {
        AbstractActivityC4104k abstractActivityC4104k = null;
        this.f50982S = -100;
        this.f50993k = context;
        this.n = interfaceC4105l;
        this.f50992j = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof AbstractActivityC4104k)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        abstractActivityC4104k = (AbstractActivityC4104k) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (abstractActivityC4104k != null) {
                this.f50982S = ((LayoutInflaterFactory2C4082A) abstractActivityC4104k.getDelegate()).f50982S;
            }
        }
        if (this.f50982S == -100) {
            String name = this.f50992j.getClass().getName();
            U u = f50957W0;
            Integer num = (Integer) u.get(name);
            if (num != null) {
                this.f50982S = num.intValue();
                u.remove(this.f50992j.getClass().getName());
            }
        }
        if (window != null) {
            o(window);
        }
        C1255u.d();
    }

    public static N1.e p(Context context) {
        N1.e eVar;
        N1.e eVar2;
        if (Build.VERSION.SDK_INT >= 33 || (eVar = AbstractC4109p.f51120c) == null) {
            return null;
        }
        N1.f fVar = eVar.f10490a;
        N1.e b7 = AbstractC4114u.b(context.getApplicationContext().getResources().getConfiguration());
        if (fVar.f10491a.isEmpty()) {
            eVar2 = N1.e.f10489b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i10 = 0;
            while (i10 < b7.f10490a.f10491a.size() + fVar.f10491a.size()) {
                Locale locale = i10 < fVar.f10491a.size() ? fVar.f10491a.get(i10) : b7.f10490a.f10491a.get(i10 - fVar.f10491a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i10++;
            }
            eVar2 = new N1.e(new N1.f(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return eVar2.f10490a.f10491a.isEmpty() ? b7 : eVar2;
    }

    public static Configuration t(Context context, int i10, N1.e eVar, Configuration configuration, boolean z5) {
        int i11 = i10 != 1 ? i10 != 2 ? z5 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = BitmapDescriptorFactory.HUE_RED;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (eVar != null) {
            AbstractC4114u.d(configuration2, eVar);
        }
        return configuration2;
    }

    public final void A() {
        w();
        if (this.f50965F && this.f50995o == null) {
            Object obj = this.f50992j;
            if (obj instanceof Activity) {
                this.f50995o = new C4093L((Activity) obj, this.f50966G);
            } else if (obj instanceof Dialog) {
                this.f50995o = new C4093L((Dialog) obj);
            }
            AbstractC4094a abstractC4094a = this.f50995o;
            if (abstractC4094a != null) {
                abstractC4094a.o(this.f50979Q0);
            }
        }
    }

    public final void B(int i10) {
        this.f50975O0 = (1 << i10) | this.f50975O0;
        if (this.f50991Z) {
            return;
        }
        View decorView = this.f50994l.getDecorView();
        WeakHashMap weakHashMap = W.f13115a;
        decorView.postOnAnimation(this.f50977P0);
        this.f50991Z = true;
    }

    public final int C(Context context, int i10) {
        if (i10 != -100) {
            if (i10 != -1) {
                if (i10 != 0) {
                    if (i10 != 1 && i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.f50990Y == null) {
                            this.f50990Y = new C4117x(this, context);
                        }
                        return this.f50990Y.i();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return y(context).i();
                }
            }
            return i10;
        }
        return -1;
    }

    public final boolean D() {
        boolean z5 = this.f50973N;
        this.f50973N = false;
        C4119z z6 = z(0);
        if (!z6.m) {
            AbstractC4544b abstractC4544b = this.u;
            if (abstractC4544b != null) {
                abstractC4544b.c();
                return true;
            }
            A();
            AbstractC4094a abstractC4094a = this.f50995o;
            if (abstractC4094a == null || !abstractC4094a.b()) {
                return false;
            }
        } else if (!z5) {
            s(z6, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0176, code lost:
    
        if (r2.f54134f.getCount() > 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0156, code lost:
    
        if (r2 != null) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E(l.C4119z r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l.LayoutInflaterFactory2C4082A.E(l.z, android.view.KeyEvent):void");
    }

    public final boolean F(C4119z c4119z, int i10, KeyEvent keyEvent) {
        q.k kVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c4119z.f51153k || G(c4119z, keyEvent)) && (kVar = c4119z.f51150h) != null) {
            return kVar.performShortcut(i10, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d5, code lost:
    
        if (r13.f51150h == null) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean G(l.C4119z r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l.LayoutInflaterFactory2C4082A.G(l.z, android.view.KeyEvent):boolean");
    }

    public final void H() {
        if (this.f51005z) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void I() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z5 = false;
            if (this.f50986U0 != null && (z(0).m || this.u != null)) {
                z5 = true;
            }
            if (z5 && this.V0 == null) {
                this.V0 = AbstractC4115v.b(this.f50986U0, this);
            } else {
                if (z5 || (onBackInvokedCallback = this.V0) == null) {
                    return;
                }
                AbstractC4115v.c(this.f50986U0, onBackInvokedCallback);
                this.V0 = null;
            }
        }
    }

    @Override // q.i
    public final boolean a(q.k kVar, MenuItem menuItem) {
        C4119z c4119z;
        Window.Callback callback = this.f50994l.getCallback();
        if (callback != null && !this.f50978Q) {
            q.k k10 = kVar.k();
            C4119z[] c4119zArr = this.f50971L;
            int length = c4119zArr != null ? c4119zArr.length : 0;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    c4119z = c4119zArr[i10];
                    if (c4119z != null && c4119z.f51150h == k10) {
                        break;
                    }
                    i10++;
                } else {
                    c4119z = null;
                    break;
                }
            }
            if (c4119z != null) {
                return callback.onMenuItemSelected(c4119z.f51143a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        if (((androidx.appcompat.widget.k1) r6.f20290e).f20532a.isOverflowMenuShowPending() != false) goto L10;
     */
    @Override // q.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(q.k r6) {
        /*
            r5 = this;
            androidx.appcompat.widget.l0 r6 = r5.f50998r
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Lb6
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.e()
            androidx.appcompat.widget.m0 r6 = r6.f20290e
            androidx.appcompat.widget.k1 r6 = (androidx.appcompat.widget.k1) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f20532a
            boolean r6 = r6.canShowOverflowMenu()
            if (r6 == 0) goto Lb6
            android.content.Context r6 = r5.f50993k
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L36
            androidx.appcompat.widget.l0 r6 = r5.f50998r
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.e()
            androidx.appcompat.widget.m0 r6 = r6.f20290e
            androidx.appcompat.widget.k1 r6 = (androidx.appcompat.widget.k1) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f20532a
            boolean r6 = r6.isOverflowMenuShowPending()
            if (r6 == 0) goto Lb6
        L36:
            android.view.Window r6 = r5.f50994l
            android.view.Window$Callback r6 = r6.getCallback()
            androidx.appcompat.widget.l0 r2 = r5.f50998r
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            r2.e()
            androidx.appcompat.widget.m0 r2 = r2.f20290e
            androidx.appcompat.widget.k1 r2 = (androidx.appcompat.widget.k1) r2
            androidx.appcompat.widget.Toolbar r2 = r2.f20532a
            boolean r2 = r2.isOverflowMenuShowing()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L6f
            androidx.appcompat.widget.l0 r0 = r5.f50998r
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.e()
            androidx.appcompat.widget.m0 r0 = r0.f20290e
            androidx.appcompat.widget.k1 r0 = (androidx.appcompat.widget.k1) r0
            androidx.appcompat.widget.Toolbar r0 = r0.f20532a
            r0.hideOverflowMenu()
            boolean r0 = r5.f50978Q
            if (r0 != 0) goto Lb5
            l.z r0 = r5.z(r1)
            q.k r0 = r0.f51150h
            r6.onPanelClosed(r3, r0)
            return
        L6f:
            if (r6 == 0) goto Lb5
            boolean r2 = r5.f50978Q
            if (r2 != 0) goto Lb5
            boolean r2 = r5.f50991Z
            if (r2 == 0) goto L8c
            int r2 = r5.f50975O0
            r0 = r0 & r2
            if (r0 == 0) goto L8c
            android.view.Window r0 = r5.f50994l
            android.view.View r0 = r0.getDecorView()
            l.q r2 = r5.f50977P0
            r0.removeCallbacks(r2)
            r2.run()
        L8c:
            l.z r0 = r5.z(r1)
            q.k r2 = r0.f51150h
            if (r2 == 0) goto Lb5
            boolean r4 = r0.f51155o
            if (r4 != 0) goto Lb5
            android.view.View r4 = r0.f51149g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto Lb5
            q.k r0 = r0.f51150h
            r6.onMenuOpened(r3, r0)
            androidx.appcompat.widget.l0 r6 = r5.f50998r
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.e()
            androidx.appcompat.widget.m0 r6 = r6.f20290e
            androidx.appcompat.widget.k1 r6 = (androidx.appcompat.widget.k1) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f20532a
            r6.showOverflowMenu()
        Lb5:
            return
        Lb6:
            l.z r6 = r5.z(r1)
            r6.n = r0
            r5.s(r6, r1)
            r0 = 0
            r5.E(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l.LayoutInflaterFactory2C4082A.b(q.k):void");
    }

    @Override // l.AbstractC4109p
    public final void c() {
        if (this.f50995o != null) {
            A();
            if (this.f50995o.g()) {
                return;
            }
            B(0);
        }
    }

    @Override // l.AbstractC4109p
    public final void e() {
        String str;
        this.f50974O = true;
        n(false, true);
        x();
        Object obj = this.f50992j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = AbstractC0265e.d(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                AbstractC4094a abstractC4094a = this.f50995o;
                if (abstractC4094a == null) {
                    this.f50979Q0 = true;
                } else {
                    abstractC4094a.o(true);
                }
            }
            synchronized (AbstractC4109p.f51125h) {
                AbstractC4109p.g(this);
                AbstractC4109p.f51124g.add(new WeakReference(this));
            }
        }
        this.f50980R = new Configuration(this.f50993k.getResources().getConfiguration());
        this.f50976P = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // l.AbstractC4109p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f50992j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = l.AbstractC4109p.f51125h
            monitor-enter(r0)
            l.AbstractC4109p.g(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r1
        L11:
            boolean r0 = r3.f50991Z
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.f50994l
            android.view.View r0 = r0.getDecorView()
            l.q r1 = r3.f50977P0
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.f50978Q = r0
            int r0 = r3.f50982S
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.f50992j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            y.U r0 = l.LayoutInflaterFactory2C4082A.f50957W0
            java.lang.Object r1 = r3.f50992j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f50982S
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            y.U r0 = l.LayoutInflaterFactory2C4082A.f50957W0
            java.lang.Object r1 = r3.f50992j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            l.a r0 = r3.f50995o
            if (r0 == 0) goto L63
            r0.j()
        L63:
            l.x r0 = r3.f50989X
            if (r0 == 0) goto L6a
            r0.c()
        L6a:
            l.x r0 = r3.f50990Y
            if (r0 == 0) goto L71
            r0.c()
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l.LayoutInflaterFactory2C4082A.f():void");
    }

    @Override // l.AbstractC4109p
    public final boolean h(int i10) {
        if (i10 == 8) {
            i10 = 108;
        } else if (i10 == 9) {
            i10 = 109;
        }
        if (this.f50969J && i10 == 108) {
            return false;
        }
        if (this.f50965F && i10 == 1) {
            this.f50965F = false;
        }
        if (i10 == 1) {
            H();
            this.f50969J = true;
            return true;
        }
        if (i10 == 2) {
            H();
            this.f50963D = true;
            return true;
        }
        if (i10 == 5) {
            H();
            this.f50964E = true;
            return true;
        }
        if (i10 == 10) {
            H();
            this.f50967H = true;
            return true;
        }
        if (i10 == 108) {
            H();
            this.f50965F = true;
            return true;
        }
        if (i10 != 109) {
            return this.f50994l.requestFeature(i10);
        }
        H();
        this.f50966G = true;
        return true;
    }

    @Override // l.AbstractC4109p
    public final void i(int i10) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.f50960A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f50993k).inflate(i10, viewGroup);
        this.m.a(this.f50994l.getCallback());
    }

    @Override // l.AbstractC4109p
    public final void j(View view) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.f50960A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.m.a(this.f50994l.getCallback());
    }

    @Override // l.AbstractC4109p
    public final void k(View view, ViewGroup.LayoutParams layoutParams) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.f50960A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.m.a(this.f50994l.getCallback());
    }

    @Override // l.AbstractC4109p
    public final void l(CharSequence charSequence) {
        this.f50997q = charSequence;
        InterfaceC1239l0 interfaceC1239l0 = this.f50998r;
        if (interfaceC1239l0 != null) {
            interfaceC1239l0.setWindowTitle(charSequence);
            return;
        }
        AbstractC4094a abstractC4094a = this.f50995o;
        if (abstractC4094a != null) {
            abstractC4094a.u(charSequence);
            return;
        }
        TextView textView = this.f50961B;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, l.l] */
    @Override // l.AbstractC4109p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p.AbstractC4544b m(p.InterfaceC4543a r9) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l.LayoutInflaterFactory2C4082A.m(p.a):p.b");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean n(boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l.LayoutInflaterFactory2C4082A.n(boolean, boolean):boolean");
    }

    public final void o(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f50994l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof WindowCallbackC4116w) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        WindowCallbackC4116w windowCallbackC4116w = new WindowCallbackC4116w(this, callback);
        this.m = windowCallbackC4116w;
        window.setCallback(windowCallbackC4116w);
        Context context = this.f50993k;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, f50958X0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            C1255u a2 = C1255u.a();
            synchronized (a2) {
                drawable = a2.f20607a.d(context, resourceId, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.f50994l = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f50986U0) != null) {
            return;
        }
        Object obj = this.f50992j;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.V0) != null) {
            AbstractC4115v.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.V0 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f50986U0 = AbstractC4115v.a(activity);
                I();
            }
        }
        this.f50986U0 = null;
        I();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00eb, code lost:
    
        if (r10.equals("ImageButton") == false) goto L20;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l.LayoutInflaterFactory2C4082A.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public final void q(int i10, C4119z c4119z, q.k kVar) {
        if (kVar == null) {
            if (c4119z == null && i10 >= 0) {
                C4119z[] c4119zArr = this.f50971L;
                if (i10 < c4119zArr.length) {
                    c4119z = c4119zArr[i10];
                }
            }
            if (c4119z != null) {
                kVar = c4119z.f51150h;
            }
        }
        if ((c4119z == null || c4119z.m) && !this.f50978Q) {
            WindowCallbackC4116w windowCallbackC4116w = this.m;
            Window.Callback callback = this.f50994l.getCallback();
            windowCallbackC4116w.getClass();
            try {
                windowCallbackC4116w.f51137e = true;
                callback.onPanelClosed(i10, kVar);
            } finally {
                windowCallbackC4116w.f51137e = false;
            }
        }
    }

    public final void r(q.k kVar) {
        if (this.f50970K) {
            return;
        }
        this.f50970K = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f50998r;
        actionBarOverlayLayout.e();
        ((k1) actionBarOverlayLayout.f20290e).f20532a.dismissPopupMenus();
        Window.Callback callback = this.f50994l.getCallback();
        if (callback != null && !this.f50978Q) {
            callback.onPanelClosed(108, kVar);
        }
        this.f50970K = false;
    }

    public final void s(C4119z c4119z, boolean z5) {
        C4118y c4118y;
        InterfaceC1239l0 interfaceC1239l0;
        if (z5 && c4119z.f51143a == 0 && (interfaceC1239l0 = this.f50998r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1239l0;
            actionBarOverlayLayout.e();
            if (((k1) actionBarOverlayLayout.f20290e).f20532a.isOverflowMenuShowing()) {
                r(c4119z.f51150h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f50993k.getSystemService("window");
        if (windowManager != null && c4119z.m && (c4118y = c4119z.f51147e) != null) {
            windowManager.removeView(c4118y);
            if (z5) {
                q(c4119z.f51143a, c4119z, null);
            }
        }
        c4119z.f51153k = false;
        c4119z.f51154l = false;
        c4119z.m = false;
        c4119z.f51148f = null;
        c4119z.n = true;
        if (this.f50972M == c4119z) {
            this.f50972M = null;
        }
        if (c4119z.f51143a == 0) {
            I();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4.dispatchKeyEvent(r7) != false) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean u(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l.LayoutInflaterFactory2C4082A.u(android.view.KeyEvent):boolean");
    }

    public final void v(int i10) {
        C4119z z5 = z(i10);
        if (z5.f51150h != null) {
            Bundle bundle = new Bundle();
            z5.f51150h.t(bundle);
            if (bundle.size() > 0) {
                z5.f51156p = bundle;
            }
            z5.f51150h.w();
            z5.f51150h.clear();
        }
        z5.f51155o = true;
        z5.n = true;
        if ((i10 == 108 || i10 == 0) && this.f50998r != null) {
            C4119z z6 = z(0);
            z6.f51153k = false;
            G(z6, null);
        }
    }

    public final void w() {
        ViewGroup viewGroup;
        if (this.f51005z) {
            return;
        }
        Context context = this.f50993k;
        int[] iArr = AbstractC3997a.f50289j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(117)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        int i10 = 0;
        int i11 = 1;
        if (obtainStyledAttributes.getBoolean(126, false)) {
            h(1);
        } else if (obtainStyledAttributes.getBoolean(117, false)) {
            h(108);
        }
        if (obtainStyledAttributes.getBoolean(118, false)) {
            h(109);
        }
        if (obtainStyledAttributes.getBoolean(119, false)) {
            h(10);
        }
        this.f50968I = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        x();
        this.f50994l.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        if (this.f50969J) {
            viewGroup = this.f50967H ? (ViewGroup) from.inflate(com.talabat.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(com.talabat.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f50968I) {
            viewGroup = (ViewGroup) from.inflate(com.talabat.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f50966G = false;
            this.f50965F = false;
        } else if (this.f50965F) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.talabat.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C4546d(context, typedValue.resourceId) : context).inflate(com.talabat.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC1239l0 interfaceC1239l0 = (InterfaceC1239l0) viewGroup.findViewById(com.talabat.R.id.decor_content_parent);
            this.f50998r = interfaceC1239l0;
            interfaceC1239l0.setWindowCallback(this.f50994l.getCallback());
            if (this.f50966G) {
                ((ActionBarOverlayLayout) this.f50998r).d(109);
            }
            if (this.f50963D) {
                ((ActionBarOverlayLayout) this.f50998r).d(2);
            }
            if (this.f50964E) {
                ((ActionBarOverlayLayout) this.f50998r).d(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb2 = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb2.append(this.f50965F);
            sb2.append(", windowActionBarOverlay: ");
            sb2.append(this.f50966G);
            sb2.append(", android:windowIsFloating: ");
            sb2.append(this.f50968I);
            sb2.append(", windowActionModeOverlay: ");
            sb2.append(this.f50967H);
            sb2.append(", windowNoTitle: ");
            throw new IllegalArgumentException(AbstractC3533l.l(sb2, this.f50969J, " }"));
        }
        C4111r c4111r = new C4111r(this, i10);
        WeakHashMap weakHashMap = W.f13115a;
        N.c(viewGroup, c4111r);
        if (this.f50998r == null) {
            this.f50961B = (TextView) viewGroup.findViewById(com.talabat.R.id.title);
        }
        boolean z5 = p1.f20581a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.talabat.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f50994l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f50994l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C4111r(this, i11));
        this.f50960A = viewGroup;
        Object obj = this.f50992j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f50997q;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC1239l0 interfaceC1239l02 = this.f50998r;
            if (interfaceC1239l02 != null) {
                interfaceC1239l02.setWindowTitle(title);
            } else {
                AbstractC4094a abstractC4094a = this.f50995o;
                if (abstractC4094a != null) {
                    abstractC4094a.u(title);
                } else {
                    TextView textView = this.f50961B;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f50960A.findViewById(R.id.content);
        View decorView = this.f50994l.getDecorView();
        contentFrameLayout2.f20349g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(122)) {
            obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(120)) {
            obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(121)) {
            obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f51005z = true;
        C4119z z6 = z(0);
        if (this.f50978Q || z6.f51150h != null) {
            return;
        }
        B(108);
    }

    public final void x() {
        if (this.f50994l == null) {
            Object obj = this.f50992j;
            if (obj instanceof Activity) {
                o(((Activity) obj).getWindow());
            }
        }
        if (this.f50994l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final AbstractC0388m y(Context context) {
        if (this.f50989X == null) {
            if (C2637g.f33116e == null) {
                Context applicationContext = context.getApplicationContext();
                C2637g.f33116e = new C2637g(applicationContext, (LocationManager) applicationContext.getSystemService(Param.LOCATION));
            }
            this.f50989X = new C4117x(this, C2637g.f33116e);
        }
        return this.f50989X;
    }

    public final C4119z z(int i10) {
        C4119z[] c4119zArr = this.f50971L;
        if (c4119zArr == null || c4119zArr.length <= i10) {
            C4119z[] c4119zArr2 = new C4119z[i10 + 1];
            if (c4119zArr != null) {
                System.arraycopy(c4119zArr, 0, c4119zArr2, 0, c4119zArr.length);
            }
            this.f50971L = c4119zArr2;
            c4119zArr = c4119zArr2;
        }
        C4119z c4119z = c4119zArr[i10];
        if (c4119z != null) {
            return c4119z;
        }
        C4119z c4119z2 = new C4119z();
        c4119z2.f51143a = i10;
        c4119z2.n = false;
        c4119zArr[i10] = c4119z2;
        return c4119z2;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
