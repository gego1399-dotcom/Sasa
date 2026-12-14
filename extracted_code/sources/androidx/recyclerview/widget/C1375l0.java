package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.recyclerview.widget.l0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1375l0 implements Q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22261a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1381o0 f22262b;

    public /* synthetic */ C1375l0(AbstractC1381o0 abstractC1381o0, int i10) {
        this.f22261a = i10;
        this.f22262b = abstractC1381o0;
    }

    @Override // androidx.recyclerview.widget.Q0
    public final int a(View view) {
        int decoratedLeft;
        int i10;
        switch (this.f22261a) {
            case 0:
                C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
                decoratedLeft = this.f22262b.getDecoratedLeft(view);
                i10 = ((ViewGroup.MarginLayoutParams) c1383p0).leftMargin;
                break;
            default:
                C1383p0 c1383p02 = (C1383p0) view.getLayoutParams();
                decoratedLeft = this.f22262b.getDecoratedTop(view);
                i10 = ((ViewGroup.MarginLayoutParams) c1383p02).topMargin;
                break;
        }
        return decoratedLeft - i10;
    }

    @Override // androidx.recyclerview.widget.Q0
    public final int b() {
        switch (this.f22261a) {
            case 0:
                return this.f22262b.getPaddingLeft();
            default:
                return this.f22262b.getPaddingTop();
        }
    }

    @Override // androidx.recyclerview.widget.Q0
    public final int c() {
        int width;
        int paddingRight;
        switch (this.f22261a) {
            case 0:
                AbstractC1381o0 abstractC1381o0 = this.f22262b;
                width = abstractC1381o0.getWidth();
                paddingRight = abstractC1381o0.getPaddingRight();
                break;
            default:
                AbstractC1381o0 abstractC1381o02 = this.f22262b;
                width = abstractC1381o02.getHeight();
                paddingRight = abstractC1381o02.getPaddingBottom();
                break;
        }
        return width - paddingRight;
    }

    @Override // androidx.recyclerview.widget.Q0
    public final View d(int i10) {
        switch (this.f22261a) {
        }
        return this.f22262b.getChildAt(i10);
    }

    @Override // androidx.recyclerview.widget.Q0
    public final int e(View view) {
        int decoratedRight;
        int i10;
        switch (this.f22261a) {
            case 0:
                C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
                decoratedRight = this.f22262b.getDecoratedRight(view);
                i10 = ((ViewGroup.MarginLayoutParams) c1383p0).rightMargin;
                break;
            default:
                C1383p0 c1383p02 = (C1383p0) view.getLayoutParams();
                decoratedRight = this.f22262b.getDecoratedBottom(view);
                i10 = ((ViewGroup.MarginLayoutParams) c1383p02).bottomMargin;
                break;
        }
        return decoratedRight + i10;
    }
}
