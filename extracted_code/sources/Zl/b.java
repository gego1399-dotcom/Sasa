package Zl;

import A.B;
import A0.P;
import B.C0124a;
import Cm.l;
import D.C0230c;
import D.C0239l;
import D9.i;
import F.C0358t;
import G7.d;
import G7.e;
import I.AbstractC0467j;
import I.C0475s;
import I9.o;
import L.H;
import Ol.c;
import P.Z;
import P.i0;
import P.y0;
import Q0.InterfaceC0716w;
import R1.W;
import R9.q;
import R9.r;
import Re.j;
import Rh.C;
import Rj.InterfaceC0851g;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import Tc.f;
import Tc.g;
import V3.AbstractC0990u;
import Yg.n;
import a0.C1063Q;
import a0.C1067V;
import a0.C1068W;
import a0.InterfaceC1083l;
import aa.C1135a;
import aa.C1138d;
import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Trace;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.n0;
import b9.y;
import ci.C1627h0;
import ci.C1646r0;
import ci.C1648s0;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.checkout.components.rememberme.di.DiComponent;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.internal.measurement.AbstractC2173f8;
import com.google.android.gms.internal.measurement.InterfaceC2312t8;
import com.google.android.gms.internal.measurement.W7;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.O2;
import com.talabat.R;
import d1.C2830a;
import d1.C2833d;
import d1.C2836g;
import d1.C2843n;
import d1.D;
import d1.E;
import d1.I;
import d1.J;
import d1.L;
import d1.M;
import d9.C2873e;
import d9.C2874f;
import e0.E1;
import e1.C3168q;
import em.C3224a;
import gl.C3434V;
import gl.j0;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h1.AbstractC3530i;
import h1.s;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import kotlin.text.StringsKt;
import kotlin.text.p;
import mi.C4275a;
import n7.InterfaceC4344b;
import o1.C4464a;
import o1.C4475l;
import o1.EnumC4473j;
import oi.C4529e;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import p0.h;
import q1.AbstractC4629a;
import q1.InterfaceC4633e;
import q1.t;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;
import v9.C5043e;
import z0.C5365c;

/* loaded from: classes4.dex */
public abstract class b {
    public static final boolean A(C1067V c1067v, boolean z5) {
        InterfaceC0716w c2;
        Z z6 = c1067v.f19484d;
        if (z6 == null || (c2 = z6.c()) == null) {
            return false;
        }
        C5365c F5 = Qb.a.F(c2);
        long m = c1067v.m(z5);
        float f6 = F5.f58660a;
        float f10 = F5.f58662c;
        float intBitsToFloat = Float.intBitsToFloat((int) (m >> 32));
        if (f6 > intBitsToFloat || intBitsToFloat > f10) {
            return false;
        }
        float f11 = F5.f58661b;
        float f12 = F5.f58663d;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (m & 4294967295L));
        return f11 <= intBitsToFloat2 && intBitsToFloat2 <= f12;
    }

    public static boolean B() {
        return c.f11569e;
    }

    public static final int C(String str) {
        if (!p.m1(str, "#", false)) {
            throw new IllegalArgumentException("Invalid color value ".concat(str).toString());
        }
        int length = str.length();
        if (length == 4) {
            String substring = str.substring(1);
            Intrinsics.c(substring, "substring(...)");
            int V10 = Mj.a.V(substring);
            return ((V10 & 15) * 17) | (((V10 >> 8) & 15) * 1114112) | (((V10 >> 4) & 15) * 4352) | (-16777216);
        }
        if (length == 5) {
            String substring2 = str.substring(1);
            Intrinsics.c(substring2, "substring(...)");
            int V11 = Mj.a.V(substring2);
            return ((V11 & 15) * 17) | (((V11 >> 12) & 15) * 285212672) | (((V11 >> 8) & 15) * 1114112) | (((V11 >> 4) & 15) * 4352) | (-16777216);
        }
        if (length == 7) {
            String substring3 = str.substring(1);
            Intrinsics.c(substring3, "substring(...)");
            return Mj.a.V(substring3) | (-16777216);
        }
        if (length != 9) {
            return -16777216;
        }
        String substring4 = str.substring(1);
        Intrinsics.c(substring4, "substring(...)");
        return Mj.a.V(substring4);
    }

    public static final float D(String str, InterfaceC4633e density) {
        Intrinsics.d(density, "density");
        if (str == null) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        if (p.d1(str, "dp", false)) {
            return Float.parseFloat(StringsKt.O1(str, "dp"));
        }
        if (p.d1(str, "px", false)) {
            return density.b0(Float.parseFloat(StringsKt.O1(str, "px")));
        }
        throw new UnsupportedOperationException("value should ends with dp or px");
    }

    public static final int E(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1073910849) {
            if (hashCode != -436781190) {
                if (hashCode == 94742715 && str.equals("clamp")) {
                    return 0;
                }
            } else if (str.equals("repeated")) {
                return 1;
            }
        } else if (str.equals("mirror")) {
            return 2;
        }
        throw new UnsupportedOperationException("unknown tileMode: ".concat(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x01df, code lost:
    
        r1 = kotlin.collections.o.b(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01e3, code lost:
    
        Rd.A0.n(r2, null);
        r10 = r1;
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static l4.C4141j F(java.lang.String r29, q4.InterfaceC4643a r30) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Zl.b.F(java.lang.String, q4.a):l4.j");
    }

    public static void H(View view, g gVar) {
        Mc.a aVar = gVar.f15743a.f15729b;
        if (aVar == null || !aVar.f10244a) {
            return;
        }
        float f6 = BitmapDescriptorFactory.HUE_RED;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = W.f13115a;
            f6 += ((View) parent).getElevation();
        }
        f fVar = gVar.f15743a;
        if (fVar.f15739l != f6) {
            fVar.f15739l = f6;
            gVar.p();
        }
    }

    public static ArrayList I(Throwable th2) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th2.toString());
        arrayList.add(th2.getClass().getSimpleName());
        arrayList.add("Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
        return arrayList;
    }

    public static List J(Throwable th2) {
        if (th2 instanceof C4275a) {
            C4275a c4275a = (C4275a) th2;
            return CollectionsKt.listOf(c4275a.f51983a, c4275a.f51984b, c4275a.f51985c);
        }
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
    }

    public static String K(String str, Object... objArr) {
        int length;
        int indexOf;
        StringBuilder sb2 = new StringBuilder(str.length() + (objArr.length * 16));
        int i10 = 0;
        int i11 = 0;
        while (true) {
            length = objArr.length;
            if (i10 >= length || (indexOf = str.indexOf("%s", i11)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i11, indexOf);
            sb2.append(M(objArr[i10]));
            i11 = indexOf + 2;
            i10++;
        }
        sb2.append((CharSequence) str, i11, str.length());
        if (i10 < length) {
            String str2 = " [";
            while (i10 < objArr.length) {
                sb2.append(str2);
                sb2.append(M(objArr[i10]));
                i10++;
                str2 = ", ";
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static void L(InterfaceC2312t8 interfaceC2312t8, InterfaceC2312t8 interfaceC2312t82) {
        if (interfaceC2312t8 != null) {
            if (interfaceC2312t82 != null) {
                if (((W7) interfaceC2312t8).f30058a == interfaceC2312t82 && !P(interfaceC2312t8)) {
                    Trace.endSection();
                    return;
                } else if (interfaceC2312t8 == ((W7) interfaceC2312t82).f30058a && !P(interfaceC2312t82)) {
                    Q(interfaceC2312t82);
                    return;
                }
            }
            O(interfaceC2312t8);
        }
        if (interfaceC2312t82 != null) {
            N(interfaceC2312t82);
        }
    }

    public static String M(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e10) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String u = C.u(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(u), (Throwable) e10);
            String name2 = e10.getClass().getName();
            StringBuilder sb2 = new StringBuilder(u.length() + 8 + name2.length() + 1);
            B.z(sb2, "<", u, " threw ", name2);
            sb2.append(">");
            return sb2.toString();
        }
    }

    public static void N(InterfaceC2312t8 interfaceC2312t8) {
        W7 w72;
        if (P(interfaceC2312t8) || (w72 = ((W7) interfaceC2312t8).f30058a) == null) {
            Trace.beginSection(((W7) interfaceC2312t8).f30060c);
            Q(interfaceC2312t8);
        } else {
            N(w72);
            Q(interfaceC2312t8);
        }
    }

    public static void O(InterfaceC2312t8 interfaceC2312t8) {
        if (!P(interfaceC2312t8)) {
            W7 w72 = (W7) interfaceC2312t8;
            if (w72.f30058a != null) {
                Trace.endSection();
                O(w72.f30058a);
                return;
            }
        }
        Trace.endSection();
        Trace.endSection();
    }

    public static boolean P(InterfaceC2312t8 interfaceC2312t8) {
        return ((W7) interfaceC2312t8).f30062e != Thread.currentThread();
    }

    public static void Q(InterfaceC2312t8 interfaceC2312t8) {
        String str = ((W7) interfaceC2312t8).f30061d;
        AtomicReference atomicReference = AbstractC2173f8.f30202a;
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static final void a(InterfaceC4344b injector, String key, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(injector, "injector");
        Intrinsics.d(key, "key");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(411804684);
        int i11 = (c3507s.f(injector) ? 4 : 2) | i10 | (c3507s.f(key) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            e eVar = new e(injector);
            String concat = "CardHolderNameViewModel-".concat(key);
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            d dVar = (d) AbstractC4629a.i(w.f50902a.b(H7.b.class), a2, concat, eVar, a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            boolean z5 = dVar instanceof I7.a;
            String str = z5 ? "card_number_input" : dVar instanceof H7.b ? "card_holder_name_input" : dVar instanceof L7.a ? "expiry_date_input" : dVar instanceof J7.a ? "cvv_input" : null;
            if (z5) {
                c3507s.W(-1386530849);
                l.g((I7.a) dVar, c3507s, 0);
                c3507s.p(false);
            } else {
                c3507s.W(-1386447707);
                C1135a y6 = dVar.y();
                Y9.a x10 = dVar.x();
                boolean h6 = c3507s.h(dVar);
                Object K5 = c3507s.K();
                h0.W w6 = C3498n.f45850a;
                if (h6 || K5 == w6) {
                    K5 = new C0230c(dVar, 1);
                    c3507s.g0(K5);
                }
                InterfaceC0851g interfaceC0851g = (InterfaceC0851g) K5;
                boolean h10 = c3507s.h(dVar);
                Object K9 = c3507s.K();
                if (h10 || K9 == w6) {
                    K9 = new C0230c(dVar, 2);
                    c3507s.g0(K9);
                }
                k.e(y6, x10, (Function1) ((InterfaceC0851g) K9), (Function1) interfaceC0851g, str, c3507s, 0, 0);
                c3507s.p(false);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H7.a(injector, key, i10, 0);
        }
    }

    public static final void b(C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1580503810);
        if (c3507s.N(i10 & 1, (i10 & 3) != 2)) {
            Object K5 = c3507s.K();
            h0.W w6 = C3498n.f45850a;
            if (K5 == w6) {
                C3224a c3224a = V8.a.f16904e;
                A8.a aVar = c3224a != null ? c3224a.f44247a : null;
                if (aVar == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K5 = (C2874f) ((nm.a) aVar.f693e).f53315d.a(w.f50902a.b(C2874f.class), null);
                    c3507s.g0(K5);
                } catch (Exception e10) {
                    throw new IllegalStateException(j.p("Failed to resolve dependency ", w.f50902a.b(C2874f.class).v(), ": ", e10.getMessage()));
                }
            }
            C2874f c2874f = (C2874f) K5;
            Object K9 = c3507s.K();
            if (K9 == w6) {
                C3224a c3224a2 = V8.a.f16904e;
                A8.a aVar2 = c3224a2 != null ? c3224a2.f44247a : null;
                if (aVar2 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K9 = (C2873e) ((nm.a) aVar2.f693e).f53315d.a(w.f50902a.b(C2873e.class), null);
                    c3507s.g0(K9);
                } catch (Exception e11) {
                    throw new IllegalStateException(j.p("Failed to resolve dependency ", w.f50902a.b(C2873e.class).v(), ": ", e11.getMessage()));
                }
            }
            C2873e c2873e = (C2873e) K9;
            y locale = (y) ((H0) c2874f.f41867a).getValue();
            Intrinsics.d(locale, "locale");
            String str = locale.f22955a;
            androidx.compose.runtime.e eVar = AndroidCompositionLocals_androidKt.f21098a;
            Configuration configuration = (Configuration) c3507s.j(eVar);
            String str2 = locale.f22956b;
            Locale locale2 = str2 != null ? new Locale(str, str2) : new Locale(str);
            configuration.setLocale(locale2);
            Locale.setDefault(locale2);
            C3474b.b(new C4529e[]{eVar.a(configuration), AbstractC0931u0.n.a((t) ((H0) c2873e.f41866a).getValue())}, h.d(758790082, new Aj.b(18, c2874f, c4557b), c3507s), c3507s, 56);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H(c4557b, i10, 2);
        }
    }

    public static final long c(int i10) {
        long j10 = (i10 << 32) | (0 & 4294967295L);
        int i11 = K0.a.f8781p;
        return j10;
    }

    public static final void d(W9.p labelViewItem, Function0 onCheckoutInfoClick, Function0 onToggle, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(labelViewItem, "labelViewItem");
        Intrinsics.d(onCheckoutInfoClick, "onCheckoutInfoClick");
        Intrinsics.d(onToggle, "onToggle");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1872988782);
        int i11 = (c3507s.f(labelViewItem) ? 4 : 2) | i10 | (c3507s.h(onCheckoutInfoClick) ? 32 : 16) | (c3507s.h(onToggle) ? 256 : 128);
        if (!c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            c3507s.Q();
        } else if (StringsKt.w1((CharSequence) labelViewItem.f17849b.f18696a.getValue(), "<checkout>", false)) {
            c3507s.W(-2006078365);
            h(labelViewItem, onCheckoutInfoClick, onToggle, c3507s, i11 & 1022);
            c3507s.p(false);
        } else {
            c3507s.W(-2005900456);
            g(labelViewItem, c3507s, i11 & 14);
            c3507s.p(false);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new i(labelViewItem, onCheckoutInfoClick, onToggle, i10, 0);
        }
    }

    public static final void e(boolean z5, EnumC4473j enumC4473j, C1067V c1067v, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        y0 d7;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1344558920);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.g(z5) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.d(enumC4473j.ordinal()) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(c1067v) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            int i12 = i11 & 14;
            boolean f6 = (i12 == 4) | c3507s.f(c1067v);
            Object K5 = c3507s.K();
            h0.W w6 = C3498n.f45850a;
            if (f6 || K5 == w6) {
                K5 = new C1063Q(c1067v, z5);
                c3507s.g0(K5);
            }
            i0 i0Var = (i0) K5;
            boolean h6 = (i12 == 4) | c3507s.h(c1067v);
            Object K9 = c3507s.K();
            if (h6 || K9 == w6) {
                K9 = new C1068W(c1067v, z5);
                c3507s.g0(K9);
            }
            InterfaceC1083l interfaceC1083l = (InterfaceC1083l) K9;
            boolean g8 = L.g(c1067v.o().f46638b);
            int i13 = (int) (z5 ? c1067v.o().f46638b >> 32 : c1067v.o().f46638b & 4294967295L);
            Z z6 = c1067v.f19484d;
            float f10 = BitmapDescriptorFactory.HUE_RED;
            if (z6 != null && (d7 = z6.d()) != null) {
                J j10 = d7.f11994a;
                if (i13 >= 0) {
                    I i14 = j10.f41635a;
                    C2843n c2843n = j10.f41636b;
                    if (i14.f41625a.f41673b.length() != 0) {
                        int min = Math.min(c2843n.d(i13), Math.min(c2843n.f41690b - 1, c2843n.f41694f - 1));
                        if (i13 <= c2843n.c(min, false)) {
                            c2843n.m(min);
                            ArrayList arrayList = c2843n.f41696h;
                            d1.p pVar = (d1.p) arrayList.get(D.e(min, arrayList));
                            C2830a c2830a = pVar.f41699a;
                            int i15 = min - pVar.f41702d;
                            C3168q c3168q = c2830a.f41657d;
                            f10 = c3168q.e(i15) - c3168q.g(i15);
                        }
                    }
                }
            }
            float f11 = f10;
            boolean h10 = c3507s.h(i0Var);
            Object K10 = c3507s.K();
            if (h10 || K10 == w6) {
                K10 = new C0239l(6, i0Var);
                c3507s.g0(K10);
            }
            Hf.c.f(interfaceC1083l, z5, enumC4473j, g8, 0L, f11, M0.J.a(C4834o.f54997a, i0Var, (PointerInputEventHandler) K10), c3507s, (i11 << 3) & 1008);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new o(z5, enumC4473j, c1067v, i10);
        }
    }

    public static final void f(final DiComponent di2, final P9.l navControllerWrapper, final Function2 function2, final Kj.o oVar, final Function2 function22, final Function0 function0, final Function0 function02, InterfaceC3500o interfaceC3500o, final int i10) {
        C3507s c3507s;
        SavedCardRowItem savedCardRowItem;
        q qVar;
        Intrinsics.d(di2, "di");
        Intrinsics.d(navControllerWrapper, "navControllerWrapper");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(403558166);
        int i11 = (c3507s2.h(function02) ? 1048576 : 524288) | i10 | (c3507s2.f(di2) ? 4 : 2) | (c3507s2.h(navControllerWrapper) ? 32 : 16) | (c3507s2.h(function2) ? 256 : 128) | (c3507s2.h(oVar) ? 2048 : 1024) | (c3507s2.h(function22) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | (c3507s2.h(function0) ? 131072 : 65536);
        if (c3507s2.N(i11 & 1, (599187 & i11) != 599186)) {
            P9.j kmpRememberMeClickHandler = di2.kmpRememberMeClickHandler();
            boolean h6 = c3507s2.h(navControllerWrapper);
            Object K5 = c3507s2.K();
            h0.W w6 = C3498n.f45850a;
            if (h6 || K5 == w6) {
                final int i12 = 0;
                K5 = new Function0() { // from class: R9.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i12) {
                            case 0:
                                com.checkout.components.rememberme.model.c route = com.checkout.components.rememberme.model.c.INSTANCE;
                                P9.l lVar = navControllerWrapper;
                                lVar.getClass();
                                Intrinsics.d(route, "route");
                                AbstractC0990u.k(lVar.f12418a, route, null, 6);
                                break;
                            default:
                                com.checkout.components.rememberme.model.c route2 = com.checkout.components.rememberme.model.c.INSTANCE;
                                P9.l lVar2 = navControllerWrapper;
                                lVar2.getClass();
                                Intrinsics.d(route2, "route");
                                AbstractC0990u.k(lVar2.f12418a, route2, null, 6);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                };
                c3507s2.g0(K5);
            }
            Function0 navigator = (Function0) K5;
            kmpRememberMeClickHandler.getClass();
            Intrinsics.d(navigator, "navigator");
            kmpRememberMeClickHandler.f12414c = navigator;
            String valueOf = String.valueOf(di2.hashCode());
            r rVar = new r(di2, function2, oVar, function22, function0, function02);
            n0 a2 = AbstractC4902a.a(c3507s2);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            c3507s = c3507s2;
            q qVar2 = (q) AbstractC4629a.i(w.f50902a.b(q.class), a2, valueOf, rVar, a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            C3434V c3434v = qVar2.f13914R;
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(qVar2.f13913Q, c3507s, 0);
            boolean z5 = (i11 & 14) == 4;
            Object K9 = c3507s.K();
            if (z5 || K9 == w6) {
                F9.c config = di2.config();
                K9 = Boolean.valueOf(config != null ? config.f5008e : true);
                c3507s.g0(K9);
            }
            boolean booleanValue = ((Boolean) K9).booleanValue();
            F9.i iVar = (F9.i) b7.getValue();
            if (iVar == null) {
                c3507s.W(789323360);
                c3507s.p(false);
            } else {
                c3507s.W(789323361);
                boolean z6 = iVar.f5054k;
                DesignTokens designTokens = di2.designTokens();
                CheckoutKMPRememberMe kmpRememberMe = di2.kmpRememberMe();
                W9.p e10 = di2.styleProvider().e();
                String str = iVar.f5044a;
                W9.p pVar = iVar.f5047d;
                W9.p pVar2 = iVar.f5045b;
                W9.a aVar = iVar.f5048e;
                Z9.c cVar = iVar.f5051h;
                List list = iVar.f5052i;
                SavedCardRowItem savedCardRowItem2 = iVar.f5053j;
                boolean h10 = c3507s.h(qVar2);
                Object K10 = c3507s.K();
                if (h10 || K10 == w6) {
                    savedCardRowItem = savedCardRowItem2;
                    K10 = new C5043e(0, 8, q.class, qVar2, "onPayButtonClick", "onPayButtonClick$rememberme_standardRelease()Lkotlinx/coroutines/Job;");
                    qVar = qVar2;
                    c3507s.g0(K10);
                } else {
                    savedCardRowItem = savedCardRowItem2;
                    qVar = qVar2;
                }
                Function0 function03 = (Function0) K10;
                boolean h11 = c3507s.h(qVar);
                Object K11 = c3507s.K();
                if (h11 || K11 == w6) {
                    K11 = new D.I(0, qVar, q.class, "onLogoutClick", "onLogoutClick$rememberme_standardRelease()V", 0, 26);
                    c3507s.g0(K11);
                }
                InterfaceC0851g interfaceC0851g = (InterfaceC0851g) K11;
                W9.p pVar3 = iVar.f5049f;
                boolean z10 = iVar.f5050g;
                boolean h12 = c3507s.h(qVar);
                Object K12 = c3507s.K();
                if (h12 || K12 == w6) {
                    K12 = new O2(1, qVar, q.class, "onDefaultPaymentCheckedChange", "onDefaultPaymentCheckedChange$rememberme_standardRelease(Z)V", 0, 25);
                    c3507s.g0(K12);
                }
                InterfaceC0851g interfaceC0851g2 = (InterfaceC0851g) K12;
                W9.p pVar4 = iVar.f5046c;
                boolean h13 = c3507s.h(navControllerWrapper);
                Object K13 = c3507s.K();
                if (h13 || K13 == w6) {
                    final int i13 = 1;
                    K13 = new Function0() { // from class: R9.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i13) {
                                case 0:
                                    com.checkout.components.rememberme.model.c route = com.checkout.components.rememberme.model.c.INSTANCE;
                                    P9.l lVar = navControllerWrapper;
                                    lVar.getClass();
                                    Intrinsics.d(route, "route");
                                    AbstractC0990u.k(lVar.f12418a, route, null, 6);
                                    break;
                                default:
                                    com.checkout.components.rememberme.model.c route2 = com.checkout.components.rememberme.model.c.INSTANCE;
                                    P9.l lVar2 = navControllerWrapper;
                                    lVar2.getClass();
                                    Intrinsics.d(route2, "route");
                                    AbstractC0990u.k(lVar2.f12418a, route2, null, 6);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    c3507s.g0(K13);
                }
                i(designTokens, z6, kmpRememberMe, e10, (Function0) K13, str, pVar, pVar2, cVar, list, savedCardRowItem, function03, pVar4, booleanValue, (Function1) interfaceC0851g2, h.d(-2008873787, new C0358t(8, qVar), c3507s), z10, aVar, pVar3, (Function0) interfaceC0851g, c3434v, c3507s, (DesignTokens.$stable << 3) | (CheckoutKMPRememberMe.$stable << 9), SavedCardRowItem.$stable << 9, 6);
                c3507s.p(false);
            }
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2(navControllerWrapper, function2, oVar, function22, function0, function02, i10) { // from class: R9.j

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ P9.l f13873b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function2 f13874c;

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Kj.o f13875d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function2 f13876e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f13877f;

                /* renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function0 f13878g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int t9 = C3474b.t(1);
                    Zl.b.f(DiComponent.this, this.f13873b, this.f13874c, this.f13875d, this.f13876e, this.f13877f, this.f13878g, (InterfaceC3500o) obj, t9);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void g(W9.p pVar, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-120919662);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            Ol.d.c(pVar.f17848a, pVar.f17849b, c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.g(i10, 0, pVar);
        }
    }

    public static final void h(W9.p pVar, Function0 function0, Function0 function02, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C2833d c2833d;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1745948610);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(function0) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(function02) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            M m = pVar.f17848a.f19889f;
            if (m == null) {
                c3507s.W(-1475591543);
                m = (M) c3507s.j(E1.f43192a);
            } else {
                c3507s.W(-1475592907);
            }
            c3507s.p(false);
            String str = (String) pVar.f17849b.f18696a.getValue();
            long b7 = m.b();
            int E12 = StringsKt.E1(str, "<checkout>", 0, false, 6);
            int E13 = StringsKt.E1(str, "</checkout>", 0, false, 6);
            C2833d c2833d2 = new C2833d();
            if (E12 == -1 || E13 == -1 || E13 < E12) {
                c2833d = c2833d2;
                c2833d.b(str);
            } else {
                int i12 = E12 + 10;
                String substring = str.substring(0, E12);
                Intrinsics.c(substring, "substring(...)");
                c2833d2.b(substring);
                c2833d2.e("checkout", "checkout");
                c2833d = c2833d2;
                int f6 = c2833d.f(new E(b7, 0L, (s) null, (h1.o) null, (h1.p) null, (AbstractC3530i) null, (String) null, 0L, (C4464a) null, (o1.p) null, (k1.b) null, 0L, C4475l.f53340c, (P) null, 61438));
                try {
                    String substring2 = str.substring(i12, E13);
                    Intrinsics.c(substring2, "substring(...)");
                    c2833d.b(substring2);
                    Unit unit = Unit.INSTANCE;
                    c2833d.d(f6);
                    c2833d.c();
                    String substring3 = str.substring(E13 + 11);
                    Intrinsics.c(substring3, "substring(...)");
                    c2833d.b(substring3);
                } catch (Throwable th2) {
                    c2833d.d(f6);
                    throw th2;
                }
            }
            C2836g g8 = c2833d.g();
            C1138d c1138d = pVar.f17848a;
            InterfaceC4837r interfaceC4837r = c1138d.f19884a;
            boolean z5 = c1138d.f19886c;
            int i13 = c1138d.f19885b;
            int i14 = c1138d.f19887d;
            Function1 function1 = c1138d.f19888e;
            boolean f10 = ((i11 & 112) == 32) | c3507s.f(g8) | ((i11 & 896) == 256);
            Object K5 = c3507s.K();
            if (f10 || K5 == C3498n.f45850a) {
                K5 = new C0124a(g8, function0, function02, 1);
                c3507s.g0(K5);
            }
            P.W.e(g8, interfaceC4837r, m, z5, i13, i14, function1, (Function1) K5, c3507s, 0, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h((Object) pVar, (Object) function0, (Object) function02, i10, 0);
        }
    }

    public static final void i(DesignTokens designTokens, boolean z5, CheckoutKMPRememberMe checkoutKMPRememberMe, W9.p pVar, Function0 function0, String str, W9.p pVar2, W9.p pVar3, Z9.c cVar, List list, SavedCardRowItem savedCardRowItem, Function0 function02, W9.p pVar4, boolean z6, Function1 function1, C4557b c4557b, boolean z10, W9.a aVar, W9.p pVar5, Function0 function03, j0 j0Var, InterfaceC3500o interfaceC3500o, int i10, int i11, int i12) {
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        Function0 function04;
        int i15;
        int i16;
        C3507s c3507s;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(1545061954);
        if ((i10 & 6) == 0) {
            z11 = z5;
            i13 = i10 | (c3507s2.g(z11) ? 4 : 2);
        } else {
            z11 = z5;
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= (i10 & 64) == 0 ? c3507s2.f(designTokens) : c3507s2.h(designTokens) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            z12 = z6;
            i13 |= c3507s2.g(z12) ? 256 : 128;
        } else {
            z12 = z6;
        }
        if ((i10 & 3072) == 0) {
            i13 |= (i10 & 4096) == 0 ? c3507s2.f(checkoutKMPRememberMe) : c3507s2.h(checkoutKMPRememberMe) ? 2048 : 1024;
        }
        int i17 = i10 & 24576;
        int i18 = JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        if (i17 == 0) {
            i13 |= (32768 & i10) == 0 ? c3507s2.f(pVar) : c3507s2.h(pVar) ? 16384 : 8192;
        }
        if ((i10 & 196608) == 0) {
            i14 = 196608;
            function04 = function0;
            i13 |= c3507s2.h(function04) ? 131072 : 65536;
        } else {
            i14 = 196608;
            function04 = function0;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c3507s2.f(str) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= (i10 & 16777216) == 0 ? c3507s2.f(pVar2) : c3507s2.h(pVar2) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= (i10 & 134217728) == 0 ? c3507s2.f(pVar3) : c3507s2.h(pVar3) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i13 |= (i10 & 1073741824) == 0 ? c3507s2.f(pVar4) : c3507s2.h(pVar4) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i15 = i11 | ((i11 & 8) == 0 ? c3507s2.f(aVar) : c3507s2.h(aVar) ? 4 : 2);
        } else {
            i15 = i11;
        }
        if ((i11 & 48) == 0) {
            i15 |= (i11 & 64) == 0 ? c3507s2.f(cVar) : c3507s2.h(cVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i15 |= c3507s2.h(list) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i15 |= (i11 & 4096) == 0 ? c3507s2.f(savedCardRowItem) : c3507s2.h(savedCardRowItem) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            if (c3507s2.h(function02)) {
                i18 = 16384;
            }
            i15 |= i18;
        }
        if ((i11 & i14) == 0) {
            i15 |= c3507s2.h(function03) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i15 |= c3507s2.h(j0Var) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i15 |= (i11 & 16777216) == 0 ? c3507s2.f(pVar5) : c3507s2.h(pVar5) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i15 |= c3507s2.g(z10) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i15 |= c3507s2.h(function1) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i16 = i12 | (c3507s2.h(c4557b) ? 4 : 2);
        } else {
            i16 = i12;
        }
        if (c3507s2.N(i13 & 1, ((i13 & 306783379) == 306783378 && (i15 & 306783379) == 306783378 && (i16 & 3) == 2) ? false : true)) {
            InterfaceC4837r a2 = androidx.compose.ui.platform.a.a(C4834o.f54997a, "rm_wallet_screen");
            C0475s a10 = I.r.a(AbstractC0467j.g(16), C4822c.m, c3507s2, 6);
            int hashCode = Long.hashCode(c3507s2.f45926T);
            InterfaceC3489i0 l10 = c3507s2.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, a2);
            C0876k c0876k = InterfaceC0877l.f14859d0;
            c0876k.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s2.Z();
            if (c3507s2.f45925S) {
                c3507s2.k(c0874j);
            } else {
                c3507s2.j0();
            }
            C0872i d7 = q1.q.d(c0876k, c3507s2, a10, c3507s2, l10);
            if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                q1.s.b(hashCode, c3507s2, hashCode, d7);
            }
            C3474b.q(c3507s2, c2, C0876k.f14847d);
            int i19 = i13 >> 3;
            int i20 = i15 << 21;
            int i21 = i15 >> 15;
            Rj.J.e(designTokens, z12, checkoutKMPRememberMe, pVar, function04, str, pVar2, pVar3, cVar, list, savedCardRowItem, function03, pVar5, z10, function1, c4557b, z11, aVar, pVar4, function02, j0Var, c3507s2, DesignTokens.$stable | (i19 & 14) | (i19 & 112) | (CheckoutKMPRememberMe.$stable << 6) | (i19 & 896) | (i19 & 7168) | (i19 & 57344) | (i19 & 458752) | (3670016 & i19) | (29360128 & i19) | (234881024 & i20) | (1879048192 & i20), SavedCardRowItem.$stable | ((i15 >> 9) & 14) | ((i15 >> 12) & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i16 << 15) & 458752) | ((i13 << 18) & 3670016) | (29360128 & i20) | (i19 & 234881024) | ((i15 << 15) & 1879048192), (i15 >> 18) & 14);
            c3507s = c3507s2;
            c3507s.p(true);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new R9.g(z5, designTokens, z6, checkoutKMPRememberMe, pVar, function0, str, pVar2, pVar3, pVar4, aVar, cVar, list, savedCardRowItem, function02, function03, j0Var, pVar5, z10, function1, c4557b, i10, i11, i12);
        }
    }

    public static final List j(Throwable th2) {
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
    }

    public static c k() {
        if (c.f11569e) {
            return new c();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9 A[Catch: all -> 0x009d, TRY_ENTER, TryCatch #1 {all -> 0x009d, blocks: (B:23:0x004c, B:31:0x0099, B:33:0x00a9, B:41:0x00bf, B:42:0x00c2, B:25:0x0073, B:27:0x008f, B:38:0x009f), top: B:22:0x004c, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap l(android.app.Activity r9, io.sentry.ILogger r10, io.sentry.android.core.N r11) {
        /*
            boolean r0 = r9.isFinishing()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto Ld5
            boolean r0 = r9.isDestroyed()
            if (r0 != 0) goto Ld5
            android.view.Window r9 = r9.getWindow()
            if (r9 != 0) goto L1e
            io.sentry.SentryLevel r9 = io.sentry.SentryLevel.DEBUG
            java.lang.String r11 = "Activity window is null, not taking screenshot."
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10.n(r9, r11, r0)
            return r1
        L1e:
            android.view.View r0 = r9.peekDecorView()
            if (r0 != 0) goto L2e
            io.sentry.SentryLevel r9 = io.sentry.SentryLevel.DEBUG
            java.lang.String r11 = "DecorView is null, not taking screenshot."
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10.n(r9, r11, r0)
            return r1
        L2e:
            android.view.View r0 = r0.getRootView()
            if (r0 != 0) goto L3e
            io.sentry.SentryLevel r9 = io.sentry.SentryLevel.DEBUG
            java.lang.String r11 = "Root view is null, not taking screenshot."
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10.n(r9, r11, r0)
            return r1
        L3e:
            int r3 = r0.getWidth()
            if (r3 <= 0) goto Lcb
            int r3 = r0.getHeight()
            if (r3 > 0) goto L4c
            goto Lcb
        L4c:
            int r3 = r0.getWidth()     // Catch: java.lang.Throwable -> L9d
            int r0 = r0.getHeight()     // Catch: java.lang.Throwable -> L9d
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Throwable -> L9d
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r3, r0, r4)     // Catch: java.lang.Throwable -> L9d
            java.util.concurrent.CountDownLatch r3 = new java.util.concurrent.CountDownLatch     // Catch: java.lang.Throwable -> L9d
            r4 = 1
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L9d
            r11.getClass()     // Catch: java.lang.Throwable -> L9d
            android.os.HandlerThread r11 = new android.os.HandlerThread     // Catch: java.lang.Throwable -> L9d
            java.lang.String r5 = "SentryScreenshot"
            r11.<init>(r5)     // Catch: java.lang.Throwable -> L9d
            r11.start()     // Catch: java.lang.Throwable -> L9d
            java.util.concurrent.atomic.AtomicInteger r5 = new java.util.concurrent.atomic.AtomicInteger     // Catch: java.lang.Throwable -> L9d
            r6 = -1
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L9d
            android.os.Handler r6 = new android.os.Handler     // Catch: java.lang.Throwable -> L97
            android.os.Looper r7 = r11.getLooper()     // Catch: java.lang.Throwable -> L97
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L97
            io.sentry.android.core.internal.util.l r7 = new io.sentry.android.core.internal.util.l     // Catch: java.lang.Throwable -> L97
            r8 = 0
            r7.<init>(r8, r5, r3)     // Catch: java.lang.Throwable -> L97
            android.view.PixelCopy.request(r9, r0, r7, r6)     // Catch: java.lang.Throwable -> L97
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L97
            r6 = 1000(0x3e8, double:4.94E-321)
            boolean r9 = r3.await(r6, r9)     // Catch: java.lang.Throwable -> L97
            if (r9 == 0) goto L99
            int r9 = r5.get()     // Catch: java.lang.Throwable -> L97
            if (r9 != 0) goto L99
            r2 = r4
            goto L99
        L97:
            r9 = move-exception
            goto L9f
        L99:
            r11.quit()     // Catch: java.lang.Throwable -> L9d
            goto La7
        L9d:
            r9 = move-exception
            goto Lc3
        L9f:
            io.sentry.SentryLevel r3 = io.sentry.SentryLevel.ERROR     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r4 = "Taking screenshot using PixelCopy failed."
            r10.j(r3, r4, r9)     // Catch: java.lang.Throwable -> Lbe
            goto L99
        La7:
            if (r2 != 0) goto Lbd
            io.sentry.SentryLevel r9 = io.sentry.SentryLevel.WARNING     // Catch: java.lang.Throwable -> L9d
            java.lang.String r11 = "PixelCopy failed for screenshot capture (result=%d)."
            int r0 = r5.get()     // Catch: java.lang.Throwable -> L9d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L9d
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L9d
            r10.n(r9, r11, r0)     // Catch: java.lang.Throwable -> L9d
            return r1
        Lbd:
            return r0
        Lbe:
            r9 = move-exception
            r11.quit()     // Catch: java.lang.Throwable -> L9d
            throw r9     // Catch: java.lang.Throwable -> L9d
        Lc3:
            io.sentry.SentryLevel r11 = io.sentry.SentryLevel.ERROR
            java.lang.String r0 = "Taking screenshot failed."
            r10.j(r11, r0, r9)
            return r1
        Lcb:
            io.sentry.SentryLevel r9 = io.sentry.SentryLevel.DEBUG
            java.lang.String r11 = "View's width and height is zeroed, not taking screenshot."
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10.n(r9, r11, r0)
            return r1
        Ld5:
            io.sentry.SentryLevel r9 = io.sentry.SentryLevel.DEBUG
            java.lang.String r11 = "Activity isn't valid, not taking screenshot."
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10.n(r9, r11, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Zl.b.l(android.app.Activity, io.sentry.ILogger, io.sentry.android.core.N):android.graphics.Bitmap");
    }

    public static Object m(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(b.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static void n(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                Log.e("IOUtil", "closeSecure IOException");
            }
        }
    }

    public static Rj.J p(int i10) {
        if (i10 != 0 && i10 == 1) {
            return new Tc.d();
        }
        return new Tc.i();
    }

    public static final String q(String hash) {
        Intrinsics.d(hash, "hash");
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + hash + "')";
    }

    public static String r(Object value, String str) {
        Intrinsics.d(value, "value");
        return str + " value: " + value;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x008a, code lost:
    
        if (r8.length() > 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x006b, code lost:
    
        if (r7.length() > 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x004c, code lost:
    
        if (r3.length() > 0) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Yg.b s(org.json.JSONObject r22) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Zl.b.s(org.json.JSONObject):Yg.b");
    }

    public static C1627h0 t(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLngBounds");
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        return new C1627h0((String) obj, (C1646r0) obj2, (C1648s0) obj3, (List) obj4);
    }

    public static ei.e u(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        return new ei.e(booleanValue, ((Boolean) obj2).booleanValue(), (Long) list.get(2));
    }

    public static Yg.b v(Map map) {
        String str;
        n nVar;
        Yg.p pVar;
        String obj;
        Yg.a aVar;
        Yg.a aVar2;
        int collectionSizeOrDefault;
        String str2;
        Yg.a aVar3;
        String obj2;
        String obj3;
        String obj4;
        Object obj5 = map.get("title");
        String str3 = obj5 instanceof String ? (String) obj5 : null;
        String str4 = str3 == null ? "" : str3;
        Object obj6 = map.get("collapsedTitle");
        String str5 = obj6 instanceof String ? (String) obj6 : null;
        String str6 = (str5 == null || (obj4 = StringsKt.g2(str5).toString()) == null || obj4.length() <= 0) ? null : obj4;
        Object obj7 = map.get("subtitle");
        String str7 = obj7 instanceof String ? (String) obj7 : null;
        Object obj8 = map.get("collapsedSubtitle");
        String str8 = obj8 instanceof String ? (String) obj8 : null;
        String str9 = (str8 == null || (obj3 = StringsKt.g2(str8).toString()) == null || obj3.length() <= 0) ? null : obj3;
        Object obj9 = map.get("collapsedSubtitleColor");
        String str10 = obj9 instanceof String ? (String) obj9 : null;
        String str11 = (str10 == null || (obj2 = StringsKt.g2(str10).toString()) == null || obj2.length() <= 0) ? null : obj2;
        Object obj10 = map.get("progressBar");
        Map map2 = obj10 instanceof Map ? (Map) obj10 : null;
        if (map2 != null) {
            Object obj11 = map2.get("segments");
            List list = obj11 instanceof List ? (List) obj11 : null;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            Object obj12 = map2.get("lightColor");
            String str12 = obj12 instanceof String ? (String) obj12 : null;
            Object obj13 = map2.get("darkColor");
            String str13 = obj13 instanceof String ? (String) obj13 : null;
            Object obj14 = map2.get("inactiveLightColor");
            String str14 = obj14 instanceof String ? (String) obj14 : null;
            Object obj15 = map2.get("inactiveDarkColor");
            String str15 = obj15 instanceof String ? (String) obj15 : null;
            Object obj16 = map2.get("lastIcon");
            Map map3 = obj16 instanceof Map ? (Map) obj16 : null;
            if (map3 != null) {
                Object obj17 = map3.get("name");
                String str16 = obj17 instanceof String ? (String) obj17 : null;
                if (str16 == null) {
                    str16 = "";
                }
                aVar2 = new Yg.a(str16);
            } else {
                aVar2 = new Yg.a("locationPinFilled");
            }
            Yg.a aVar4 = aVar2;
            List<Map> list2 = list;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            for (Map map4 : list2) {
                Intrinsics.d(map4, "map");
                Object obj18 = map4.get("icon");
                Map map5 = obj18 instanceof Map ? (Map) obj18 : null;
                if (map5 != null) {
                    Object obj19 = map5.get("name");
                    str2 = str4;
                    String str17 = obj19 instanceof String ? (String) obj19 : null;
                    if (str17 == null) {
                        str17 = "";
                    }
                    aVar3 = new Yg.a(str17);
                } else {
                    str2 = str4;
                    aVar3 = new Yg.a("");
                }
                Yg.a aVar5 = aVar3;
                Object obj20 = map4.get("startTimestamp");
                Number number = obj20 instanceof Number ? (Number) obj20 : null;
                Double valueOf = number != null ? Double.valueOf(number.doubleValue()) : null;
                Object obj21 = map4.get("endTimestamp");
                Number number2 = obj21 instanceof Number ? (Number) obj21 : null;
                Double valueOf2 = number2 != null ? Double.valueOf(number2.doubleValue()) : null;
                Object obj22 = map4.get("flex");
                Number number3 = obj22 instanceof Number ? (Number) obj22 : null;
                Integer valueOf3 = number3 != null ? Integer.valueOf(number3.intValue()) : null;
                Object obj23 = map4.get("isCompleted");
                arrayList.add(new Yg.o(aVar5, valueOf, valueOf2, valueOf3, obj23 instanceof Boolean ? (Boolean) obj23 : null));
                str4 = str2;
            }
            str = str4;
            nVar = new n(str12, str13, str14, str15, aVar4, arrayList);
        } else {
            str = str4;
            nVar = null;
        }
        Object obj24 = map.get("statusBanner");
        Map map6 = obj24 instanceof Map ? (Map) obj24 : null;
        if (map6 != null) {
            Object obj25 = map6.get("text");
            String str18 = obj25 instanceof String ? (String) obj25 : null;
            if (str18 == null) {
                str18 = "";
            }
            Object obj26 = map6.get("icon");
            Map map7 = obj26 instanceof Map ? (Map) obj26 : null;
            if (map7 != null) {
                Object obj27 = map7.get("name");
                String str19 = obj27 instanceof String ? (String) obj27 : null;
                aVar = new Yg.a(str19 != null ? str19 : "");
            } else {
                aVar = null;
            }
            pVar = new Yg.p(str18, aVar);
        } else {
            pVar = null;
        }
        Object obj28 = map.get("vendorLogoUrl");
        String str20 = obj28 instanceof String ? (String) obj28 : null;
        return new Yg.b(str, str6, str7, str9, str11, nVar, pVar, (str20 == null || (obj = StringsKt.g2(str20).toString()) == null || obj.length() <= 0) ? null : obj);
    }

    public static Zb.a w(Activity activity) {
        return new Zb.a(activity, Bb.a.m, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public static gh.b x() {
        return (gh.b) gh.b.f45357d.getValue();
    }

    public static final ViewParent y(View view) {
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(R.id.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static void z(Display display, Point point) {
        display.getRealSize(point);
    }

    public abstract b G(String str, Function1 function1);

    public abstract Object o();
}
