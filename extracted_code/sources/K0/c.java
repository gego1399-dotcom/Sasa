package K0;

import A.B;
import A.C0041j;
import A0.C0059c;
import A0.C0064h;
import A0.C0076u;
import A0.T;
import Aj.l;
import B.V0;
import C2.x;
import F.C0358t;
import F.S;
import G0.C0396e;
import G0.C0397f;
import G0.C0398g;
import G0.C0402k;
import G0.J;
import G0.o;
import I.G;
import Jk.f;
import Jk.m;
import Jk.q;
import M0.A;
import M0.C0585d;
import M0.O;
import P4.y;
import Qk.c0;
import Rh.C;
import S0.C0885u;
import Uj.f0;
import Uj.l0;
import V3.C0983m;
import V3.E;
import W3.k;
import W9.p;
import Z9.g;
import Z9.h;
import aa.C1138d;
import am.C1213b;
import am.n;
import am.t;
import am.u;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.Log;
import android.view.KeyEvent;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.EnumC1343q;
import ci.C1613a0;
import ci.H0;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.internal.measurement.C2284r0;
import com.google.android.gms.internal.measurement.C2305t1;
import com.google.android.gms.internal.measurement.D2;
import com.google.android.gms.internal.measurement.E2;
import com.google.android.gms.internal.measurement.G2;
import com.google.android.gms.internal.measurement.I0;
import com.google.android.gms.internal.measurement.J2;
import com.google.android.gms.internal.measurement.K2;
import com.google.android.gms.internal.measurement.P2;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import io.sentry.C3846c0;
import io.sentry.C3873n;
import io.sentry.IScopesStorage;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;
import kotlin.text.i;
import q0.AbstractC4628k;
import q0.C4621d;
import t0.InterfaceC4837r;
import z0.C5365c;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f8783a;

    /* renamed from: b, reason: collision with root package name */
    public static C0064h f8784b;

    /* renamed from: c, reason: collision with root package name */
    public static C0059c f8785c;

    /* renamed from: d, reason: collision with root package name */
    public static C0.b f8786d;

    /* renamed from: e, reason: collision with root package name */
    public static C0397f f8787e;

    public static H0 A(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj).longValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
        return new H0(longValue, ((Long) obj2).longValue(), (byte[]) list.get(2));
    }

    public static final Object B(f0 f0Var) {
        l0 x10 = f0Var.x();
        return j.q(x10.f16341i, x10.n());
    }

    public static final C0397f C() {
        C0397f c0397f = f8787e;
        if (c0397f != null) {
            Intrinsics.checkNotNull(c0397f);
            return c0397f;
        }
        C0396e c0396e = new C0396e("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        List list = J.f5315a;
        T t9 = new T(C0076u.f320b);
        C0398g c0398g = new C0398g(0, (byte) 0);
        ArrayList arrayList = c0398g.f5385b;
        arrayList.add(new o(19.0f, 6.41f));
        c0398g.n(17.59f, 5.0f);
        c0398g.n(12.0f, 10.59f);
        c0398g.n(6.41f, 5.0f);
        c0398g.n(5.0f, 6.41f);
        c0398g.n(10.59f, 12.0f);
        c0398g.n(5.0f, 17.59f);
        c0398g.n(6.41f, 19.0f);
        c0398g.n(12.0f, 13.41f);
        c0398g.n(17.59f, 19.0f);
        c0398g.n(19.0f, 17.59f);
        c0398g.n(13.41f, 12.0f);
        arrayList.add(C0402k.f5413c);
        c0396e.c(1.0f, 1.0f, 1.0f, 1.0f, BitmapDescriptorFactory.HUE_RED, 1.0f, BitmapDescriptorFactory.HUE_RED, 0, 0, 2, t9, null, "", arrayList);
        C0397f e10 = c0396e.e();
        f8787e = e10;
        Intrinsics.checkNotNull(e10);
        return e10;
    }

    public static Collection D(q qVar, f fVar, int i10) {
        if ((i10 & 1) != 0) {
            fVar = f.m;
        }
        Jk.o.f8588a.getClass();
        return qVar.e(fVar, m.f8586b);
    }

    public static final long E(KeyEvent keyEvent) {
        return Zl.b.c(keyEvent.getKeyCode());
    }

    public static final int F(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final int G(int i10, int i11) {
        return (i10 >> i11) & 31;
    }

    public static boolean H(Set set, Throwable th2) {
        return set.contains(th2.getClass());
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (x8.AbstractC5192a.G((ak.InterfaceC1186e) r2) == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean I(ak.InterfaceC1168L r5) {
        /*
            r0 = 0
            r1 = 0
            if (r5 == 0) goto L65
            int r2 = r5.l()
            r3 = 2
            if (r2 != r3) goto Lc
            goto L60
        Lc:
            ak.j r2 = r5.j()
            r3 = 1
            if (r2 == 0) goto L61
            boolean r0 = Ck.f.l(r2)
            if (r0 == 0) goto L35
            ak.j r0 = r2.j()
            boolean r4 = Ck.f.n(r0, r3)
            if (r4 != 0) goto L2a
            r4 = 3
            boolean r0 = Ck.f.n(r0, r4)
            if (r0 == 0) goto L35
        L2a:
            ak.e r2 = (ak.InterfaceC1186e) r2
            java.util.LinkedHashSet r0 = Xj.d.f18393a
            boolean r0 = x8.AbstractC5192a.G(r2)
            if (r0 != 0) goto L35
            goto L5f
        L35:
            ak.j r0 = r5.j()
            boolean r0 = Ck.f.l(r0)
            if (r0 == 0) goto L60
            dk.r r0 = r5.T1()
            if (r0 == 0) goto L53
            bk.h r0 = r0.getAnnotations()
            zk.c r2 = jk.AbstractC3959A.f50155a
            boolean r0 = r0.y0(r2)
            if (r0 == 0) goto L53
            r5 = r3
            goto L5d
        L53:
            bk.h r5 = r5.getAnnotations()
            zk.c r0 = jk.AbstractC3959A.f50155a
            boolean r5 = r5.y0(r0)
        L5d:
            if (r5 == 0) goto L60
        L5f:
            return r3
        L60:
            return r1
        L61:
            a(r3)
            throw r0
        L65:
            a(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.c.I(ak.L):boolean");
    }

    public static void J(Throwable th2) {
        if (th2 == null) {
            th2 = fj.c.a("onError called with a null Throwable.");
        } else if (!(th2 instanceof Yi.c) && !(th2 instanceof IllegalStateException) && !(th2 instanceof NullPointerException) && !(th2 instanceof IllegalArgumentException) && !(th2 instanceof Yi.a)) {
            th2 = new Yi.e("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | " + th2, th2);
        }
        th2.printStackTrace();
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
    }

    public static final InterfaceC4837r K(InterfaceC4837r interfaceC4837r, String str) {
        InterfaceC4837r a2;
        Intrinsics.d(interfaceC4837r, "<this>");
        return (str == null || (a2 = androidx.compose.ui.platform.a.a(interfaceC4837r, str)) == null) ? interfaceC4837r : a2;
    }

    public static int L(x xVar, int i10, int i11, int i12) {
        y.k(Math.max(Math.max(i10, i11), i12) <= 31);
        int i13 = (1 << i10) - 1;
        int i14 = (1 << i11) - 1;
        io.sentry.config.a.w(io.sentry.config.a.w(i13, i14), 1 << i12);
        if (xVar.b() < i10) {
            return -1;
        }
        int i15 = xVar.i(i10);
        if (i15 == i13) {
            if (xVar.b() < i11) {
                return -1;
            }
            int i16 = xVar.i(i11);
            i15 += i16;
            if (i16 == i14) {
                if (xVar.b() < i12) {
                    return -1;
                }
                return xVar.i(i12) + i15;
            }
        }
        return i15;
    }

    public static final InterfaceC3475b0 M(C1213b key1, t key2, Object key3, Function0 getDefault, Function2 block, InterfaceC3500o interfaceC3500o) {
        Intrinsics.d(key1, "key1");
        Intrinsics.d(key2, "key2");
        Intrinsics.d(key3, "key3");
        Intrinsics.d(getDefault, "getDefault");
        Intrinsics.d(block, "block");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.W(-1116698203);
        ((am.o) c3507s.j(am.q.f20150b)).getClass();
        n a2 = am.o.a(c3507s);
        c3507s.W(406061423);
        boolean f6 = c3507s.f(key1) | c3507s.f(key2) | c3507s.f(key3) | c3507s.f(a2);
        Object K5 = c3507s.K();
        if (f6 || K5 == C3498n.f45850a) {
            K5 = androidx.compose.runtime.d.j(dl.J.y(l.f841a, new u(block, a2, null, 1)));
            c3507s.g0(K5);
        }
        InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
        c3507s.p(false);
        c3507s.p(false);
        return interfaceC3475b0;
    }

    public static void N(Throwable th2) {
        if ((th2 instanceof VirtualMachineError) || (th2 instanceof ThreadDeath) || (th2 instanceof LinkageError)) {
            throw ((Error) th2);
        }
        if (th2 instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    public static void O(x xVar) {
        xVar.t(3);
        xVar.t(8);
        boolean h6 = xVar.h();
        boolean h10 = xVar.h();
        if (h6) {
            xVar.t(5);
        }
        if (h10) {
            xVar.t(6);
        }
    }

    public static void P(x xVar) {
        int i10;
        int i11 = xVar.i(2);
        if (i11 == 0) {
            xVar.t(6);
            return;
        }
        int L10 = L(xVar, 5, 8, 16) + 1;
        if (i11 == 1) {
            xVar.t(L10 * 7);
            return;
        }
        if (i11 == 2) {
            boolean h6 = xVar.h();
            int i12 = h6 ? 1 : 5;
            int i13 = h6 ? 7 : 5;
            int i14 = h6 ? 8 : 6;
            int i15 = 0;
            while (i15 < L10) {
                if (xVar.h()) {
                    xVar.t(7);
                    i10 = 0;
                } else {
                    if (xVar.i(2) == 3 && xVar.i(i13) * i12 != 0) {
                        xVar.s();
                    }
                    i10 = xVar.i(i14) * i12;
                    if (i10 != 0 && i10 != 180) {
                        xVar.s();
                    }
                    xVar.s();
                }
                if (i10 != 0 && i10 != 180 && xVar.h()) {
                    i15++;
                }
                i15++;
            }
        }
    }

    public static final G9.b Q(B9.c cVar) {
        Intrinsics.d(cVar, "<this>");
        L8.a aVar = cVar.f1699d;
        p g8 = cVar.g();
        O8.a aVar2 = cVar.f1696a;
        p f6 = cVar.f(aVar2.a(R.string.cko_otp_code_description_email));
        p f10 = cVar.f(aVar2.a(R.string.cko_otp_code_description_phone));
        p f11 = cVar.f(aVar2.a(R.string.cko_otp_code_description_whatsapp));
        Lazy lazy = cVar.f1691I;
        g a2 = g.a((g) lazy.getValue(), aVar2.b(cVar.f1702g ? R.string.cko_otp_code_send_discreet : R.string.cko_otp_code_send, "%s"), h.a(((g) lazy.getValue()).f19220c, W9.o.f17845b), 10);
        p pVar = new p((C1138d) aVar.a(a2), V9.h.b(a2));
        p c2 = cVar.c(aVar2.a(R.string.cko_otp_code_phone));
        p c4 = cVar.c(aVar2.a(R.string.cko_otp_code_whatsapp));
        p a10 = cVar.a(aVar2.a(R.string.cko_otp_resend_email));
        p a11 = cVar.a(aVar2.a(R.string.cko_otp_different_method));
        p d7 = cVar.d();
        p a12 = cVar.a(aVar2.a(R.string.cko_change));
        Lazy lazy2 = cVar.f1688F;
        p pVar2 = new p((C1138d) aVar.a((g) lazy2.getValue()), V9.h.b((g) lazy2.getValue()));
        g a13 = g.a((g) cVar.f1704i.getValue(), aVar2.a(R.string.cko_otp_resend_description), null, 14);
        return new G9.b(g8, f6, f10, f11, pVar, c2, c4, a10, a11, d7, a12, pVar2, new p((C1138d) aVar.a(a13), V9.h.b(a13)), cVar.a(aVar2.a(R.string.cko_otp_resend_cta)), cVar.e(), cVar.b(aVar2.a(R.string.cko_remember_me_continue_without_saved_details)));
    }

    public static String R(int i10) {
        return i10 == 1 ? "Clip" : i10 == 2 ? "Ellipsis" : i10 == 5 ? "MiddleEllipsis" : i10 == 3 ? "Visible" : i10 == 4 ? "StartEllipsis" : "Invalid";
    }

    public static void S(String str, int i10, List list) {
        if (list.size() == i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires " + i10 + " parameters found " + list.size());
    }

    public static void T(String str, int i10, List list) {
        if (list.size() >= i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at least " + i10 + " parameters found " + list.size());
    }

    public static void U(int i10, String str, ArrayList arrayList) {
        if (arrayList.size() <= i10) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at most " + i10 + " parameters found " + arrayList.size());
    }

    public static boolean V(G2 g22) {
        if (g22 == null) {
            return false;
        }
        Double f6 = g22.f();
        return !f6.isNaN() && f6.doubleValue() >= 0.0d && f6.equals(Double.valueOf(Math.floor(f6.doubleValue())));
    }

    public static P2 W(String str) {
        P2 p22 = null;
        if (str != null && !str.isEmpty()) {
            p22 = (P2) P2.f29898a1.get(Integer.valueOf(Integer.parseInt(str)));
        }
        if (p22 != null) {
            return p22;
        }
        throw new IllegalArgumentException(C.p("Unsupported commandId ", str));
    }

    public static boolean X(G2 g22, G2 g23) {
        if (!g22.getClass().equals(g23.getClass())) {
            return false;
        }
        if ((g22 instanceof K2) || (g22 instanceof E2)) {
            return true;
        }
        if (!(g22 instanceof C2305t1)) {
            return g22 instanceof J2 ? g22.c().equals(g23.c()) : g22 instanceof I0 ? g22.a().equals(g23.a()) : g22 == g23;
        }
        if (Double.isNaN(g22.f().doubleValue()) || Double.isNaN(g23.f().doubleValue())) {
            return false;
        }
        return g22.f().equals(g23.f());
    }

    public static int Y(double d7) {
        if (Double.isNaN(d7) || Double.isInfinite(d7) || d7 == 0.0d) {
            return 0;
        }
        return (int) (((d7 > 0.0d ? 1 : -1) * Math.floor(Math.abs(d7))) % 4.294967296E9d);
    }

    public static double Z(double d7) {
        if (Double.isNaN(d7)) {
            return 0.0d;
        }
        if (Double.isInfinite(d7) || d7 == 0.0d || d7 == 0.0d) {
            return d7;
        }
        return (d7 > 0.0d ? 1 : -1) * Math.floor(Math.abs(d7));
    }

    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "companionObject";
        } else if (i10 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i10 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i10 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i10 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static Object a0(G2 g22) {
        if (G2.f29675o0.equals(g22)) {
            return null;
        }
        if (G2.f29674n0.equals(g22)) {
            return "";
        }
        if (g22 instanceof D2) {
            return b0((D2) g22);
        }
        if (!(g22 instanceof C2284r0)) {
            return !g22.f().isNaN() ? g22.f() : g22.c();
        }
        ArrayList arrayList = new ArrayList();
        C2284r0 c2284r0 = (C2284r0) g22;
        int i10 = 0;
        while (i10 < c2284r0.B()) {
            if (i10 >= c2284r0.B()) {
                throw new NoSuchElementException(B.j(i10, "Out of bounds index: ", new StringBuilder(String.valueOf(i10).length() + 21)));
            }
            int i11 = i10 + 1;
            Object a02 = a0(c2284r0.D(i10));
            if (a02 != null) {
                arrayList.add(a02);
            }
            i10 = i11;
        }
        return arrayList;
    }

    public static final void b(W3.o oVar, InterfaceC3500o interfaceC3500o, int i10) {
        SnapshotStateList snapshotStateList;
        W3.o oVar2 = oVar;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(294589392);
        int i11 = i10 | (c3507s.f(oVar2) ? 4 : 2);
        if ((i11 & 3) == 2 && c3507s.z()) {
            c3507s.Q();
        } else {
            C4621d f6 = AbstractC4628k.f(c3507s);
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(oVar2.b().f16686e, c3507s, 0);
            Object obj = (Collection) ((List) b7.getValue());
            boolean booleanValue = ((Boolean) c3507s.j(T0.H0.f15254a)).booleanValue();
            boolean f10 = c3507s.f(obj);
            Object K5 = c3507s.K();
            Object obj2 = C3498n.f45850a;
            Object obj3 = K5;
            if (f10 || K5 == obj2) {
                SnapshotStateList snapshotStateList2 = new SnapshotStateList();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : (Iterable) obj) {
                    C0983m c0983m = (C0983m) obj4;
                    if (booleanValue || c0983m.f16676h.f21754d.compareTo(EnumC1343q.f21743d) >= 0) {
                        arrayList.add(obj4);
                    }
                }
                snapshotStateList2.addAll(arrayList);
                c3507s.g0(snapshotStateList2);
                obj3 = snapshotStateList2;
            }
            SnapshotStateList snapshotStateList3 = (SnapshotStateList) obj3;
            d(snapshotStateList3, (List) b7.getValue(), c3507s, 0);
            InterfaceC3475b0 b8 = androidx.compose.runtime.d.b(oVar2.b().f16687f, c3507s, 0);
            Object K9 = c3507s.K();
            if (K9 == obj2) {
                K9 = new SnapshotStateList();
                c3507s.g0(K9);
            }
            SnapshotStateList snapshotStateList4 = (SnapshotStateList) K9;
            c3507s.W(1361037007);
            ListIterator listIterator = snapshotStateList3.listIterator();
            while (true) {
                C0885u c0885u = (C0885u) listIterator;
                if (!c0885u.hasNext()) {
                    break;
                }
                C0983m c0983m2 = (C0983m) c0885u.next();
                E e10 = c0983m2.f16670b;
                Intrinsics.b(e10, "null cannot be cast to non-null type androidx.navigation.compose.DialogNavigator.Destination");
                W3.n nVar = (W3.n) e10;
                boolean h6 = ((i11 & 14) == 4) | c3507s.h(c0983m2);
                Object K10 = c3507s.K();
                if (h6 || K10 == obj2) {
                    K10 = new C0585d(14, oVar2, c0983m2);
                    c3507s.g0(K10);
                }
                pj.c.a((Function0) K10, nVar.f17495j, p0.h.d(1129586364, new k(c0983m2, oVar2, f6, snapshotStateList4, nVar), c3507s), c3507s, 384);
                oVar2 = oVar;
            }
            c3507s.p(false);
            Set set = (Set) b8.getValue();
            boolean f11 = c3507s.f(b8) | ((i11 & 14) == 4);
            Object K11 = c3507s.K();
            if (f11 || K11 == obj2) {
                snapshotStateList = snapshotStateList4;
                oVar2 = oVar;
                Object bVar = new Li.b(b8, oVar2, snapshotStateList, null, 2);
                c3507s.g0(bVar);
                K11 = bVar;
            } else {
                oVar2 = oVar;
                snapshotStateList = snapshotStateList4;
            }
            C3474b.g(set, snapshotStateList, (Function2) K11, c3507s);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0041j(i10, 3, oVar2);
        }
    }

    public static HashMap b0(D2 d22) {
        HashMap hashMap = new HashMap();
        Iterator it = new ArrayList(d22.f29622a.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object a02 = a0(d22.r(str));
            if (a02 != null) {
                hashMap.put(str, a02);
            }
        }
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final F0.a r14, final java.lang.String r15, t0.InterfaceC4837r r16, t0.InterfaceC4824e r17, Q0.U r18, float r19, A0.C0070n r20, h0.InterfaceC3500o r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.c.c(F0.a, java.lang.String, t0.r, t0.e, Q0.U, float, A0.n, h0.o, int, int):void");
    }

    public static void c0(V0 v02) {
        int Y10 = Y(v02.S("runtime.counter").f().doubleValue() + 1.0d);
        if (Y10 > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        v02.Q("runtime.counter", new C2305t1(Double.valueOf(Y10)));
    }

    public static final void d(List list, Collection collection, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1537894851);
        if ((((c3507s.h(list) ? 4 : 2) | i10 | (c3507s.h(collection) ? 32 : 16)) & 19) == 18 && c3507s.z()) {
            c3507s.Q();
        } else {
            boolean booleanValue = ((Boolean) c3507s.j(T0.H0.f15254a)).booleanValue();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                C0983m c0983m = (C0983m) it.next();
                C1351z c1351z = c0983m.f16676h;
                boolean g8 = c3507s.g(booleanValue) | c3507s.h(list) | c3507s.h(c0983m);
                Object K5 = c3507s.K();
                if (g8 || K5 == C3498n.f45850a) {
                    K5 = new W3.m(c0983m, list, booleanValue);
                    c3507s.g0(K5);
                }
                C3474b.d(c1351z, (Function1) K5, c3507s);
            }
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Ck.b(list, collection, i10, 5);
        }
    }

    public static final void e(List cardSchemeIcons, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10) {
        InterfaceC4837r interfaceC4837r2;
        Intrinsics.d(cardSchemeIcons, "cardSchemeIcons");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(604862030);
        int i11 = (c3507s.h(cardSchemeIcons) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            interfaceC4837r2 = interfaceC4837r;
            G.a(interfaceC4837r2, null, null, null, 0, 0, p0.h.d(1825121395, new C0358t(2, cardSchemeIcons), c3507s), c3507s, 1572870, 62);
        } else {
            interfaceC4837r2 = interfaceC4837r;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Aj.b(cardSchemeIcons, interfaceC4837r2, i10, 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0226  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final Y9.d r32, final aa.C1138d r33, G0.C0397f r34, java.lang.String r35, kotlin.jvm.functions.Function0 r36, G0.C0397f r37, java.lang.String r38, kotlin.jvm.functions.Function0 r39, final Km.f r40, boolean r41, final W9.q r42, h0.InterfaceC3500o r43, final int r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.c.f(Y9.d, aa.d, G0.f, java.lang.String, kotlin.jvm.functions.Function0, G0.f, java.lang.String, kotlin.jvm.functions.Function0, Km.f, boolean, W9.q, h0.o, int, int, int):void");
    }

    public static void g(int i10, int i11) {
        String g8;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                g8 = Mj.a.g("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(j0.f.f(i11, "negative size: "));
                }
                g8 = Mj.a.g("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(g8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104  */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.lang.Object, kotlin.Lazy] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final Vj.e h(Uj.f0 r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.c.h(Uj.f0, boolean):Vj.e");
    }

    public static final i i(Matcher matcher, int i10, CharSequence charSequence) {
        if (matcher.find(i10)) {
            return new i(matcher, charSequence);
        }
        return null;
    }

    public static final Object[] j(int i10, Object obj, Object obj2, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length + 2];
        ArraysKt.y(0, i10, 6, objArr, objArr2);
        ArraysKt.u(i10 + 2, i10, objArr.length, objArr, objArr2);
        objArr2[i10] = obj;
        objArr2[i10 + 1] = obj2;
        return objArr2;
    }

    public static final i k(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new i(matcher, charSequence);
        }
        return null;
    }

    public static final Object[] l(int i10, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        ArraysKt.y(0, i10, 6, objArr, objArr2);
        ArraysKt.u(i10, i10 + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Object[] m(int i10, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        ArraysKt.y(0, i10, 6, objArr, objArr2);
        ArraysKt.u(i10, i10 + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static Bitmap n(Bitmap bitmap, int i10) {
        if (bitmap != null) {
            switch (i10) {
                case 1:
                case 3:
                case 6:
                case 8:
                    break;
                case 2:
                case 4:
                case 5:
                case 7:
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Matrix matrix = new Matrix();
                    if (i10 == 2) {
                        matrix.setScale(-1.0f, 1.0f, width / 2.0f, height / 2.0f);
                    } else if (i10 == 7) {
                        matrix.setScale(-1.0f, 1.0f, width / 2.0f, height / 2.0f);
                    } else if (i10 == 4) {
                        matrix.setScale(1.0f, -1.0f, width / 2.0f, height / 2.0f);
                    } else if (i10 == 5) {
                        matrix.setScale(1.0f, -1.0f, width / 2.0f, height / 2.0f);
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                    if (createBitmap != bitmap) {
                        bitmap.recycle();
                        break;
                    }
                    break;
                default:
                    Log.e("ImageUtils", "Unknown EXIF orientation: " + i10);
                    break;
            }
            return bitmap;
        }
        return bitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0060 -> B:10:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object o(M0.N r8, M0.p r9, Cj.a r10) {
        /*
            boolean r0 = r10 instanceof F.Q
            if (r0 == 0) goto L13
            r0 = r10
            F.Q r0 = (F.Q) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            F.Q r0 = new F.Q
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f4591l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            M0.p r8 = r0.f4590k
            M0.N r9 = r0.f4589j
            kotlin.ResultKt.a(r10)
            r7 = r9
            r9 = r8
            r8 = r7
            goto L63
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            kotlin.ResultKt.a(r10)
            M0.O r10 = r8.f9963f
            M0.o r10 = r10.f9968s
            java.util.List r10 = r10.f10011a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r3
        L4a:
            if (r5 >= r2) goto L82
            java.lang.Object r6 = r10.get(r5)
            M0.w r6 = (M0.w) r6
            boolean r6 = r6.f10029d
            if (r6 == 0) goto L7f
        L56:
            r0.f4589j = r8
            r0.f4590k = r9
            r0.m = r4
            java.lang.Object r10 = r8.b(r9, r0)
            if (r10 != r1) goto L63
            return r1
        L63:
            M0.o r10 = (M0.C0596o) r10
            java.util.List r10 = r10.f10011a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r3
        L6f:
            if (r5 >= r2) goto L82
            java.lang.Object r6 = r10.get(r5)
            M0.w r6 = (M0.w) r6
            boolean r6 = r6.f10029d
            if (r6 == 0) goto L7c
            goto L56
        L7c:
            int r5 = r5 + 1
            goto L6f
        L7f:
            int r5 = r5 + 1
            goto L4a
        L82:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.c.o(M0.N, M0.p, Cj.a):java.lang.Object");
    }

    public static final Object p(A a2, Function2 function2, Continuation continuation) {
        Object K02 = ((O) a2).K0(new S(continuation.getContext(), function2, (Continuation) null), continuation);
        return K02 == Bj.h.getCOROUTINE_SUSPENDED() ? K02 : Unit.INSTANCE;
    }

    public static GetPhoneNumberHintIntentRequest q() {
        return new GetPhoneNumberHintIntentRequest(0);
    }

    public static void r(int i10, int i11, int i12) {
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            throw new IndexOutOfBoundsException((i10 < 0 || i10 > i12) ? x(i10, i12, "start index") : (i11 < 0 || i11 > i12) ? x(i11, i12, "end index") : Mj.a.g("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0037, code lost:
    
        if (yk.h.e(((Ok.r) r0).f11542A) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0029, code lost:
    
        if (Ck.f.n(r1, 5) == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final Vj.t s(Uj.f0 r4, boolean r5, java.lang.reflect.Field r6) {
        /*
            Uj.l0 r0 = r4.x()
            ak.L r0 = r0.n()
            ak.j r1 = r0.j()
            java.lang.String r2 = "containingDeclaration"
            kotlin.jvm.internal.Intrinsics.c(r1, r2)
            boolean r2 = Ck.f.l(r1)
            r3 = 1
            if (r2 != 0) goto L19
            goto L3a
        L19:
            ak.j r1 = r1.j()
            r2 = 2
            boolean r2 = Ck.f.n(r1, r2)
            if (r2 != 0) goto L2b
            r2 = 5
            boolean r1 = Ck.f.n(r1, r2)
            if (r1 == 0) goto L44
        L2b:
            boolean r1 = r0 instanceof Ok.r
            if (r1 == 0) goto L3a
            Ok.r r0 = (Ok.r) r0
            uk.G r0 = r0.f11542A
            boolean r0 = yk.h.e(r0)
            if (r0 == 0) goto L3a
            goto L44
        L3a:
            int r0 = r6.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isStatic(r0)
            if (r0 != 0) goto L84
        L44:
            java.lang.String r0 = "field"
            if (r5 == 0) goto L62
            boolean r5 = r4.p()
            if (r5 == 0) goto L58
            Vj.h r5 = new Vj.h
            java.lang.Object r4 = B(r4)
            r5.<init>(r6, r4)
            return r5
        L58:
            Vj.j r4 = new Vj.j
            kotlin.jvm.internal.Intrinsics.d(r6, r0)
            r5 = 0
            r4.<init>(r6, r3, r5)
            return r4
        L62:
            boolean r5 = r4.p()
            if (r5 == 0) goto L76
            Vj.l r5 = new Vj.l
            boolean r0 = t(r4)
            java.lang.Object r4 = B(r4)
            r5.<init>(r6, r0, r4)
            return r5
        L76:
            Vj.n r5 = new Vj.n
            boolean r4 = t(r4)
            kotlin.jvm.internal.Intrinsics.d(r6, r0)
            r0 = 0
            r5.<init>(r6, r4, r3, r0)
            return r5
        L84:
            Uj.l0 r0 = r4.x()
            ak.L r0 = r0.n()
            bk.h r0 = r0.getAnnotations()
            zk.c r1 = Uj.A0.f16243a
            boolean r0 = r0.y0(r1)
            r1 = 0
            if (r0 == 0) goto Lc9
            if (r5 == 0) goto Lae
            boolean r4 = r4.p()
            if (r4 == 0) goto La7
            Vj.i r4 = new Vj.i
            r4.<init>(r6, r1)
            return r4
        La7:
            Vj.j r4 = new Vj.j
            r5 = 1
            r4.<init>(r6, r3, r5)
            return r4
        Lae:
            boolean r5 = r4.p()
            if (r5 == 0) goto Lbe
            Vj.m r5 = new Vj.m
            boolean r4 = t(r4)
            r5.<init>(r6, r4, r1)
            return r5
        Lbe:
            Vj.n r5 = new Vj.n
            boolean r4 = t(r4)
            r0 = 1
            r5.<init>(r6, r4, r3, r0)
            return r5
        Lc9:
            if (r5 == 0) goto Ld2
            Vj.j r4 = new Vj.j
            r5 = 2
            r4.<init>(r6, r1, r5)
            return r4
        Ld2:
            Vj.n r5 = new Vj.n
            boolean r4 = t(r4)
            r0 = 2
            r5.<init>(r6, r4, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.c.s(Uj.f0, boolean, java.lang.reflect.Field):Vj.t");
    }

    public static final boolean t(f0 f0Var) {
        return !c0.f(f0Var.x().n().getType());
    }

    public static final boolean u(C5365c c5365c, float f6, float f10) {
        float f11 = c5365c.f58660a;
        if (f6 > c5365c.f58662c || f11 > f6) {
            return false;
        }
        return f10 <= c5365c.f58663d && c5365c.f58661b <= f10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0028, code lost:
    
        if (r1 <= r2) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Nk.d v(zk.C5432c r7, Pk.l r8, ak.InterfaceC1206y r9, java.io.InputStream r10) {
        /*
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.Intrinsics.d(r7, r0)
            java.lang.String r0 = "module"
            kotlin.jvm.internal.Intrinsics.d(r9, r0)
            vk.a r0 = vk.C5070a.f56877f     // Catch: java.lang.Throwable -> L66
            vk.a r6 = q7.b.h(r10)     // Catch: java.lang.Throwable -> L66
            vk.a r0 = vk.C5070a.f56877f     // Catch: java.lang.Throwable -> L66
            int r1 = r6.f57086c     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = "ourVersion"
            kotlin.jvm.internal.Intrinsics.d(r0, r2)     // Catch: java.lang.Throwable -> L66
            int r2 = r0.f57086c     // Catch: java.lang.Throwable -> L66
            int r3 = r0.f57085b     // Catch: java.lang.Throwable -> L66
            int r4 = r6.f57085b     // Catch: java.lang.Throwable -> L66
            if (r4 != 0) goto L26
            if (r3 != 0) goto L69
            if (r1 != r2) goto L69
            goto L2a
        L26:
            if (r4 != r3) goto L69
            if (r1 > r2) goto L69
        L2a:
            Ak.j r1 = new Ak.j     // Catch: java.lang.Throwable -> L66
            r1.<init>()     // Catch: java.lang.Throwable -> L66
            vk.AbstractC5071b.a(r1)     // Catch: java.lang.Throwable -> L66
            uk.a r2 = uk.E.f55979k     // Catch: java.lang.Throwable -> L66
            r2.getClass()     // Catch: java.lang.Throwable -> L66
            Ak.f r3 = new Ak.f     // Catch: java.lang.Throwable -> L66
            r3.<init>(r10)     // Catch: java.lang.Throwable -> L66
            java.lang.Object r1 = r2.a(r3, r1)     // Catch: java.lang.Throwable -> L66
            Ak.b r1 = (Ak.AbstractC0105b) r1     // Catch: java.lang.Throwable -> L66
            r2 = 0
            r3.a(r2)     // Catch: Ak.C0122t -> L61 java.lang.Throwable -> L66
            boolean r2 = r1.isInitialized()     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L50
            uk.E r1 = (uk.E) r1     // Catch: java.lang.Throwable -> L66
        L4e:
            r5 = r1
            goto L6b
        L50:
            Ak.K r7 = new Ak.K     // Catch: java.lang.Throwable -> L66
            r7.<init>()     // Catch: java.lang.Throwable -> L66
            Ak.t r8 = new Ak.t     // Catch: java.lang.Throwable -> L66
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L66
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L66
            r8.f944a = r1     // Catch: java.lang.Throwable -> L66
            throw r8     // Catch: java.lang.Throwable -> L66
        L61:
            r0 = move-exception
            r7 = r0
            r7.f944a = r1     // Catch: java.lang.Throwable -> L66
            throw r7     // Catch: java.lang.Throwable -> L66
        L66:
            r0 = move-exception
            r7 = r0
            goto L9a
        L69:
            r1 = 0
            goto L4e
        L6b:
            r10.close()
            if (r5 == 0) goto L79
            Nk.d r1 = new Nk.d
            r2 = r7
            r3 = r8
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L79:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Kotlin built-in definition format version is not supported: expected "
            r8.<init>(r9)
            r8.append(r0)
            java.lang.String r9 = ", actual "
            r8.append(r9)
            r8.append(r6)
            java.lang.String r9 = ". Please update Kotlin"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L9a:
            throw r7     // Catch: java.lang.Throwable -> L9b
        L9b:
            r0 = move-exception
            r8 = r0
            P4.y.A(r10, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.c.v(zk.c, Pk.l, ak.y, java.io.InputStream):Nk.d");
    }

    public static IScopesStorage w(io.sentry.util.g gVar) {
        Class l10;
        if (!io.sentry.util.j.f49614a) {
            C3846c0 c3846c0 = C3846c0.f49006a;
            if (io.sentry.util.g.i("io.sentry.opentelemetry.OtelContextScopesStorage", c3846c0) && (l10 = io.sentry.util.g.l(c3846c0, "io.sentry.opentelemetry.OtelContextScopesStorage", true)) != null) {
                try {
                    Object newInstance = l10.getDeclaredConstructor(null).newInstance(null);
                    if (newInstance instanceof IScopesStorage) {
                        return (IScopesStorage) newInstance;
                    }
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                }
            }
        }
        return new C3873n();
    }

    public static String x(int i10, int i11, String str) {
        if (i10 < 0) {
            return Mj.a.g("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return Mj.a.g("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(j0.f.f(i11, "negative size: "));
    }

    public static Throwable y(Throwable th2) {
        io.sentry.util.a.p(th2, "throwable cannot be null");
        while (th2.getCause() != null && th2.getCause() != th2) {
            th2 = th2.getCause();
        }
        return th2;
    }

    public static C1613a0 z(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue = ((Double) obj).doubleValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Double");
        return new C1613a0(doubleValue, ((Double) obj2).doubleValue());
    }
}
