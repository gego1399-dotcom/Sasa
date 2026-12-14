package androidx.compose.animation;

import A.AbstractC0032a;
import A.C0045n;
import A.C0046o;
import A.C0054x;
import A.C0055y;
import A.r;
import B.AbstractC0130d;
import B.B0;
import B.I0;
import B.N0;
import B.O0;
import S0.AbstractC0863d0;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.C0885u;
import S0.InterfaceC0877l;
import androidx.compose.runtime.d;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.recyclerview.widget.LinearLayoutManager;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import p0.h;
import q1.AbstractC4629a;
import t0.AbstractC4820a;
import t0.AbstractC4836q;
import t0.C4834o;
import t0.InterfaceC4824e;
import t0.InterfaceC4837r;
import y.C5252J;
import y.S;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final long f20659a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f20660b = 0;

    static {
        long j10 = LinearLayoutManager.INVALID_OFFSET;
        f20659a = (j10 & 4294967295L) | (j10 << 32);
    }

    public static final void a(I0 i02, InterfaceC4837r interfaceC4837r, Function1 function1, InterfaceC4824e interfaceC4824e, Function1 function12, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Function1 function13;
        C3507s c3507s;
        O0 o02;
        C0055y c0055y;
        SnapshotStateList snapshotStateList;
        final C0055y c0055y2;
        final B0 b0;
        boolean z5;
        Function1 function14 = function1;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(511725103);
        if ((i10 & 6) == 0) {
            i11 = (c3507s2.f(i02) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.f(interfaceC4837r) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.h(function14) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.f(interfaceC4824e) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s2.h(function12) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        C4557b c4557b2 = c4557b;
        if ((196608 & i10) == 0) {
            i11 |= c3507s2.h(c4557b2) ? 131072 : 65536;
        }
        if (c3507s2.N(i11 & 1, (74899 & i11) != 74898)) {
            int i12 = i11 & 14;
            boolean z6 = i12 == 4;
            Object K5 = c3507s2.K();
            Object obj = C3498n.f45850a;
            if (z6 || K5 == obj) {
                K5 = new C0055y(i02, interfaceC4824e);
                c3507s2.g0(K5);
            }
            C0055y c0055y3 = (C0055y) K5;
            boolean z10 = i12 == 4;
            Object K9 = c3507s2.K();
            Object obj2 = K9;
            if (z10 || K9 == obj) {
                Object[] objArr = {i02.f1015a.C2()};
                SnapshotStateList snapshotStateList2 = new SnapshotStateList();
                snapshotStateList2.addAll(ArraysKt.k0(objArr));
                c3507s2.g0(snapshotStateList2);
                obj2 = snapshotStateList2;
            }
            SnapshotStateList snapshotStateList3 = (SnapshotStateList) obj2;
            boolean z11 = i12 == 4;
            Object K10 = c3507s2.K();
            if (z11 || K10 == obj) {
                long[] jArr = S.f57898a;
                K10 = new C5252J();
                c3507s2.g0(K10);
            }
            C5252J c5252j = (C5252J) K10;
            O0 o03 = i02.f1015a;
            InterfaceC3475b0 interfaceC3475b0 = i02.f1018d;
            if (!snapshotStateList3.contains(o03.C2())) {
                snapshotStateList3.clear();
                snapshotStateList3.add(o03.C2());
            }
            H0 h02 = (H0) interfaceC3475b0;
            if (Intrinsics.areEqual(o03.C2(), h02.getValue())) {
                if (snapshotStateList3.size() != 1 || !Intrinsics.areEqual(snapshotStateList3.get(0), o03.C2())) {
                    snapshotStateList3.clear();
                    snapshotStateList3.add(o03.C2());
                }
                if (c5252j.f57874e != 1 || c5252j.c(o03.C2())) {
                    c5252j.a();
                }
                c0055y3.f220b = interfaceC4824e;
            }
            if (Intrinsics.areEqual(o03.C2(), h02.getValue()) || snapshotStateList3.contains(h02.getValue())) {
                o02 = o03;
            } else {
                ListIterator listIterator = snapshotStateList3.listIterator();
                int i13 = 0;
                while (true) {
                    C0885u c0885u = (C0885u) listIterator;
                    o02 = o03;
                    if (!c0885u.hasNext()) {
                        i13 = -1;
                        break;
                    } else {
                        if (Intrinsics.areEqual(function12.invoke(c0885u.next()), function12.invoke(h02.getValue()))) {
                            break;
                        }
                        i13++;
                        o03 = o02;
                    }
                }
                if (i13 == -1) {
                    snapshotStateList3.add(h02.getValue());
                } else {
                    snapshotStateList3.set(i13, h02.getValue());
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (c5252j.c(h02.getValue()) && c5252j.c(o02.C2())) {
                c3507s2.W(1969054067);
                c3507s2.p(false);
                function13 = function14;
                c0055y = c0055y3;
            } else {
                c3507s2.W(1966468977);
                c5252j.a();
                int size = snapshotStateList3.size();
                int i14 = 0;
                while (i14 < size) {
                    Object obj3 = snapshotStateList3.get(i14);
                    c5252j.m(obj3, h.d(-23915175, new C0045n(i02, obj3, function14, c0055y3, snapshotStateList3, c4557b2), c3507s2));
                    i14++;
                    function14 = function14;
                    c4557b2 = c4557b;
                }
                function13 = function14;
                c0055y = c0055y3;
                c3507s2.p(false);
            }
            boolean f6 = c3507s2.f(i02.f()) | c3507s2.f(c0055y);
            Object K11 = c3507s2.K();
            if (f6 || K11 == obj) {
                K11 = (A.S) function13.invoke(c0055y);
                c3507s2.g0(K11);
            }
            A.S s6 = (A.S) K11;
            I0 i03 = c0055y.f219a;
            boolean f10 = c3507s2.f(c0055y);
            Object K12 = c3507s2.K();
            if (f10 || K12 == obj) {
                K12 = d.j(Boolean.FALSE);
                c3507s2.g0(K12);
            }
            InterfaceC3475b0 interfaceC3475b02 = (InterfaceC3475b0) K12;
            final InterfaceC3475b0 l10 = d.l(s6.f69d, c3507s2);
            if (Intrinsics.areEqual(i03.f1015a.C2(), ((H0) i03.f1018d).getValue())) {
                interfaceC3475b02.setValue(Boolean.FALSE);
            } else if (l10.getValue() != null) {
                interfaceC3475b02.setValue(Boolean.TRUE);
            }
            boolean booleanValue = ((Boolean) interfaceC3475b02.getValue()).booleanValue();
            InterfaceC4837r interfaceC4837r2 = C4834o.f54997a;
            if (booleanValue) {
                c3507s2.W(1353180665);
                C0055y c0055y4 = c0055y;
                snapshotStateList = snapshotStateList3;
                c3507s = c3507s2;
                c0055y2 = c0055y4;
                b0 = N0.b(c0055y4.f219a, AbstractC0130d.f1160q, null, c3507s, 0, 2);
                boolean f11 = c3507s.f(b0);
                Object K13 = c3507s.K();
                if (f11 || K13 == obj) {
                    K13 = AbstractC4629a.c(interfaceC4837r2);
                    c3507s.g0(K13);
                }
                interfaceC4837r2 = (InterfaceC4837r) K13;
                c3507s.p(false);
            } else {
                snapshotStateList = snapshotStateList3;
                c3507s = c3507s2;
                c0055y2 = c0055y;
                c3507s.W(1353446707);
                c3507s.p(false);
                b0 = null;
            }
            InterfaceC4837r d7 = interfaceC4837r.d(interfaceC4837r2.d(new AbstractC0863d0(b0, l10, c0055y2) { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifierElement

                /* renamed from: a, reason: collision with root package name */
                public final B0 f20648a;

                /* renamed from: b, reason: collision with root package name */
                public final InterfaceC3475b0 f20649b;

                /* renamed from: c, reason: collision with root package name */
                public final C0055y f20650c;

                {
                    this.f20648a = b0;
                    this.f20649b = l10;
                    this.f20650c = c0055y2;
                }

                public final boolean equals(Object obj4) {
                    if (!(obj4 instanceof AnimatedContentTransitionScopeImpl$SizeModifierElement)) {
                        return false;
                    }
                    AnimatedContentTransitionScopeImpl$SizeModifierElement animatedContentTransitionScopeImpl$SizeModifierElement = (AnimatedContentTransitionScopeImpl$SizeModifierElement) obj4;
                    return Intrinsics.areEqual(animatedContentTransitionScopeImpl$SizeModifierElement.f20648a, this.f20648a) && Intrinsics.areEqual(animatedContentTransitionScopeImpl$SizeModifierElement.f20649b, this.f20649b);
                }

                @Override // S0.AbstractC0863d0
                public final AbstractC4836q h() {
                    C0054x c0054x = new C0054x();
                    c0054x.f215o = this.f20648a;
                    c0054x.f216p = this.f20649b;
                    c0054x.f217q = this.f20650c;
                    c0054x.f218r = a.f20659a;
                    return c0054x;
                }

                public final int hashCode() {
                    int hashCode = this.f20650c.hashCode() * 31;
                    B0 b02 = this.f20648a;
                    return this.f20649b.hashCode() + ((hashCode + (b02 != null ? b02.hashCode() : 0)) * 31);
                }

                @Override // S0.AbstractC0863d0
                public final void i(AbstractC4836q abstractC4836q) {
                    C0054x c0054x = (C0054x) abstractC4836q;
                    c0054x.f215o = this.f20648a;
                    c0054x.f216p = this.f20649b;
                    c0054x.f217q = this.f20650c;
                }
            }));
            Object K14 = c3507s.K();
            if (K14 == obj) {
                K14 = new r(c0055y2);
                c3507s.g0(K14);
            }
            r rVar = (r) K14;
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, d7);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, rVar, C0876k.f14849f);
            C3474b.q(c3507s, l11, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            c3507s.W(-860173498);
            int size2 = snapshotStateList.size();
            int i15 = 0;
            while (i15 < size2) {
                SnapshotStateList snapshotStateList4 = snapshotStateList;
                Object obj4 = snapshotStateList4.get(i15);
                c3507s.U(-2026002954, function12.invoke(obj4));
                Function2 function2 = (Function2) c5252j.g(obj4);
                if (function2 == null) {
                    c3507s.W(1618454323);
                    z5 = false;
                    c3507s.p(false);
                } else {
                    z5 = false;
                    c3507s.W(-2026001778);
                    function2.invoke(c3507s, 0);
                    c3507s.p(false);
                    Unit unit2 = Unit.INSTANCE;
                }
                c3507s.p(z5);
                i15++;
                snapshotStateList = snapshotStateList4;
            }
            c3507s.p(false);
            c3507s.p(true);
        } else {
            function13 = function14;
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0046o(i02, interfaceC4837r, function13, interfaceC4824e, function12, c4557b, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(java.lang.Boolean r17, t0.InterfaceC4837r r18, kotlin.jvm.functions.Function1 r19, t0.InterfaceC4824e r20, java.lang.String r21, kotlin.jvm.functions.Function1 r22, p0.C4557b r23, h0.InterfaceC3500o r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.a.b(java.lang.Boolean, t0.r, kotlin.jvm.functions.Function1, t0.e, java.lang.String, kotlin.jvm.functions.Function1, p0.b, h0.o, int, int):void");
    }
}
