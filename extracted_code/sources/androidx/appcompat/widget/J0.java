package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Method;
import k.AbstractC3997a;
import q.InterfaceC4612A;

/* loaded from: classes3.dex */
public class J0 implements InterfaceC4612A {

    /* renamed from: A, reason: collision with root package name */
    public static final Method f20373A;

    /* renamed from: B, reason: collision with root package name */
    public static final Method f20374B;

    /* renamed from: a, reason: collision with root package name */
    public final Context f20375a;

    /* renamed from: b, reason: collision with root package name */
    public ListAdapter f20376b;

    /* renamed from: c, reason: collision with root package name */
    public C1262x0 f20377c;

    /* renamed from: f, reason: collision with root package name */
    public int f20380f;

    /* renamed from: g, reason: collision with root package name */
    public int f20381g;

    /* renamed from: i, reason: collision with root package name */
    public boolean f20383i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f20384j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f20385k;
    public G0 n;

    /* renamed from: o, reason: collision with root package name */
    public View f20387o;

    /* renamed from: p, reason: collision with root package name */
    public AdapterView.OnItemClickListener f20388p;

    /* renamed from: q, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f20389q;

    /* renamed from: v, reason: collision with root package name */
    public final Handler f20393v;

    /* renamed from: x, reason: collision with root package name */
    public Rect f20395x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f20396y;

    /* renamed from: z, reason: collision with root package name */
    public final C f20397z;

    /* renamed from: d, reason: collision with root package name */
    public final int f20378d = -2;

    /* renamed from: e, reason: collision with root package name */
    public int f20379e = -2;

    /* renamed from: h, reason: collision with root package name */
    public final int f20382h = 1002;

    /* renamed from: l, reason: collision with root package name */
    public int f20386l = 0;
    public final int m = Integer.MAX_VALUE;

    /* renamed from: r, reason: collision with root package name */
    public final F0 f20390r = new F0(this, 1);

    /* renamed from: s, reason: collision with root package name */
    public final I0 f20391s = new I0(this);

    /* renamed from: t, reason: collision with root package name */
    public final H0 f20392t = new H0(this);
    public final F0 u = new F0(this, 0);

    /* renamed from: w, reason: collision with root package name */
    public final Rect f20394w = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f20373A = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                f20374B = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    public J0(Context context, AttributeSet attributeSet, int i10, int i11) {
        int resourceId;
        this.f20375a = context;
        this.f20393v = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3997a.f50292o, i10, 0);
        this.f20380f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f20381g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f20383i = true;
        }
        obtainStyledAttributes.recycle();
        C c2 = new C(context, attributeSet, i10, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC3997a.f50296s, i10, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            c2.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        c2.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : Hf.c.D(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.f20397z = c2;
        c2.setInputMethodMode(1);
    }

    @Override // q.InterfaceC4612A
    public final boolean a() {
        return this.f20397z.isShowing();
    }

    @Override // q.InterfaceC4612A
    public final void b() {
        int i10;
        int paddingBottom;
        C1262x0 c1262x0;
        C1262x0 c1262x02 = this.f20377c;
        Context context = this.f20375a;
        C c2 = this.f20397z;
        if (c1262x02 == null) {
            C1262x0 q5 = q(context, !this.f20396y);
            this.f20377c = q5;
            q5.setAdapter(this.f20376b);
            this.f20377c.setOnItemClickListener(this.f20388p);
            this.f20377c.setFocusable(true);
            this.f20377c.setFocusableInTouchMode(true);
            this.f20377c.setOnItemSelectedListener(new C0(this));
            this.f20377c.setOnScrollListener(this.f20392t);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f20389q;
            if (onItemSelectedListener != null) {
                this.f20377c.setOnItemSelectedListener(onItemSelectedListener);
            }
            c2.setContentView(this.f20377c);
        }
        Drawable background = c2.getBackground();
        Rect rect = this.f20394w;
        if (background != null) {
            background.getPadding(rect);
            int i11 = rect.top;
            i10 = rect.bottom + i11;
            if (!this.f20383i) {
                this.f20381g = -i11;
            }
        } else {
            rect.setEmpty();
            i10 = 0;
        }
        int a2 = D0.a(c2, this.f20387o, this.f20381g, c2.getInputMethodMode() == 2);
        int i12 = this.f20378d;
        if (i12 == -1) {
            paddingBottom = a2 + i10;
        } else {
            int i13 = this.f20379e;
            int a10 = this.f20377c.a(i13 != -2 ? i13 != -1 ? View.MeasureSpec.makeMeasureSpec(i13, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), LinearLayoutManager.INVALID_OFFSET), a2);
            paddingBottom = a10 + (a10 > 0 ? this.f20377c.getPaddingBottom() + this.f20377c.getPaddingTop() + i10 : 0);
        }
        boolean z5 = c2.getInputMethodMode() == 2;
        c2.setWindowLayoutType(this.f20382h);
        if (c2.isShowing()) {
            if (this.f20387o.isAttachedToWindow()) {
                int i14 = this.f20379e;
                if (i14 == -1) {
                    i14 = -1;
                } else if (i14 == -2) {
                    i14 = this.f20387o.getWidth();
                }
                if (i12 == -1) {
                    i12 = z5 ? paddingBottom : -1;
                    if (z5) {
                        c2.setWidth(this.f20379e == -1 ? -1 : 0);
                        c2.setHeight(0);
                    } else {
                        c2.setWidth(this.f20379e == -1 ? -1 : 0);
                        c2.setHeight(-1);
                    }
                } else if (i12 == -2) {
                    i12 = paddingBottom;
                }
                c2.setOutsideTouchable(true);
                int i15 = i14;
                View view = this.f20387o;
                int i16 = this.f20380f;
                int i17 = this.f20381g;
                int i18 = i15 < 0 ? -1 : i15;
                if (i12 < 0) {
                    i12 = -1;
                }
                c2.update(view, i16, i17, i18, i12);
                return;
            }
            return;
        }
        int i19 = this.f20379e;
        if (i19 == -1) {
            i19 = -1;
        } else if (i19 == -2) {
            i19 = this.f20387o.getWidth();
        }
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = paddingBottom;
        }
        c2.setWidth(i19);
        c2.setHeight(i12);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f20373A;
            if (method != null) {
                try {
                    method.invoke(c2, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        } else {
            E0.b(c2, true);
        }
        c2.setOutsideTouchable(true);
        c2.setTouchInterceptor(this.f20391s);
        if (this.f20385k) {
            c2.setOverlapAnchor(this.f20384j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f20374B;
            if (method2 != null) {
                try {
                    method2.invoke(c2, this.f20395x);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            E0.a(c2, this.f20395x);
        }
        c2.showAsDropDown(this.f20387o, this.f20380f, this.f20381g, this.f20386l);
        this.f20377c.setSelection(-1);
        if ((!this.f20396y || this.f20377c.isInTouchMode()) && (c1262x0 = this.f20377c) != null) {
            c1262x0.setListSelectionHidden(true);
            c1262x0.requestLayout();
        }
        if (this.f20396y) {
            return;
        }
        this.f20393v.post(this.u);
    }

    public final int c() {
        return this.f20380f;
    }

    public final void d(int i10) {
        this.f20380f = i10;
    }

    @Override // q.InterfaceC4612A
    public final void dismiss() {
        C c2 = this.f20397z;
        c2.dismiss();
        c2.setContentView(null);
        this.f20377c = null;
        this.f20393v.removeCallbacks(this.f20390r);
    }

    public final Drawable f() {
        return this.f20397z.getBackground();
    }

    public final void h(int i10) {
        this.f20381g = i10;
        this.f20383i = true;
    }

    public final int k() {
        if (this.f20383i) {
            return this.f20381g;
        }
        return 0;
    }

    public void l(ListAdapter listAdapter) {
        G0 g02 = this.n;
        if (g02 == null) {
            this.n = new G0(this);
        } else {
            ListAdapter listAdapter2 = this.f20376b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(g02);
            }
        }
        this.f20376b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.n);
        }
        C1262x0 c1262x0 = this.f20377c;
        if (c1262x0 != null) {
            c1262x0.setAdapter(this.f20376b);
        }
    }

    @Override // q.InterfaceC4612A
    public final C1262x0 n() {
        return this.f20377c;
    }

    public final void o(Drawable drawable) {
        this.f20397z.setBackgroundDrawable(drawable);
    }

    public C1262x0 q(Context context, boolean z5) {
        return new C1262x0(context, z5);
    }

    public final void r(int i10) {
        Drawable background = this.f20397z.getBackground();
        if (background == null) {
            this.f20379e = i10;
            return;
        }
        Rect rect = this.f20394w;
        background.getPadding(rect);
        this.f20379e = rect.left + rect.right + i10;
    }
}
