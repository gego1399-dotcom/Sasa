package androidx.appcompat.widget;

import a4.C1123a;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public class ActionMenuView extends LinearLayoutCompat implements q.j, q.y {

    /* renamed from: A, reason: collision with root package name */
    public InterfaceC1248q f20309A;

    /* renamed from: p, reason: collision with root package name */
    public q.k f20310p;

    /* renamed from: q, reason: collision with root package name */
    public Context f20311q;

    /* renamed from: r, reason: collision with root package name */
    public int f20312r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f20313s;

    /* renamed from: t, reason: collision with root package name */
    public C1240m f20314t;
    public q.v u;

    /* renamed from: v, reason: collision with root package name */
    public q.i f20315v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f20316w;

    /* renamed from: x, reason: collision with root package name */
    public int f20317x;

    /* renamed from: y, reason: collision with root package name */
    public final int f20318y;

    /* renamed from: z, reason: collision with root package name */
    public final int f20319z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f20318y = (int) (56.0f * f6);
        this.f20319z = (int) (f6 * 4.0f);
        this.f20311q = context;
        this.f20312r = 0;
    }

    public static C1244o j() {
        C1244o c1244o = new C1244o(-2, -2);
        c1244o.f20568a = false;
        ((LinearLayout.LayoutParams) c1244o).gravity = 16;
        return c1244o;
    }

    public static C1244o k(ViewGroup.LayoutParams layoutParams) {
        C1244o c1244o;
        if (layoutParams == null) {
            return j();
        }
        if (layoutParams instanceof C1244o) {
            C1244o c1244o2 = (C1244o) layoutParams;
            c1244o = new C1244o(c1244o2);
            c1244o.f20568a = c1244o2.f20568a;
        } else {
            c1244o = new C1244o(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c1244o).gravity <= 0) {
            ((LinearLayout.LayoutParams) c1244o).gravity = 16;
        }
        return c1244o;
    }

    @Override // q.j
    public final boolean a(q.m mVar) {
        return this.f20310p.q(mVar, null, 0);
    }

    @Override // q.y
    public final void b(q.k kVar) {
        this.f20310p = kVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1244o;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ B0 generateDefaultLayoutParams() {
        return j();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: g */
    public final B0 generateLayoutParams(AttributeSet attributeSet) {
        return new C1244o(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return j();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }

    public Menu getMenu() {
        if (this.f20310p == null) {
            Context context = getContext();
            q.k kVar = new q.k(context);
            this.f20310p = kVar;
            kVar.f54146e = new C1246p(this);
            C1240m c1240m = new C1240m(context);
            this.f20314t = c1240m;
            c1240m.f20557l = true;
            c1240m.m = true;
            q.v vVar = this.u;
            if (vVar == null) {
                vVar = new C1123a(4);
            }
            c1240m.f20550e = vVar;
            this.f20310p.b(c1240m, this.f20311q);
            C1240m c1240m2 = this.f20314t;
            c1240m2.f20553h = this;
            this.f20310p = c1240m2.f20548c;
        }
        return this.f20310p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C1240m c1240m = this.f20314t;
        C1238l c1238l = c1240m.f20554i;
        if (c1238l != null) {
            return c1238l.getDrawable();
        }
        if (c1240m.f20556k) {
            return c1240m.f20555j;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f20312r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ B0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return k(layoutParams);
    }

    public final boolean l(int i10) {
        boolean z5 = false;
        if (i10 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i10 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof InterfaceC1242n)) {
            z5 = ((InterfaceC1242n) childAt).b();
        }
        return (i10 <= 0 || !(childAt2 instanceof InterfaceC1242n)) ? z5 : ((InterfaceC1242n) childAt2).c() | z5;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1240m c1240m = this.f20314t;
        if (c1240m != null) {
            c1240m.e();
            if (this.f20314t.k()) {
                this.f20314t.b();
                this.f20314t.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1240m c1240m = this.f20314t;
        if (c1240m != null) {
            c1240m.b();
            C1230h c1230h = c1240m.f20563t;
            if (c1230h == null || !c1230h.b()) {
                return;
            }
            c1230h.f54212i.dismiss();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        int width;
        int i14;
        if (!this.f20316w) {
            super.onLayout(z5, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i15 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i16 = i12 - i10;
        int paddingRight = (i16 - getPaddingRight()) - getPaddingLeft();
        boolean z6 = p1.f20581a;
        boolean z10 = getLayoutDirection() == 1;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() != 8) {
                C1244o c1244o = (C1244o) childAt.getLayoutParams();
                if (c1244o.f20568a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (l(i19)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z10) {
                        i14 = getPaddingLeft() + ((LinearLayout.LayoutParams) c1244o).leftMargin;
                        width = i14 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c1244o).rightMargin;
                        i14 = width - measuredWidth;
                    }
                    int i20 = i15 - (measuredHeight / 2);
                    childAt.layout(i14, i20, width, measuredHeight + i20);
                    paddingRight -= measuredWidth;
                    i17 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1244o).leftMargin) + ((LinearLayout.LayoutParams) c1244o).rightMargin;
                    l(i19);
                    i18++;
                }
            }
        }
        if (childCount == 1 && i17 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i21 = (i16 / 2) - (measuredWidth2 / 2);
            int i22 = i15 - (measuredHeight2 / 2);
            childAt2.layout(i21, i22, measuredWidth2 + i21, measuredHeight2 + i22);
            return;
        }
        int i23 = i18 - (i17 ^ 1);
        int max = Math.max(0, i23 > 0 ? paddingRight / i23 : 0);
        if (z10) {
            int width2 = getWidth() - getPaddingRight();
            for (int i24 = 0; i24 < childCount; i24++) {
                View childAt3 = getChildAt(i24);
                C1244o c1244o2 = (C1244o) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c1244o2.f20568a) {
                    int i25 = width2 - ((LinearLayout.LayoutParams) c1244o2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i26 = i15 - (measuredHeight3 / 2);
                    childAt3.layout(i25 - measuredWidth3, i26, i25, measuredHeight3 + i26);
                    width2 = i25 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c1244o2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i27 = 0; i27 < childCount; i27++) {
            View childAt4 = getChildAt(i27);
            C1244o c1244o3 = (C1244o) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c1244o3.f20568a) {
                int i28 = paddingLeft + ((LinearLayout.LayoutParams) c1244o3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i29 = i15 - (measuredHeight4 / 2);
                childAt4.layout(i28, i29, i28 + measuredWidth4, measuredHeight4 + i29);
                paddingLeft = measuredWidth4 + ((LinearLayout.LayoutParams) c1244o3).rightMargin + max + i28;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        ?? r11;
        int i14;
        int i15;
        q.k kVar;
        boolean z5 = this.f20316w;
        boolean z6 = View.MeasureSpec.getMode(i10) == 1073741824;
        this.f20316w = z6;
        if (z5 != z6) {
            this.f20317x = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.f20316w && (kVar = this.f20310p) != null && size != this.f20317x) {
            this.f20317x = size;
            kVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.f20316w || childCount <= 0) {
            for (int i16 = 0; i16 < childCount; i16++) {
                C1244o c1244o = (C1244o) getChildAt(i16).getLayoutParams();
                ((LinearLayout.LayoutParams) c1244o).rightMargin = 0;
                ((LinearLayout.LayoutParams) c1244o).leftMargin = 0;
            }
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i10);
        int size3 = View.MeasureSpec.getSize(i11);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingBottom, -2);
        int i17 = size2 - paddingRight;
        int i18 = this.f20318y;
        int i19 = i17 / i18;
        int i20 = i17 % i18;
        if (i19 == 0) {
            setMeasuredDimension(i17, 0);
            return;
        }
        int i21 = (i20 / i19) + i18;
        int childCount2 = getChildCount();
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        boolean z10 = false;
        int i26 = 0;
        long j10 = 0;
        while (true) {
            i12 = this.f20319z;
            if (i25 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i25);
            int i27 = size3;
            int i28 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i14 = i21;
            } else {
                boolean z11 = childAt instanceof ActionMenuItemView;
                i23++;
                if (z11) {
                    childAt.setPadding(i12, 0, i12, 0);
                }
                C1244o c1244o2 = (C1244o) childAt.getLayoutParams();
                c1244o2.f20573f = false;
                c1244o2.f20570c = 0;
                c1244o2.f20569b = 0;
                c1244o2.f20571d = false;
                ((LinearLayout.LayoutParams) c1244o2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c1244o2).rightMargin = 0;
                c1244o2.f20572e = z11 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i29 = c1244o2.f20568a ? 1 : i19;
                C1244o c1244o3 = (C1244o) childAt.getLayoutParams();
                int i30 = i19;
                i14 = i21;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i28, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z11 ? (ActionMenuItemView) childAt : null;
                boolean z12 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z13 = z12;
                if (i29 <= 0 || (z12 && i29 < 2)) {
                    i15 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i14 * i29, LinearLayoutManager.INVALID_OFFSET), makeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i15 = measuredWidth / i14;
                    if (measuredWidth % i14 != 0) {
                        i15++;
                    }
                    if (z13 && i15 < 2) {
                        i15 = 2;
                    }
                }
                c1244o3.f20571d = !c1244o3.f20568a && z13;
                c1244o3.f20569b = i15;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i15 * i14, 1073741824), makeMeasureSpec);
                i24 = Math.max(i24, i15);
                if (c1244o2.f20571d) {
                    i26++;
                }
                if (c1244o2.f20568a) {
                    z10 = true;
                }
                i19 = i30 - i15;
                i22 = Math.max(i22, childAt.getMeasuredHeight());
                if (i15 == 1) {
                    j10 |= 1 << i25;
                }
            }
            i25++;
            size3 = i27;
            paddingBottom = i28;
            i21 = i14;
        }
        int i31 = size3;
        int i32 = i19;
        int i33 = i21;
        boolean z14 = z10 && i23 == 2;
        int i34 = i32;
        boolean z15 = false;
        while (i26 > 0 && i34 > 0) {
            int i35 = Integer.MAX_VALUE;
            long j11 = 0;
            int i36 = 0;
            int i37 = 0;
            while (i37 < childCount2) {
                int i38 = i22;
                C1244o c1244o4 = (C1244o) getChildAt(i37).getLayoutParams();
                boolean z16 = z14;
                if (c1244o4.f20571d) {
                    int i39 = c1244o4.f20569b;
                    if (i39 < i35) {
                        j11 = 1 << i37;
                        i35 = i39;
                        i36 = 1;
                    } else if (i39 == i35) {
                        j11 |= 1 << i37;
                        i36++;
                    }
                }
                i37++;
                z14 = z16;
                i22 = i38;
            }
            i13 = i22;
            boolean z17 = z14;
            j10 |= j11;
            if (i36 > i34) {
                break;
            }
            int i40 = i35 + 1;
            int i41 = 0;
            while (i41 < childCount2) {
                View childAt2 = getChildAt(i41);
                C1244o c1244o5 = (C1244o) childAt2.getLayoutParams();
                boolean z18 = z10;
                long j12 = 1 << i41;
                if ((j11 & j12) != 0) {
                    if (z17 && c1244o5.f20572e) {
                        r11 = 1;
                        r11 = 1;
                        if (i34 == 1) {
                            childAt2.setPadding(i12 + i33, 0, i12, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c1244o5.f20569b += r11;
                    c1244o5.f20573f = r11;
                    i34--;
                } else if (c1244o5.f20569b == i40) {
                    j10 |= j12;
                }
                i41++;
                z10 = z18;
            }
            z14 = z17;
            i22 = i13;
            z15 = true;
        }
        i13 = i22;
        boolean z19 = !z10 && i23 == 1;
        if (i34 > 0 && j10 != 0 && (i34 < i23 - 1 || z19 || i24 > 1)) {
            float bitCount = Long.bitCount(j10);
            if (!z19) {
                if ((j10 & 1) != 0 && !((C1244o) getChildAt(0).getLayoutParams()).f20572e) {
                    bitCount -= 0.5f;
                }
                int i42 = childCount2 - 1;
                if ((j10 & (1 << i42)) != 0 && !((C1244o) getChildAt(i42).getLayoutParams()).f20572e) {
                    bitCount -= 0.5f;
                }
            }
            int i43 = bitCount > BitmapDescriptorFactory.HUE_RED ? (int) ((i34 * i33) / bitCount) : 0;
            boolean z20 = z15;
            for (int i44 = 0; i44 < childCount2; i44++) {
                if ((j10 & (1 << i44)) != 0) {
                    View childAt3 = getChildAt(i44);
                    C1244o c1244o6 = (C1244o) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c1244o6.f20570c = i43;
                        c1244o6.f20573f = true;
                        if (i44 == 0 && !c1244o6.f20572e) {
                            ((LinearLayout.LayoutParams) c1244o6).leftMargin = (-i43) / 2;
                        }
                        z20 = true;
                    } else if (c1244o6.f20568a) {
                        c1244o6.f20570c = i43;
                        c1244o6.f20573f = true;
                        ((LinearLayout.LayoutParams) c1244o6).rightMargin = (-i43) / 2;
                        z20 = true;
                    } else {
                        if (i44 != 0) {
                            ((LinearLayout.LayoutParams) c1244o6).leftMargin = i43 / 2;
                        }
                        if (i44 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c1244o6).rightMargin = i43 / 2;
                        }
                    }
                }
            }
            z15 = z20;
        }
        if (z15) {
            for (int i45 = 0; i45 < childCount2; i45++) {
                View childAt4 = getChildAt(i45);
                C1244o c1244o7 = (C1244o) childAt4.getLayoutParams();
                if (c1244o7.f20573f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c1244o7.f20569b * i33) + c1244o7.f20570c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i17, mode != 1073741824 ? i13 : i31);
    }

    public void setExpandedActionViewsExclusive(boolean z5) {
        this.f20314t.f20560q = z5;
    }

    public void setOnMenuItemClickListener(InterfaceC1248q interfaceC1248q) {
        this.f20309A = interfaceC1248q;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C1240m c1240m = this.f20314t;
        C1238l c1238l = c1240m.f20554i;
        if (c1238l != null) {
            c1238l.setImageDrawable(drawable);
        } else {
            c1240m.f20556k = true;
            c1240m.f20555j = drawable;
        }
    }

    public void setOverflowReserved(boolean z5) {
        this.f20313s = z5;
    }

    public void setPopupTheme(int i10) {
        if (this.f20312r != i10) {
            this.f20312r = i10;
            if (i10 == 0) {
                this.f20311q = getContext();
            } else {
                this.f20311q = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(C1240m c1240m) {
        this.f20314t = c1240m;
        c1240m.f20553h = this;
        this.f20310p = c1240m.f20548c;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1244o(getContext(), attributeSet);
    }
}
