package u1;

import A.C0041j;
import D4.AbstractC0258f;
import Q0.InterfaceC0716w;
import T0.AbstractC0891a;
import Uj.o0;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.card.MaterialCardView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import e0.C3130o0;
import h0.AbstractC3510v;
import h0.C3497m0;
import h0.C3507s;
import h0.F;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mi.C4321x0;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class r extends AbstractC0891a {

    /* renamed from: B, reason: collision with root package name */
    public static final C4896b f55354B = C4896b.f55309i;

    /* renamed from: A, reason: collision with root package name */
    public final int[] f55355A;

    /* renamed from: i, reason: collision with root package name */
    public Function0 f55356i;

    /* renamed from: j, reason: collision with root package name */
    public v f55357j;

    /* renamed from: k, reason: collision with root package name */
    public String f55358k;

    /* renamed from: l, reason: collision with root package name */
    public final View f55359l;
    public final t m;
    public final WindowManager n;

    /* renamed from: o, reason: collision with root package name */
    public final WindowManager.LayoutParams f55360o;

    /* renamed from: p, reason: collision with root package name */
    public u f55361p;

    /* renamed from: q, reason: collision with root package name */
    public q1.t f55362q;

    /* renamed from: r, reason: collision with root package name */
    public final InterfaceC3475b0 f55363r;

    /* renamed from: s, reason: collision with root package name */
    public final InterfaceC3475b0 f55364s;

    /* renamed from: t, reason: collision with root package name */
    public q1.p f55365t;
    public final F u;

    /* renamed from: v, reason: collision with root package name */
    public final Rect f55366v;

    /* renamed from: w, reason: collision with root package name */
    public final r0.t f55367w;

    /* renamed from: x, reason: collision with root package name */
    public C3130o0 f55368x;

    /* renamed from: y, reason: collision with root package name */
    public final InterfaceC3475b0 f55369y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f55370z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Function0 function0, v vVar, String str, View view, InterfaceC4633e interfaceC4633e, u uVar, UUID uuid) {
        super(view.getContext());
        t sVar = Build.VERSION.SDK_INT >= 29 ? new s() : new t();
        this.f55356i = function0;
        this.f55357j = vVar;
        this.f55358k = str;
        this.f55359l = view;
        this.m = sVar;
        Object systemService = view.getContext().getSystemService("window");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.n = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START;
        v vVar2 = this.f55357j;
        boolean b7 = h.b(view);
        boolean z5 = vVar2.f55372b;
        int i10 = vVar2.f55371a;
        if (z5 && b7) {
            i10 |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        } else if (z5 && !b7) {
            i10 &= -8193;
        }
        layoutParams.flags = i10;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f55360o = layoutParams;
        this.f55361p = uVar;
        this.f55362q = q1.t.f54259a;
        this.f55363r = androidx.compose.runtime.d.j(null);
        this.f55364s = androidx.compose.runtime.d.j(null);
        this.u = androidx.compose.runtime.d.e(new o0(23, this));
        this.f55366v = new Rect();
        this.f55367w = new r0.t(new C4900f(this, 2));
        setId(android.R.id.content);
        Z.f(this, Z.c(view));
        Z.g(this, Z.d(view));
        A2.k.V(this, A2.k.q(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(interfaceC4633e.i0((float) 8));
        setOutlineProvider(new D0.m(4));
        this.f55369y = androidx.compose.runtime.d.j(m.f55333a);
        this.f55355A = new int[2];
    }

    private final Function2 getContent() {
        return (Function2) ((H0) this.f55369y).getValue();
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC0716w getParentLayoutCoordinates() {
        return (InterfaceC0716w) ((H0) this.f55364s).getValue();
    }

    private final q1.p getVisibleDisplayBounds() {
        this.m.getClass();
        View view = this.f55359l;
        Rect rect = this.f55366v;
        view.getWindowVisibleDisplayFrame(rect);
        return new q1.p(rect.left, rect.top, rect.right, rect.bottom);
    }

    private final void setContent(Function2 function2) {
        ((H0) this.f55369y).setValue(function2);
    }

    private final void setParentLayoutCoordinates(InterfaceC0716w interfaceC0716w) {
        ((H0) this.f55364s).setValue(interfaceC0716w);
    }

    @Override // T0.AbstractC0891a
    public final void a(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-857613600);
        int i11 = (c3507s.h(this) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            getContent().invoke(c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0041j(i10, 10, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f55357j.f55373c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                Function0 function0 = this.f55356i;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // T0.AbstractC0891a
    public final void f(boolean z5, int i10, int i11, int i12, int i13) {
        super.f(z5, i10, i11, i12, i13);
        this.f55357j.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.f55360o;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.m.getClass();
        this.n.updateViewLayout(this, layoutParams);
    }

    @Override // T0.AbstractC0891a
    public final void g(int i10, int i11) {
        this.f55357j.getClass();
        q1.p visibleDisplayBounds = getVisibleDisplayBounds();
        super.g(View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.d(), LinearLayoutManager.INVALID_OFFSET), View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.b(), LinearLayoutManager.INVALID_OFFSET));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f55360o;
    }

    public final q1.t getParentLayoutDirection() {
        return this.f55362q;
    }

    /* renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final q1.r m81getPopupContentSizebOM6tXw() {
        return (q1.r) ((H0) this.f55363r).getValue();
    }

    public final u getPositionProvider() {
        return this.f55361p;
    }

    @Override // T0.AbstractC0891a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f55370z;
    }

    public AbstractC0891a getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.f55358k;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void j(AbstractC3510v abstractC3510v, Function2 function2) {
        setParentCompositionContext(abstractC3510v);
        setContent(function2);
        this.f55370z = true;
    }

    public final void k(Function0 function0, v vVar, String str, q1.t tVar) {
        int i10;
        this.f55356i = function0;
        this.f55358k = str;
        if (!Intrinsics.areEqual(this.f55357j, vVar)) {
            vVar.getClass();
            this.f55357j = vVar;
            boolean b7 = h.b(this.f55359l);
            boolean z5 = vVar.f55372b;
            int i11 = vVar.f55371a;
            if (z5 && b7) {
                i11 |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
            } else if (z5 && !b7) {
                i11 &= -8193;
            }
            WindowManager.LayoutParams layoutParams = this.f55360o;
            layoutParams.flags = i11;
            this.m.getClass();
            this.n.updateViewLayout(this, layoutParams);
        }
        int ordinal = tVar.ordinal();
        if (ordinal != 0) {
            i10 = 1;
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i10 = 0;
        }
        super.setLayoutDirection(i10);
    }

    public final void l() {
        InterfaceC0716w parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.f()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long g8 = parentLayoutCoordinates.g();
            long z5 = parentLayoutCoordinates.z(0L);
            q1.p b7 = q1.q.b((Math.round(Float.intBitsToFloat((int) (z5 >> 32))) << 32) | (4294967295L & Math.round(Float.intBitsToFloat((int) (z5 & 4294967295L)))), g8);
            if (Intrinsics.areEqual(b7, this.f55365t)) {
                return;
            }
            this.f55365t = b7;
            n();
        }
    }

    public final void m(InterfaceC0716w interfaceC0716w) {
        setParentLayoutCoordinates(interfaceC0716w);
        l();
    }

    public final void n() {
        q1.r m81getPopupContentSizebOM6tXw;
        q1.p pVar = this.f55365t;
        if (pVar == null || (m81getPopupContentSizebOM6tXw = m81getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long j10 = m81getPopupContentSizebOM6tXw.f54258a;
        q1.p visibleDisplayBounds = getVisibleDisplayBounds();
        long b7 = (visibleDisplayBounds.b() & 4294967295L) | (visibleDisplayBounds.d() << 32);
        kotlin.jvm.internal.v vVar = new kotlin.jvm.internal.v();
        vVar.f50901a = 0L;
        this.f55367w.d(this, f55354B, new q(vVar, this, pVar, b7, j10));
        long j11 = vVar.f50901a;
        WindowManager.LayoutParams layoutParams = this.f55360o;
        layoutParams.x = (int) (j11 >> 32);
        layoutParams.y = (int) (j11 & 4294967295L);
        boolean z5 = this.f55357j.f55375e;
        t tVar = this.m;
        if (z5) {
            tVar.a(this, (int) (b7 >> 32), (int) (b7 & 4294967295L));
        }
        tVar.getClass();
        this.n.updateViewLayout(this, layoutParams);
    }

    @Override // T0.AbstractC0891a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f55367w.e();
        if (!this.f55357j.f55373c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.f55368x == null) {
            this.f55368x = new C3130o0(1, this.f55356i);
        }
        AbstractC0258f.i(this, this.f55368x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r0.t tVar = this.f55367w;
        C4321x0 c4321x0 = tVar.f54490h;
        if (c4321x0 != null) {
            c4321x0.c();
        }
        tVar.a();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC0258f.j(this, this.f55368x);
        }
        this.f55368x = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f55357j.f55374d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < BitmapDescriptorFactory.HUE_RED || motionEvent.getX() >= getWidth() || motionEvent.getY() < BitmapDescriptorFactory.HUE_RED || motionEvent.getY() >= getHeight())) {
            Function0 function0 = this.f55356i;
            if (function0 != null) {
                function0.invoke();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            Function0 function02 = this.f55356i;
            if (function02 != null) {
                function02.invoke();
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
    }

    public final void setParentLayoutDirection(q1.t tVar) {
        this.f55362q = tVar;
    }

    /* renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m82setPopupContentSizefhxjrPA(q1.r rVar) {
        ((H0) this.f55363r).setValue(rVar);
    }

    public final void setPositionProvider(u uVar) {
        this.f55361p = uVar;
    }

    public final void setTestTag(String str) {
        this.f55358k = str;
    }
}
