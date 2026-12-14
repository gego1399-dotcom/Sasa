package u1;

import A.C0041j;
import R1.H0;
import R1.InterfaceC0779x;
import R1.N;
import R1.W;
import R1.m0;
import T0.AbstractC0891a;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function2;
import t1.C4841a;

/* loaded from: classes3.dex */
public final class n extends AbstractC0891a implements InterfaceC0779x {

    /* renamed from: i, reason: collision with root package name */
    public final Window f55334i;

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC3475b0 f55335j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f55336k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f55337l;
    public boolean m;
    public boolean n;

    public n(Context context, Window window) {
        super(context);
        this.f55334i = window;
        this.f55335j = androidx.compose.runtime.d.j(l.f55332a);
        WeakHashMap weakHashMap = W.f13115a;
        N.c(this, this);
        m0.a(this, new C4841a(this, 1));
    }

    @Override // R1.InterfaceC0779x
    public final H0 C(H0 h02, View view) {
        if (!this.f55337l) {
            View childAt = getChildAt(0);
            int max = Math.max(0, childAt.getLeft());
            int max2 = Math.max(0, childAt.getTop());
            int max3 = Math.max(0, getWidth() - childAt.getRight());
            int max4 = Math.max(0, getHeight() - childAt.getBottom());
            if (max != 0 || max2 != 0 || max3 != 0 || max4 != 0) {
                return h02.f13098a.r(max, max2, max3, max4);
            }
        }
        return h02;
    }

    @Override // T0.AbstractC0891a
    public final void a(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1735448596);
        int i11 = (c3507s.h(this) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            ((Function2) ((h0.H0) this.f55335j).getValue()).invoke(c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0041j(i10, 9, this);
        }
    }

    @Override // T0.AbstractC0891a
    public final void f(boolean z5, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int paddingLeft = (((i14 - measuredWidth) - paddingRight) / 2) + getPaddingLeft();
        int paddingTop = (((i15 - measuredHeight) - paddingBottom) / 2) + getPaddingTop();
        childAt.layout(paddingLeft, paddingTop, measuredWidth + paddingLeft, measuredHeight + paddingTop);
    }

    @Override // T0.AbstractC0891a
    public final void g(int i10, int i11) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.g(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        Window window = this.f55334i;
        int i12 = (mode != Integer.MIN_VALUE || this.f55336k || this.f55337l || window.getAttributes().height != -2) ? size2 : size2 + 1;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i13 = size - paddingRight;
        if (i13 < 0) {
            i13 = 0;
        }
        int i14 = i12 - paddingBottom;
        int i15 = i14 >= 0 ? i14 : 0;
        int mode2 = View.MeasureSpec.getMode(i10);
        if (mode2 != 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(i13, LinearLayoutManager.INVALID_OFFSET);
        }
        if (mode != 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(i15, LinearLayoutManager.INVALID_OFFSET);
        }
        childAt.measure(i10, i11);
        if (mode2 == Integer.MIN_VALUE) {
            size = Math.min(size, childAt.getMeasuredWidth() + paddingRight);
        } else if (mode2 != 1073741824) {
            size = childAt.getMeasuredWidth() + paddingRight;
        }
        setMeasuredDimension(size, mode != Integer.MIN_VALUE ? mode != 1073741824 ? childAt.getMeasuredHeight() + paddingBottom : size2 : Math.min(size2, childAt.getMeasuredHeight() + paddingBottom));
        if (this.f55337l || childAt.getMeasuredHeight() + paddingBottom <= size2 || window.getAttributes().height != -2) {
            return;
        }
        window.addFlags(LinearLayoutManager.INVALID_OFFSET);
        if (this.f55336k) {
            return;
        }
        window.setLayout(-1, -1);
    }

    @Override // T0.AbstractC0891a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.n;
    }
}
