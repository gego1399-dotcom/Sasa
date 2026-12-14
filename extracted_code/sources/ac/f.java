package Ac;

import Ol.l;
import R1.H0;
import R1.W;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.search.SearchBar$ScrollingViewBehavior;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public abstract class f extends g {

    /* renamed from: c, reason: collision with root package name */
    public final Rect f739c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f740d;

    /* renamed from: e, reason: collision with root package name */
    public int f741e;

    /* renamed from: f, reason: collision with root package name */
    public int f742f;

    public f() {
        this.f739c = new Rect();
        this.f740d = new Rect();
        this.f741e = 0;
    }

    @Override // C1.b
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        AppBarLayout z5;
        H0 lastWindowInsets;
        int i13 = view.getLayoutParams().height;
        if ((i13 != -1 && i13 != -2) || (z5 = AppBarLayout.ScrollingViewBehavior.z(coordinatorLayout.d(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size > 0) {
            WeakHashMap weakHashMap = W.f13115a;
            if (z5.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        int totalScrollRange = z5.getTotalScrollRange() + size;
        int measuredHeight = z5.getMeasuredHeight();
        if (this instanceof SearchBar$ScrollingViewBehavior) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            totalScrollRange -= measuredHeight;
        }
        coordinatorLayout.l(view, i10, i11, View.MeasureSpec.makeMeasureSpec(totalScrollRange, i13 == -1 ? 1073741824 : LinearLayoutManager.INVALID_OFFSET));
        return true;
    }

    @Override // Ac.g
    public final void x(CoordinatorLayout coordinatorLayout, View view, int i10) {
        AppBarLayout z5 = AppBarLayout.ScrollingViewBehavior.z(coordinatorLayout.d(view));
        if (z5 == null) {
            coordinatorLayout.k(view, i10);
            this.f741e = 0;
            return;
        }
        C1.e eVar = (C1.e) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int bottom = z5.getBottom() + ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int bottom2 = ((z5.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
        Rect rect = this.f739c;
        rect.set(paddingLeft, bottom, width, bottom2);
        H0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap weakHashMap = W.f13115a;
            if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                rect.left = lastWindowInsets.b() + rect.left;
                rect.right -= lastWindowInsets.c();
            }
        }
        int i11 = eVar.f2214c;
        if (i11 == 0) {
            i11 = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.f740d;
        Gravity.apply(i11, measuredWidth, measuredHeight, rect, rect2, i10);
        int y6 = y(z5);
        view.layout(rect2.left, rect2.top - y6, rect2.right, rect2.bottom - y6);
        this.f741e = rect2.top - z5.getBottom();
    }

    public final int y(View view) {
        int i10;
        if (this.f742f == 0) {
            return 0;
        }
        boolean z5 = view instanceof AppBarLayout;
        float f6 = BitmapDescriptorFactory.HUE_RED;
        if (z5) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            C1.b bVar = ((C1.e) appBarLayout.getLayoutParams()).f2212a;
            int y6 = bVar instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) bVar).y() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + y6 > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                f6 = (y6 / i10) + 1.0f;
            }
        }
        int i11 = this.f742f;
        return l.p((int) (f6 * i11), 0, i11);
    }

    public f(int i10) {
        super(0);
        this.f739c = new Rect();
        this.f740d = new Rect();
        this.f741e = 0;
    }
}
