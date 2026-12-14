package y4;

import android.animation.ObjectAnimator;
import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.HashMap;

/* renamed from: y4.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5315h extends u {

    /* renamed from: F, reason: collision with root package name */
    public static final String[] f58290F = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: E, reason: collision with root package name */
    public final int f58291E;

    public C5315h(int i10) {
        this();
        this.f58291E = i10;
    }

    public static void O(D d7) {
        View view = d7.f58247b;
        int visibility = view.getVisibility();
        HashMap hashMap = d7.f58246a;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        hashMap.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    public static float Q(D d7, float f6) {
        Float f10;
        return (d7 == null || (f10 = (Float) d7.f58246a.get("android:fade:transitionAlpha")) == null) ? f6 : f10.floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static y4.O S(y4.D r8, y4.D r9) {
        /*
            y4.O r0 = new y4.O
            r0.<init>()
            r1 = 0
            r0.f58266a = r1
            r0.f58267b = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L2f
            java.util.HashMap r6 = r8.f58246a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L2f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.f58268c = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f58270e = r6
            goto L33
        L2f:
            r0.f58268c = r3
            r0.f58270e = r2
        L33:
            if (r9 == 0) goto L52
            java.util.HashMap r6 = r9.f58246a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L52
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.f58269d = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f58271f = r2
            goto L56
        L52:
            r0.f58269d = r3
            r0.f58271f = r2
        L56:
            r2 = 1
            if (r8 == 0) goto L8a
            if (r9 == 0) goto L8a
            int r8 = r0.f58268c
            int r9 = r0.f58269d
            if (r8 != r9) goto L68
            android.view.ViewGroup r3 = r0.f58270e
            android.view.ViewGroup r4 = r0.f58271f
            if (r3 != r4) goto L68
            goto L9f
        L68:
            if (r8 == r9) goto L78
            if (r8 != 0) goto L71
            r0.f58267b = r1
            r0.f58266a = r2
            return r0
        L71:
            if (r9 != 0) goto L9f
            r0.f58267b = r2
            r0.f58266a = r2
            return r0
        L78:
            android.view.ViewGroup r8 = r0.f58271f
            if (r8 != 0) goto L81
            r0.f58267b = r1
            r0.f58266a = r2
            return r0
        L81:
            android.view.ViewGroup r8 = r0.f58270e
            if (r8 != 0) goto L9f
            r0.f58267b = r2
            r0.f58266a = r2
            return r0
        L8a:
            if (r8 != 0) goto L95
            int r8 = r0.f58269d
            if (r8 != 0) goto L95
            r0.f58267b = r2
            r0.f58266a = r2
            return r0
        L95:
            if (r9 != 0) goto L9f
            int r8 = r0.f58268c
            if (r8 != 0) goto L9f
            r0.f58267b = r1
            r0.f58266a = r2
        L9f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.C5315h.S(y4.D, y4.D):y4.O");
    }

    public final ObjectAnimator P(View view, float f6, float f10) {
        if (f6 == f10) {
            return null;
        }
        F.f58249a.k(view, f6);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, F.f58250b, f10);
        C5314g c5314g = new C5314g(view);
        ofFloat.addListener(c5314g);
        o().a(c5314g);
        return ofFloat;
    }

    @Override // y4.u
    public final void d(D d7) {
        O(d7);
    }

    @Override // y4.u
    public final void g(D d7) {
        O(d7);
        View view = d7.f58247b;
        Float f6 = (Float) view.getTag(R.id.transition_pause_alpha);
        if (f6 == null) {
            f6 = view.getVisibility() == 0 ? Float.valueOf(F.f58249a.h(view)) : Float.valueOf(BitmapDescriptorFactory.HUE_RED);
        }
        d7.f58246a.put("android:fade:transitionAlpha", f6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (S(n(r3, false), r(r3, false)).f58266a != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e0  */
    @Override // y4.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator k(android.view.ViewGroup r24, y4.D r25, y4.D r26) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y4.C5315h.k(android.view.ViewGroup, y4.D, y4.D):android.animation.Animator");
    }

    @Override // y4.u
    public final String[] q() {
        return f58290F;
    }

    @Override // y4.u
    public final boolean t() {
        return true;
    }

    @Override // y4.u
    public final boolean u(D d7, D d8) {
        if (d7 == null && d8 == null) {
            return false;
        }
        if (d7 != null && d8 != null && d8.f58246a.containsKey("android:visibility:visibility") != d7.f58246a.containsKey("android:visibility:visibility")) {
            return false;
        }
        O S6 = S(d7, d8);
        if (S6.f58266a) {
            return S6.f58268c == 0 || S6.f58269d == 0;
        }
        return false;
    }

    public C5315h() {
        this.f58291E = 3;
    }
}
