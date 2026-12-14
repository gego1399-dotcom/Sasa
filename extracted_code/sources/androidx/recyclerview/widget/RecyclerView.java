package androidx.recyclerview.widget;

import R1.C0775t;
import R1.InterfaceC0774s;
import T0.W0;
import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.ScrollingView;
import androidx.customview.view.AbsSavedState;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import g4.AbstractC3353a;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import y.C5276t;

/* loaded from: classes3.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, InterfaceC0774s {
    public static final int[] p1 = {R.attr.nestedScrollingEnabled};

    /* renamed from: q1, reason: collision with root package name */
    public static final float f22084q1 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: r1, reason: collision with root package name */
    public static final boolean f22085r1 = true;

    /* renamed from: s1, reason: collision with root package name */
    public static final boolean f22086s1 = true;

    /* renamed from: t1, reason: collision with root package name */
    public static final boolean f22087t1 = true;

    /* renamed from: u1, reason: collision with root package name */
    public static final Class[] f22088u1;

    /* renamed from: v1, reason: collision with root package name */
    public static final I f22089v1;

    /* renamed from: w1, reason: collision with root package name */
    public static final D0 f22090w1;

    /* renamed from: A, reason: collision with root package name */
    public boolean f22091A;

    /* renamed from: B, reason: collision with root package name */
    public final AccessibilityManager f22092B;

    /* renamed from: C, reason: collision with root package name */
    public ArrayList f22093C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f22094D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f22095E;

    /* renamed from: F, reason: collision with root package name */
    public int f22096F;

    /* renamed from: G, reason: collision with root package name */
    public int f22097G;

    /* renamed from: H, reason: collision with root package name */
    public AbstractC1369i0 f22098H;

    /* renamed from: I, reason: collision with root package name */
    public EdgeEffect f22099I;

    /* renamed from: J, reason: collision with root package name */
    public EdgeEffect f22100J;

    /* renamed from: K, reason: collision with root package name */
    public EdgeEffect f22101K;

    /* renamed from: L, reason: collision with root package name */
    public EdgeEffect f22102L;

    /* renamed from: M, reason: collision with root package name */
    public AbstractC1371j0 f22103M;

    /* renamed from: N, reason: collision with root package name */
    public int f22104N;

    /* renamed from: O, reason: collision with root package name */
    public int f22105O;

    /* renamed from: O0, reason: collision with root package name */
    public final int f22106O0;

    /* renamed from: P, reason: collision with root package name */
    public VelocityTracker f22107P;

    /* renamed from: P0, reason: collision with root package name */
    public final int f22108P0;

    /* renamed from: Q, reason: collision with root package name */
    public int f22109Q;

    /* renamed from: Q0, reason: collision with root package name */
    public final float f22110Q0;

    /* renamed from: R, reason: collision with root package name */
    public int f22111R;

    /* renamed from: R0, reason: collision with root package name */
    public final float f22112R0;

    /* renamed from: S, reason: collision with root package name */
    public int f22113S;

    /* renamed from: S0, reason: collision with root package name */
    public boolean f22114S0;

    /* renamed from: T, reason: collision with root package name */
    public int f22115T;

    /* renamed from: T0, reason: collision with root package name */
    public final F0 f22116T0;

    /* renamed from: U0, reason: collision with root package name */
    public E f22117U0;

    /* renamed from: V, reason: collision with root package name */
    public int f22118V;
    public final C V0;

    /* renamed from: W, reason: collision with root package name */
    public AbstractC1385q0 f22119W;

    /* renamed from: W0, reason: collision with root package name */
    public final C0 f22120W0;

    /* renamed from: X0, reason: collision with root package name */
    public AbstractC1388s0 f22121X0;

    /* renamed from: Y0, reason: collision with root package name */
    public ArrayList f22122Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public boolean f22123Z0;

    /* renamed from: a, reason: collision with root package name */
    public final float f22124a;

    /* renamed from: a1, reason: collision with root package name */
    public boolean f22125a1;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f22126b;

    /* renamed from: b1, reason: collision with root package name */
    public final C1357c0 f22127b1;

    /* renamed from: c, reason: collision with root package name */
    public final v0 f22128c;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f22129c1;

    /* renamed from: d, reason: collision with root package name */
    public SavedState f22130d;

    /* renamed from: d1, reason: collision with root package name */
    public I0 f22131d1;

    /* renamed from: e, reason: collision with root package name */
    public final S0.C0 f22132e;

    /* renamed from: e1, reason: collision with root package name */
    public final int[] f22133e1;

    /* renamed from: f, reason: collision with root package name */
    public final C1368i f22134f;

    /* renamed from: f1, reason: collision with root package name */
    public C0775t f22135f1;

    /* renamed from: g, reason: collision with root package name */
    public final M0 f22136g;

    /* renamed from: g1, reason: collision with root package name */
    public final int[] f22137g1;

    /* renamed from: h, reason: collision with root package name */
    public boolean f22138h;

    /* renamed from: h1, reason: collision with root package name */
    public final int[] f22139h1;

    /* renamed from: i, reason: collision with root package name */
    public final RunnableC1355b0 f22140i;

    /* renamed from: i1, reason: collision with root package name */
    public final int[] f22141i1;

    /* renamed from: j, reason: collision with root package name */
    public final Rect f22142j;

    /* renamed from: j1, reason: collision with root package name */
    public final ArrayList f22143j1;

    /* renamed from: k, reason: collision with root package name */
    public final Rect f22144k;

    /* renamed from: k1, reason: collision with root package name */
    public final RunnableC1355b0 f22145k1;

    /* renamed from: l, reason: collision with root package name */
    public final RectF f22146l;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f22147l1;
    public AbstractC1361e0 m;

    /* renamed from: m1, reason: collision with root package name */
    public int f22148m1;
    public AbstractC1381o0 n;

    /* renamed from: n1, reason: collision with root package name */
    public int f22149n1;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f22150o;

    /* renamed from: o1, reason: collision with root package name */
    public final C1357c0 f22151o1;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f22152p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f22153q;

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC1386r0 f22154r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f22155s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f22156t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public int f22157v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f22158w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f22159x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f22160y;

    /* renamed from: z, reason: collision with root package name */
    public int f22161z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new y0();

        /* renamed from: c, reason: collision with root package name */
        public Parcelable f22162c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f22162c = parcel.readParcelable(classLoader == null ? AbstractC1381o0.class.getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f22162c, 0);
        }
    }

    static {
        Class cls = Integer.TYPE;
        f22088u1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f22089v1 = new I(2);
        f22090w1 = new D0();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.talabat.R.attr.recyclerViewStyle);
    }

    public static RecyclerView F(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView F5 = F(viewGroup.getChildAt(i10));
            if (F5 != null) {
                return F5;
            }
        }
        return null;
    }

    public static G0 K(View view) {
        if (view == null) {
            return null;
        }
        return ((C1383p0) view.getLayoutParams()).f22294a;
    }

    private C0775t getScrollingChildHelper() {
        if (this.f22135f1 == null) {
            this.f22135f1 = new C0775t(this);
        }
        return this.f22135f1;
    }

    public static void j(G0 g02) {
        WeakReference<RecyclerView> weakReference = g02.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == g02.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            g02.mNestedRecyclerView = null;
        }
    }

    public static int m(int i10, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i11) {
        if (i10 > 0 && edgeEffect != null && za.i.D(edgeEffect) != BitmapDescriptorFactory.HUE_RED) {
            int round = Math.round(za.i.f0(edgeEffect, ((-i10) * 4.0f) / i11, 0.5f) * ((-i11) / 4.0f));
            if (round != i10) {
                edgeEffect.finish();
            }
            return i10 - round;
        }
        if (i10 >= 0 || edgeEffect2 == null || za.i.D(edgeEffect2) == BitmapDescriptorFactory.HUE_RED) {
            return i10;
        }
        float f6 = i11;
        int round2 = Math.round(za.i.f0(edgeEffect2, (i10 * 4.0f) / f6, 0.5f) * (f6 / 4.0f));
        if (round2 != i10) {
            edgeEffect2.finish();
        }
        return i10 - round2;
    }

    public final String A() {
        return " " + super.toString() + ", adapter:" + this.m + ", layout:" + this.n + ", context:" + getContext();
    }

    public final void B(C0 c0) {
        if (getScrollState() != 2) {
            c0.getClass();
            return;
        }
        OverScroller overScroller = this.f22116T0.f21973c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        c0.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View C(android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L4:
            if (r0 == 0) goto L14
            if (r0 == r2) goto L14
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L14
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L4
        L14:
            if (r0 != r2) goto L17
            return r3
        L17:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.C(android.view.View):android.view.View");
    }

    public final boolean D(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f22153q;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC1386r0 interfaceC1386r0 = (InterfaceC1386r0) arrayList.get(i10);
            if (interfaceC1386r0.b(motionEvent) && action != 3) {
                this.f22154r = interfaceC1386r0;
                return true;
            }
        }
        return false;
    }

    public final void E(int[] iArr) {
        int e10 = this.f22134f.e();
        if (e10 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Integer.MAX_VALUE;
        int i11 = LinearLayoutManager.INVALID_OFFSET;
        for (int i12 = 0; i12 < e10; i12++) {
            G0 K5 = K(this.f22134f.d(i12));
            if (!K5.shouldIgnore()) {
                int layoutPosition = K5.getLayoutPosition();
                if (layoutPosition < i10) {
                    i10 = layoutPosition;
                }
                if (layoutPosition > i11) {
                    i11 = layoutPosition;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    public final G0 G(int i10) {
        G0 g02 = null;
        if (this.f22094D) {
            return null;
        }
        int h6 = this.f22134f.h();
        for (int i11 = 0; i11 < h6; i11++) {
            G0 K5 = K(this.f22134f.g(i11));
            if (K5 != null && !K5.isRemoved() && H(K5) == i10) {
                if (!this.f22134f.f22240c.contains(K5.itemView)) {
                    return K5;
                }
                g02 = K5;
            }
        }
        return g02;
    }

    public final int H(G0 g02) {
        if (g02.hasAnyOfTheFlags(524) || !g02.isBound()) {
            return -1;
        }
        int i10 = g02.mPosition;
        ArrayList arrayList = (ArrayList) this.f22132e.f14638c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C1352a c1352a = (C1352a) arrayList.get(i11);
            int i12 = c1352a.f22206a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = c1352a.f22207b;
                    if (i13 <= i10) {
                        int i14 = c1352a.f22209d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = c1352a.f22207b;
                    if (i15 == i10) {
                        i10 = c1352a.f22209d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (c1352a.f22209d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (c1352a.f22207b <= i10) {
                i10 += c1352a.f22209d;
            }
        }
        return i10;
    }

    public final long I(G0 g02) {
        return this.m.hasStableIds() ? g02.getItemId() : g02.mPosition;
    }

    public final G0 J(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return K(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect L(View view) {
        C1383p0 c1383p0 = (C1383p0) view.getLayoutParams();
        boolean z5 = c1383p0.f22296c;
        Rect rect = c1383p0.f22295b;
        if (z5) {
            C0 c0 = this.f22120W0;
            if (!c0.f21952g || (!c1383p0.f22294a.isUpdated() && !c1383p0.f22294a.isInvalid())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.f22152p;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Rect rect2 = this.f22142j;
                    rect2.set(0, 0, 0, 0);
                    ((AbstractC1373k0) arrayList.get(i10)).getItemOffsets(rect2, view, this, c0);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                c1383p0.f22296c = false;
                return rect;
            }
        }
        return rect;
    }

    public final boolean M() {
        return !this.u || this.f22094D || this.f22132e.q();
    }

    public final boolean N() {
        return this.f22096F > 0;
    }

    public final void O(int i10) {
        if (this.n == null) {
            return;
        }
        setScrollState(2);
        this.n.scrollToPosition(i10);
        awakenScrollBars();
    }

    public final void P() {
        int h6 = this.f22134f.h();
        for (int i10 = 0; i10 < h6; i10++) {
            ((C1383p0) this.f22134f.g(i10).getLayoutParams()).f22296c = true;
        }
        ArrayList arrayList = this.f22128c.f22325c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C1383p0 c1383p0 = (C1383p0) ((G0) arrayList.get(i11)).itemView.getLayoutParams();
            if (c1383p0 != null) {
                c1383p0.f22296c = true;
            }
        }
    }

    public final void Q(int i10, int i11, boolean z5) {
        int i12 = i10 + i11;
        int h6 = this.f22134f.h();
        for (int i13 = 0; i13 < h6; i13++) {
            G0 K5 = K(this.f22134f.g(i13));
            if (K5 != null && !K5.shouldIgnore()) {
                int i14 = K5.mPosition;
                C0 c0 = this.f22120W0;
                if (i14 >= i12) {
                    K5.offsetPosition(-i11, z5);
                    c0.f21951f = true;
                } else if (i14 >= i10) {
                    K5.flagRemovedAndOffsetPosition(i10 - 1, -i11, z5);
                    c0.f21951f = true;
                }
            }
        }
        v0 v0Var = this.f22128c;
        ArrayList arrayList = v0Var.f22325c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            G0 g02 = (G0) arrayList.get(size);
            if (g02 != null) {
                int i15 = g02.mPosition;
                if (i15 >= i12) {
                    g02.offsetPosition(-i11, z5);
                } else if (i15 >= i10) {
                    g02.addFlags(8);
                    v0Var.g(size);
                }
            }
        }
        requestLayout();
    }

    public final void R() {
        this.f22096F++;
    }

    public final void S(boolean z5) {
        int i10;
        AccessibilityManager accessibilityManager;
        int i11 = this.f22096F - 1;
        this.f22096F = i11;
        if (i11 < 1) {
            this.f22096F = 0;
            if (z5) {
                int i12 = this.f22161z;
                this.f22161z = 0;
                if (i12 != 0 && (accessibilityManager = this.f22092B) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i12);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.f22143j1;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    G0 g02 = (G0) arrayList.get(size);
                    if (g02.itemView.getParent() == this && !g02.shouldIgnore() && (i10 = g02.mPendingAccessibilityState) != -1) {
                        View view = g02.itemView;
                        WeakHashMap weakHashMap = R1.W.f13115a;
                        view.setImportantForAccessibility(i10);
                        g02.mPendingAccessibilityState = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void T(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f22105O) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f22105O = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f22113S = x10;
            this.f22109Q = x10;
            int y6 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f22115T = y6;
            this.f22111R = y6;
        }
    }

    public final void U() {
        if (this.f22129c1 || !this.f22155s) {
            return;
        }
        WeakHashMap weakHashMap = R1.W.f13115a;
        postOnAnimation(this.f22145k1);
        this.f22129c1 = true;
    }

    public final void V() {
        boolean z5;
        boolean z6 = false;
        if (this.f22094D) {
            S0.C0 c0 = this.f22132e;
            c0.v((ArrayList) c0.f14638c);
            c0.v((ArrayList) c0.f14639d);
            c0.f14636a = 0;
            if (this.f22095E) {
                this.n.onItemsChanged(this);
            }
        }
        if (this.f22103M == null || !this.n.supportsPredictiveItemAnimations()) {
            this.f22132e.i();
        } else {
            this.f22132e.u();
        }
        boolean z10 = this.f22123Z0 || this.f22125a1;
        boolean z11 = this.u && this.f22103M != null && ((z5 = this.f22094D) || z10 || this.n.mRequestedSimpleAnimations) && (!z5 || this.m.hasStableIds());
        C0 c02 = this.f22120W0;
        c02.f21955j = z11;
        if (z11 && z10 && !this.f22094D && this.f22103M != null && this.n.supportsPredictiveItemAnimations()) {
            z6 = true;
        }
        c02.f21956k = z6;
    }

    public final void W(boolean z5) {
        this.f22095E = z5 | this.f22095E;
        this.f22094D = true;
        int h6 = this.f22134f.h();
        for (int i10 = 0; i10 < h6; i10++) {
            G0 K5 = K(this.f22134f.g(i10));
            if (K5 != null && !K5.shouldIgnore()) {
                K5.addFlags(6);
            }
        }
        P();
        v0 v0Var = this.f22128c;
        ArrayList arrayList = v0Var.f22325c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            G0 g02 = (G0) arrayList.get(i11);
            if (g02 != null) {
                g02.addFlags(6);
                g02.addChangePayload(null);
            }
        }
        AbstractC1361e0 abstractC1361e0 = v0Var.f22330h.m;
        if (abstractC1361e0 == null || !abstractC1361e0.hasStableIds()) {
            v0Var.f();
        }
    }

    public final void X(G0 g02, Hi.g gVar) {
        g02.setFlags(0, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        boolean z5 = this.f22120W0.f21953h;
        M0 m02 = this.f22136g;
        if (z5 && g02.isUpdated() && !g02.isRemoved() && !g02.shouldIgnore()) {
            ((C5276t) m02.f22040b).e(I(g02), g02);
        }
        y.U u = (y.U) m02.f22039a;
        S0 s02 = (S0) u.get(g02);
        if (s02 == null) {
            s02 = S0.a();
            u.put(g02, s02);
        }
        s02.f22165b = gVar;
        s02.f22164a |= 4;
    }

    public final int Y(float f6, int i10) {
        float height = f6 / getHeight();
        float width = i10 / getWidth();
        EdgeEffect edgeEffect = this.f22099I;
        float f10 = BitmapDescriptorFactory.HUE_RED;
        if (edgeEffect == null || za.i.D(edgeEffect) == BitmapDescriptorFactory.HUE_RED) {
            EdgeEffect edgeEffect2 = this.f22101K;
            if (edgeEffect2 != null && za.i.D(edgeEffect2) != BitmapDescriptorFactory.HUE_RED) {
                if (canScrollHorizontally(1)) {
                    this.f22101K.onRelease();
                } else {
                    float f02 = za.i.f0(this.f22101K, width, height);
                    if (za.i.D(this.f22101K) == BitmapDescriptorFactory.HUE_RED) {
                        this.f22101K.onRelease();
                    }
                    f10 = f02;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f22099I.onRelease();
            } else {
                float f11 = -za.i.f0(this.f22099I, -width, 1.0f - height);
                if (za.i.D(this.f22099I) == BitmapDescriptorFactory.HUE_RED) {
                    this.f22099I.onRelease();
                }
                f10 = f11;
            }
            invalidate();
        }
        return Math.round(f10 * getWidth());
    }

    public final int Z(float f6, int i10) {
        float width = f6 / getWidth();
        float height = i10 / getHeight();
        EdgeEffect edgeEffect = this.f22100J;
        float f10 = BitmapDescriptorFactory.HUE_RED;
        if (edgeEffect == null || za.i.D(edgeEffect) == BitmapDescriptorFactory.HUE_RED) {
            EdgeEffect edgeEffect2 = this.f22102L;
            if (edgeEffect2 != null && za.i.D(edgeEffect2) != BitmapDescriptorFactory.HUE_RED) {
                if (canScrollVertically(1)) {
                    this.f22102L.onRelease();
                } else {
                    float f02 = za.i.f0(this.f22102L, height, 1.0f - width);
                    if (za.i.D(this.f22102L) == BitmapDescriptorFactory.HUE_RED) {
                        this.f22102L.onRelease();
                    }
                    f10 = f02;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f22100J.onRelease();
            } else {
                float f11 = -za.i.f0(this.f22100J, -height, width);
                if (za.i.D(this.f22100J) == BitmapDescriptorFactory.HUE_RED) {
                    this.f22100J.onRelease();
                }
                f10 = f11;
            }
            invalidate();
        }
        return Math.round(f10 * getHeight());
    }

    public final void a0(AbstractC1373k0 abstractC1373k0) {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null) {
            abstractC1381o0.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f22152p;
        arrayList.remove(abstractC1373k0);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        P();
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i10, int i11) {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 == null || !abstractC1381o0.onAddFocusables(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    public final void b0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f22142j;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C1383p0) {
            C1383p0 c1383p0 = (C1383p0) layoutParams;
            if (!c1383p0.f22296c) {
                Rect rect2 = c1383p0.f22295b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.n.requestChildRectangleOnScreen(this, view, this.f22142j, !this.u, view2 == null);
    }

    public final void c0() {
        VelocityTracker velocityTracker = this.f22107P;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z5 = false;
        k0(0);
        EdgeEffect edgeEffect = this.f22099I;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z5 = this.f22099I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f22100J;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z5 |= this.f22100J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f22101K;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z5 |= this.f22101K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f22102L;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z5 |= this.f22102L.isFinished();
        }
        if (z5) {
            WeakHashMap weakHashMap = R1.W.f13115a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C1383p0) && this.n.checkLayoutParams((C1383p0) layoutParams);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null && abstractC1381o0.canScrollHorizontally()) {
            return this.n.computeHorizontalScrollExtent(this.f22120W0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null && abstractC1381o0.canScrollHorizontally()) {
            return this.n.computeHorizontalScrollOffset(this.f22120W0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null && abstractC1381o0.canScrollHorizontally()) {
            return this.n.computeHorizontalScrollRange(this.f22120W0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null && abstractC1381o0.canScrollVertically()) {
            return this.n.computeVerticalScrollExtent(this.f22120W0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null && abstractC1381o0.canScrollVertically()) {
            return this.n.computeVerticalScrollOffset(this.f22120W0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null && abstractC1381o0.canScrollVertically()) {
            return this.n.computeVerticalScrollRange(this.f22120W0);
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d0(int r18, int r19, android.view.MotionEvent r20, int r21) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.d0(int, int, android.view.MotionEvent, int):boolean");
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f6, float f10, boolean z5) {
        return getScrollingChildHelper().a(f6, f10, z5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f6, float f10) {
        return getScrollingChildHelper().b(f6, f10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().d(i10, i11, i12, i13, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z5;
        super.draw(canvas);
        ArrayList arrayList = this.f22152p;
        int size = arrayList.size();
        boolean z6 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1373k0) arrayList.get(i10)).onDrawOver(canvas, this, this.f22120W0);
        }
        EdgeEffect edgeEffect = this.f22099I;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z5 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f22138h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, BitmapDescriptorFactory.HUE_RED);
            EdgeEffect edgeEffect2 = this.f22099I;
            z5 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f22100J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f22138h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f22100J;
            z5 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f22101K;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f22138h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f22101K;
            z5 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f22102L;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f22138h) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f22102L;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z6 = true;
            }
            z5 |= z6;
            canvas.restoreToCount(save4);
        }
        if ((z5 || this.f22103M == null || arrayList.size() <= 0 || !this.f22103M.f()) ? z5 : true) {
            WeakHashMap weakHashMap = R1.W.f13115a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    public final void e0(int i10, int i11, int[] iArr) {
        G0 g02;
        i0();
        R();
        int i12 = N1.g.f10492a;
        Trace.beginSection("RV Scroll");
        C0 c0 = this.f22120W0;
        B(c0);
        v0 v0Var = this.f22128c;
        int scrollHorizontallyBy = i10 != 0 ? this.n.scrollHorizontallyBy(i10, v0Var, c0) : 0;
        int scrollVerticallyBy = i11 != 0 ? this.n.scrollVerticallyBy(i11, v0Var, c0) : 0;
        Trace.endSection();
        C1368i c1368i = this.f22134f;
        int e10 = c1368i.e();
        for (int i13 = 0; i13 < e10; i13++) {
            View d7 = c1368i.d(i13);
            G0 J10 = J(d7);
            if (J10 != null && (g02 = J10.mShadowingHolder) != null) {
                View view = g02.itemView;
                int left = d7.getLeft();
                int top = d7.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        S(true);
        j0(false);
        if (iArr != null) {
            iArr[0] = scrollHorizontallyBy;
            iArr[1] = scrollVerticallyBy;
        }
    }

    public final void f(G0 g02) {
        View view = g02.itemView;
        boolean z5 = view.getParent() == this;
        this.f22128c.l(J(view));
        if (g02.isTmpDetached()) {
            this.f22134f.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z5) {
            this.f22134f.a(view, -1, true);
            return;
        }
        C1368i c1368i = this.f22134f;
        int indexOfChild = c1368i.f22238a.f22220a.indexOfChild(view);
        if (indexOfChild >= 0) {
            c1368i.f22239b.P(indexOfChild);
            c1368i.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void f0(int i10) {
        if (this.f22159x) {
            return;
        }
        setScrollState(0);
        F0 f02 = this.f22116T0;
        f02.f21977g.removeCallbacks(f02);
        f02.f21973c.abortAnimation();
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null) {
            abstractC1381o0.stopSmoothScroller();
        }
        AbstractC1381o0 abstractC1381o02 = this.n;
        if (abstractC1381o02 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC1381o02.scrollToPosition(i10);
            awakenScrollBars();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x017d, code lost:
    
        if (r5 > 0) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0180, code lost:
    
        if (r7 < 0) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0183, code lost:
    
        if (r5 < 0) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x018b, code lost:
    
        if ((r5 * r6) <= 0) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0193, code lost:
    
        if ((r5 * r6) >= 0) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0164, code lost:
    
        if (r7 > 0) goto L139;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0197 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00df  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View focusSearch(android.view.View r17, int r18) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g(AbstractC1373k0 abstractC1373k0) {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null) {
            abstractC1381o0.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f22152p;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(abstractC1373k0);
        P();
        requestLayout();
    }

    public final boolean g0(EdgeEffect edgeEffect, int i10, int i11) {
        if (i10 > 0) {
            return true;
        }
        float D10 = za.i.D(edgeEffect) * i11;
        float abs = Math.abs(-i10) * 0.35f;
        float f6 = this.f22124a * 0.015f;
        double log = Math.log(abs / f6);
        double d7 = f22084q1;
        return ((float) (Math.exp((d7 / (d7 - 1.0d)) * log) * ((double) f6))) < D10;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null) {
            return abstractC1381o0.generateDefaultLayoutParams();
        }
        throw new IllegalStateException(Re.j.o(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null) {
            return abstractC1381o0.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException(Re.j.o(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC1361e0 getAdapter() {
        return this.m;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC1381o0 abstractC1381o0 = this.n;
        return abstractC1381o0 != null ? abstractC1381o0.getBaseline() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f22138h;
    }

    public I0 getCompatAccessibilityDelegate() {
        return this.f22131d1;
    }

    public AbstractC1369i0 getEdgeEffectFactory() {
        return this.f22098H;
    }

    public AbstractC1371j0 getItemAnimator() {
        return this.f22103M;
    }

    public int getItemDecorationCount() {
        return this.f22152p.size();
    }

    public AbstractC1381o0 getLayoutManager() {
        return this.n;
    }

    public int getMaxFlingVelocity() {
        return this.f22108P0;
    }

    public int getMinFlingVelocity() {
        return this.f22106O0;
    }

    public long getNanoTime() {
        if (f22087t1) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC1385q0 getOnFlingListener() {
        return this.f22119W;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f22114S0;
    }

    public u0 getRecycledViewPool() {
        return this.f22128c.c();
    }

    public int getScrollState() {
        return this.f22104N;
    }

    public final void h(AbstractC1388s0 abstractC1388s0) {
        if (this.f22122Y0 == null) {
            this.f22122Y0 = new ArrayList();
        }
        this.f22122Y0.add(abstractC1388s0);
    }

    public final void h0(int i10, int i11, boolean z5) {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f22159x) {
            return;
        }
        if (!abstractC1381o0.canScrollHorizontally()) {
            i10 = 0;
        }
        if (!this.n.canScrollVertically()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (z5) {
            int i12 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i12 |= 2;
            }
            getScrollingChildHelper().g(i12, 1);
        }
        this.f22116T0.c(i10, i11, LinearLayoutManager.INVALID_OFFSET, null);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(String str) {
        if (N()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(Re.j.o(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.f22097G > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(Re.j.o(this, new StringBuilder(""))));
        }
    }

    public final void i0() {
        int i10 = this.f22157v + 1;
        this.f22157v = i10;
        if (i10 != 1 || this.f22159x) {
            return;
        }
        this.f22158w = false;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f22155s;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f22159x;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f13205d;
    }

    public final void j0(boolean z5) {
        if (this.f22157v < 1) {
            this.f22157v = 1;
        }
        if (!z5 && !this.f22159x) {
            this.f22158w = false;
        }
        if (this.f22157v == 1) {
            if (z5 && this.f22158w && !this.f22159x && this.n != null && this.m != null) {
                q();
            }
            if (!this.f22159x) {
                this.f22158w = false;
            }
        }
        this.f22157v--;
    }

    public final void k() {
        int h6 = this.f22134f.h();
        for (int i10 = 0; i10 < h6; i10++) {
            G0 K5 = K(this.f22134f.g(i10));
            if (!K5.shouldIgnore()) {
                K5.clearOldPosition();
            }
        }
        v0 v0Var = this.f22128c;
        ArrayList arrayList = v0Var.f22323a;
        ArrayList arrayList2 = v0Var.f22325c;
        int size = arrayList2.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((G0) arrayList2.get(i11)).clearOldPosition();
        }
        int size2 = arrayList.size();
        for (int i12 = 0; i12 < size2; i12++) {
            ((G0) arrayList.get(i12)).clearOldPosition();
        }
        ArrayList arrayList3 = v0Var.f22324b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i13 = 0; i13 < size3; i13++) {
                ((G0) v0Var.f22324b.get(i13)).clearOldPosition();
            }
        }
    }

    public final void k0(int i10) {
        getScrollingChildHelper().h(i10);
    }

    public final void l(int i10, int i11) {
        boolean z5;
        EdgeEffect edgeEffect = this.f22099I;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            z5 = false;
        } else {
            this.f22099I.onRelease();
            z5 = this.f22099I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f22101K;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f22101K.onRelease();
            z5 |= this.f22101K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f22100J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.f22100J.onRelease();
            z5 |= this.f22100J.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f22102L;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f22102L.onRelease();
            z5 |= this.f22102L.isFinished();
        }
        if (z5) {
            WeakHashMap weakHashMap = R1.W.f13115a;
            postInvalidateOnAnimation();
        }
    }

    public final void n() {
        if (!this.u || this.f22094D) {
            int i10 = N1.g.f10492a;
            Trace.beginSection("RV FullInvalidate");
            q();
            Trace.endSection();
            return;
        }
        S0.C0 c0 = this.f22132e;
        if (c0.q()) {
            int i11 = c0.f14636a;
            if ((i11 & 4) == 0 || (i11 & 11) != 0) {
                if (c0.q()) {
                    int i12 = N1.g.f10492a;
                    Trace.beginSection("RV FullInvalidate");
                    q();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i13 = N1.g.f10492a;
            Trace.beginSection("RV PartialInvalidate");
            i0();
            R();
            c0.u();
            if (!this.f22158w) {
                C1368i c1368i = this.f22134f;
                int e10 = c1368i.e();
                int i14 = 0;
                while (true) {
                    if (i14 < e10) {
                        G0 K5 = K(c1368i.d(i14));
                        if (K5 != null && !K5.shouldIgnore() && K5.isUpdated()) {
                            q();
                            break;
                        }
                        i14++;
                    } else {
                        c0.h();
                        break;
                    }
                }
            }
            j0(true);
            S(true);
            Trace.endSection();
        }
    }

    public final void o(int i10, int i11) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = R1.W.f13115a;
        setMeasuredDimension(AbstractC1381o0.chooseSize(i10, paddingRight, getMinimumWidth()), AbstractC1381o0.chooseSize(i11, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f22096F = r0
            r1 = 1
            r5.f22155s = r1
            boolean r2 = r5.u
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = r0
        L15:
            r5.u = r1
            androidx.recyclerview.widget.v0 r1 = r5.f22128c
            r1.d()
            androidx.recyclerview.widget.o0 r1 = r5.n
            if (r1 == 0) goto L23
            r1.dispatchAttachedToWindow(r5)
        L23:
            r5.f22129c1 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.f22087t1
            if (r0 == 0) goto L78
            java.lang.ThreadLocal r0 = androidx.recyclerview.widget.E.f21963e
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.E r1 = (androidx.recyclerview.widget.E) r1
            r5.f22117U0 = r1
            if (r1 != 0) goto L71
            androidx.recyclerview.widget.E r1 = new androidx.recyclerview.widget.E
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f21965a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f21968d = r2
            r5.f22117U0 = r1
            java.util.WeakHashMap r1 = R1.W.f13115a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L63
            if (r1 == 0) goto L63
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L63
            goto L65
        L63:
            r1 = 1114636288(0x42700000, float:60.0)
        L65:
            androidx.recyclerview.widget.E r2 = r5.f22117U0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f21967c = r3
            r0.set(r2)
        L71:
            androidx.recyclerview.widget.E r0 = r5.f22117U0
            java.util.ArrayList r0 = r0.f21965a
            r0.add(r5)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        E e10;
        super.onDetachedFromWindow();
        AbstractC1371j0 abstractC1371j0 = this.f22103M;
        if (abstractC1371j0 != null) {
            abstractC1371j0.e();
        }
        int i10 = 0;
        setScrollState(0);
        F0 f02 = this.f22116T0;
        f02.f21977g.removeCallbacks(f02);
        f02.f21973c.abortAnimation();
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null) {
            abstractC1381o0.stopSmoothScroller();
        }
        this.f22155s = false;
        AbstractC1381o0 abstractC1381o02 = this.n;
        v0 v0Var = this.f22128c;
        if (abstractC1381o02 != null) {
            abstractC1381o02.dispatchDetachedFromWindow(this, v0Var);
        }
        this.f22143j1.clear();
        removeCallbacks(this.f22145k1);
        this.f22136g.getClass();
        while (S0.f22163d.b() != null) {
        }
        ArrayList arrayList = v0Var.f22325c;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            jc.g.h(((G0) arrayList.get(i11)).itemView);
        }
        v0Var.e(v0Var.f22330h.m, false);
        while (i10 < getChildCount()) {
            int i12 = i10 + 1;
            View childAt = getChildAt(i10);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ArrayList arrayList2 = jc.g.B(childAt).f18151a;
            for (int O6 = CollectionsKt.O(arrayList2); -1 < O6; O6--) {
                ((W0) arrayList2.get(O6)).f15325a.d();
            }
            i10 = i12;
        }
        if (!f22087t1 || (e10 = this.f22117U0) == null) {
            return;
        }
        e10.f21965a.remove(this);
        this.f22117U0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f22152p;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC1373k0) arrayList.get(i10)).onDraw(canvas, this, this.f22120W0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        if (!this.f22159x) {
            this.f22154r = null;
            if (D(motionEvent)) {
                c0();
                setScrollState(0);
                return true;
            }
            AbstractC1381o0 abstractC1381o0 = this.n;
            if (abstractC1381o0 != null) {
                boolean canScrollHorizontally = abstractC1381o0.canScrollHorizontally();
                boolean canScrollVertically = this.n.canScrollVertically();
                if (this.f22107P == null) {
                    this.f22107P = VelocityTracker.obtain();
                }
                this.f22107P.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.f22160y) {
                        this.f22160y = false;
                    }
                    this.f22105O = motionEvent.getPointerId(0);
                    int x10 = (int) (motionEvent.getX() + 0.5f);
                    this.f22113S = x10;
                    this.f22109Q = x10;
                    int y6 = (int) (motionEvent.getY() + 0.5f);
                    this.f22115T = y6;
                    this.f22111R = y6;
                    EdgeEffect edgeEffect = this.f22099I;
                    if (edgeEffect == null || za.i.D(edgeEffect) == BitmapDescriptorFactory.HUE_RED || canScrollHorizontally(-1)) {
                        z5 = false;
                    } else {
                        za.i.f0(this.f22099I, BitmapDescriptorFactory.HUE_RED, 1.0f - (motionEvent.getY() / getHeight()));
                        z5 = true;
                    }
                    EdgeEffect edgeEffect2 = this.f22101K;
                    boolean z10 = z5;
                    if (edgeEffect2 != null) {
                        z10 = z5;
                        if (za.i.D(edgeEffect2) != BitmapDescriptorFactory.HUE_RED) {
                            z10 = z5;
                            if (!canScrollHorizontally(1)) {
                                za.i.f0(this.f22101K, BitmapDescriptorFactory.HUE_RED, motionEvent.getY() / getHeight());
                                z10 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect3 = this.f22100J;
                    boolean z11 = z10;
                    if (edgeEffect3 != null) {
                        z11 = z10;
                        if (za.i.D(edgeEffect3) != BitmapDescriptorFactory.HUE_RED) {
                            z11 = z10;
                            if (!canScrollVertically(-1)) {
                                za.i.f0(this.f22100J, BitmapDescriptorFactory.HUE_RED, motionEvent.getX() / getWidth());
                                z11 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect4 = this.f22102L;
                    boolean z12 = z11;
                    if (edgeEffect4 != null) {
                        z12 = z11;
                        if (za.i.D(edgeEffect4) != BitmapDescriptorFactory.HUE_RED) {
                            z12 = z11;
                            if (!canScrollVertically(1)) {
                                za.i.f0(this.f22102L, BitmapDescriptorFactory.HUE_RED, 1.0f - (motionEvent.getX() / getWidth()));
                                z12 = true;
                            }
                        }
                    }
                    if (z12 || this.f22104N == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        k0(1);
                    }
                    int[] iArr = this.f22139h1;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i10 = canScrollHorizontally;
                    if (canScrollVertically) {
                        i10 = (canScrollHorizontally ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i10, 0);
                } else if (actionMasked == 1) {
                    this.f22107P.clear();
                    k0(0);
                } else if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f22105O);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f22105O + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x11 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y10 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.f22104N != 1) {
                        int i11 = x11 - this.f22109Q;
                        int i12 = y10 - this.f22111R;
                        if (canScrollHorizontally == 0 || Math.abs(i11) <= this.f22118V) {
                            z6 = false;
                        } else {
                            this.f22113S = x11;
                            z6 = true;
                        }
                        if (canScrollVertically && Math.abs(i12) > this.f22118V) {
                            this.f22115T = y10;
                            z6 = true;
                        }
                        if (z6) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    c0();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f22105O = motionEvent.getPointerId(actionIndex);
                    int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f22113S = x12;
                    this.f22109Q = x12;
                    int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f22115T = y11;
                    this.f22111R = y11;
                } else if (actionMasked == 6) {
                    T(motionEvent);
                }
                if (this.f22104N == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        int i14 = N1.g.f10492a;
        Trace.beginSection("RV OnLayout");
        q();
        Trace.endSection();
        this.u = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 == null) {
            o(i10, i11);
            return;
        }
        boolean isAutoMeasureEnabled = abstractC1381o0.isAutoMeasureEnabled();
        v0 v0Var = this.f22128c;
        boolean z5 = false;
        C0 c0 = this.f22120W0;
        if (isAutoMeasureEnabled) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.n.onMeasure(v0Var, c0, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z5 = true;
            }
            this.f22147l1 = z5;
            if (z5 || this.m == null) {
                return;
            }
            if (c0.f21949d == 1) {
                r();
            }
            this.n.setMeasureSpecs(i10, i11);
            c0.f21954i = true;
            s();
            this.n.setMeasuredDimensionFromChildren(i10, i11);
            if (this.n.shouldMeasureTwice()) {
                this.n.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                c0.f21954i = true;
                s();
                this.n.setMeasuredDimensionFromChildren(i10, i11);
            }
            this.f22148m1 = getMeasuredWidth();
            this.f22149n1 = getMeasuredHeight();
            return;
        }
        if (this.f22156t) {
            this.n.onMeasure(v0Var, c0, i10, i11);
            return;
        }
        if (this.f22091A) {
            i0();
            R();
            V();
            S(true);
            if (c0.f21956k) {
                c0.f21952g = true;
            } else {
                this.f22132e.i();
                c0.f21952g = false;
            }
            this.f22091A = false;
            j0(false);
        } else if (c0.f21956k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC1361e0 abstractC1361e0 = this.m;
        if (abstractC1361e0 != null) {
            c0.f21950e = abstractC1361e0.getItemCount();
        } else {
            c0.f21950e = 0;
        }
        i0();
        this.n.onMeasure(v0Var, c0, i10, i11);
        j0(false);
        c0.f21952g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (N()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f22130d = savedState;
        super.onRestoreInstanceState(savedState.f21199a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f22130d;
        if (savedState2 != null) {
            savedState.f22162c = savedState2.f22162c;
            return savedState;
        }
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null) {
            savedState.f22162c = abstractC1381o0.onSaveInstanceState();
            return savedState;
        }
        savedState.f22162c = null;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        this.f22102L = null;
        this.f22100J = null;
        this.f22101K = null;
        this.f22099I = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x02b2, code lost:
    
        if (r5 == 0) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x03d2, code lost:
    
        if (r1 < r2) goto L200;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0296 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0116  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instructions count: 1098
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(View view) {
        G0 K5 = K(view);
        AbstractC1361e0 abstractC1361e0 = this.m;
        if (abstractC1361e0 != null && K5 != null) {
            abstractC1361e0.onViewDetachedFromWindow(K5);
        }
        ArrayList arrayList = this.f22093C;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                M m = (M) this.f22093C.get(size);
                m.k(view);
                G0 J10 = m.f22031r.J(view);
                if (J10 != null) {
                    G0 g02 = m.f22018c;
                    if (g02 == null || J10 != g02) {
                        m.f(J10, false);
                        if (m.f22016a.remove(J10.itemView)) {
                            m.m.clearView(m.f22031r, J10);
                        }
                    } else {
                        m.l(null, 0);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x034b, code lost:
    
        if (r21.f22134f.f22240c.contains(getFocusedChild()) == false) goto L228;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03c4  */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [int] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q() {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.q():void");
    }

    public final void r() {
        S0 s02;
        View C9;
        C0 c0 = this.f22120W0;
        c0.a(1);
        B(c0);
        c0.f21954i = false;
        i0();
        M0 m02 = this.f22136g;
        y.U u = (y.U) m02.f22039a;
        y.U u6 = (y.U) m02.f22039a;
        u.clear();
        C5276t c5276t = (C5276t) m02.f22040b;
        c5276t.a();
        R();
        V();
        G0 g02 = null;
        View focusedChild = (this.f22114S0 && hasFocus() && this.m != null) ? getFocusedChild() : null;
        if (focusedChild != null && (C9 = C(focusedChild)) != null) {
            g02 = J(C9);
        }
        if (g02 == null) {
            c0.m = -1L;
            c0.f21957l = -1;
            c0.n = -1;
        } else {
            c0.m = this.m.hasStableIds() ? g02.getItemId() : -1L;
            c0.f21957l = this.f22094D ? -1 : g02.isRemoved() ? g02.mOldPosition : g02.getAbsoluteAdapterPosition();
            View view = g02.itemView;
            int id2 = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    id2 = view.getId();
                }
            }
            c0.n = id2;
        }
        c0.f21953h = c0.f21955j && this.f22125a1;
        this.f22125a1 = false;
        this.f22123Z0 = false;
        c0.f21952g = c0.f21956k;
        c0.f21950e = this.m.getItemCount();
        E(this.f22133e1);
        if (c0.f21955j) {
            int e10 = this.f22134f.e();
            for (int i10 = 0; i10 < e10; i10++) {
                G0 K5 = K(this.f22134f.d(i10));
                if (!K5.shouldIgnore() && (!K5.isInvalid() || this.m.hasStableIds())) {
                    AbstractC1371j0 abstractC1371j0 = this.f22103M;
                    AbstractC1371j0.b(K5);
                    K5.getUnmodifiedPayloads();
                    abstractC1371j0.getClass();
                    Hi.g gVar = new Hi.g(4);
                    gVar.a(K5);
                    S0 s03 = (S0) u6.get(K5);
                    if (s03 == null) {
                        s03 = S0.a();
                        u6.put(K5, s03);
                    }
                    s03.f22165b = gVar;
                    s03.f22164a |= 4;
                    if (c0.f21953h && K5.isUpdated() && !K5.isRemoved() && !K5.shouldIgnore() && !K5.isInvalid()) {
                        c5276t.e(I(K5), K5);
                    }
                }
            }
        }
        if (c0.f21956k) {
            int h6 = this.f22134f.h();
            for (int i11 = 0; i11 < h6; i11++) {
                G0 K9 = K(this.f22134f.g(i11));
                if (!K9.shouldIgnore()) {
                    K9.saveOldPosition();
                }
            }
            boolean z5 = c0.f21951f;
            c0.f21951f = false;
            this.n.onLayoutChildren(this.f22128c, c0);
            c0.f21951f = z5;
            for (int i12 = 0; i12 < this.f22134f.e(); i12++) {
                G0 K10 = K(this.f22134f.d(i12));
                if (!K10.shouldIgnore() && ((s02 = (S0) u6.get(K10)) == null || (s02.f22164a & 4) == 0)) {
                    AbstractC1371j0.b(K10);
                    boolean hasAnyOfTheFlags = K10.hasAnyOfTheFlags(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
                    AbstractC1371j0 abstractC1371j02 = this.f22103M;
                    K10.getUnmodifiedPayloads();
                    abstractC1371j02.getClass();
                    Hi.g gVar2 = new Hi.g(4);
                    gVar2.a(K10);
                    if (hasAnyOfTheFlags) {
                        X(K10, gVar2);
                    } else {
                        S0 s04 = (S0) u6.get(K10);
                        if (s04 == null) {
                            s04 = S0.a();
                            u6.put(K10, s04);
                        }
                        s04.f22164a |= 2;
                        s04.f22165b = gVar2;
                    }
                }
            }
            k();
        } else {
            k();
        }
        S(true);
        j0(false);
        c0.f21949d = 2;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z5) {
        G0 K5 = K(view);
        if (K5 != null) {
            if (K5.isTmpDetached()) {
                K5.clearTmpDetachFlag();
            } else if (!K5.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb2.append(K5);
                throw new IllegalArgumentException(Re.j.o(this, sb2));
            }
        }
        view.clearAnimation();
        p(view);
        super.removeDetachedView(view, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (!this.n.onRequestChildFocus(this, this.f22120W0, view, view2) && view2 != null) {
            b0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        return this.n.requestChildRectangleOnScreen(this, view, rect, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z5) {
        ArrayList arrayList = this.f22153q;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((InterfaceC1386r0) arrayList.get(i10)).a(z5);
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f22157v != 0 || this.f22159x) {
            this.f22158w = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        i0();
        R();
        C0 c0 = this.f22120W0;
        c0.a(6);
        this.f22132e.i();
        c0.f21950e = this.m.getItemCount();
        c0.f21948c = 0;
        if (this.f22130d != null && this.m.canRestoreState()) {
            Parcelable parcelable = this.f22130d.f22162c;
            if (parcelable != null) {
                this.n.onRestoreInstanceState(parcelable);
            }
            this.f22130d = null;
        }
        c0.f21952g = false;
        this.n.onLayoutChildren(this.f22128c, c0);
        c0.f21951f = false;
        c0.f21955j = c0.f21955j && this.f22103M != null;
        c0.f21949d = 4;
        S(true);
        j0(false);
    }

    @Override // android.view.View
    public final void scrollBy(int i10, int i11) {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f22159x) {
            return;
        }
        boolean canScrollHorizontally = abstractC1381o0.canScrollHorizontally();
        boolean canScrollVertically = this.n.canScrollVertically();
        if (canScrollHorizontally || canScrollVertically) {
            if (!canScrollHorizontally) {
                i10 = 0;
            }
            if (!canScrollVertically) {
                i11 = 0;
            }
            d0(i10, i11, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!N()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f22161z |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(I0 i02) {
        this.f22131d1 = i02;
        R1.W.l(this, i02);
    }

    public void setAdapter(AbstractC1361e0 abstractC1361e0) {
        setLayoutFrozen(false);
        AbstractC1361e0 abstractC1361e02 = this.m;
        x0 x0Var = this.f22126b;
        if (abstractC1361e02 != null) {
            abstractC1361e02.unregisterAdapterDataObserver(x0Var);
            this.m.onDetachedFromRecyclerView(this);
        }
        AbstractC1371j0 abstractC1371j0 = this.f22103M;
        if (abstractC1371j0 != null) {
            abstractC1371j0.e();
        }
        AbstractC1381o0 abstractC1381o0 = this.n;
        v0 v0Var = this.f22128c;
        if (abstractC1381o0 != null) {
            abstractC1381o0.removeAndRecycleAllViews(v0Var);
            this.n.removeAndRecycleScrapInt(v0Var);
        }
        v0Var.f22323a.clear();
        v0Var.f();
        S0.C0 c0 = this.f22132e;
        c0.v((ArrayList) c0.f14638c);
        c0.v((ArrayList) c0.f14639d);
        c0.f14636a = 0;
        AbstractC1361e0 abstractC1361e03 = this.m;
        this.m = abstractC1361e0;
        if (abstractC1361e0 != null) {
            abstractC1361e0.registerAdapterDataObserver(x0Var);
            abstractC1361e0.onAttachedToRecyclerView(this);
        }
        AbstractC1381o0 abstractC1381o02 = this.n;
        if (abstractC1381o02 != null) {
            abstractC1381o02.onAdapterChanged(abstractC1361e03, this.m);
        }
        AbstractC1361e0 abstractC1361e04 = this.m;
        v0Var.f22323a.clear();
        v0Var.f();
        v0Var.e(abstractC1361e03, true);
        u0 c2 = v0Var.c();
        if (abstractC1361e03 != null) {
            c2.f22317b--;
        }
        if (c2.f22317b == 0) {
            SparseArray sparseArray = c2.f22316a;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                t0 t0Var = (t0) sparseArray.valueAt(i10);
                Iterator it = t0Var.f22309a.iterator();
                while (it.hasNext()) {
                    jc.g.h(((G0) it.next()).itemView);
                }
                t0Var.f22309a.clear();
            }
        }
        if (abstractC1361e04 != null) {
            c2.f22317b++;
        }
        v0Var.d();
        this.f22120W0.f21951f = true;
        W(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC1367h0 interfaceC1367h0) {
        if (interfaceC1367h0 == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(interfaceC1367h0 != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z5) {
        if (z5 != this.f22138h) {
            this.f22102L = null;
            this.f22100J = null;
            this.f22101K = null;
            this.f22099I = null;
        }
        this.f22138h = z5;
        super.setClipToPadding(z5);
        if (this.u) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(AbstractC1369i0 abstractC1369i0) {
        abstractC1369i0.getClass();
        this.f22098H = abstractC1369i0;
        this.f22102L = null;
        this.f22100J = null;
        this.f22101K = null;
        this.f22099I = null;
    }

    public void setHasFixedSize(boolean z5) {
        this.f22156t = z5;
    }

    public void setItemAnimator(AbstractC1371j0 abstractC1371j0) {
        AbstractC1371j0 abstractC1371j02 = this.f22103M;
        if (abstractC1371j02 != null) {
            abstractC1371j02.e();
            this.f22103M.f22244a = null;
        }
        this.f22103M = abstractC1371j0;
        if (abstractC1371j0 != null) {
            abstractC1371j0.f22244a = this.f22127b1;
        }
    }

    public void setItemViewCacheSize(int i10) {
        v0 v0Var = this.f22128c;
        v0Var.f22327e = i10;
        v0Var.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z5) {
        suppressLayout(z5);
    }

    public void setLayoutManager(AbstractC1381o0 abstractC1381o0) {
        if (abstractC1381o0 == this.n) {
            return;
        }
        setScrollState(0);
        F0 f02 = this.f22116T0;
        f02.f21977g.removeCallbacks(f02);
        f02.f21973c.abortAnimation();
        AbstractC1381o0 abstractC1381o02 = this.n;
        if (abstractC1381o02 != null) {
            abstractC1381o02.stopSmoothScroller();
        }
        AbstractC1381o0 abstractC1381o03 = this.n;
        v0 v0Var = this.f22128c;
        if (abstractC1381o03 != null) {
            AbstractC1371j0 abstractC1371j0 = this.f22103M;
            if (abstractC1371j0 != null) {
                abstractC1371j0.e();
            }
            this.n.removeAndRecycleAllViews(v0Var);
            this.n.removeAndRecycleScrapInt(v0Var);
            v0Var.f22323a.clear();
            v0Var.f();
            if (this.f22155s) {
                this.n.dispatchDetachedFromWindow(this, v0Var);
            }
            this.n.setRecyclerView(null);
            this.n = null;
        } else {
            v0Var.f22323a.clear();
            v0Var.f();
        }
        C1368i c1368i = this.f22134f;
        RecyclerView recyclerView = c1368i.f22238a.f22220a;
        c1368i.f22239b.O();
        ArrayList arrayList = c1368i.f22240c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            G0 K5 = K((View) arrayList.get(size));
            if (K5 != null) {
                K5.onLeftHiddenState(recyclerView);
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            recyclerView.p(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.n = abstractC1381o0;
        if (abstractC1381o0 != null) {
            if (abstractC1381o0.mRecyclerView != null) {
                StringBuilder sb2 = new StringBuilder("LayoutManager ");
                sb2.append(abstractC1381o0);
                sb2.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(Re.j.o(abstractC1381o0.mRecyclerView, sb2));
            }
            abstractC1381o0.setRecyclerView(this);
            if (this.f22155s) {
                this.n.dispatchAttachedToWindow(this);
            }
        }
        v0Var.m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z5) {
        C0775t scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f13205d) {
            ViewGroup viewGroup = scrollingChildHelper.f13204c;
            WeakHashMap weakHashMap = R1.W.f13115a;
            viewGroup.stopNestedScroll();
        }
        scrollingChildHelper.f13205d = z5;
    }

    public void setOnFlingListener(AbstractC1385q0 abstractC1385q0) {
        this.f22119W = abstractC1385q0;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC1388s0 abstractC1388s0) {
        this.f22121X0 = abstractC1388s0;
    }

    public void setPreserveFocusAfterLayout(boolean z5) {
        this.f22114S0 = z5;
    }

    public void setRecycledViewPool(u0 u0Var) {
        v0 v0Var = this.f22128c;
        RecyclerView recyclerView = v0Var.f22330h;
        v0Var.e(recyclerView.m, false);
        if (v0Var.f22329g != null) {
            r2.f22317b--;
        }
        v0Var.f22329g = u0Var;
        if (u0Var != null && recyclerView.getAdapter() != null) {
            v0Var.f22329g.f22317b++;
        }
        v0Var.d();
    }

    @Deprecated
    public void setRecyclerListener(w0 w0Var) {
    }

    public void setScrollState(int i10) {
        if (i10 == this.f22104N) {
            return;
        }
        this.f22104N = i10;
        if (i10 != 2) {
            F0 f02 = this.f22116T0;
            f02.f21977g.removeCallbacks(f02);
            f02.f21973c.abortAnimation();
            AbstractC1381o0 abstractC1381o0 = this.n;
            if (abstractC1381o0 != null) {
                abstractC1381o0.stopSmoothScroller();
            }
        }
        AbstractC1381o0 abstractC1381o02 = this.n;
        if (abstractC1381o02 != null) {
            abstractC1381o02.onScrollStateChanged(i10);
        }
        AbstractC1388s0 abstractC1388s0 = this.f22121X0;
        if (abstractC1388s0 != null) {
            abstractC1388s0.onScrollStateChanged(this, i10);
        }
        ArrayList arrayList = this.f22122Y0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC1388s0) this.f22122Y0.get(size)).onScrollStateChanged(this, i10);
            }
        }
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 == 1) {
                this.f22118V = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
        }
        this.f22118V = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(E0 e02) {
        this.f22128c.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().g(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z5) {
        if (z5 != this.f22159x) {
            i("Do not suppressLayout in layout or scroll");
            if (!z5) {
                this.f22159x = false;
                if (this.f22158w && this.n != null && this.m != null) {
                    requestLayout();
                }
                this.f22158w = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0));
            this.f22159x = true;
            this.f22160y = true;
            setScrollState(0);
            F0 f02 = this.f22116T0;
            f02.f21977g.removeCallbacks(f02);
            f02.f21973c.abortAnimation();
            AbstractC1381o0 abstractC1381o0 = this.n;
            if (abstractC1381o0 != null) {
                abstractC1381o0.stopSmoothScroller();
            }
        }
    }

    public final boolean t(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().c(i10, i11, iArr, iArr2, i12);
    }

    public final void u(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().d(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public final void v(int i10, int i11) {
        this.f22097G++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        AbstractC1388s0 abstractC1388s0 = this.f22121X0;
        if (abstractC1388s0 != null) {
            abstractC1388s0.onScrolled(this, i10, i11);
        }
        ArrayList arrayList = this.f22122Y0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC1388s0) this.f22122Y0.get(size)).onScrolled(this, i10, i11);
            }
        }
        this.f22097G--;
    }

    public final void w() {
        if (this.f22102L != null) {
            return;
        }
        ((D0) this.f22098H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f22102L = edgeEffect;
        if (this.f22138h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void x() {
        if (this.f22099I != null) {
            return;
        }
        ((D0) this.f22098H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f22099I = edgeEffect;
        if (this.f22138h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void y() {
        if (this.f22101K != null) {
            return;
        }
        ((D0) this.f22098H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f22101K = edgeEffect;
        if (this.f22138h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void z() {
        if (this.f22100J != null) {
            return;
        }
        ((D0) this.f22098H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f22100J = edgeEffect;
        if (this.f22138h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        char c2;
        boolean z5;
        char c4;
        int i11;
        TypedArray typedArray;
        int i12;
        Constructor constructor;
        this.f22126b = new x0(this);
        this.f22128c = new v0(this);
        this.f22136g = new M0(3);
        this.f22140i = new RunnableC1355b0(this, 0);
        this.f22142j = new Rect();
        this.f22144k = new Rect();
        this.f22146l = new RectF();
        this.f22150o = new ArrayList();
        this.f22152p = new ArrayList();
        this.f22153q = new ArrayList();
        this.f22157v = 0;
        this.f22094D = false;
        this.f22095E = false;
        this.f22096F = 0;
        this.f22097G = 0;
        this.f22098H = f22090w1;
        C1382p c1382p = new C1382p();
        Object[] objArr = null;
        c1382p.f22244a = null;
        c1382p.f22245b = new ArrayList();
        c1382p.f22246c = 120L;
        c1382p.f22247d = 120L;
        c1382p.f22248e = 250L;
        c1382p.f22249f = 250L;
        int i13 = 1;
        c1382p.f22284g = true;
        c1382p.f22285h = new ArrayList();
        c1382p.f22286i = new ArrayList();
        c1382p.f22287j = new ArrayList();
        c1382p.f22288k = new ArrayList();
        c1382p.f22289l = new ArrayList();
        c1382p.m = new ArrayList();
        c1382p.n = new ArrayList();
        c1382p.f22290o = new ArrayList();
        c1382p.f22291p = new ArrayList();
        c1382p.f22292q = new ArrayList();
        c1382p.f22293r = new ArrayList();
        this.f22103M = c1382p;
        this.f22104N = 0;
        this.f22105O = -1;
        this.f22110Q0 = Float.MIN_VALUE;
        this.f22112R0 = Float.MIN_VALUE;
        this.f22114S0 = true;
        this.f22116T0 = new F0(this);
        this.V0 = f22087t1 ? new C() : null;
        C0 c0 = new C0();
        c0.f21946a = -1;
        c0.f21947b = 0;
        c0.f21948c = 0;
        c0.f21949d = 1;
        c0.f21950e = 0;
        c0.f21951f = false;
        c0.f21952g = false;
        c0.f21953h = false;
        c0.f21954i = false;
        c0.f21955j = false;
        c0.f21956k = false;
        this.f22120W0 = c0;
        this.f22123Z0 = false;
        this.f22125a1 = false;
        C1357c0 c1357c0 = new C1357c0(this);
        this.f22127b1 = c1357c0;
        this.f22129c1 = false;
        this.f22133e1 = new int[2];
        this.f22137g1 = new int[2];
        this.f22139h1 = new int[2];
        this.f22141i1 = new int[2];
        this.f22143j1 = new ArrayList();
        this.f22145k1 = new RunnableC1355b0(this, i13);
        this.f22148m1 = 0;
        this.f22149n1 = 0;
        this.f22151o1 = new C1357c0(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f22118V = viewConfiguration.getScaledTouchSlop();
        this.f22110Q0 = viewConfiguration.getScaledHorizontalScrollFactor();
        this.f22112R0 = viewConfiguration.getScaledVerticalScrollFactor();
        this.f22106O0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f22108P0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f22124a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f22103M.f22244a = c1357c0;
        C1357c0 c1357c02 = new C1357c0(this);
        S0.C0 c02 = new S0.C0();
        c02.f14637b = new Q1.e(30);
        c02.f14638c = new ArrayList();
        c02.f14639d = new ArrayList();
        c02.f14636a = 0;
        c02.f14640e = c1357c02;
        c02.f14641f = new C1354b(c02);
        this.f22132e = c02;
        this.f22134f = new C1368i(new C1357c0(this));
        WeakHashMap weakHashMap = R1.W.f13115a;
        if (R1.P.a(this) == 0) {
            R1.P.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f22092B = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new I0(this));
        int[] iArr = AbstractC3353a.f45206a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        R1.W.k(this, context, iArr, attributeSet, obtainStyledAttributes, i10);
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f22138h = obtainStyledAttributes.getBoolean(1, true);
        if (obtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes.getDrawable(6);
            Drawable drawable = obtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = obtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException(Re.j.o(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
            }
            Resources resources = getContext().getResources();
            c2 = 3;
            c4 = 2;
            typedArray = obtainStyledAttributes;
            z5 = 1;
            i12 = 4;
            i11 = i10;
            new B(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.talabat.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.talabat.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.talabat.R.dimen.fastscroll_margin));
        } else {
            c2 = 3;
            z5 = 1;
            c4 = 2;
            i11 = i10;
            typedArray = obtainStyledAttributes;
            i12 = 4;
        }
        typedArray.recycle();
        if (string != null) {
            String trim = string.trim();
            if (!trim.isEmpty()) {
                if (trim.charAt(0) == '.') {
                    trim = context.getPackageName() + trim;
                } else if (!trim.contains(".")) {
                    trim = RecyclerView.class.getPackage().getName() + '.' + trim;
                }
                String str = trim;
                try {
                    Class asSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC1381o0.class);
                    try {
                        constructor = asSubclass.getConstructor(f22088u1);
                        Object[] objArr2 = new Object[i12];
                        objArr2[0] = context;
                        objArr2[z5] = attributeSet;
                        objArr2[c4] = Integer.valueOf(i11);
                        objArr2[c2] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e10) {
                        try {
                            constructor = asSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e11) {
                            e11.initCause(e10);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e11);
                        }
                    }
                    constructor.setAccessible(z5);
                    setLayoutManager((AbstractC1381o0) constructor.newInstance(objArr));
                } catch (ClassCastException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e12);
                } catch (ClassNotFoundException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e13);
                } catch (IllegalAccessException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e14);
                } catch (InstantiationException e15) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e15);
                } catch (InvocationTargetException e16) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e16);
                }
            }
        }
        int[] iArr2 = p1;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i11, 0);
        R1.W.k(this, context, iArr2, attributeSet, obtainStyledAttributes2, i11);
        boolean z6 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z6);
        setTag(com.talabat.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC1381o0 abstractC1381o0 = this.n;
        if (abstractC1381o0 != null) {
            return abstractC1381o0.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException(Re.j.o(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }
}
