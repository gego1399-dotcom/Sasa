package T0;

import R1.C0747b;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;

/* renamed from: T0.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0917n extends C0747b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f15414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LayoutNode f15415e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f15416f;

    public C0917n(AndroidComposeView androidComposeView, LayoutNode layoutNode, AndroidComposeView androidComposeView2) {
        this.f15414d = androidComposeView;
        this.f15415e = layoutNode;
        this.f15416f = androidComposeView2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r4.intValue() == r8.getSemanticsOwner().a().f19672g) goto L19;
     */
    @Override // R1.C0747b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(android.view.View r8, S1.f r9) {
        /*
            r7 = this;
            android.view.accessibility.AccessibilityNodeInfo r0 = r9.f14924a
            android.view.View$AccessibilityDelegate r1 = r7.f13131a
            r1.onInitializeAccessibilityNodeInfo(r8, r0)
            androidx.compose.ui.platform.AndroidComposeView r8 = r7.f15414d
            T0.E r1 = r8.f21086s
            boolean r2 = r1.w()
            if (r2 == 0) goto L15
            r2 = 0
            r0.setVisibleToUser(r2)
        L15:
            androidx.compose.ui.node.LayoutNode r2 = r7.f15415e
            androidx.compose.ui.node.LayoutNode r3 = r2.v()
        L1b:
            r4 = 0
            if (r3 == 0) goto L2e
            S0.h0 r5 = r3.f20938E
            r6 = 8
            boolean r5 = r5.n(r6)
            if (r5 == 0) goto L29
            goto L2f
        L29:
            androidx.compose.ui.node.LayoutNode r3 = r3.v()
            goto L1b
        L2e:
            r3 = r4
        L2f:
            if (r3 == 0) goto L37
            int r3 = r3.f20951b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
        L37:
            r3 = -1
            if (r4 == 0) goto L4a
            a1.s r5 = r8.getSemanticsOwner()
            a1.q r5 = r5.a()
            int r5 = r5.f19672g
            int r6 = r4.intValue()
            if (r6 != r5) goto L4e
        L4a:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
        L4e:
            int r4 = r4.intValue()
            r9.f14925b = r4
            androidx.compose.ui.platform.AndroidComposeView r9 = r7.f15416f
            r0.setParent(r9, r4)
            int r2 = r2.f20951b
            y.x r4 = r1.f15214E
            int r4 = r4.d(r2)
            if (r4 == r3) goto L79
            T0.d0 r5 = r8.getAndroidViewsHandler$ui_release()
            t1.h r5 = T0.AbstractC0939y0.m(r5, r4)
            if (r5 == 0) goto L71
            r0.setTraversalBefore(r5)
            goto L74
        L71:
            r0.setTraversalBefore(r9, r4)
        L74:
            java.lang.String r4 = r1.f15216G
            androidx.compose.ui.platform.AndroidComposeView.b(r8, r2, r0, r4)
        L79:
            y.x r4 = r1.f15215F
            int r4 = r4.d(r2)
            if (r4 == r3) goto L97
            T0.d0 r3 = r8.getAndroidViewsHandler$ui_release()
            t1.h r3 = T0.AbstractC0939y0.m(r3, r4)
            if (r3 == 0) goto L8f
            r0.setTraversalAfter(r3)
            goto L92
        L8f:
            r0.setTraversalAfter(r9, r4)
        L92:
            java.lang.String r9 = r1.f15217H
            androidx.compose.ui.platform.AndroidComposeView.b(r8, r2, r0, r9)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.C0917n.e(android.view.View, S1.f):void");
    }
}
