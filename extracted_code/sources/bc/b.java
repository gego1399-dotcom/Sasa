package Bc;

import R1.W;
import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.WeakHashMap;
import kotlin.jvm.internal.k;

/* loaded from: classes3.dex */
public final class b extends k {

    /* renamed from: a, reason: collision with root package name */
    public int f1931a;

    /* renamed from: b, reason: collision with root package name */
    public int f1932b = -1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f1933c;

    public b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f1933c = swipeDismissBehavior;
    }

    @Override // kotlin.jvm.internal.k
    public final int H(View view) {
        return view.getWidth();
    }

    @Override // kotlin.jvm.internal.k
    public final void O(View view, int i10) {
        this.f1932b = i10;
        this.f1931a = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f1933c;
            swipeDismissBehavior.f31138c = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f31138c = false;
        }
    }

    @Override // kotlin.jvm.internal.k
    public final void P(int i10) {
    }

    @Override // kotlin.jvm.internal.k
    public final void Q(View view, int i10, int i11) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f1933c;
        float f6 = width * swipeDismissBehavior.f31140e;
        float width2 = view.getWidth() * swipeDismissBehavior.f31141f;
        float abs = Math.abs(i10 - this.f1931a);
        if (abs <= f6) {
            view.setAlpha(1.0f);
        } else if (abs >= width2) {
            view.setAlpha(BitmapDescriptorFactory.HUE_RED);
        } else {
            view.setAlpha(Math.min(Math.max(BitmapDescriptorFactory.HUE_RED, 1.0f - ((abs - f6) / (width2 - f6))), 1.0f));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0050, code lost:
    
        if (java.lang.Math.abs(r9.getLeft() - r8.f1931a) >= java.lang.Math.round(r9.getWidth() * 0.5f)) goto L27;
     */
    @Override // kotlin.jvm.internal.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R(android.view.View r9, float r10, float r11) {
        /*
            r8 = this;
            r11 = -1
            r8.f1932b = r11
            int r11 = r9.getWidth()
            r0 = 0
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r2 = 0
            com.google.android.material.behavior.SwipeDismissBehavior r3 = r8.f1933c
            r4 = 1
            if (r1 == 0) goto L39
            java.util.WeakHashMap r5 = R1.W.f13115a
            int r5 = r9.getLayoutDirection()
            if (r5 != r4) goto L1a
            r5 = r4
            goto L1b
        L1a:
            r5 = r2
        L1b:
            int r6 = r3.f31139d
            r7 = 2
            if (r6 != r7) goto L21
            goto L52
        L21:
            if (r6 != 0) goto L2d
            if (r5 == 0) goto L2a
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L67
            goto L52
        L2a:
            if (r1 <= 0) goto L67
            goto L52
        L2d:
            if (r6 != r4) goto L67
            if (r5 == 0) goto L34
            if (r1 <= 0) goto L67
            goto L52
        L34:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L67
            goto L52
        L39:
            int r1 = r9.getLeft()
            int r5 = r8.f1931a
            int r1 = r1 - r5
            int r5 = r9.getWidth()
            float r5 = (float) r5
            r6 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r6
            int r5 = java.lang.Math.round(r5)
            int r1 = java.lang.Math.abs(r1)
            if (r1 < r5) goto L67
        L52:
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 < 0) goto L61
            int r10 = r9.getLeft()
            int r0 = r8.f1931a
            if (r10 >= r0) goto L5f
            goto L61
        L5f:
            int r0 = r0 + r11
            goto L65
        L61:
            int r10 = r8.f1931a
            int r0 = r10 - r11
        L65:
            r2 = r4
            goto L69
        L67:
            int r0 = r8.f1931a
        L69:
            Z1.d r10 = r3.f31136a
            int r11 = r9.getTop()
            boolean r10 = r10.o(r0, r11)
            if (r10 == 0) goto L7f
            md.K r10 = new md.K
            r10.<init>(r3, r9, r2)
            java.util.WeakHashMap r11 = R1.W.f13115a
            r9.postOnAnimation(r10)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Bc.b.R(android.view.View, float, float):void");
    }

    @Override // kotlin.jvm.internal.k
    public final boolean Z(View view, int i10) {
        int i11 = this.f1932b;
        return (i11 == -1 || i11 == i10) && this.f1933c.w(view);
    }

    @Override // kotlin.jvm.internal.k
    public final int p(View view, int i10) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = W.f13115a;
        boolean z5 = view.getLayoutDirection() == 1;
        int i11 = this.f1933c.f31139d;
        if (i11 == 0) {
            if (z5) {
                width = this.f1931a - view.getWidth();
                width2 = this.f1931a;
            } else {
                width = this.f1931a;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i11 != 1) {
            width = this.f1931a - view.getWidth();
            width2 = view.getWidth() + this.f1931a;
        } else if (z5) {
            width = this.f1931a;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f1931a - view.getWidth();
            width2 = this.f1931a;
        }
        return Math.min(Math.max(width, i10), width2);
    }

    @Override // kotlin.jvm.internal.k
    public final int q(View view, int i10) {
        return view.getTop();
    }
}
