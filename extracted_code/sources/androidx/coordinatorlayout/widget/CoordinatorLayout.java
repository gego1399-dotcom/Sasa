package androidx.coordinatorlayout.widget;

import A.s0;
import B.V0;
import C1.b;
import C1.c;
import C1.d;
import C1.e;
import C1.g;
import C1.h;
import Q1.f;
import R1.C0778w;
import R1.H0;
import R1.InterfaceC0776u;
import R1.InterfaceC0777v;
import R1.N;
import R1.W;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.card.MaterialCardView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import y.U;

/* loaded from: classes3.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC0776u, InterfaceC0777v {

    /* renamed from: t, reason: collision with root package name */
    public static final String f21129t;
    public static final Class[] u;

    /* renamed from: v, reason: collision with root package name */
    public static final ThreadLocal f21130v;

    /* renamed from: w, reason: collision with root package name */
    public static final g f21131w;

    /* renamed from: x, reason: collision with root package name */
    public static final f f21132x;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f21133a;

    /* renamed from: b, reason: collision with root package name */
    public final V0 f21134b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f21135c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f21136d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f21137e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f21138f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f21139g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f21140h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f21141i;

    /* renamed from: j, reason: collision with root package name */
    public View f21142j;

    /* renamed from: k, reason: collision with root package name */
    public View f21143k;

    /* renamed from: l, reason: collision with root package name */
    public C1.f f21144l;
    public boolean m;
    public H0 n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f21145o;

    /* renamed from: p, reason: collision with root package name */
    public Drawable f21146p;

    /* renamed from: q, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f21147q;

    /* renamed from: r, reason: collision with root package name */
    public s0 f21148r;

    /* renamed from: s, reason: collision with root package name */
    public final C0778w f21149s;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public SparseArray f21150c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f21150c = new SparseArray(readInt);
            for (int i10 = 0; i10 < readInt; i10++) {
                this.f21150c.append(iArr[i10], readParcelableArray[i10]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray sparseArray = this.f21150c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.f21150c.keyAt(i11);
                parcelableArr[i11] = (Parcelable) this.f21150c.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }
    }

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        f21129t = r02 != null ? r02.getName() : null;
        f21131w = new g(0);
        u = new Class[]{Context.class, AttributeSet.class};
        f21130v = new ThreadLocal();
        f21132x = new f(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        CoordinatorLayout coordinatorLayout;
        Context context2;
        this.f21133a = new ArrayList();
        this.f21134b = new V0(5);
        this.f21135c = new ArrayList();
        this.f21136d = new ArrayList();
        this.f21137e = new int[2];
        this.f21138f = new int[2];
        this.f21149s = new C0778w();
        int[] iArr = B1.a.f1407a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, iArr, attributeSet, obtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        } else {
            coordinatorLayout = this;
            context2 = context;
        }
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            coordinatorLayout.f21141i = intArray;
            float f6 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i10 = 0; i10 < length; i10++) {
                coordinatorLayout.f21141i[i10] = (int) (r1[i10] * f6);
            }
        }
        coordinatorLayout.f21146p = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        r();
        super.setOnHierarchyChangeListener(new d(this));
        WeakHashMap weakHashMap = W.f13115a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect a() {
        Rect rect = (Rect) f21132x.b();
        return rect == null ? new Rect() : rect;
    }

    public static void f(int i10, Rect rect, Rect rect2, e eVar, int i11, int i12) {
        int i13 = eVar.f2214c;
        if (i13 == 0) {
            i13 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i10);
        int i14 = eVar.f2215d;
        if ((i14 & 7) == 0) {
            i14 |= 8388611;
        }
        if ((i14 & 112) == 0) {
            i14 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i14, i10);
        int i15 = absoluteGravity & 7;
        int i16 = absoluteGravity & 112;
        int i17 = absoluteGravity2 & 7;
        int i18 = absoluteGravity2 & 112;
        int width = i17 != 1 ? i17 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i18 != 16 ? i18 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i15 == 1) {
            width -= i11 / 2;
        } else if (i15 != 5) {
            width -= i11;
        }
        if (i16 == 16) {
            height -= i12 / 2;
        } else if (i16 != 80) {
            height -= i12;
        }
        rect2.set(width, height, i11 + width, i12 + height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e h(View view) {
        e eVar = (e) view.getLayoutParams();
        if (!eVar.f2213b) {
            if (view instanceof C1.a) {
                b behavior = ((C1.a) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                b bVar = eVar.f2212a;
                if (bVar != behavior) {
                    if (bVar != null) {
                        bVar.j();
                    }
                    eVar.f2212a = behavior;
                    eVar.f2213b = true;
                    if (behavior != null) {
                        behavior.g(eVar);
                    }
                }
                eVar.f2213b = true;
                return eVar;
            }
            c cVar = null;
            for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                cVar = (c) cls.getAnnotation(c.class);
                if (cVar != null) {
                    break;
                }
            }
            if (cVar != null) {
                try {
                    b bVar2 = (b) cVar.value().getDeclaredConstructor(null).newInstance(null);
                    b bVar3 = eVar.f2212a;
                    if (bVar3 != bVar2) {
                        if (bVar3 != null) {
                            bVar3.j();
                        }
                        eVar.f2212a = bVar2;
                        eVar.f2213b = true;
                        if (bVar2 != null) {
                            bVar2.g(eVar);
                        }
                    }
                } catch (Exception e10) {
                    Log.e("CoordinatorLayout", "Default behavior class " + cVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e10);
                }
            }
            eVar.f2213b = true;
        }
        return eVar;
    }

    public static void p(View view, int i10) {
        e eVar = (e) view.getLayoutParams();
        int i11 = eVar.f2220i;
        if (i11 != i10) {
            WeakHashMap weakHashMap = W.f13115a;
            view.offsetLeftAndRight(i10 - i11);
            eVar.f2220i = i10;
        }
    }

    public static void q(View view, int i10) {
        e eVar = (e) view.getLayoutParams();
        int i11 = eVar.f2221j;
        if (i11 != i10) {
            WeakHashMap weakHashMap = W.f13115a;
            view.offsetTopAndBottom(i10 - i11);
            eVar.f2221j = i10;
        }
    }

    public final void b(e eVar, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin));
        rect.set(max, max2, i10 + max, i11 + max2);
    }

    public final void c(View view, Rect rect, boolean z5) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z5) {
            e(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    public final ArrayList d(View view) {
        U u6 = (U) this.f21134b.f1077b;
        int i10 = u6.f57902c;
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < i10; i11++) {
            ArrayList arrayList2 = (ArrayList) u6.j(i11);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(u6.f(i11));
            }
        }
        ArrayList arrayList3 = this.f21136d;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        b bVar = ((e) view.getLayoutParams()).f2212a;
        if (bVar != null) {
            bVar.getClass();
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f21146p;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public final void e(View view, Rect rect) {
        ThreadLocal threadLocal = h.f2231a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = h.f2231a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        h.a(this, view, matrix);
        ThreadLocal threadLocal3 = h.f2232b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int g(int i10) {
        int[] iArr = this.f21141i;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i10);
            return 0;
        }
        if (i10 >= 0 && i10 < iArr.length) {
            return iArr[i10];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i10 + " out of range for " + this);
        return 0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        n();
        return Collections.unmodifiableList(this.f21133a);
    }

    public final H0 getLastWindowInsets() {
        return this.n;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0778w c0778w = this.f21149s;
        return c0778w.f13212b | c0778w.f13211a;
    }

    public Drawable getStatusBarBackground() {
        return this.f21146p;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final boolean i(View view, int i10, int i11) {
        f fVar = f21132x;
        Rect a2 = a();
        e(view, a2);
        try {
            return a2.contains(i10, i11);
        } finally {
            a2.setEmpty();
            fVar.a(a2);
        }
    }

    public final void j(int i10) {
        int i11;
        Rect rect;
        int i12;
        ArrayList arrayList;
        boolean z5;
        boolean z6;
        boolean z10;
        int width;
        int i13;
        int i14;
        int i15;
        int height;
        int i16;
        int i17;
        int i18;
        ArrayList arrayList2;
        e eVar;
        int i19;
        int i20;
        Rect rect2;
        int i21;
        View view;
        b bVar;
        WeakHashMap weakHashMap = W.f13115a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList3 = this.f21133a;
        int size = arrayList3.size();
        Rect a2 = a();
        Rect a10 = a();
        Rect a11 = a();
        int i22 = 0;
        while (true) {
            f fVar = f21132x;
            if (i22 >= size) {
                Rect rect3 = a11;
                a2.setEmpty();
                fVar.a(a2);
                a10.setEmpty();
                fVar.a(a10);
                rect3.setEmpty();
                fVar.a(rect3);
                return;
            }
            View view2 = (View) arrayList3.get(i22);
            e eVar2 = (e) view2.getLayoutParams();
            if (i10 != 0 || view2.getVisibility() != 8) {
                int i23 = 0;
                while (i23 < i22) {
                    if (eVar2.f2223l == ((View) arrayList3.get(i23))) {
                        e eVar3 = (e) view2.getLayoutParams();
                        if (eVar3.f2222k != null) {
                            Rect a12 = a();
                            Rect a13 = a();
                            e eVar4 = eVar2;
                            Rect a14 = a();
                            e(eVar3.f2222k, a12);
                            c(view2, a13, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            View view3 = view2;
                            int measuredHeight = view3.getMeasuredHeight();
                            arrayList2 = arrayList3;
                            eVar = eVar4;
                            i19 = i23;
                            layoutDirection = layoutDirection;
                            i21 = i22;
                            view = view3;
                            f(layoutDirection, a12, a14, eVar3, measuredWidth, measuredHeight);
                            i20 = size;
                            rect2 = a11;
                            boolean z11 = (a14.left == a13.left && a14.top == a13.top) ? false : true;
                            b(eVar3, a14, measuredWidth, measuredHeight);
                            int i24 = a14.left - a13.left;
                            int i25 = a14.top - a13.top;
                            if (i24 != 0) {
                                WeakHashMap weakHashMap2 = W.f13115a;
                                view.offsetLeftAndRight(i24);
                            }
                            if (i25 != 0) {
                                WeakHashMap weakHashMap3 = W.f13115a;
                                view.offsetTopAndBottom(i25);
                            }
                            if (z11 && (bVar = eVar3.f2212a) != null) {
                                bVar.h(this, view, eVar3.f2222k);
                            }
                            a12.setEmpty();
                            fVar.a(a12);
                            a13.setEmpty();
                            fVar.a(a13);
                            a14.setEmpty();
                            fVar.a(a14);
                            i23 = i19 + 1;
                            eVar2 = eVar;
                            view2 = view;
                            arrayList3 = arrayList2;
                            size = i20;
                            i22 = i21;
                            a11 = rect2;
                        }
                    }
                    arrayList2 = arrayList3;
                    eVar = eVar2;
                    i19 = i23;
                    i20 = size;
                    rect2 = a11;
                    i21 = i22;
                    view = view2;
                    i23 = i19 + 1;
                    eVar2 = eVar;
                    view2 = view;
                    arrayList3 = arrayList2;
                    size = i20;
                    i22 = i21;
                    a11 = rect2;
                }
                ArrayList arrayList4 = arrayList3;
                e eVar5 = eVar2;
                int i26 = size;
                Rect rect4 = a11;
                i11 = i22;
                View view4 = view2;
                c(view4, a10, true);
                if (eVar5.f2218g != 0 && !a10.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(eVar5.f2218g, layoutDirection);
                    int i27 = absoluteGravity & 112;
                    if (i27 == 48) {
                        a2.top = Math.max(a2.top, a10.bottom);
                    } else if (i27 == 80) {
                        a2.bottom = Math.max(a2.bottom, getHeight() - a10.top);
                    }
                    int i28 = absoluteGravity & 7;
                    if (i28 == 3) {
                        a2.left = Math.max(a2.left, a10.right);
                    } else if (i28 == 5) {
                        a2.right = Math.max(a2.right, getWidth() - a10.left);
                    }
                }
                if (eVar5.f2219h != 0 && view4.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = W.f13115a;
                    if (view4.isLaidOut() && view4.getWidth() > 0 && view4.getHeight() > 0) {
                        e eVar6 = (e) view4.getLayoutParams();
                        b bVar2 = eVar6.f2212a;
                        Rect a15 = a();
                        Rect a16 = a();
                        a16.set(view4.getLeft(), view4.getTop(), view4.getRight(), view4.getBottom());
                        if (bVar2 == null || !bVar2.e(view4)) {
                            a15.set(a16);
                        } else if (!a16.contains(a15)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + a15.toShortString() + " | Bounds:" + a16.toShortString());
                        }
                        a16.setEmpty();
                        fVar.a(a16);
                        if (a15.isEmpty()) {
                            a15.setEmpty();
                            fVar.a(a15);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(eVar6.f2219h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i17 = (a15.top - ((ViewGroup.MarginLayoutParams) eVar6).topMargin) - eVar6.f2221j) >= (i18 = a2.top)) {
                                z6 = false;
                            } else {
                                q(view4, i18 - i17);
                                z6 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - a15.bottom) - ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin) + eVar6.f2221j) < (i16 = a2.bottom)) {
                                q(view4, height - i16);
                                z6 = true;
                            }
                            if (!z6) {
                                q(view4, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i14 = (a15.left - ((ViewGroup.MarginLayoutParams) eVar6).leftMargin) - eVar6.f2220i) >= (i15 = a2.left)) {
                                z10 = false;
                            } else {
                                p(view4, i15 - i14);
                                z10 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - a15.right) - ((ViewGroup.MarginLayoutParams) eVar6).rightMargin) + eVar6.f2220i) < (i13 = a2.right)) {
                                p(view4, width - i13);
                                z10 = true;
                            }
                            if (!z10) {
                                p(view4, 0);
                            }
                            a15.setEmpty();
                            fVar.a(a15);
                        }
                    }
                }
                if (i10 != 2) {
                    rect = rect4;
                    rect.set(((e) view4.getLayoutParams()).f2225p);
                    if (rect.equals(a10)) {
                        arrayList = arrayList4;
                        i12 = i26;
                    } else {
                        ((e) view4.getLayoutParams()).f2225p.set(a10);
                    }
                } else {
                    rect = rect4;
                }
                int i29 = i11 + 1;
                i12 = i26;
                while (true) {
                    arrayList = arrayList4;
                    if (i29 >= i12) {
                        break;
                    }
                    View view5 = (View) arrayList.get(i29);
                    e eVar7 = (e) view5.getLayoutParams();
                    b bVar3 = eVar7.f2212a;
                    if (bVar3 != null && bVar3.f(view5, view4)) {
                        if (i10 == 0 && eVar7.f2224o) {
                            eVar7.f2224o = false;
                        } else {
                            if (i10 != 2) {
                                z5 = bVar3.h(this, view5, view4);
                            } else {
                                bVar3.i(this, view4);
                                z5 = true;
                            }
                            if (i10 == 1) {
                                eVar7.f2224o = z5;
                            }
                        }
                    }
                    i29++;
                    arrayList4 = arrayList;
                }
            } else {
                arrayList = arrayList3;
                i12 = size;
                rect = a11;
                i11 = i22;
            }
            i22 = i11 + 1;
            a11 = rect;
            size = i12;
            arrayList3 = arrayList;
        }
    }

    public final void k(View view, int i10) {
        Rect a2;
        Rect a10;
        e eVar = (e) view.getLayoutParams();
        View view2 = eVar.f2222k;
        if (view2 == null && eVar.f2217f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        f fVar = f21132x;
        if (view2 != null) {
            a2 = a();
            a10 = a();
            try {
                e(view2, a2);
                e eVar2 = (e) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                f(i10, a2, a10, eVar2, measuredWidth, measuredHeight);
                b(eVar2, a10, measuredWidth, measuredHeight);
                view.layout(a10.left, a10.top, a10.right, a10.bottom);
                return;
            } finally {
                a2.setEmpty();
                fVar.a(a2);
                a10.setEmpty();
                fVar.a(a10);
            }
        }
        int i11 = eVar.f2216e;
        if (i11 < 0) {
            e eVar3 = (e) view.getLayoutParams();
            a2 = a();
            a2.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin);
            if (this.n != null) {
                WeakHashMap weakHashMap = W.f13115a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    a2.left = this.n.b() + a2.left;
                    a2.top = this.n.d() + a2.top;
                    a2.right -= this.n.c();
                    a2.bottom -= this.n.a();
                }
            }
            a10 = a();
            int i12 = eVar3.f2214c;
            if ((i12 & 7) == 0) {
                i12 |= 8388611;
            }
            if ((i12 & 112) == 0) {
                i12 |= 48;
            }
            Gravity.apply(i12, view.getMeasuredWidth(), view.getMeasuredHeight(), a2, a10, i10);
            view.layout(a10.left, a10.top, a10.right, a10.bottom);
            return;
        }
        e eVar4 = (e) view.getLayoutParams();
        int i13 = eVar4.f2214c;
        if (i13 == 0) {
            i13 = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i10);
        int i14 = absoluteGravity & 7;
        int i15 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i10 == 1) {
            i11 = width - i11;
        }
        int g8 = g(i11) - measuredWidth2;
        if (i14 == 1) {
            g8 += measuredWidth2 / 2;
        } else if (i14 == 5) {
            g8 += measuredWidth2;
        }
        int i16 = i15 != 16 ? i15 != 80 ? 0 : measuredHeight2 : measuredHeight2 / 2;
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar4).leftMargin, Math.min(g8, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) eVar4).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar4).topMargin, Math.min(i16, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin));
        view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
    }

    public final void l(View view, int i10, int i11, int i12) {
        measureChildWithMargins(view, i10, i11, i12, 0);
    }

    public final boolean m(MotionEvent motionEvent, int i10) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f21135c;
        arrayList.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            arrayList.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i11) : i11));
        }
        g gVar = f21131w;
        if (gVar != null) {
            Collections.sort(arrayList, gVar);
        }
        int size = arrayList.size();
        MotionEvent motionEvent2 = null;
        boolean z5 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view = (View) arrayList.get(i12);
            b bVar = ((e) view.getLayoutParams()).f2212a;
            if (z5 && actionMasked != 0) {
                if (bVar != null) {
                    if (motionEvent2 == null) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0);
                    }
                    if (i10 == 0) {
                        bVar.k(this, view, motionEvent2);
                    } else if (i10 == 1) {
                        bVar.v(this, view, motionEvent2);
                    }
                }
            } else if (!z5 && bVar != null) {
                if (i10 == 0) {
                    z5 = bVar.k(this, view, motionEvent);
                } else if (i10 == 1) {
                    z5 = bVar.v(this, view, motionEvent);
                }
                if (z5) {
                    this.f21142j = view;
                }
            }
        }
        arrayList.clear();
        return z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00f9, code lost:
    
        if ((android.view.Gravity.getAbsoluteGravity(r8.f2219h, r12) & r13) == r13) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n() {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.n():void");
    }

    public final void o(boolean z5) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            b bVar = ((e) childAt.getLayoutParams()).f2212a;
            if (bVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0);
                if (z5) {
                    bVar.k(this, childAt, obtain);
                } else {
                    bVar.v(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            ((e) getChildAt(i11).getLayoutParams()).getClass();
        }
        this.f21142j = null;
        this.f21139g = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o(false);
        if (this.m) {
            if (this.f21144l == null) {
                this.f21144l = new C1.f(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f21144l);
        }
        if (this.n == null) {
            WeakHashMap weakHashMap = W.f13115a;
            if (getFitsSystemWindows()) {
                requestApplyInsets();
            }
        }
        this.f21140h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o(false);
        if (this.m && this.f21144l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f21144l);
        }
        View view = this.f21143k;
        if (view != null) {
            onStopNestedScroll(view, 0);
        }
        this.f21140h = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f21145o || this.f21146p == null) {
            return;
        }
        H0 h02 = this.n;
        int d7 = h02 != null ? h02.d() : 0;
        if (d7 > 0) {
            this.f21146p.setBounds(0, 0, getWidth(), d7);
            this.f21146p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            o(true);
        }
        boolean m = m(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return m;
        }
        o(true);
        return m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        b bVar;
        WeakHashMap weakHashMap = W.f13115a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f21133a;
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = (View) arrayList.get(i14);
            if (view.getVisibility() != 8 && ((bVar = ((e) view.getLayoutParams()).f2212a) == null || !bVar.l(this, view, layoutDirection))) {
                k(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r27, int r28) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f6, float f10, boolean z5) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0)) {
                    b bVar = eVar.f2212a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f6, float f10) {
        b bVar;
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(0) && (bVar = eVar.f2212a) != null) {
                    z5 |= bVar.n(view);
                }
            }
        }
        return z5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        onNestedPreScroll(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        onNestedScroll(view, i10, i11, i12, i13, 0);
    }

    @Override // R1.InterfaceC0776u
    public final void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        C0778w c0778w = this.f21149s;
        if (i11 == 1) {
            c0778w.f13212b = i10;
        } else {
            c0778w.f13211a = i10;
        }
        this.f21143k = view2;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            ((e) getChildAt(i12).getLayoutParams()).getClass();
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f21199a);
        SparseArray sparseArray = savedState.f21150c;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            b bVar = h(childAt).f2212a;
            if (id2 != -1 && bVar != null && (parcelable2 = (Parcelable) sparseArray.get(id2)) != null) {
                bVar.r(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable s6;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            b bVar = ((e) childAt.getLayoutParams()).f2212a;
            if (id2 != -1 && bVar != null && (s6 = bVar.s(childAt)) != null) {
                sparseArray.append(id2, s6);
            }
        }
        savedState.f21150c = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        return onStartNestedScroll(view, view2, i10, 0);
    }

    @Override // R1.InterfaceC0776u
    public final void onStopNestedScroll(View view, int i10) {
        C0778w c0778w = this.f21149s;
        if (i10 == 1) {
            c0778w.f13212b = 0;
        } else {
            c0778w.f13211a = 0;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.a(i10)) {
                b bVar = eVar.f2212a;
                if (bVar != null) {
                    bVar.u(this, childAt, view, i10);
                }
                if (i10 == 0) {
                    eVar.m = false;
                } else if (i10 == 1) {
                    eVar.n = false;
                }
                eVar.f2224o = false;
            }
        }
        this.f21143k = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r3 != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.getActionMasked()
            android.view.View r3 = r0.f21142j
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L17
            boolean r3 = r0.m(r1, r4)
            if (r3 == 0) goto L15
            goto L18
        L15:
            r6 = r5
            goto L2a
        L17:
            r3 = r5
        L18:
            android.view.View r6 = r0.f21142j
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            C1.e r6 = (C1.e) r6
            C1.b r6 = r6.f2212a
            if (r6 == 0) goto L15
            android.view.View r7 = r0.f21142j
            boolean r6 = r6.v(r0, r7, r1)
        L2a:
            android.view.View r7 = r0.f21142j
            r8 = 0
            if (r7 != 0) goto L35
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L48
        L35:
            if (r3 == 0) goto L48
            long r9 = android.os.SystemClock.uptimeMillis()
            r15 = 0
            r16 = 0
            r13 = 3
            r14 = 0
            r11 = r9
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L48:
            if (r8 == 0) goto L4d
            r8.recycle()
        L4d:
            if (r2 == r4) goto L54
            r1 = 3
            if (r2 != r1) goto L53
            goto L54
        L53:
            return r6
        L54:
            r0.o(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void r() {
        WeakHashMap weakHashMap = W.f13115a;
        if (!getFitsSystemWindows()) {
            N.c(this, null);
            return;
        }
        if (this.f21148r == null) {
            this.f21148r = new s0(14, this);
        }
        N.c(this, this.f21148r);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        b bVar = ((e) view.getLayoutParams()).f2212a;
        if (bVar == null || !bVar.q(this, view, rect, z5)) {
            return super.requestChildRectangleOnScreen(view, rect, z5);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z5) {
        super.requestDisallowInterceptTouchEvent(z5);
        if (!z5 || this.f21139g) {
            return;
        }
        o(false);
        this.f21139g = true;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z5) {
        super.setFitsSystemWindows(z5);
        r();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f21147q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f21146p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f21146p = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.f21146p.setState(getDrawableState());
                }
                Drawable drawable3 = this.f21146p;
                WeakHashMap weakHashMap = W.f13115a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.f21146p.setVisible(getVisibility() == 0, false);
                this.f21146p.setCallback(this);
            }
            WeakHashMap weakHashMap2 = W.f13115a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(int i10) {
        setStatusBarBackground(i10 != 0 ? getContext().getDrawable(i10) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z5 = i10 == 0;
        Drawable drawable = this.f21146p;
        if (drawable == null || drawable.isVisible() == z5) {
            return;
        }
        this.f21146p.setVisible(z5, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f21146p;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e ? new e((e) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    @Override // R1.InterfaceC0776u
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        b bVar;
        int childCount = getChildCount();
        boolean z5 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i12) && (bVar = eVar.f2212a) != null) {
                    int[] iArr2 = this.f21137e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.o(this, childAt, view, i10, i11, iArr2, i12);
                    i13 = i10 > 0 ? Math.max(i13, iArr2[0]) : Math.min(i13, iArr2[0]);
                    i14 = i11 > 0 ? Math.max(i14, iArr2[1]) : Math.min(i14, iArr2[1]);
                    z5 = true;
                }
            }
        }
        iArr[0] = i13;
        iArr[1] = i14;
        if (z5) {
            j(1);
        }
    }

    @Override // R1.InterfaceC0776u
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        onNestedScroll(view, i10, i11, i12, i13, 0, this.f21138f);
    }

    @Override // R1.InterfaceC0776u
    public final boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        View view3;
        int i12;
        int i13;
        int childCount = getChildCount();
        int i14 = 0;
        boolean z5 = false;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 8) {
                view3 = view;
                i12 = i10;
                i13 = i11;
            } else {
                e eVar = (e) childAt.getLayoutParams();
                b bVar = eVar.f2212a;
                if (bVar != null) {
                    view3 = view;
                    i12 = i10;
                    i13 = i11;
                    boolean t9 = bVar.t(this, childAt, view3, i12, i13);
                    z5 |= t9;
                    if (i13 == 0) {
                        eVar.m = t9;
                    } else if (i13 == 1) {
                        eVar.n = t9;
                    }
                } else {
                    view3 = view;
                    i12 = i10;
                    i13 = i11;
                    if (i13 == 0) {
                        eVar.m = false;
                    } else if (i13 == 1) {
                        eVar.n = false;
                    }
                }
            }
            i14++;
            view = view3;
            i10 = i12;
            i11 = i13;
        }
        return z5;
    }

    @Override // R1.InterfaceC0777v
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        b bVar;
        int childCount = getChildCount();
        int i15 = 0;
        int i16 = 0;
        boolean z5 = false;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.a(i14) && (bVar = eVar.f2212a) != null) {
                    int[] iArr2 = this.f21137e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.p(this, childAt, i11, i12, i13, iArr2);
                    if (i12 > 0) {
                        i15 = Math.max(i15, iArr2[0]);
                    } else {
                        i15 = Math.min(i15, iArr2[0]);
                    }
                    if (i13 > 0) {
                        i16 = Math.max(i16, iArr2[1]);
                    } else {
                        i16 = Math.min(i16, iArr2[1]);
                    }
                    z5 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i15;
        iArr[1] = iArr[1] + i16;
        if (z5) {
            j(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        onNestedScrollAccepted(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }
}
