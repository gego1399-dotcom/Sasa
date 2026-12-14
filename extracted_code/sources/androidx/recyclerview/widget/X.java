package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class X extends Y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(AbstractC1381o0 abstractC1381o0, int i10) {
        super(abstractC1381o0);
        this.f22201d = i10;
    }

    @Override // androidx.recyclerview.widget.Y
    public final int b(View view) {
        int decoratedRight;
        int i10;
        switch (this.f22201d) {
            case 0:
                C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
                decoratedRight = this.f22202a.getDecoratedRight(view);
                i10 = ((ViewGroup.MarginLayoutParams) c1383p0).rightMargin;
                break;
            default:
                C1383p0 c1383p02 = (C1383p0) view.getLayoutParams();
                decoratedRight = this.f22202a.getDecoratedBottom(view);
                i10 = ((ViewGroup.MarginLayoutParams) c1383p02).bottomMargin;
                break;
        }
        return decoratedRight + i10;
    }

    @Override // androidx.recyclerview.widget.Y
    public final int c(View view) {
        int decoratedMeasuredWidth;
        int i10;
        switch (this.f22201d) {
            case 0:
                C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
                decoratedMeasuredWidth = this.f22202a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c1383p0).leftMargin;
                i10 = ((ViewGroup.MarginLayoutParams) c1383p0).rightMargin;
                break;
            default:
                C1383p0 c1383p02 = (C1383p0) view.getLayoutParams();
                decoratedMeasuredWidth = this.f22202a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c1383p02).topMargin;
                i10 = ((ViewGroup.MarginLayoutParams) c1383p02).bottomMargin;
                break;
        }
        return decoratedMeasuredWidth + i10;
    }

    @Override // androidx.recyclerview.widget.Y
    public final int d(View view) {
        int decoratedMeasuredHeight;
        int i10;
        switch (this.f22201d) {
            case 0:
                C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
                decoratedMeasuredHeight = this.f22202a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c1383p0).topMargin;
                i10 = ((ViewGroup.MarginLayoutParams) c1383p0).bottomMargin;
                break;
            default:
                C1383p0 c1383p02 = (C1383p0) view.getLayoutParams();
                decoratedMeasuredHeight = this.f22202a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c1383p02).leftMargin;
                i10 = ((ViewGroup.MarginLayoutParams) c1383p02).rightMargin;
                break;
        }
        return decoratedMeasuredHeight + i10;
    }

    @Override // androidx.recyclerview.widget.Y
    public final int e(View view) {
        int decoratedLeft;
        int i10;
        switch (this.f22201d) {
            case 0:
                C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
                decoratedLeft = this.f22202a.getDecoratedLeft(view);
                i10 = ((ViewGroup.MarginLayoutParams) c1383p0).leftMargin;
                break;
            default:
                C1383p0 c1383p02 = (C1383p0) view.getLayoutParams();
                decoratedLeft = this.f22202a.getDecoratedTop(view);
                i10 = ((ViewGroup.MarginLayoutParams) c1383p02).topMargin;
                break;
        }
        return decoratedLeft - i10;
    }

    @Override // androidx.recyclerview.widget.Y
    public final int f() {
        switch (this.f22201d) {
            case 0:
                return this.f22202a.getWidth();
            default:
                return this.f22202a.getHeight();
        }
    }

    @Override // androidx.recyclerview.widget.Y
    public final int g() {
        int width;
        int paddingRight;
        switch (this.f22201d) {
            case 0:
                AbstractC1381o0 abstractC1381o0 = this.f22202a;
                width = abstractC1381o0.getWidth();
                paddingRight = abstractC1381o0.getPaddingRight();
                break;
            default:
                AbstractC1381o0 abstractC1381o02 = this.f22202a;
                width = abstractC1381o02.getHeight();
                paddingRight = abstractC1381o02.getPaddingBottom();
                break;
        }
        return width - paddingRight;
    }

    @Override // androidx.recyclerview.widget.Y
    public final int h() {
        switch (this.f22201d) {
            case 0:
                return this.f22202a.getPaddingRight();
            default:
                return this.f22202a.getPaddingBottom();
        }
    }

    @Override // androidx.recyclerview.widget.Y
    public final int i() {
        switch (this.f22201d) {
            case 0:
                return this.f22202a.getWidthMode();
            default:
                return this.f22202a.getHeightMode();
        }
    }

    @Override // androidx.recyclerview.widget.Y
    public final int j() {
        switch (this.f22201d) {
            case 0:
                return this.f22202a.getHeightMode();
            default:
                return this.f22202a.getWidthMode();
        }
    }

    @Override // androidx.recyclerview.widget.Y
    public final int k() {
        switch (this.f22201d) {
            case 0:
                return this.f22202a.getPaddingLeft();
            default:
                return this.f22202a.getPaddingTop();
        }
    }

    @Override // androidx.recyclerview.widget.Y
    public final int l() {
        int width;
        int paddingRight;
        switch (this.f22201d) {
            case 0:
                AbstractC1381o0 abstractC1381o0 = this.f22202a;
                width = abstractC1381o0.getWidth() - abstractC1381o0.getPaddingLeft();
                paddingRight = abstractC1381o0.getPaddingRight();
                break;
            default:
                AbstractC1381o0 abstractC1381o02 = this.f22202a;
                width = abstractC1381o02.getHeight() - abstractC1381o02.getPaddingTop();
                paddingRight = abstractC1381o02.getPaddingBottom();
                break;
        }
        return width - paddingRight;
    }

    @Override // androidx.recyclerview.widget.Y
    public final int m(View view) {
        switch (this.f22201d) {
            case 0:
                AbstractC1381o0 abstractC1381o0 = this.f22202a;
                Rect rect = this.f22204c;
                abstractC1381o0.getTransformedBoundingBox(view, true, rect);
                return rect.right;
            default:
                AbstractC1381o0 abstractC1381o02 = this.f22202a;
                Rect rect2 = this.f22204c;
                abstractC1381o02.getTransformedBoundingBox(view, true, rect2);
                return rect2.bottom;
        }
    }

    @Override // androidx.recyclerview.widget.Y
    public final int n(View view) {
        switch (this.f22201d) {
            case 0:
                AbstractC1381o0 abstractC1381o0 = this.f22202a;
                Rect rect = this.f22204c;
                abstractC1381o0.getTransformedBoundingBox(view, true, rect);
                return rect.left;
            default:
                AbstractC1381o0 abstractC1381o02 = this.f22202a;
                Rect rect2 = this.f22204c;
                abstractC1381o02.getTransformedBoundingBox(view, true, rect2);
                return rect2.top;
        }
    }

    @Override // androidx.recyclerview.widget.Y
    public final void o(int i10) {
        switch (this.f22201d) {
            case 0:
                this.f22202a.offsetChildrenHorizontal(i10);
                break;
            default:
                this.f22202a.offsetChildrenVertical(i10);
                break;
        }
    }
}
