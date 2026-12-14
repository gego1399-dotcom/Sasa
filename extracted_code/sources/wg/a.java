package Wg;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.h;
import kotlin.jvm.internal.Intrinsics;
import vc.ViewOnClickListenerC5050a;

/* loaded from: classes4.dex */
public final class a implements h {

    /* renamed from: a, reason: collision with root package name */
    public final ViewOnClickListenerC5050a f18023a;

    /* renamed from: b, reason: collision with root package name */
    public final MethodChannel f18024b;

    /* renamed from: c, reason: collision with root package name */
    public final int f18025c;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ae, code lost:
    
        if (r6.equals("book") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r9, Sh.f r10, int r11, java.util.Map r12) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Wg.a.<init>(android.content.Context, Sh.f, int, java.util.Map):void");
    }

    public static void a(View view, int i10) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                if (childAt instanceof LinearLayout) {
                    LinearLayout linearLayout = (LinearLayout) childAt;
                    linearLayout.setGravity(17);
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    layoutParams.height = i10;
                    layoutParams.width = -1;
                    linearLayout.setLayoutParams(layoutParams);
                }
                Intrinsics.checkNotNull(childAt);
                a(childAt, i10);
            }
        }
    }

    @Override // io.flutter.plugin.platform.h
    public final void dispose() {
    }

    @Override // io.flutter.plugin.platform.h
    public final View getView() {
        return this.f18023a;
    }
}
