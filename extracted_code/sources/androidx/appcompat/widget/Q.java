package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.talabat.R;

/* loaded from: classes3.dex */
public final class Q extends J0 implements T {

    /* renamed from: C, reason: collision with root package name */
    public CharSequence f20426C;

    /* renamed from: D, reason: collision with root package name */
    public N f20427D;

    /* renamed from: E, reason: collision with root package name */
    public final Rect f20428E;

    /* renamed from: F, reason: collision with root package name */
    public int f20429F;

    /* renamed from: G, reason: collision with root package name */
    public final /* synthetic */ AppCompatSpinner f20430G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.f20430G = appCompatSpinner;
        this.f20428E = new Rect();
        this.f20387o = appCompatSpinner;
        this.f20396y = true;
        this.f20397z.setFocusable(true);
        this.f20388p = new O(this);
    }

    @Override // androidx.appcompat.widget.T
    public final CharSequence e() {
        return this.f20426C;
    }

    @Override // androidx.appcompat.widget.T
    public final void g(CharSequence charSequence) {
        this.f20426C = charSequence;
    }

    @Override // androidx.appcompat.widget.T
    public final void i(int i10) {
        this.f20429F = i10;
    }

    @Override // androidx.appcompat.widget.T
    public final void j(int i10, int i11) {
        ViewTreeObserver viewTreeObserver;
        C c2 = this.f20397z;
        boolean isShowing = c2.isShowing();
        s();
        c2.setInputMethodMode(2);
        b();
        C1262x0 c1262x0 = this.f20377c;
        c1262x0.setChoiceMode(1);
        c1262x0.setTextDirection(i10);
        c1262x0.setTextAlignment(i11);
        AppCompatSpinner appCompatSpinner = this.f20430G;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        C1262x0 c1262x02 = this.f20377c;
        if (c2.isShowing() && c1262x02 != null) {
            c1262x02.setListSelectionHidden(false);
            c1262x02.setSelection(selectedItemPosition);
            if (c1262x02.getChoiceMode() != 0) {
                c1262x02.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = appCompatSpinner.getViewTreeObserver()) == null) {
            return;
        }
        K k10 = new K(1, this);
        viewTreeObserver.addOnGlobalLayoutListener(k10);
        c2.setOnDismissListener(new P(this, k10));
    }

    @Override // androidx.appcompat.widget.J0, androidx.appcompat.widget.T
    public final void l(ListAdapter listAdapter) {
        super.l(listAdapter);
        this.f20427D = (N) listAdapter;
    }

    public final void s() {
        int i10;
        AppCompatSpinner appCompatSpinner = this.f20430G;
        Rect rect = appCompatSpinner.f20333h;
        C c2 = this.f20397z;
        Drawable background = c2.getBackground();
        if (background != null) {
            background.getPadding(rect);
            boolean z5 = p1.f20581a;
            i10 = appCompatSpinner.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i10 = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i11 = appCompatSpinner.f20332g;
        if (i11 == -2) {
            int a2 = appCompatSpinner.a(this.f20427D, c2.getBackground());
            int i12 = (appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a2 > i12) {
                a2 = i12;
            }
            r(Math.max(a2, (width - paddingLeft) - paddingRight));
        } else if (i11 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i11);
        }
        boolean z6 = p1.f20581a;
        this.f20380f = appCompatSpinner.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f20379e) - this.f20429F) + i10 : paddingLeft + this.f20429F + i10;
    }
}
