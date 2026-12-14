package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.talabat.R;
import k.AbstractC3997a;

/* loaded from: classes3.dex */
public final class k1 implements InterfaceC1241m0 {

    /* renamed from: a, reason: collision with root package name */
    public final Toolbar f20532a;

    /* renamed from: b, reason: collision with root package name */
    public int f20533b;

    /* renamed from: c, reason: collision with root package name */
    public final View f20534c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f20535d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f20536e;

    /* renamed from: f, reason: collision with root package name */
    public final Drawable f20537f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f20538g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f20539h;

    /* renamed from: i, reason: collision with root package name */
    public final CharSequence f20540i;

    /* renamed from: j, reason: collision with root package name */
    public final CharSequence f20541j;

    /* renamed from: k, reason: collision with root package name */
    public Window.Callback f20542k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f20543l;
    public C1240m m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final Drawable f20544o;

    public k1(Toolbar toolbar, boolean z5) {
        Drawable drawable;
        this.n = 0;
        this.f20532a = toolbar;
        this.f20539h = toolbar.getTitle();
        this.f20540i = toolbar.getSubtitle();
        this.f20538g = this.f20539h != null;
        this.f20537f = toolbar.getNavigationIcon();
        com.google.android.gms.auth.api.signin.internal.i J10 = com.google.android.gms.auth.api.signin.internal.i.J(toolbar.getContext(), null, AbstractC3997a.f50280a, R.attr.actionBarStyle);
        TypedArray typedArray = (TypedArray) J10.f28678c;
        int i10 = 15;
        this.f20544o = J10.z(15);
        if (z5) {
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                this.f20538g = true;
                this.f20539h = text;
                if ((this.f20533b & 8) != 0) {
                    toolbar.setTitle(text);
                    if (this.f20538g) {
                        R1.W.m(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f20540i = text2;
                if ((this.f20533b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable z6 = J10.z(20);
            if (z6 != null) {
                this.f20536e = z6;
                c();
            }
            Drawable z10 = J10.z(17);
            if (z10 != null) {
                this.f20535d = z10;
                c();
            }
            if (this.f20537f == null && (drawable = this.f20544o) != null) {
                this.f20537f = drawable;
                if ((this.f20533b & 4) != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f20534c;
                if (view != null && (this.f20533b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f20534c = inflate;
                if (inflate != null && (this.f20533b & 16) != 0) {
                    toolbar.addView(inflate);
                }
                a(this.f20533b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                toolbar.setContentInsetsRelative(Math.max(dimensionPixelOffset, 0), Math.max(dimensionPixelOffset2, 0));
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                toolbar.setTitleTextAppearance(toolbar.getContext(), resourceId2);
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                toolbar.setSubtitleTextAppearance(toolbar.getContext(), resourceId3);
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f20544o = toolbar.getNavigationIcon();
            } else {
                i10 = 11;
            }
            this.f20533b = i10;
        }
        J10.K();
        if (R.string.abc_action_bar_up_description != this.n) {
            this.n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i11 = this.n;
                this.f20541j = i11 != 0 ? toolbar.getContext().getString(i11) : null;
                b();
            }
        }
        this.f20541j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new i1(this));
    }

    public final void a(int i10) {
        View view;
        int i11 = this.f20533b ^ i10;
        this.f20533b = i10;
        if (i11 != 0) {
            int i12 = i11 & 4;
            Toolbar toolbar = this.f20532a;
            if (i12 != 0) {
                if ((i10 & 4) != 0) {
                    b();
                }
                if ((this.f20533b & 4) != 0) {
                    Drawable drawable = this.f20537f;
                    if (drawable == null) {
                        drawable = this.f20544o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i11 & 3) != 0) {
                c();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    toolbar.setTitle(this.f20539h);
                    toolbar.setSubtitle(this.f20540i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f20534c) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.f20533b & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.f20541j);
            Toolbar toolbar = this.f20532a;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.n);
            } else {
                toolbar.setNavigationContentDescription(this.f20541j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i10 = this.f20533b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) != 0) {
            drawable = this.f20536e;
            if (drawable == null) {
                drawable = this.f20535d;
            }
        } else {
            drawable = this.f20535d;
        }
        this.f20532a.setLogo(drawable);
    }
}
