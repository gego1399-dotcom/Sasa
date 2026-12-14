package y4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.HashMap;

/* renamed from: y4.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5313f extends u {

    /* renamed from: E, reason: collision with root package name */
    public static final String[] f58282E = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: F, reason: collision with root package name */
    public static final C5309b f58283F = new C5309b("topLeft", 0, PointF.class);

    /* renamed from: G, reason: collision with root package name */
    public static final C5309b f58284G = new C5309b("bottomRight", 1, PointF.class);

    /* renamed from: H, reason: collision with root package name */
    public static final C5309b f58285H = new C5309b("bottomRight", 2, PointF.class);

    /* renamed from: I, reason: collision with root package name */
    public static final C5309b f58286I = new C5309b("topLeft", 3, PointF.class);

    /* renamed from: J, reason: collision with root package name */
    public static final C5309b f58287J = new C5309b(Param.POSITION, 4, PointF.class);

    public static void O(D d7) {
        View view = d7.f58247b;
        HashMap hashMap = d7.f58246a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", view.getParent());
    }

    @Override // y4.u
    public final void d(D d7) {
        O(d7);
    }

    @Override // y4.u
    public final void g(D d7) {
        O(d7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y4.u
    public final Animator k(ViewGroup viewGroup, D d7, D d8) {
        int i10;
        C5313f c5313f;
        ObjectAnimator a2;
        if (d7 != null) {
            HashMap hashMap = d7.f58246a;
            if (d8 != null) {
                HashMap hashMap2 = d8.f58246a;
                ViewGroup viewGroup2 = (ViewGroup) hashMap.get("android:changeBounds:parent");
                ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
                if (viewGroup2 != null && viewGroup3 != null) {
                    View view = d8.f58247b;
                    Rect rect = (Rect) hashMap.get("android:changeBounds:bounds");
                    Rect rect2 = (Rect) hashMap2.get("android:changeBounds:bounds");
                    int i11 = rect.left;
                    int i12 = rect2.left;
                    int i13 = rect.top;
                    int i14 = rect2.top;
                    int i15 = rect.right;
                    int i16 = rect2.right;
                    int i17 = rect.bottom;
                    int i18 = rect2.bottom;
                    int i19 = i15 - i11;
                    int i20 = i17 - i13;
                    int i21 = i16 - i12;
                    int i22 = i18 - i14;
                    Rect rect3 = (Rect) hashMap.get("android:changeBounds:clip");
                    Rect rect4 = (Rect) hashMap2.get("android:changeBounds:clip");
                    if ((i19 == 0 || i20 == 0) && (i21 == 0 || i22 == 0)) {
                        i10 = 0;
                    } else {
                        i10 = (i11 == i12 && i13 == i14) ? 0 : 1;
                        if (i15 != i16 || i17 != i18) {
                            i10++;
                        }
                    }
                    if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                        i10++;
                    }
                    int i23 = i10;
                    if (i23 > 0) {
                        F.a(view, i11, i13, i15, i17);
                        if (i23 != 2) {
                            c5313f = this;
                            if (i11 == i12 && i13 == i14) {
                                c5313f.f58342w.getClass();
                                a2 = AbstractC5321n.a(view, f58285H, tj.c.b(i15, i17, i16, i18));
                            } else {
                                c5313f.f58342w.getClass();
                                a2 = AbstractC5321n.a(view, f58286I, tj.c.b(i11, i13, i12, i14));
                            }
                        } else if (i19 == i21 && i20 == i22) {
                            c5313f = this;
                            c5313f.f58342w.getClass();
                            a2 = AbstractC5321n.a(view, f58287J, tj.c.b(i11, i13, i12, i14));
                        } else {
                            c5313f = this;
                            C5312e c5312e = new C5312e(view);
                            c5313f.f58342w.getClass();
                            ObjectAnimator a10 = AbstractC5321n.a(c5312e, f58283F, tj.c.b(i11, i13, i12, i14));
                            c5313f.f58342w.getClass();
                            ObjectAnimator a11 = AbstractC5321n.a(c5312e, f58284G, tj.c.b(i15, i17, i16, i18));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(a10, a11);
                            animatorSet.addListener(new C5310c(c5312e));
                            a2 = animatorSet;
                        }
                        if (view.getParent() instanceof ViewGroup) {
                            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                            q8.c.e(viewGroup4, true);
                            c5313f.o().a(new C5311d(viewGroup4));
                        }
                        return a2;
                    }
                }
            }
        }
        return null;
    }

    @Override // y4.u
    public final String[] q() {
        return f58282E;
    }

    @Override // y4.u
    public final boolean t() {
        return true;
    }
}
