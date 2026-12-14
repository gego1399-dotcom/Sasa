package t1;

import A.C0043l;
import M0.D;
import M0.E;
import M0.G;
import M0.L;
import Q0.j0;
import R1.C0778w;
import R1.E0;
import R1.H0;
import R1.InterfaceC0777v;
import R1.InterfaceC0779x;
import R1.N;
import R1.W;
import R1.m0;
import S0.AbstractC0882q;
import S0.u0;
import S0.v0;
import S0.w0;
import T0.AbstractC0939y0;
import T0.RunnableC0934w;
import T0.o1;
import a1.AbstractC1115o;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.node.LayoutNode;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.room.I;
import com.talabat.R;
import dl.J;
import h0.InterfaceC3490j;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import nk.C4449i;
import q1.AbstractC4635g;
import q1.InterfaceC4633e;
import q1.z;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class h extends ViewGroup implements InterfaceC0777v, InterfaceC3490j, v0, InterfaceC0779x {

    /* renamed from: z, reason: collision with root package name */
    public static final C4842b f55033z = C4842b.f55014d;

    /* renamed from: a, reason: collision with root package name */
    public final L0.d f55034a;

    /* renamed from: b, reason: collision with root package name */
    public final View f55035b;

    /* renamed from: c, reason: collision with root package name */
    public final u0 f55036c;

    /* renamed from: d, reason: collision with root package name */
    public Function0 f55037d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f55038e;

    /* renamed from: f, reason: collision with root package name */
    public Function0 f55039f;

    /* renamed from: g, reason: collision with root package name */
    public Function0 f55040g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC4837r f55041h;

    /* renamed from: i, reason: collision with root package name */
    public Function1 f55042i;

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC4633e f55043j;

    /* renamed from: k, reason: collision with root package name */
    public Function1 f55044k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC1349x f55045l;
    public m4.f m;
    public final int[] n;

    /* renamed from: o, reason: collision with root package name */
    public long f55046o;

    /* renamed from: p, reason: collision with root package name */
    public H0 f55047p;

    /* renamed from: q, reason: collision with root package name */
    public final g f55048q;

    /* renamed from: r, reason: collision with root package name */
    public final g f55049r;

    /* renamed from: s, reason: collision with root package name */
    public Function1 f55050s;

    /* renamed from: t, reason: collision with root package name */
    public final int[] f55051t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public int f55052v;

    /* renamed from: w, reason: collision with root package name */
    public final C0778w f55053w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f55054x;

    /* renamed from: y, reason: collision with root package name */
    public final LayoutNode f55055y;

    public h(Context context, androidx.compose.runtime.a aVar, int i10, L0.d dVar, View view, u0 u0Var) {
        super(context);
        this.f55034a = dVar;
        this.f55035b = view;
        this.f55036c = u0Var;
        LinkedHashMap linkedHashMap = o1.f15432a;
        setTag(R.id.androidx_compose_ui_view_composition_context, aVar);
        int i11 = 0;
        setSaveFromParentEnabled(false);
        addView(view);
        q qVar = (q) this;
        C4841a c4841a = new C4841a(qVar, i11);
        WeakHashMap weakHashMap = W.f13115a;
        m0.a(this, c4841a);
        N.c(this, this);
        this.f55037d = f.f55029f;
        this.f55039f = f.f55028e;
        this.f55040g = f.f55027d;
        C4834o c4834o = C4834o.f54997a;
        this.f55041h = c4834o;
        this.f55043j = AbstractC4635g.a();
        int i12 = 2;
        this.n = new int[2];
        this.f55046o = 0L;
        this.f55048q = new g(qVar, 1);
        this.f55049r = new g(qVar, i11);
        this.f55051t = new int[2];
        this.u = LinearLayoutManager.INVALID_OFFSET;
        this.f55052v = LinearLayoutManager.INVALID_OFFSET;
        this.f55053w = new C0778w();
        LayoutNode layoutNode = new LayoutNode(3);
        layoutNode.n = qVar;
        InterfaceC4837r a2 = AbstractC1115o.a(androidx.compose.ui.input.nestedscroll.a.a(c4834o, j.f55056a, dVar), true, C4842b.f55016f);
        D d7 = new D();
        d7.f9938a = new E(qVar, 0);
        G g8 = new G();
        G g9 = d7.f9939b;
        if (g9 != null) {
            g9.f9946b = null;
        }
        d7.f9939b = g8;
        g8.f9946b = d7;
        setOnRequestDisallowInterceptTouchEvent$ui_release(g8);
        InterfaceC4837r d8 = androidx.compose.ui.layout.a.d(androidx.compose.ui.draw.a.a(a2.d(d7), new C0043l(qVar, layoutNode, qVar, 9)), new c(qVar, layoutNode, i12));
        layoutNode.i0(this.f55041h.d(d8));
        this.f55042i = new io.sentry.android.replay.capture.f(7, layoutNode, d8);
        layoutNode.e0(this.f55043j);
        this.f55044k = new C4449i(5, layoutNode);
        layoutNode.f20945L = new c(qVar, layoutNode, i11);
        layoutNode.f20946M = new E(qVar, 1);
        layoutNode.h0(new d(qVar, layoutNode));
        this.f55055y = layoutNode;
    }

    public static final int d(q qVar, int i10, int i11, int i12) {
        return (i12 >= 0 || i10 == i11) ? View.MeasureSpec.makeMeasureSpec(I.U(i12, i10, i11), 1073741824) : (i12 != -2 || i11 == Integer.MAX_VALUE) ? (i12 != -1 || i11 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i11, 1073741824) : View.MeasureSpec.makeMeasureSpec(i11, LinearLayoutManager.INVALID_OFFSET);
    }

    public static I1.b e(I1.b bVar, int i10, int i11, int i12, int i13) {
        int i14 = bVar.f6917a - i10;
        if (i14 < 0) {
            i14 = 0;
        }
        int i15 = bVar.f6918b - i11;
        if (i15 < 0) {
            i15 = 0;
        }
        int i16 = bVar.f6919c - i12;
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = bVar.f6920d - i13;
        return I1.b.c(i14, i15, i16, i17 >= 0 ? i17 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final w0 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            P0.a.b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.f55036c.getSnapshotObserver();
    }

    @Override // R1.InterfaceC0779x
    public final H0 C(H0 h02, View view) {
        this.f55047p = new H0(h02);
        return f(h02);
    }

    @Override // S0.v0
    public final boolean P() {
        return isAttachedToWindow();
    }

    @Override // h0.InterfaceC3490j
    public final void a() {
        this.f55039f.invoke();
        removeAllViewsInLayout();
    }

    @Override // h0.InterfaceC3490j
    public final void b() {
        this.f55040g.invoke();
    }

    public final H0 f(H0 h02) {
        E0 e02 = h02.f13098a;
        I1.b i10 = e02.i(-1);
        I1.b bVar = I1.b.f6916e;
        if (!i10.equals(bVar) || !e02.j(-9).equals(bVar) || e02.h() != null) {
            androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) this.f55055y.f20938E.f14817d;
            if (aVar.f21001R.n) {
                long g8 = q1.o.g(aVar.O(0L));
                int i11 = (int) (g8 >> 32);
                if (i11 < 0) {
                    i11 = 0;
                }
                int i12 = (int) (g8 & 4294967295L);
                if (i12 < 0) {
                    i12 = 0;
                }
                long g9 = j0.h(aVar).g();
                int i13 = (int) (g9 >> 32);
                int i14 = (int) (g9 & 4294967295L);
                long j10 = aVar.f12599c;
                long g10 = q1.o.g(aVar.O((Float.floatToRawIntBits((int) (j10 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j10 & 4294967295L)) & 4294967295L)));
                int i15 = i13 - ((int) (g10 >> 32));
                if (i15 < 0) {
                    i15 = 0;
                }
                int i16 = i14 - ((int) (4294967295L & g10));
                int i17 = i16 >= 0 ? i16 : 0;
                if (i11 != 0 || i12 != 0 || i15 != 0 || i17 != 0) {
                    return h02.f13098a.r(i11, i12, i15, i17);
                }
            }
        }
        return h02;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.f55051t;
        getLocationInWindow(iArr);
        int i10 = iArr[0];
        region.op(i10, iArr[1], getWidth() + i10, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final InterfaceC4633e getDensity() {
        return this.f55043j;
    }

    public final View getInteropView() {
        return this.f55035b;
    }

    public final LayoutNode getLayoutNode() {
        return this.f55055y;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.f55035b.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final InterfaceC1349x getLifecycleOwner() {
        return this.f55045l;
    }

    public final InterfaceC4837r getModifier() {
        return this.f55041h;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0778w c0778w = this.f55053w;
        return c0778w.f13212b | c0778w.f13211a;
    }

    public final Function1<InterfaceC4633e, Unit> getOnDensityChanged$ui_release() {
        return this.f55044k;
    }

    public final Function1<InterfaceC4837r, Unit> getOnModifierChanged$ui_release() {
        return this.f55042i;
    }

    public final Function1<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.f55050s;
    }

    public final Function0<Unit> getRelease() {
        return this.f55040g;
    }

    public final Function0<Unit> getReset() {
        return this.f55039f;
    }

    public final m4.f getSavedStateRegistryOwner() {
        return this.m;
    }

    public final Function0<Unit> getUpdate() {
        return this.f55037d;
    }

    public final View getView() {
        return this.f55035b;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.f55054x) {
            this.f55055y.D();
            return null;
        }
        this.f55035b.postOnAnimation(new RunnableC0934w(3, this.f55049r));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f55035b.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f55048q.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.f55054x) {
            this.f55055y.D();
        } else {
            this.f55035b.postOnAnimation(new RunnableC0934w(3, this.f55049r));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().f14889a.b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        this.f55035b.layout(0, 0, i12 - i10, i13 - i11);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        View view = this.f55035b;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i10, i11);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.u = i10;
        this.f55052v = i11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f6, float f10, boolean z5) {
        if (!this.f55035b.isNestedScrollingEnabled()) {
            return false;
        }
        J.x(this.f55034a.c(), null, null, new e(z5, this, z.a(f6 * (-1.0f), f10 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f6, float f10) {
        if (!this.f55035b.isNestedScrollingEnabled()) {
            return false;
        }
        J.x(this.f55034a.c(), null, null, new L(this, z.a(f6 * (-1.0f), f10 * (-1.0f)), null, 2), 3);
        return false;
    }

    @Override // R1.InterfaceC0776u
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (this.f55035b.isNestedScrollingEnabled()) {
            float f6 = i10;
            float f10 = -1;
            long floatToRawIntBits = (Float.floatToRawIntBits(f6 * f10) << 32) | (Float.floatToRawIntBits(i11 * f10) & 4294967295L);
            int i13 = i12 == 0 ? 1 : 2;
            L0.g gVar = this.f55034a.f9520a;
            L0.g gVar2 = null;
            if (gVar != null && gVar.n) {
                gVar2 = (L0.g) AbstractC0882q.f(gVar);
            }
            long t9 = gVar2 != null ? gVar2.t(i13, floatToRawIntBits) : 0L;
            iArr[0] = AbstractC0939y0.e(Float.intBitsToFloat((int) (t9 >> 32)));
            iArr[1] = AbstractC0939y0.e(Float.intBitsToFloat((int) (t9 & 4294967295L)));
        }
    }

    @Override // R1.InterfaceC0776u
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        if (this.f55035b.isNestedScrollingEnabled()) {
            float f6 = -1;
            long floatToRawIntBits = (Float.floatToRawIntBits(i10 * f6) << 32) | (Float.floatToRawIntBits(i11 * f6) & 4294967295L);
            long floatToRawIntBits2 = (Float.floatToRawIntBits(i12 * f6) << 32) | (Float.floatToRawIntBits(i13 * f6) & 4294967295L);
            int i15 = i14 == 0 ? 1 : 2;
            L0.g gVar = this.f55034a.f9520a;
            L0.g gVar2 = null;
            if (gVar != null && gVar.n) {
                gVar2 = (L0.g) AbstractC0882q.f(gVar);
            }
            if (gVar2 != null) {
                gVar2.E(i15, floatToRawIntBits, floatToRawIntBits2);
            }
        }
    }

    @Override // R1.InterfaceC0776u
    public final void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        C0778w c0778w = this.f55053w;
        if (i11 == 1) {
            c0778w.f13212b = i10;
        } else {
            c0778w.f13211a = i10;
        }
    }

    @Override // R1.InterfaceC0776u
    public final boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        return ((i10 & 2) == 0 && (i10 & 1) == 0) ? false : true;
    }

    @Override // R1.InterfaceC0776u
    public final void onStopNestedScroll(View view, int i10) {
        C0778w c0778w = this.f55053w;
        if (i10 == 1) {
            c0778w.f13212b = 0;
        } else {
            c0778w.f13211a = 0;
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z5) {
        Function1 function1 = this.f55050s;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z5));
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    public final void setDensity(InterfaceC4633e interfaceC4633e) {
        if (interfaceC4633e != this.f55043j) {
            this.f55043j = interfaceC4633e;
            Function1 function1 = this.f55044k;
            if (function1 != null) {
                function1.invoke(interfaceC4633e);
            }
        }
    }

    public final void setLifecycleOwner(InterfaceC1349x interfaceC1349x) {
        if (interfaceC1349x != this.f55045l) {
            this.f55045l = interfaceC1349x;
            Z.f(this, interfaceC1349x);
        }
    }

    public final void setModifier(InterfaceC4837r interfaceC4837r) {
        if (interfaceC4837r != this.f55041h) {
            this.f55041h = interfaceC4837r;
            Function1 function1 = this.f55042i;
            if (function1 != null) {
                function1.invoke(interfaceC4837r);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(Function1<? super InterfaceC4633e, Unit> function1) {
        this.f55044k = function1;
    }

    public final void setOnModifierChanged$ui_release(Function1<? super InterfaceC4837r, Unit> function1) {
        this.f55042i = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(Function1<? super Boolean, Unit> function1) {
        this.f55050s = function1;
    }

    public final void setRelease(Function0<Unit> function0) {
        this.f55040g = function0;
    }

    public final void setReset(Function0<Unit> function0) {
        this.f55039f = function0;
    }

    public final void setSavedStateRegistryOwner(m4.f fVar) {
        if (fVar != this.m) {
            this.m = fVar;
            A2.k.V(this, fVar);
        }
    }

    public final void setUpdate(Function0<Unit> function0) {
        this.f55037d = function0;
        this.f55038e = true;
        this.f55048q.invoke();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // R1.InterfaceC0777v
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.f55035b.isNestedScrollingEnabled()) {
            float f6 = i10;
            float f10 = -1;
            long floatToRawIntBits = (Float.floatToRawIntBits(f6 * f10) << 32) | (Float.floatToRawIntBits(i11 * f10) & 4294967295L);
            long floatToRawIntBits2 = (Float.floatToRawIntBits(i12 * f10) << 32) | (Float.floatToRawIntBits(i13 * f10) & 4294967295L);
            int i15 = i14 == 0 ? 1 : 2;
            L0.g gVar = this.f55034a.f9520a;
            L0.g gVar2 = null;
            if (gVar != null && gVar.n) {
                gVar2 = (L0.g) AbstractC0882q.f(gVar);
            }
            L0.g gVar3 = gVar2;
            long E10 = gVar3 != null ? gVar3.E(i15, floatToRawIntBits, floatToRawIntBits2) : 0L;
            iArr[0] = AbstractC0939y0.e(Float.intBitsToFloat((int) (E10 >> 32)));
            iArr[1] = AbstractC0939y0.e(Float.intBitsToFloat((int) (E10 & 4294967295L)));
        }
    }
}
