package A;

import A0.InterfaceC0074s;
import Ak.AbstractC0108e;
import B.AbstractC0159s;
import B.S0;
import B.U0;
import B.V0;
import Em.InterfaceC0301f;
import Em.InterfaceC0304i;
import Em.InterfaceC0310o;
import Qk.AbstractC0744z;
import R1.E0;
import R1.H0;
import R1.InterfaceC0779x;
import ak.C1195n;
import ak.InterfaceC1168L;
import ak.InterfaceC1191j;
import ak.InterfaceC1193l;
import ak.InterfaceC1201t;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dk.AbstractC3003C;
import dk.AbstractC3012h;
import dk.C3001A;
import dk.C3013i;
import dl.C3056n;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Stack;
import java.util.UUID;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;
import rh.InterfaceC4723b;
import zk.AbstractC5437h;
import zk.C5435f;

/* loaded from: classes3.dex */
public final class s0 implements InterfaceC0779x, U0, InterfaceC4723b, S1.o, InterfaceC1193l, Dm.a, u1.u, Z6.a, Ec.b, InterfaceC0304i, InterfaceC0310o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f199a;

    /* renamed from: b, reason: collision with root package name */
    public Object f200b;

    public /* synthetic */ s0(int i10, Object obj) {
        this.f199a = i10;
        this.f200b = obj;
    }

    public static /* synthetic */ s0 q(s0 s0Var) {
        return (s0) s0Var.f200b;
    }

    public static /* synthetic */ E3.f u(s0 s0Var) {
        return (E3.f) s0Var.f200b;
    }

    public static s0 z(byte[] bArr) {
        return new s0(15, Cd.a.a(bArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0131  */
    @Override // ak.InterfaceC1193l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object A(dk.C3013i r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A.s0.A(dk.i, java.lang.Object):java.lang.Object");
    }

    public void B(AbstractC0108e abstractC0108e) {
        if (!abstractC0108e.w()) {
            if (!(abstractC0108e instanceof Ak.C)) {
                String valueOf = String.valueOf(abstractC0108e.getClass());
                throw new IllegalArgumentException(B.q(new StringBuilder(valueOf.length() + 49), "Has a new type of ByteString been created? Found ", valueOf));
            }
            Ak.C c2 = (Ak.C) abstractC0108e;
            B(c2.f852c);
            B(c2.f853d);
            return;
        }
        int size = abstractC0108e.size();
        int[] iArr = Ak.C.f850h;
        int binarySearch = Arrays.binarySearch(iArr, size);
        if (binarySearch < 0) {
            binarySearch = (-(binarySearch + 1)) - 1;
        }
        int i10 = iArr[binarySearch + 1];
        Stack stack = (Stack) this.f200b;
        if (stack.isEmpty() || ((AbstractC0108e) stack.peek()).size() >= i10) {
            stack.push(abstractC0108e);
            return;
        }
        int i11 = iArr[binarySearch];
        AbstractC0108e abstractC0108e2 = (AbstractC0108e) stack.pop();
        while (!stack.isEmpty() && ((AbstractC0108e) stack.peek()).size() < i11) {
            abstractC0108e2 = new Ak.C((AbstractC0108e) stack.pop(), abstractC0108e2);
        }
        Ak.C c4 = new Ak.C(abstractC0108e2, abstractC0108e);
        while (!stack.isEmpty()) {
            int[] iArr2 = Ak.C.f850h;
            int binarySearch2 = Arrays.binarySearch(iArr2, c4.f851b);
            if (binarySearch2 < 0) {
                binarySearch2 = (-(binarySearch2 + 1)) - 1;
            }
            if (((AbstractC0108e) stack.peek()).size() >= iArr2[binarySearch2 + 1]) {
                break;
            } else {
                c4 = new Ak.C((AbstractC0108e) stack.pop(), c4);
            }
        }
        stack.push(c4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // R1.InterfaceC0779x
    public H0 C(H0 h02, View view) {
        int i10 = 0;
        switch (this.f199a) {
            case 3:
                AppBarLayout appBarLayout = (AppBarLayout) this.f200b;
                WeakHashMap weakHashMap = R1.W.f13115a;
                H0 h03 = appBarLayout.getFitsSystemWindows() ? h02 : null;
                if (!Objects.equals(appBarLayout.f31099g, h03)) {
                    appBarLayout.f31099g = h03;
                    if (appBarLayout.u != null && appBarLayout.getTopInset() > 0) {
                        i10 = 1;
                    }
                    appBarLayout.setWillNotDraw(1 ^ i10);
                    appBarLayout.requestLayout();
                    break;
                }
                break;
            case 14:
                E0 e02 = h02.f13098a;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f200b;
                if (!Objects.equals(coordinatorLayout.n, h02)) {
                    coordinatorLayout.n = h02;
                    boolean z5 = h02.d() > 0;
                    coordinatorLayout.f21145o = z5;
                    coordinatorLayout.setWillNotDraw(!z5 && coordinatorLayout.getBackground() == null);
                    if (!e02.s()) {
                        int childCount = coordinatorLayout.getChildCount();
                        while (i10 < childCount) {
                            View childAt = coordinatorLayout.getChildAt(i10);
                            WeakHashMap weakHashMap2 = R1.W.f13115a;
                            if (!childAt.getFitsSystemWindows() || ((C1.e) childAt.getLayoutParams()).f2212a == null || !e02.s()) {
                                i10++;
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                    break;
                }
                break;
            default:
                Dc.m mVar = (Dc.m) this.f200b;
                Dc.l lVar = mVar.n;
                if (lVar != null) {
                    mVar.f3518g.f31165W.remove(lVar);
                }
                Dc.l lVar2 = new Dc.l(h02, mVar.f3521j);
                mVar.n = lVar2;
                lVar2.e(mVar.getWindow());
                BottomSheetBehavior bottomSheetBehavior = mVar.f3518g;
                Dc.l lVar3 = mVar.n;
                ArrayList arrayList = bottomSheetBehavior.f31165W;
                if (!arrayList.contains(lVar3)) {
                    arrayList.add(lVar3);
                    break;
                }
                break;
        }
        return h02;
    }

    public B.B D(int i10) {
        switch (this.f199a) {
            case 6:
                return ((B.C[]) this.f200b)[i10];
            case 7:
                return (B.C) this.f200b;
            default:
                return (B.B) this.f200b;
        }
    }

    public boolean E() {
        s0 s0Var = (s0) this.f200b;
        if (s0Var == null) {
            return false;
        }
        E3.f fVar = (E3.f) s0Var.f200b;
        return fVar.f3796a && fVar.f3797b;
    }

    public void F(float f6, float f10, float f11, float f12) {
        com.google.android.gms.auth.api.signin.internal.i iVar = (com.google.android.gms.auth.api.signin.internal.i) this.f200b;
        InterfaceC0074s v10 = iVar.v();
        float intBitsToFloat = Float.intBitsToFloat((int) (iVar.G() >> 32)) - (f11 + f6);
        long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (iVar.G() & 4294967295L)) - (f12 + f10)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        if (!(Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) >= BitmapDescriptorFactory.HUE_RED && Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) >= BitmapDescriptorFactory.HUE_RED)) {
            A0.D.a("Width and height must be greater than or equal to zero");
        }
        iVar.O(floatToRawIntBits);
        v10.h(f6, f10);
    }

    @Override // ak.InterfaceC1193l
    public /* bridge */ /* synthetic */ Object G(InterfaceC1201t interfaceC1201t, Object obj) {
        M(interfaceC1201t, (StringBuilder) obj);
        return Unit.INSTANCE;
    }

    public void H(float f6, float f10, long j10) {
        InterfaceC0074s v10 = ((com.google.android.gms.auth.api.signin.internal.i) this.f200b).v();
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        v10.h(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
        v10.a(f6, f10);
        v10.h(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
    }

    @Override // ak.InterfaceC1193l
    public Object I(dk.y yVar, Object obj) {
        C3013i i02;
        String str;
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.d(builder, "builder");
        Bk.t tVar = (Bk.t) this.f200b;
        Bk.z zVar = tVar.f2121d;
        boolean z5 = yVar.P1() == 4;
        if (!tVar.r()) {
            tVar.y(builder, yVar, null);
            List S02 = yVar.S0();
            Intrinsics.c(S02, "klass.contextReceivers");
            tVar.C(builder, S02);
            if (!z5) {
                C1195n visibility = yVar.getVisibility();
                Intrinsics.c(visibility, "klass.visibility");
                tVar.h0(visibility, builder);
            }
            if ((yVar.P1() != 2 || yVar.p() != 4) && (!Re.j.g(yVar.P1()) || yVar.p() != 1)) {
                int p10 = yVar.p();
                AbstractC3533l.z(p10, "klass.modality");
                tVar.L(p10, Bk.t.v(yVar), builder);
            }
            tVar.K(yVar, builder);
            tVar.N(builder, tVar.q().contains(Bk.u.INNER) && yVar.f(), "inner");
            tVar.N(builder, tVar.q().contains(Bk.u.DATA) && yVar.r2(), "data");
            tVar.N(builder, tVar.q().contains(Bk.u.INLINE) && yVar.isInline(), "inline");
            tVar.N(builder, tVar.q().contains(Bk.u.VALUE) && yVar.q(), AppMeasurementSdk.ConditionalUserProperty.VALUE);
            tVar.N(builder, tVar.q().contains(Bk.u.FUN) && yVar.h1(), "fun");
            if (yVar.a1()) {
                str = "companion object";
            } else {
                int d7 = AbstractC3328c.d(yVar.P1());
                if (d7 == 0) {
                    str = "class";
                } else if (d7 == 1) {
                    str = "interface";
                } else if (d7 == 2) {
                    str = "enum class";
                } else if (d7 == 3) {
                    str = "enum entry";
                } else if (d7 == 4) {
                    str = "annotation class";
                } else {
                    if (d7 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "object";
                }
            }
            builder.append(tVar.I(str));
        }
        if (Ck.f.l(yVar)) {
            if (((Boolean) zVar.f2149F.getValue(zVar, Bk.z.f2143W[30])).booleanValue()) {
                if (tVar.r()) {
                    builder.append("companion object");
                }
                Bk.t.X(builder);
                InterfaceC1191j j10 = yVar.j();
                if (j10 != null) {
                    builder.append("of ");
                    C5435f name = j10.getName();
                    Intrinsics.c(name, "containingDeclaration.name");
                    builder.append(tVar.O(name, false));
                }
            }
            if (tVar.u() || !Intrinsics.areEqual(yVar.getName(), AbstractC5437h.f59219b)) {
                if (!tVar.r()) {
                    Bk.t.X(builder);
                }
                C5435f name2 = yVar.getName();
                Intrinsics.c(name2, "descriptor.name");
                builder.append(tVar.O(name2, true));
            }
        } else {
            if (!tVar.r()) {
                Bk.t.X(builder);
            }
            tVar.P(yVar, builder, true);
        }
        if (!z5) {
            List o3 = yVar.o();
            Intrinsics.c(o3, "klass.declaredTypeParameters");
            tVar.d0(o3, builder, false);
            tVar.A(yVar, builder);
            if (!Re.j.g(yVar.P1()) && ((Boolean) zVar.f2174i.getValue(zVar, Bk.z.f2143W[7])).booleanValue() && (i02 = yVar.i0()) != null) {
                builder.append(" ");
                tVar.y(builder, i02, null);
                C3013i c3013i = i02;
                C1195n visibility2 = c3013i.getVisibility();
                Intrinsics.c(visibility2, "primaryConstructor.visibility");
                tVar.h0(visibility2, builder);
                builder.append(tVar.I("constructor"));
                List o02 = c3013i.o0();
                Intrinsics.c(o02, "primaryConstructor.valueParameters");
                tVar.g0(o02, i02.l1(), builder);
            }
            if (!((Boolean) zVar.f2185w.getValue(zVar, Bk.z.f2143W[21])).booleanValue() && !Xj.h.D(yVar.m())) {
                Collection k10 = yVar.v().k();
                Intrinsics.c(k10, "klass.typeConstructor.supertypes");
                if (!k10.isEmpty() && (k10.size() != 1 || !Xj.h.w((AbstractC0744z) k10.iterator().next()))) {
                    Bk.t.X(builder);
                    builder.append(": ");
                    CollectionsKt.S(k10, builder, ", ", null, null, new Bk.p(tVar, 2), 60);
                }
            }
            tVar.i0(builder, o3);
        }
        return Unit.INSTANCE;
    }

    public void J(Ee.e eVar) {
        this.f200b = eVar;
    }

    public int K() {
        return ((Cd.a) this.f200b).f2686a.length;
    }

    public void L(float f6, float f10) {
        ((com.google.android.gms.auth.api.signin.internal.i) this.f200b).v().h(f6, f10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b6, code lost:
    
        if (((java.lang.Boolean) r2.f2157N.getValue(r2, Bk.z.f2143W[38])).booleanValue() != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00fa, code lost:
    
        if (((java.lang.Boolean) r2.f2157N.getValue(r2, Bk.z.f2143W[38])).booleanValue() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01ae, code lost:
    
        if (Xj.h.C(r2, Xj.m.f18455d) == false) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void M(ak.InterfaceC1201t r12, java.lang.StringBuilder r13) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A.s0.M(ak.t, java.lang.StringBuilder):void");
    }

    @Override // Em.InterfaceC0304i
    public void N(InterfaceC0301f interfaceC0301f, Em.V v10) {
        ((C3056n) this.f200b).resumeWith(Result.m66constructorimpl(v10));
    }

    public void O(dk.G g8, StringBuilder sb2, String str) {
        Bk.t tVar = (Bk.t) this.f200b;
        Bk.z zVar = tVar.f2121d;
        int ordinal = ((Bk.E) zVar.f2150G.getValue(zVar, Bk.z.f2143W[31])).ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                return;
            }
            M(g8, sb2);
        } else {
            tVar.K(g8, sb2);
            sb2.append(str.concat(" for "));
            InterfaceC1168L d32 = g8.d3();
            Intrinsics.c(d32, "descriptor.correspondingProperty");
            Bk.t.n(tVar, d32, sb2);
        }
    }

    @Override // Em.InterfaceC0304i
    public void T(InterfaceC0301f interfaceC0301f, Throwable th2) {
        C3056n c3056n = (C3056n) this.f200b;
        Result.Companion companion = Result.INSTANCE;
        c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(th2)));
    }

    @Override // B.U0, B.R0
    public boolean a() {
        ((V0) this.f200b).getClass();
        return false;
    }

    @Override // B.R0
    public long b(AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return ((V0) this.f200b).b(abstractC0159s, abstractC0159s2, abstractC0159s3);
    }

    @Override // Dm.a
    public Map c() {
        Map map = (Map) ((Cm.b) this.f200b).get();
        if (map != null) {
            return new HashMap(map);
        }
        return null;
    }

    @Override // Dm.a
    public void clear() {
        Cm.b bVar = (Cm.b) this.f200b;
        Map map = (Map) bVar.get();
        if (map != null) {
            map.clear();
            bVar.remove();
        }
    }

    @Override // Z6.a
    public Object create() {
        switch (this.f199a) {
            case 23:
                E6.m mVar = (E6.m) this.f200b;
                return new E6.j((E6.n) mVar.f4071b, (com.google.android.gms.auth.api.signin.internal.i) mVar.f4072c);
            default:
                B9.q qVar = (B9.q) this.f200b;
                return new E6.s((H6.e) qVar.f1752a, (H6.e) qVar.f1753b, (H6.e) qVar.f1754c, (H6.e) qVar.f1755d, (E6.o) qVar.f1756e, (E6.o) qVar.f1757f, (com.google.android.gms.auth.api.signin.internal.i) qVar.f1758g);
        }
    }

    @Override // S1.o
    public boolean d(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f200b;
        if (!swipeDismissBehavior.w(view)) {
            return false;
        }
        WeakHashMap weakHashMap = R1.W.f13115a;
        boolean z5 = view.getLayoutDirection() == 1;
        int i10 = swipeDismissBehavior.f31139d;
        view.offsetLeftAndRight((!(i10 == 0 && z5) && (i10 != 1 || z5)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(BitmapDescriptorFactory.HUE_RED);
        return true;
    }

    @Override // ak.InterfaceC1193l
    public Object e(dk.I descriptor, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(builder, "builder");
        Bk.t.n((Bk.t) this.f200b, descriptor, builder);
        return Unit.INSTANCE;
    }

    @Override // ak.InterfaceC1193l
    public Object f(dk.u uVar, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.d(builder, "builder");
        builder.append(uVar.getName());
        return Unit.INSTANCE;
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        ((Tc.e) this.f200b).getClass();
        return new P9.m(0);
    }

    @Override // Em.InterfaceC0310o
    public Object h(Object obj) {
        return Optional.ofNullable(((InterfaceC0310o) this.f200b).h((Gl.L) obj));
    }

    @Override // ak.InterfaceC1193l
    public Object i(AbstractC3012h abstractC3012h, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.d(builder, "builder");
        ((Bk.t) this.f200b).b0(abstractC3012h, builder, true);
        return Unit.INSTANCE;
    }

    @Override // B.R0
    public AbstractC0159s j(AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return ((V0) this.f200b).j(abstractC0159s, abstractC0159s2, abstractC0159s3);
    }

    @Override // Dm.a
    public void k(Map map) {
        ((Cm.b) this.f200b).set(map != null ? new HashMap(map) : null);
    }

    @Override // ak.InterfaceC1193l
    public Object m(dk.K k10, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.d(builder, "builder");
        O(k10, builder, "setter");
        return Unit.INSTANCE;
    }

    @Override // u1.u
    public long n(q1.p pVar, long j10, q1.t tVar, long j11) {
        long j12 = ((q1.n) ((Function0) this.f200b).invoke()).f54252a;
        return (AbstractC2205j0.j(pVar.f54254a + ((int) (j12 >> 32)), (int) (j11 >> 32), (int) (j10 >> 32), tVar == q1.t.f54259a) << 32) | (AbstractC2205j0.j(pVar.f54255b + ((int) (j12 & 4294967295L)), (int) (j11 & 4294967295L), (int) (j10 & 4294967295L), true) & 4294967295L);
    }

    @Override // ak.InterfaceC1193l
    public Object o(Ok.t tVar, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.d(builder, "builder");
        Bk.t tVar2 = (Bk.t) this.f200b;
        tVar2.getClass();
        tVar2.y(builder, tVar, null);
        C1195n c1195n = tVar.f11552e;
        Intrinsics.c(c1195n, "typeAlias.visibility");
        tVar2.h0(c1195n, builder);
        tVar2.K(tVar, builder);
        builder.append(tVar2.I("typealias"));
        builder.append(" ");
        tVar2.P(tVar, builder, true);
        tVar2.d0(tVar.o(), builder, false);
        tVar2.A(tVar, builder);
        builder.append(" = ");
        builder.append(tVar2.Y(tVar.f3()));
        return Unit.INSTANCE;
    }

    @Override // B.R0
    public AbstractC0159s p(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return ((V0) this.f200b).p(j10, abstractC0159s, abstractC0159s2, abstractC0159s3);
    }

    @Override // ak.InterfaceC1193l
    public Object r(dk.J j10, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.d(builder, "builder");
        O(j10, builder, "getter");
        return Unit.INSTANCE;
    }

    @Override // B.R0
    public AbstractC0159s s(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return ((V0) this.f200b).s(j10, abstractC0159s, abstractC0159s2, abstractC0159s3);
    }

    @Override // ak.InterfaceC1193l
    public Object t(dk.w wVar, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.d(builder, "builder");
        Bk.t tVar = (Bk.t) this.f200b;
        tVar.getClass();
        tVar.T(wVar.f42912d, "package", builder);
        if (tVar.f2121d.n()) {
            builder.append(" in context of ");
            tVar.P(wVar.f42911c, builder, false);
        }
        return Unit.INSTANCE;
    }

    @Override // ak.InterfaceC1193l
    public Object v(dk.S s6, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.d(builder, "builder");
        ((Bk.t) this.f200b).f0(s6, true, builder, true);
        return Unit.INSTANCE;
    }

    @Override // ak.InterfaceC1193l
    public Object w(C3001A c3001a, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.d(builder, "builder");
        ((Bk.t) this.f200b).P(c3001a, builder, true);
        return Unit.INSTANCE;
    }

    public Ee.f x() {
        return new Ee.f((Ee.e) this.f200b);
    }

    @Override // ak.InterfaceC1193l
    public Object y(AbstractC3003C abstractC3003C, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.d(builder, "builder");
        Bk.t tVar = (Bk.t) this.f200b;
        tVar.getClass();
        tVar.T(abstractC3003C.f42759e, "package-fragment", builder);
        if (tVar.f2121d.n()) {
            builder.append(" in ");
            tVar.P(abstractC3003C.j(), builder, false);
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ s0(int i10, boolean z5) {
        this.f199a = i10;
    }

    public s0(InterfaceC4633e interfaceC4633e) {
        this.f199a = 0;
        float f6 = t0.f201a;
        i0 i0Var = new i0();
        i0Var.f141a = f6;
        float density = interfaceC4633e.getDensity();
        float f10 = j0.f145a;
        i0Var.f142b = density * 386.0878f * 160.0f * 0.84f;
        this.f200b = i0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002b, code lost:
    
        if (r7 == r3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048 A[LOOP:1: B:14:0x0046->B:15:0x0048, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public s0(int[] r22, float[] r23, float[][] r24) {
        /*
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = 5
            r0.f199a = r2
            r0.<init>()
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
            B.t[][] r4 = new B.C0161t[r2][]
            r5 = 0
            r7 = r3
            r8 = r7
            r6 = r5
        L13:
            if (r6 >= r2) goto L6a
            r9 = r22[r6]
            r10 = 3
            r11 = 2
            if (r9 == 0) goto L29
            if (r9 == r3) goto L32
            if (r9 == r11) goto L30
            if (r9 == r10) goto L2b
            r10 = 4
            if (r9 == r10) goto L29
            r10 = 5
            if (r9 == r10) goto L29
            r13 = r8
            goto L34
        L29:
            r13 = r10
            goto L34
        L2b:
            if (r7 != r3) goto L32
            goto L30
        L2e:
            r13 = r7
            goto L34
        L30:
            r7 = r11
            goto L2e
        L32:
            r7 = r3
            goto L2e
        L34:
            r8 = r24[r6]
            int r9 = r6 + 1
            r10 = r24[r9]
            r14 = r1[r6]
            r15 = r1[r9]
            int r12 = r8.length
            int r12 = r12 / r11
            int r3 = r8.length
            int r3 = r3 % r11
            int r3 = r3 + r12
            B.t[] r11 = new B.C0161t[r3]
            r12 = r5
        L46:
            if (r12 >= r3) goto L64
            int r16 = r12 * 2
            r17 = r12
            B.t r12 = new B.t
            r18 = r16
            r16 = r8[r18]
            int r19 = r18 + 1
            r20 = r17
            r17 = r8[r19]
            r18 = r10[r18]
            r19 = r10[r19]
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            r11[r20] = r12
            int r12 = r20 + 1
            goto L46
        L64:
            r4[r6] = r11
            r6 = r9
            r8 = r13
            r3 = 1
            goto L13
        L6a:
            r0.f200b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: A.s0.<init>(int[], float[], float[][]):void");
    }

    public s0(UUID uuid, int i10, byte[] bArr, UUID[] uuidArr) {
        this.f199a = 22;
        this.f200b = uuid;
    }

    public s0(int i10) {
        this.f199a = i10;
        switch (i10) {
            case 16:
                new ThreadLocal();
                this.f200b = new Cm.b();
                break;
            default:
                this.f200b = new Stack();
                break;
        }
    }

    public s0(float f6, float f10, AbstractC0159s abstractC0159s) {
        s0 s0Var;
        this.f199a = 9;
        int[] iArr = S0.f1070a;
        if (abstractC0159s != null) {
            s0Var = new s0(abstractC0159s, f6, f10);
        } else {
            s0Var = new s0(f6, f10);
        }
        this.f200b = new V0(s0Var, 0);
    }

    public s0(AbstractC0159s abstractC0159s, float f6, float f10) {
        this.f199a = 6;
        int b7 = abstractC0159s.b();
        B.C[] cArr = new B.C[b7];
        for (int i10 = 0; i10 < b7; i10++) {
            cArr[i10] = new B.C(f6, f10, abstractC0159s.a(i10));
        }
        this.f200b = cArr;
    }

    public s0(float f6, float f10) {
        this.f199a = 7;
        this.f200b = new B.C(f6, f10, 0.01f);
    }
}
