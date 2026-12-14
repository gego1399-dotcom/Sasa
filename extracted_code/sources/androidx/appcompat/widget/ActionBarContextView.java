package androidx.appcompat.widget;

import R1.C0748b0;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import k.AbstractC3997a;
import p.AbstractC4544b;

/* loaded from: classes3.dex */
public class ActionBarContextView extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public final C1216a f20263a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f20264b;

    /* renamed from: c, reason: collision with root package name */
    public ActionMenuView f20265c;

    /* renamed from: d, reason: collision with root package name */
    public C1240m f20266d;

    /* renamed from: e, reason: collision with root package name */
    public int f20267e;

    /* renamed from: f, reason: collision with root package name */
    public C0748b0 f20268f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f20269g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f20270h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f20271i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f20272j;

    /* renamed from: k, reason: collision with root package name */
    public View f20273k;

    /* renamed from: l, reason: collision with root package name */
    public View f20274l;
    public View m;
    public LinearLayout n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f20275o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f20276p;

    /* renamed from: q, reason: collision with root package name */
    public final int f20277q;

    /* renamed from: r, reason: collision with root package name */
    public final int f20278r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f20279s;

    /* renamed from: t, reason: collision with root package name */
    public final int f20280t;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        int resourceId;
        this.f20263a = new C1216a(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f20264b = context;
        } else {
            this.f20264b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3997a.f50283d, R.attr.actionModeStyle, 0);
        setBackground((!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) ? obtainStyledAttributes.getDrawable(0) : Hf.c.D(context, resourceId));
        this.f20277q = obtainStyledAttributes.getResourceId(5, 0);
        this.f20278r = obtainStyledAttributes.getResourceId(4, 0);
        this.f20267e = obtainStyledAttributes.getLayoutDimension(3, 0);
        this.f20280t = obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }

    public static int f(View view, int i10, int i11) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, LinearLayoutManager.INVALID_OFFSET), i11);
        return Math.max(0, i10 - view.getMeasuredWidth());
    }

    public static int g(View view, int i10, int i11, int i12, boolean z5) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = ((i12 - measuredHeight) / 2) + i11;
        if (z5) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z5 ? -measuredWidth : measuredWidth;
    }

    public final void c(AbstractC4544b abstractC4544b) {
        View view = this.f20273k;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f20280t, (ViewGroup) this, false);
            this.f20273k = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f20273k);
        }
        View findViewById = this.f20273k.findViewById(R.id.action_mode_close_button);
        this.f20274l = findViewById;
        findViewById.setOnClickListener(new ViewOnClickListenerC1220c(0, abstractC4544b));
        q.k e10 = abstractC4544b.e();
        C1240m c1240m = this.f20266d;
        if (c1240m != null) {
            c1240m.b();
            C1230h c1230h = c1240m.f20563t;
            if (c1230h != null && c1230h.b()) {
                c1230h.f54212i.dismiss();
            }
        }
        C1240m c1240m2 = new C1240m(getContext());
        this.f20266d = c1240m2;
        c1240m2.f20557l = true;
        c1240m2.m = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        e10.b(this.f20266d, this.f20264b);
        C1240m c1240m3 = this.f20266d;
        q.y yVar = c1240m3.f20553h;
        if (yVar == null) {
            q.y yVar2 = (q.y) c1240m3.f20549d.inflate(c1240m3.f20551f, (ViewGroup) this, false);
            c1240m3.f20553h = yVar2;
            yVar2.b(c1240m3.f20548c);
            c1240m3.e();
        }
        q.y yVar3 = c1240m3.f20553h;
        if (yVar != yVar3) {
            ((ActionMenuView) yVar3).setPresenter(c1240m3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) yVar3;
        this.f20265c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f20265c, layoutParams);
    }

    public final void d() {
        if (this.n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.n = linearLayout;
            this.f20275o = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f20276p = (TextView) this.n.findViewById(R.id.action_bar_subtitle);
            int i10 = this.f20277q;
            if (i10 != 0) {
                this.f20275o.setTextAppearance(getContext(), i10);
            }
            int i11 = this.f20278r;
            if (i11 != 0) {
                this.f20276p.setTextAppearance(getContext(), i11);
            }
        }
        this.f20275o.setText(this.f20271i);
        this.f20276p.setText(this.f20272j);
        boolean isEmpty = TextUtils.isEmpty(this.f20271i);
        boolean isEmpty2 = TextUtils.isEmpty(this.f20272j);
        this.f20276p.setVisibility(!isEmpty2 ? 0 : 8);
        this.n.setVisibility((isEmpty && isEmpty2) ? 8 : 0);
        if (this.n.getParent() == null) {
            addView(this.n);
        }
    }

    public final void e() {
        removeAllViews();
        this.m = null;
        this.f20265c = null;
        this.f20266d = null;
        View view = this.f20274l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f20268f != null ? this.f20263a.f20475a : getVisibility();
    }

    public int getContentHeight() {
        return this.f20267e;
    }

    public CharSequence getSubtitle() {
        return this.f20272j;
    }

    public CharSequence getTitle() {
        return this.f20271i;
    }

    @Override // android.view.View
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            C0748b0 c0748b0 = this.f20268f;
            if (c0748b0 != null) {
                c0748b0.b();
            }
            super.setVisibility(i10);
        }
    }

    public final C0748b0 i(int i10, long j10) {
        C0748b0 c0748b0 = this.f20268f;
        if (c0748b0 != null) {
            c0748b0.b();
        }
        C1216a c1216a = this.f20263a;
        if (i10 != 0) {
            C0748b0 a2 = R1.W.a(this);
            a2.a(BitmapDescriptorFactory.HUE_RED);
            a2.c(j10);
            ((ActionBarContextView) c1216a.f20477c).f20268f = a2;
            c1216a.f20475a = i10;
            a2.d(c1216a);
            return a2;
        }
        if (getVisibility() != 0) {
            setAlpha(BitmapDescriptorFactory.HUE_RED);
        }
        C0748b0 a10 = R1.W.a(this);
        a10.a(1.0f);
        a10.c(j10);
        ((ActionBarContextView) c1216a.f20477c).f20268f = a10;
        c1216a.f20475a = i10;
        a10.d(c1216a);
        return a10;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC3997a.f50280a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        C1240m c1240m = this.f20266d;
        if (c1240m != null) {
            Configuration configuration2 = c1240m.f20547b.getResources().getConfiguration();
            int i10 = configuration2.screenWidthDp;
            int i11 = configuration2.screenHeightDp;
            c1240m.f20559p = (configuration2.smallestScreenWidthDp > 600 || i10 > 600 || (i10 > 960 && i11 > 720) || (i10 > 720 && i11 > 960)) ? 5 : (i10 >= 500 || (i10 > 640 && i11 > 480) || (i10 > 480 && i11 > 640)) ? 4 : i10 >= 360 ? 3 : 2;
            q.k kVar = c1240m.f20548c;
            if (kVar != null) {
                kVar.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1240m c1240m = this.f20266d;
        if (c1240m != null) {
            c1240m.b();
            C1230h c1230h = this.f20266d.f20563t;
            if (c1230h == null || !c1230h.b()) {
                return;
            }
            c1230h.f54212i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f20270h = false;
        }
        if (!this.f20270h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f20270h = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f20270h = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        boolean z6 = p1.f20581a;
        boolean z10 = getLayoutDirection() == 1;
        int paddingRight = z10 ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f20273k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f20273k.getLayoutParams();
            int i14 = z10 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = z10 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i16 = z10 ? paddingRight - i14 : paddingRight + i14;
            int g8 = g(this.f20273k, i16, paddingTop, paddingTop2, z10) + i16;
            paddingRight = z10 ? g8 - i15 : g8 + i15;
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout != null && this.m == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(this.n, paddingRight, paddingTop, paddingTop2, z10);
        }
        View view2 = this.m;
        if (view2 != null) {
            g(view2, paddingRight, paddingTop, paddingTop2, z10);
        }
        int paddingLeft = z10 ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f20265c;
        if (actionMenuView != null) {
            g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z10);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i10);
        int i12 = this.f20267e;
        if (i12 <= 0) {
            i12 = View.MeasureSpec.getSize(i11);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i13 = i12 - paddingBottom;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, LinearLayoutManager.INVALID_OFFSET);
        View view = this.f20273k;
        if (view != null) {
            int f6 = f(view, paddingLeft, makeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f20273k.getLayoutParams();
            paddingLeft = f6 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f20265c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.f20265c, paddingLeft, makeMeasureSpec);
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout != null && this.m == null) {
            if (this.f20279s) {
                this.n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                int measuredWidth = this.n.getMeasuredWidth();
                boolean z5 = measuredWidth <= paddingLeft;
                if (z5) {
                    paddingLeft -= measuredWidth;
                }
                this.n.setVisibility(z5 ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, makeMeasureSpec);
            }
        }
        View view2 = this.m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i14 = layoutParams.width;
            int i15 = i14 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i14 >= 0) {
                paddingLeft = Math.min(i14, paddingLeft);
            }
            int i16 = layoutParams.height;
            int i17 = i16 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i16 >= 0) {
                i13 = Math.min(i16, i13);
            }
            this.m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i15), View.MeasureSpec.makeMeasureSpec(i13, i17));
        }
        if (this.f20267e > 0) {
            setMeasuredDimension(size, i12);
            return;
        }
        int childCount = getChildCount();
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            int measuredHeight = getChildAt(i19).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i18) {
                i18 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i18);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f20269g = false;
        }
        if (!this.f20269g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f20269g = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f20269g = false;
        return true;
    }

    public void setContentHeight(int i10) {
        this.f20267e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.m;
        if (view2 != null) {
            removeView(view2);
        }
        this.m = view;
        if (view != null && (linearLayout = this.n) != null) {
            removeView(linearLayout);
            this.n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f20272j = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f20271i = charSequence;
        d();
        R1.W.m(this, charSequence);
    }

    public void setTitleOptional(boolean z5) {
        if (z5 != this.f20279s) {
            requestLayout();
        }
        this.f20279s = z5;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
