package T0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.Intrinsics;
import y0.AbstractC5282C;
import y0.C5286d;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class A0 {

    /* renamed from: f, reason: collision with root package name */
    public static final Bd.a f15169f = new Bd.a(6);

    /* renamed from: a, reason: collision with root package name */
    public final Rect f15170a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    public final Rect f15171b = new Rect();

    /* renamed from: c, reason: collision with root package name */
    public final Rect f15172c = new Rect();

    /* renamed from: d, reason: collision with root package name */
    public final C0941z0 f15173d = new C0941z0(new Sd.a(this));

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f15174e = new ArrayList();

    public static void d(ViewGroup viewGroup, Rect rect) {
        int height = viewGroup.getHeight() + viewGroup.getScrollY();
        int width = viewGroup.getWidth() + viewGroup.getScrollX();
        rect.set(width, height, width, height);
    }

    public final View a(int i10, Rect rect, View view, ViewGroup viewGroup, ArrayList arrayList) {
        int indexOf;
        int lastIndexOf;
        int i11;
        Rect rect2 = this.f15170a;
        if (view != null) {
            view.getFocusedRect(rect2);
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        } else if (rect != null) {
            rect2.set(rect);
        } else if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 17 || i10 == 33) {
                    d(viewGroup, rect2);
                } else if (i10 == 66 || i10 == 130) {
                    int scrollY = viewGroup.getScrollY();
                    int scrollX = viewGroup.getScrollX();
                    rect2.set(scrollX, scrollY, scrollX, scrollY);
                }
            } else if (viewGroup.getLayoutDirection() == 1) {
                d(viewGroup, rect2);
            } else {
                int scrollY2 = viewGroup.getScrollY();
                int scrollX2 = viewGroup.getScrollX();
                rect2.set(scrollX2, scrollY2, scrollX2, scrollY2);
            }
        } else if (viewGroup.getLayoutDirection() == 1) {
            int scrollY3 = viewGroup.getScrollY();
            int scrollX3 = viewGroup.getScrollX();
            rect2.set(scrollX3, scrollY3, scrollX3, scrollY3);
        } else {
            d(viewGroup, rect2);
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 == 17 || i10 == 33 || i10 == 66 || i10 == 130) {
                return c(i10, rect2, view, viewGroup, arrayList);
            }
            throw new IllegalArgumentException(j0.f.f(i10, "Unknown direction: "));
        }
        C0941z0 c0941z0 = this.f15173d;
        try {
            c0941z0.a(arrayList, viewGroup);
            Collections.sort(arrayList, c0941z0);
            c0941z0.f15499c.a();
            c0941z0.f15498b.b();
            c0941z0.f15500d.a();
            c0941z0.f15497a.a();
            int size = arrayList.size();
            View view2 = null;
            if (size < 2) {
                return null;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 17 || i10 == 33 || i10 == 66 || i10 == 130) {
                        view2 = c(i10, this.f15170a, view, viewGroup, arrayList);
                    }
                } else if (size >= 2) {
                    view2 = (view == null || (lastIndexOf = arrayList.lastIndexOf(view)) < 0 || (i11 = lastIndexOf + 1) >= size) ? (View) arrayList.get(0) : (View) arrayList.get(i11);
                }
            } else if (size >= 2) {
                view2 = (view == null || (indexOf = arrayList.indexOf(view)) <= 0) ? (View) arrayList.get(size - 1) : (View) arrayList.get(indexOf - 1);
            }
            return view2 == null ? (View) arrayList.get(size - 1) : view2;
        } catch (Throwable th2) {
            c0941z0.f15499c.a();
            c0941z0.f15498b.b();
            c0941z0.f15500d.a();
            c0941z0.f15497a.a();
            throw th2;
        }
    }

    public final View b(int i10, View view, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        View view2 = null;
        if (view != null && view != viewGroup) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup3 = null;
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    break;
                }
                if (parent != viewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) parent;
                    if (viewGroup4.getTouchscreenBlocksFocus() && view.getContext().getPackageManager().hasSystemFeature("android.hardware.touchscreen")) {
                        viewGroup3 = viewGroup4;
                    }
                    parent = viewGroup4.getParent();
                } else if (viewGroup3 != null) {
                    viewGroup2 = viewGroup3;
                }
            }
        }
        viewGroup2 = viewGroup;
        View a2 = AbstractC0939y0.a(view, viewGroup2, i10);
        boolean z5 = true;
        View view3 = a2;
        while (a2 != null) {
            if (a2.isFocusable() && a2.getVisibility() == 0 && (!a2.isInTouchMode() || a2.isFocusableInTouchMode())) {
                view2 = a2;
                break;
            }
            a2 = AbstractC0939y0.a(a2, viewGroup2, i10);
            boolean z6 = !z5;
            if (!z5) {
                view3 = view3 != null ? AbstractC0939y0.a(view3, viewGroup2, i10) : null;
                if (view3 == a2) {
                    break;
                }
            }
            z5 = z6;
        }
        if (view2 != null) {
            return view2;
        }
        ArrayList<View> arrayList = this.f15174e;
        try {
            arrayList.clear();
            viewGroup2.addFocusables(arrayList, i10, viewGroup2.isInTouchMode() ? 1 : 0);
            if (!arrayList.isEmpty()) {
                view2 = a(i10, null, view, viewGroup2, arrayList);
            }
            arrayList.clear();
            return view2;
        } catch (Throwable th2) {
            arrayList.clear();
            throw th2;
        }
    }

    public final View c(int i10, Rect rect, View view, ViewGroup viewGroup, ArrayList arrayList) {
        Rect rect2 = this.f15171b;
        rect2.set(rect);
        if (i10 == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i10 == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i10 == 66) {
            rect2.offset((-rect.width()) - 1, 0);
        } else if (i10 == 130) {
            rect2.offset(0, (-rect.height()) - 1);
        }
        int size = arrayList.size();
        View view2 = null;
        for (int i11 = 0; i11 < size; i11++) {
            View view3 = (View) arrayList.get(i11);
            if (!Intrinsics.areEqual(view3, view) && !Intrinsics.areEqual(view3, viewGroup)) {
                Rect rect3 = this.f15172c;
                view3.getFocusedRect(rect3);
                viewGroup.offsetDescendantRectToMyCoords(view3, rect3);
                C5365c A9 = A0.M.A(rect3);
                C5365c A10 = A0.M.A(rect2);
                C5365c A11 = A0.M.A(rect);
                C5286d o3 = y0.g.o(i10);
                if (AbstractC5282C.g(A9, A10, A11, o3 != null ? o3.f57983a : 1)) {
                    rect2.set(rect3);
                    view2 = view3;
                }
            }
        }
        return view2;
    }
}
