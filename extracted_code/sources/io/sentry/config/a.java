package io.sentry.config;

import A.AbstractC0032a;
import A.B;
import A.s0;
import A0.T;
import B.C0174z0;
import B.L;
import C2.AbstractC0209b;
import C2.y;
import D.C0230c;
import D.C0248v;
import E3.h;
import E6.v;
import F6.f;
import Fi.C0386k;
import Fi.C0387l;
import I.AbstractC0467j;
import I.C0459b;
import I.C0460c;
import I.C0462e;
import I.C0465h;
import I.C0475s;
import I.C0476t;
import I.E;
import I.G;
import I.g0;
import I.i0;
import I.r;
import I9.n;
import J9.l;
import J9.s;
import L6.x;
import M0.C0585d;
import Pk.m;
import Rh.C;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.C0871h0;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.C0885u;
import S0.F0;
import S0.InterfaceC0877l;
import S0.InterfaceC0879n;
import T0.AbstractC0931u0;
import U.i;
import Uj.o0;
import W9.p;
import a.AbstractC1046a;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.n0;
import b9.C1485E;
import ci.C1646r0;
import ci.Q;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.rememberme.di.DiComponent;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.talabat.R;
import d1.D;
import d1.M;
import d9.AbstractC2870b;
import d9.C2876h;
import da.AbstractC2879c;
import e0.AbstractC3106f1;
import e0.C3088B;
import em.C3224a;
import f1.InterfaceC3250d;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import h1.C3515A;
import h1.InterfaceC3529h;
import h1.q;
import h9.C3560d;
import hd.q0;
import java.io.InputStream;
import java.lang.reflect.Proxy;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import jc.g;
import ji.C3957g;
import kd.AbstractC4036d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlin.text.StringsKt;
import o2.C4479d;
import oi.C4529e;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import p8.C4566b;
import p9.C4573g;
import p9.InterfaceC4576j;
import q1.AbstractC4629a;
import q1.C4634f;
import q1.InterfaceC4633e;
import q1.t;
import s8.AbstractC4790a;
import s8.AbstractC4791b;
import t0.AbstractC4820a;
import t0.AbstractC4836q;
import t0.C4822c;
import t0.C4827h;
import t0.C4828i;
import t0.C4834o;
import t0.InterfaceC4837r;
import t2.C4843a;
import t8.AbstractC4864c;
import u2.AbstractC4902a;
import x8.AbstractC5192a;

/* loaded from: classes4.dex */
public abstract class a implements InterfaceC3250d {
    public static int A(int i10, int i11) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i11 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i12 = i10 / i11;
        int i13 = i10 - (i11 * i12);
        if (i13 == 0) {
            return i12;
        }
        int i14 = ((i10 ^ i11) >> 31) | 1;
        switch (AbstractC4036d.f50651a[roundingMode.ordinal()]) {
            case 1:
                g.l(i13 == 0);
                return i12;
            case 2:
                return i12;
            case 3:
                if (i14 >= 0) {
                    return i12;
                }
                break;
            case 4:
                break;
            case 5:
                if (i14 <= 0) {
                    return i12;
                }
                break;
            case 6:
            case 7:
            case 8:
                int abs = Math.abs(i13);
                int abs2 = abs - (Math.abs(i11) - abs);
                if (abs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i12;
                }
                if (abs2 <= 0) {
                    return i12;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i12 + i14;
    }

    public static Z.b B(Z.b bVar, t tVar, M m, InterfaceC4633e interfaceC4633e, InterfaceC3529h interfaceC3529h) {
        if (bVar != null && tVar == bVar.f18969a && Intrinsics.areEqual(D.h(m, tVar), bVar.f18970b) && interfaceC4633e.getDensity() == bVar.f18971c.f54244a && interfaceC3529h == bVar.f18972d) {
            return bVar;
        }
        Z.b bVar2 = Z.b.f18968h;
        if (bVar2 != null && tVar == bVar2.f18969a && Intrinsics.areEqual(D.h(m, tVar), bVar2.f18970b) && interfaceC4633e.getDensity() == bVar2.f18971c.f54244a && interfaceC3529h == bVar2.f18972d) {
            return bVar2;
        }
        Z.b bVar3 = new Z.b(tVar, D.h(m, tVar), new C4634f(interfaceC4633e.getDensity(), interfaceC4633e.f0()), interfaceC3529h);
        Z.b.f18968h = bVar3;
        return bVar3;
    }

    public static char C(byte b7, byte b8) {
        return (char) ((b7 << 8) | (b8 & 255));
    }

    public static ai.e D(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        return new ai.e(list.get(1), list.get(2), (String) obj);
    }

    public static Q E(List list) {
        return new Q((Double) list.get(0));
    }

    public static C1646r0 F(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue = ((Double) obj).doubleValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Double");
        return new C1646r0(doubleValue, ((Double) obj2).doubleValue());
    }

    public static C3957g G(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj).longValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
        long longValue2 = ((Long) obj2).longValue();
        String str = (String) list.get(2);
        String str2 = (String) list.get(3);
        Object obj3 = list.get(4);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        return new C3957g(longValue, longValue2, str, str2, ((Boolean) obj3).booleanValue(), (Long) list.get(5), (Long) list.get(6), (Long) list.get(7), (String) list.get(8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x00bd, code lost:
    
        if ((r9 == null ? false : kotlin.jvm.internal.Intrinsics.areEqual(r8.getClass().getName(), r9)) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01be, code lost:
    
        if (r0 == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x006f, code lost:
    
        if (kotlin.text.StringsKt.w1(r10, "sentry-mask", false) == true) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003a, code lost:
    
        if (kotlin.text.StringsKt.w1(r8, "sentry-unmask", false) == true) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.sentry.android.replay.viewhierarchy.g H(android.view.View r12, io.sentry.android.replay.viewhierarchy.g r13, io.sentry.m1 r14) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.config.a.H(android.view.View, io.sentry.android.replay.viewhierarchy.g, io.sentry.m1):io.sentry.android.replay.viewhierarchy.g");
    }

    public static int J(List list, InputStream inputStream, f fVar) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new x(inputStream, fVar);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                int d7 = ((C6.e) list.get(i10)).d(inputStream, fVar);
                if (d7 != -1) {
                    return d7;
                }
            } finally {
                inputStream.reset();
            }
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType K(List list, InputStream inputStream, f fVar) {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new x(inputStream, fVar);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ImageHeaderParser$ImageType c2 = ((C6.e) list.get(i10)).c(inputStream);
                inputStream.reset();
                if (c2 != ImageHeaderParser$ImageType.UNKNOWN) {
                    return c2;
                }
            } catch (Throwable th2) {
                inputStream.reset();
                throw th2;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static ImageHeaderParser$ImageType L(List list, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ImageHeaderParser$ImageType b7 = ((C6.e) list.get(i10)).b(byteBuffer);
                AtomicReference atomicReference = Y6.c.f18667a;
                if (b7 != ImageHeaderParser$ImageType.UNKNOWN) {
                    return b7;
                }
            } catch (Throwable th2) {
                AtomicReference atomicReference2 = Y6.c.f18667a;
                throw th2;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static final Object M(m mVar, Rj.x p10) {
        Intrinsics.d(mVar, "<this>");
        Intrinsics.d(p10, "p");
        return mVar.invoke();
    }

    public static int N(int i10) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i10 <= 0) {
            throw new IllegalArgumentException(C.j(i10, "x (", ") must be > 0"));
        }
        switch (AbstractC4036d.f50651a[roundingMode.ordinal()]) {
            case 1:
                g.l((i10 > 0) & (((i10 + (-1)) & i10) == 0));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i10 - 1);
            case 6:
            case 7:
            case 8:
                int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i10);
                return (31 - numberOfLeadingZeros) + ((~(~(((-1257966797) >>> numberOfLeadingZeros) - i10))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    public static int O(int i10) {
        int i11 = i10 % 65536;
        return i11 >= 0 ? i11 : i11 + 65536;
    }

    public static final List R(String str) {
        int i10;
        Pair pair;
        Pair pair2;
        if (str == null) {
            return CollectionsKt.emptyList();
        }
        Lazy a2 = LazyKt.a(j.f50884b, new E5.c(21));
        for (int i11 = 0; i11 <= StringsKt.C1(str); i11 = i10) {
            Lazy a10 = LazyKt.a(j.f50884b, new E5.c(22));
            Integer num = null;
            i10 = i11;
            while (true) {
                if (i10 <= StringsKt.C1(str)) {
                    char charAt = str.charAt(i10);
                    if (charAt == ',') {
                        ((ArrayList) a2.getValue()).add(new C0386k(W(i11, num != null ? num.intValue() : i10, str), a10.isInitialized() ? (List) a10.getValue() : CollectionsKt.emptyList()));
                        i10++;
                    } else if (charAt != ';') {
                        i10++;
                    } else {
                        if (num == null) {
                            num = Integer.valueOf(i10);
                        }
                        int i12 = i10 + 1;
                        int i13 = i12;
                        while (i13 <= StringsKt.C1(str)) {
                            char charAt2 = str.charAt(i13);
                            if (charAt2 == ',' || charAt2 == ';') {
                                S(a10, str, i12, i13, "");
                                break;
                            }
                            if (charAt2 != '=') {
                                i13++;
                            } else {
                                int i14 = i13 + 1;
                                if (str.length() == i14) {
                                    pair2 = new Pair(Integer.valueOf(i14), "");
                                } else {
                                    char c2 = '\"';
                                    if (str.charAt(i14) == '\"') {
                                        int i15 = i13 + 2;
                                        StringBuilder sb2 = new StringBuilder();
                                        while (i15 <= StringsKt.C1(str)) {
                                            char charAt3 = str.charAt(i15);
                                            if (charAt3 == c2) {
                                                int i16 = i15 + 1;
                                                int i17 = i16;
                                                while (i17 < str.length() && str.charAt(i17) == ' ') {
                                                    i17++;
                                                }
                                                if (i17 == str.length() || str.charAt(i17) == ';' || str.charAt(i17) == ',') {
                                                    pair = new Pair(Integer.valueOf(i16), sb2.toString());
                                                    break;
                                                }
                                            }
                                            if (charAt3 != '\\' || i15 >= StringsKt.C1(str) - 2) {
                                                sb2.append(charAt3);
                                                i15++;
                                            } else {
                                                sb2.append(str.charAt(i15 + 1));
                                                i15 += 2;
                                            }
                                            c2 = '\"';
                                        }
                                        Integer valueOf = Integer.valueOf(i15);
                                        String sb3 = sb2.toString();
                                        Intrinsics.c(sb3, "toString(...)");
                                        pair = new Pair(valueOf, "\"".concat(sb3));
                                    } else {
                                        int i18 = i14;
                                        while (i18 <= StringsKt.C1(str)) {
                                            char charAt4 = str.charAt(i18);
                                            if (charAt4 == ',' || charAt4 == ';') {
                                                pair = new Pair(Integer.valueOf(i18), W(i14, i18, str));
                                                break;
                                            }
                                            i18++;
                                        }
                                        pair = new Pair(Integer.valueOf(i18), W(i14, i18, str));
                                    }
                                    pair2 = pair;
                                }
                                int intValue = ((Number) pair2.f50799a).intValue();
                                S(a10, str, i12, i13, (String) pair2.f50800b);
                                i10 = intValue;
                            }
                        }
                        S(a10, str, i12, i13, "");
                        i10 = i13;
                    }
                } else {
                    ((ArrayList) a2.getValue()).add(new C0386k(W(i11, num != null ? num.intValue() : i10, str), a10.isInitialized() ? (List) a10.getValue() : CollectionsKt.emptyList()));
                }
            }
        }
        return a2.isInitialized() ? (List) a2.getValue() : CollectionsKt.emptyList();
    }

    public static final void S(Lazy lazy, String str, int i10, int i11, String str2) {
        String W5 = W(i10, i11, str);
        if (W5.length() == 0) {
            return;
        }
        ((ArrayList) lazy.getValue()).add(new C0387l(W5, str2));
    }

    public static UUID T(byte[] bArr) {
        UUID[] uuidArr;
        y yVar = new y(bArr);
        s0 s0Var = null;
        if (yVar.f2401c >= 32) {
            yVar.M(0);
            int a2 = yVar.a();
            int m = yVar.m();
            if (m != a2) {
                AbstractC0209b.g("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a2);
            } else {
                int m6 = yVar.m();
                if (m6 != 1886614376) {
                    B.s(m6, "Atom type is not pssh: ", "PsshAtomUtil");
                } else {
                    int d7 = h.d(yVar.m());
                    if (d7 > 1) {
                        B.s(d7, "Unsupported pssh version: ", "PsshAtomUtil");
                    } else {
                        UUID uuid = new UUID(yVar.t(), yVar.t());
                        if (d7 == 1) {
                            int D10 = yVar.D();
                            uuidArr = new UUID[D10];
                            for (int i10 = 0; i10 < D10; i10++) {
                                uuidArr[i10] = new UUID(yVar.t(), yVar.t());
                            }
                        } else {
                            uuidArr = null;
                        }
                        int D11 = yVar.D();
                        int a10 = yVar.a();
                        if (D11 != a10) {
                            AbstractC0209b.g("PsshAtomUtil", "Atom data size (" + D11 + ") does not match the bytes left: " + a10);
                        } else {
                            byte[] bArr2 = new byte[D11];
                            yVar.k(0, D11, bArr2);
                            s0Var = new s0(uuid, d7, bArr2, uuidArr);
                        }
                    }
                }
            }
        }
        if (s0Var == null) {
            return null;
        }
        return (UUID) s0Var.f200b;
    }

    public static final U.g U(Function0 function0, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        View view = (View) c3507s.j(AndroidCompositionLocals_androidKt.f21103f);
        boolean f6 = c3507s.f(view);
        Object K5 = c3507s.K();
        W w6 = C3498n.f45850a;
        if (f6 || K5 == w6) {
            K5 = new U.g(view, null, function0);
            c3507s.g0(K5);
        }
        U.g gVar = (U.g) K5;
        boolean h6 = c3507s.h(gVar);
        Object K9 = c3507s.K();
        if (h6 || K9 == w6) {
            K9 = new U.a(gVar, 3);
            c3507s.g0(K9);
        }
        C3474b.d(gVar, (Function1) K9, c3507s);
        return gVar;
    }

    public static final String W(int i10, int i11, String str) {
        String substring = str.substring(i10, i11);
        Intrinsics.c(substring, "substring(...)");
        return StringsKt.g2(substring).toString();
    }

    public static void X(int i10, int i11) {
        String T7;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                T7 = g.T("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(B.j(i11, "negative size: ", new StringBuilder(String.valueOf(i11).length() + 15)));
                }
                T7 = g.T("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(T7);
        }
    }

    public static void Y(int i10, int i11, int i12) {
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            throw new IndexOutOfBoundsException((i10 < 0 || i10 > i12) ? Z(i10, i12, "start index") : (i11 < 0 || i11 > i12) ? Z(i11, i12, "end index") : g.T("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10)));
        }
    }

    public static String Z(int i10, int i11, String str) {
        if (i10 < 0) {
            return g.T("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return g.T("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(B.j(i11, "negative size: ", new StringBuilder(String.valueOf(i11).length() + 15)));
    }

    public static final void a(String str, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        boolean z5;
        String email = str;
        C4557b c4557b2 = c4557b;
        Intrinsics.d(email, "email");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-259836386);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c3507s.f(email) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(c4557b2) ? 32 : 16;
        }
        int i12 = i11;
        if (c3507s.N(i12 & 1, (i12 & 19) != 18)) {
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                C3224a c3224a = V8.a.f16904e;
                A8.a aVar = c3224a != null ? c3224a.f44247a : null;
                if (aVar == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K5 = (C2876h) ((nm.a) aVar.f693e).f53315d.a(w.f50902a.b(C2876h.class), null);
                    c3507s.g0(K5);
                } catch (Exception e10) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(C2876h.class).v(), ": ", e10.getMessage()));
                }
            }
            C2876h c2876h = (C2876h) K5;
            Object K9 = c3507s.K();
            if (K9 == w6) {
                C3224a c3224a2 = V8.a.f16904e;
                A8.a aVar2 = c3224a2 != null ? c3224a2.f44247a : null;
                if (aVar2 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K9 = (c9.c) ((nm.a) aVar2.f693e).f53315d.a(w.f50902a.b(c9.c.class), null);
                    c3507s.g0(K9);
                } catch (Exception e11) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(c9.c.class).v(), ": ", e11.getMessage()));
                }
            }
            c9.c cVar = (c9.c) K9;
            Object K10 = c3507s.K();
            if (K10 == w6) {
                C3224a c3224a3 = V8.a.f16904e;
                A8.a aVar3 = c3224a3 != null ? c3224a3.f44247a : null;
                if (aVar3 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K10 = (Function1) ((nm.a) aVar3.f693e).f53315d.a(w.f50902a.b(Function1.class), null);
                    c3507s.g0(K10);
                } catch (Exception e12) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(Function1.class).v(), ": ", e12.getMessage()));
                }
            }
            Function1 function1 = (Function1) K10;
            Object K11 = c3507s.K();
            if (K11 == w6) {
                C3224a c3224a4 = V8.a.f16904e;
                A8.a aVar4 = c3224a4 != null ? c3224a4.f44247a : null;
                if (aVar4 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K11 = (C1485E) ((nm.a) aVar4.f693e).f53315d.a(w.f50902a.b(C1485E.class), null);
                    c3507s.g0(K11);
                } catch (Exception e13) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(C1485E.class).v(), ": ", e13.getMessage()));
                }
            }
            C1485E c1485e = (C1485E) K11;
            FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
            C0462e c0462e = AbstractC0467j.f6827c;
            C0475s a2 = r.a(c0462e, C4822c.m, c3507s, 0);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, fillElement);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i c0872i = C0876k.f14849f;
            C3474b.q(c3507s, a2, c0872i);
            C0872i c0872i2 = C0876k.f14848e;
            C3474b.q(c3507s, l10, c0872i2);
            C0872i c0872i3 = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i3);
            }
            C0872i c0872i4 = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i4);
            Intrinsics.d(cVar, "<this>");
            c9.a aVar5 = cVar.f23615c;
            c9.b bVar = cVar.f23613a;
            InterfaceC4837r d7 = androidx.compose.foundation.a.a(fillElement, A0.M.d(bVar.f23611l), O.g.b(aVar5.f23598c, aVar5.f23599d, aVar5.f23597b, aVar5.f23596a)).d(new BorderModifierNodeElement(1, new T(A0.M.d(bVar.f23608i)), O.g.b(aVar5.f23598c, aVar5.f23599d, aVar5.f23597b, aVar5.f23596a)));
            C0475s a10 = r.a(c0462e, C4822c.n, c3507s, 48);
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, d7);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, a10, c0872i);
            C3474b.q(c3507s, l11, c0872i2);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode2))) {
                AbstractC0032a.k(hashCode2, c3507s, hashCode2, c0872i3);
            }
            C3474b.q(c3507s, c4, c0872i4);
            float f6 = 8;
            float f10 = 16;
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r h6 = androidx.compose.foundation.layout.b.h(c4834o, f10, f6, f6, f6);
            C4828i c4828i = C4822c.f54981k;
            i0 a11 = g0.a(AbstractC0467j.f6825a, c4828i, c3507s, 48);
            int hashCode3 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l12 = c3507s.l();
            InterfaceC4837r c10 = AbstractC4820a.c(c3507s, h6);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, a11, c0872i);
            C3474b.q(c3507s, l12, c0872i2);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode3))) {
                AbstractC0032a.k(hashCode3, c3507s, hashCode3, c0872i3);
            }
            C3474b.q(c3507s, c10, c0872i4);
            if (1.0f <= 0.0d) {
                J.a.a("invalid weight; must be greater than zero");
            }
            email = str;
            com.bumptech.glide.d.d(new LayoutWeightElement(1.0f, true), AbstractC2870b.g(cVar), cVar.f23614b.f23646b, email, 0, null, c3507s, ((i12 << 9) & 7168) | 384, 48);
            InterfaceC4837r e14 = androidx.compose.foundation.layout.b.e(androidx.compose.ui.platform.a.a(c4834o, "rm_auth_close"), 6);
            String a12 = c2876h.a((am.y) W8.d.u.getValue(), c3507s, 0);
            Object K12 = c3507s.K();
            if (K12 == w6) {
                K12 = new s(3, function1);
                c3507s.g0(K12);
            }
            boolean z6 = true;
            com.bumptech.glide.c.d(a12, cVar, e14, (Function0) K12, c3507s, 3504);
            c3507s = c3507s;
            c3507s.p(true);
            AbstractC2205j0.a(cVar, c3507s, 6);
            c4557b.invoke(c3507s, Integer.valueOf((i12 >> 3) & 14));
            if (c1485e.f22899i) {
                c4557b2 = c4557b;
                z5 = false;
                c3507s.W(-826818416);
            } else {
                c3507s.W(-822774125);
                AbstractC2205j0.a(cVar, c3507s, 6);
                InterfaceC4837r d8 = androidx.compose.foundation.layout.b.e(c4834o, f10).d(fillElement);
                i0 a13 = g0.a(AbstractC0467j.f6830f, c4828i, c3507s, 54);
                int hashCode4 = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l13 = c3507s.l();
                InterfaceC4837r c11 = AbstractC4820a.c(c3507s, d8);
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C3474b.q(c3507s, a13, c0872i);
                C3474b.q(c3507s, l13, c0872i2);
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode4))) {
                    AbstractC0032a.k(hashCode4, c3507s, hashCode4, c0872i3);
                }
                C3474b.q(c3507s, c11, c0872i4);
                android.support.v4.media.session.a.c(cVar, null, c3507s, 6, 2);
                InterfaceC4837r a14 = androidx.compose.ui.platform.a.a(c4834o, "rm_get_to_know_us_sheet");
                Object K13 = c3507s.K();
                if (K13 == w6) {
                    K13 = new s(4, function1);
                    c3507s.g0(K13);
                }
                c4557b2 = c4557b;
                AbstractC1046a.a(3504, cVar, c2876h, c3507s, (Function0) K13, a14);
                z6 = true;
                c3507s.p(true);
                z5 = false;
            }
            c3507s.p(z5);
            c3507s.p(z6);
            im.c.a(cVar, c2876h, function1, c3507s, 390);
            c3507s.p(z6);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(email, c4557b2, i10, 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final com.checkout.components.rememberme.di.DiComponent r16, final kotlin.jvm.functions.Function0 r17, final kotlin.jvm.functions.Function1 r18, final kotlin.jvm.functions.Function0 r19, W9.p r20, boolean r21, h0.InterfaceC3500o r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.config.a.c(com.checkout.components.rememberme.di.DiComponent, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, W9.p, boolean, h0.o, int, int):void");
    }

    public static final void e(final C4479d selection, final String viewModelKey, final SnapshotStateList snapshotStateList, final p8.c style, final Context context, final t tVar, final Map map, final C0230c c0230c, final Function0 function0, final Function1 function1, InterfaceC3500o interfaceC3500o, final int i10) {
        Intrinsics.d(selection, "selection");
        Intrinsics.d(viewModelKey, "viewModelKey");
        Intrinsics.d(style, "style");
        Intrinsics.d(context, "context");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-2115408753);
        int i11 = i10 | (c3507s.f(selection) ? 4 : 2) | (c3507s.f(viewModelKey) ? 32 : 16) | (c3507s.h(snapshotStateList) ? 256 : 128) | (c3507s.f(style) ? 2048 : 1024) | (c3507s.h(context) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | (c3507s.d(tVar.ordinal()) ? 131072 : 65536) | (c3507s.h(map) ? 1048576 : 524288) | (c3507s.h(c0230c) ? 8388608 : 4194304) | (c3507s.h(function0) ? 67108864 : 33554432) | (c3507s.h(function1) ? 536870912 : 268435456);
        if (c3507s.N(i11 & 1, (306783379 & i11) != 306783378)) {
            n8.g gVar = new n8.g(selection, function0, function1);
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            n8.f fVar = (n8.f) AbstractC4629a.i(w.f50902a.b(n8.f.class), a2, viewModelKey, gVar, a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            int i12 = i11 >> 3;
            p(snapshotStateList, style, fVar, context, tVar, map, c0230c, c3507s, ((i11 >> 6) & 126) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (i12 & 3670016));
            c3507s = c3507s;
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2(viewModelKey, snapshotStateList, style, context, tVar, map, c0230c, function0, function1, i10) { // from class: n8.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f52176b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ SnapshotStateList f52177c;

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p8.c f52178d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Context f52179e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ t f52180f;

                /* renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Map f52181g;

                /* renamed from: h, reason: collision with root package name */
                public final /* synthetic */ C0230c f52182h;

                /* renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function0 f52183i;

                /* renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function1 f52184j;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int t9 = C3474b.t(1);
                    io.sentry.config.a.e(C4479d.this, this.f52176b, this.f52177c, this.f52178d, this.f52179e, this.f52180f, this.f52181g, this.f52182h, this.f52183i, this.f52184j, (InterfaceC3500o) obj, t9);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static C3515A g(int i10, h1.s sVar, int i11, int i12) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return new C3515A(i10, sVar, i11, new h1.r(new q[0]));
    }

    public static final void h(C2876h resourceProvider, c9.c designTokens, int i10, Function0 resendChallenge, InterfaceC3500o interfaceC3500o, int i11) {
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(designTokens, "designTokens");
        Intrinsics.d(resendChallenge, "resendChallenge");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-454319260);
        int i12 = (c3507s.h(resourceProvider) ? 4 : 2) | i11;
        if ((i11 & 384) == 0) {
            i12 |= c3507s.d(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c3507s.h(resendChallenge) ? 2048 : 1024;
        }
        if (!c3507s.N(i12 & 1, (i12 & 1171) != 1170)) {
            c3507s.Q();
        } else if (i10 > 0) {
            c3507s.W(-1182905141);
            com.bumptech.glide.d.c(null, AbstractC2870b.h(designTokens), designTokens.f23614b.f23650f, AbstractC2870b.d(AbstractC2870b.b(resourceProvider, (am.y) W8.d.f17788p.getValue(), c3507s), AbstractC2870b.g(designTokens), String.valueOf(i10)), 0, null, c3507s, 0, 49);
            c3507s.p(false);
        } else {
            c3507s.W(-1182553942);
            G.a(null, null, null, null, 0, 0, p0.h.d(-79707141, new C3560d(resourceProvider, designTokens, resendChallenge), c3507s), c3507s, 1572864, 63);
            c3507s.p(false);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new n(resourceProvider, designTokens, i10, resendChallenge, i11);
        }
    }

    public static final void i(p title, p subtitle, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(title, "title");
        Intrinsics.d(subtitle, "subtitle");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1425948549);
        int i11 = (c3507s.f(title) ? 4 : 2) | i10 | (c3507s.f(subtitle) ? 32 : 16);
        int i12 = 0;
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            C4827h c4827h = C4822c.n;
            C0460c c0460c = AbstractC0467j.f6825a;
            C0465h c0465h = new C0465h(4, false, new C0459b(C4822c.f54981k, i12));
            FillElement fillElement = androidx.compose.foundation.layout.c.f20741b;
            C0475s a2 = r.a(c0465h, c4827h, c3507s, 54);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, fillElement);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, a2, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            Ol.d.c(title.f17848a, title.f17849b, c3507s, 0);
            Ol.d.c(subtitle.f17848a, subtitle.f17849b, c3507s, 0);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Aj.b(title, subtitle, i10, 15);
        }
    }

    public static final void j(InterfaceC4837r interfaceC4837r, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2064964257);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(c4557b) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            k(interfaceC4837r, c4557b, c3507s, ((i11 << 3) & 896) | (i11 & 14) | 48);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new U.h(interfaceC4837r, c4557b, i10, 1);
        }
    }

    public static final void k(InterfaceC4837r interfaceC4837r, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(771959668);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(null) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(c4557b) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = androidx.compose.runtime.d.i(null, W.f45773c);
                c3507s.g0(K5);
            }
            InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = new G7.b(interfaceC3475b0, 7);
                c3507s.g0(K9);
            }
            C3474b.a(W.g.f17212b.a(U((Function0) K9, c3507s, 0)), p0.h.d(-291176396, new i(interfaceC4837r, interfaceC3475b0, c4557b, 0), c3507s), c3507s, 56);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new U.h(interfaceC4837r, c4557b, i10, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(com.checkout.components.rememberme.di.DiComponent r16, Kj.p r17, h0.InterfaceC3500o r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.config.a.l(com.checkout.components.rememberme.di.DiComponent, Kj.p, h0.o, int, int):void");
    }

    public static final void n(InterfaceC4837r interfaceC4837r, String str, Function2 function2, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        boolean z5;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1000414577);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(str) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(function2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(c4557b) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            InterfaceC4837r K5 = K0.c.K(interfaceC4837r.d(androidx.compose.foundation.layout.c.f20740a), str);
            C0462e c0462e = AbstractC0467j.f6827c;
            C4827h c4827h = C4822c.m;
            C0475s a2 = r.a(c0462e, c4827h, c3507s, 0);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, K5);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i c0872i = C0876k.f14849f;
            C3474b.q(c3507s, a2, c0872i);
            C0872i c0872i2 = C0876k.f14848e;
            C3474b.q(c3507s, l10, c0872i2);
            C0872i c0872i3 = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i3);
            }
            C0872i c0872i4 = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i4);
            InterfaceC4837r e10 = androidx.compose.foundation.layout.b.e(C4834o.f54997a, 24);
            C0475s a10 = r.a(c0462e, c4827h, c3507s, 0);
            int i12 = i11;
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, e10);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, a10, c0872i);
            C3474b.q(c3507s, l11, c0872i2);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode2))) {
                AbstractC0032a.k(hashCode2, c3507s, hashCode2, c0872i3);
            }
            C3474b.q(c3507s, c4, c0872i4);
            c4557b.invoke(c3507s, Integer.valueOf((i12 >> 9) & 14));
            c3507s.p(true);
            if (function2 == null) {
                c3507s.W(1377142656);
                z5 = false;
            } else {
                z5 = false;
                c3507s.W(460065953);
                function2.invoke(c3507s, Integer.valueOf((i12 >> 6) & 14));
            }
            c3507s.p(z5);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new E(interfaceC4837r, str, function2, c4557b, i10, 7);
        }
    }

    public static final void o(DiComponent di2, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(di2, "di");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(198884689);
        int i11 = (c3507s.f(di2) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            l(di2, p0.h.d(1821186883, new J9.i(di2, 1), c3507s), c3507s, (i11 & 14) | 48, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new l(di2, i10, 0);
        }
    }

    public static final void p(final SnapshotStateList snapshotStateList, final p8.c cVar, final n8.f fVar, final Context context, t tVar, final Map map, final C0230c c0230c, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        t tVar2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1347097961);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(snapshotStateList) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(cVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(fVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(context) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.d(tVar.ordinal()) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.h(map) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c3507s.h(c0230c) ? 1048576 : 524288;
        }
        if (c3507s.N(i11 & 1, (599187 & i11) != 599186)) {
            InterfaceC4576j q5 = fVar.f52204y.q();
            C4573g c4573g = q5 instanceof C4573g ? (C4573g) q5 : null;
            final ComponentName componentName = c4573g != null ? c4573g.f53944a : null;
            C4566b c4566b = cVar.f53869e;
            final long j10 = c4566b.f53863d;
            final long j11 = c4566b.f53860a;
            final O.f fVar2 = cVar.f53868d;
            tVar2 = tVar;
            C4529e a2 = AbstractC0931u0.n.a(tVar2);
            h0.C c2 = AndroidCompositionLocals_androidKt.f21100c;
            Resources resources = context.getResources();
            Intrinsics.c(resources, "getResources(...)");
            C3474b.b(new C4529e[]{a2, c2.a(resources)}, p0.h.d(1636678185, new Function2() { // from class: n8.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                    int intValue = ((Integer) obj2).intValue();
                    C3507s c3507s2 = (C3507s) interfaceC3500o2;
                    if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                        InterfaceC4837r a10 = androidx.compose.animation.c.a(C4834o.f54997a, AbstractC2879c.f41877c, 2);
                        C0475s a11 = r.a(AbstractC0467j.f6827c, C4822c.m, c3507s2, 0);
                        int hashCode = Long.hashCode(c3507s2.f45926T);
                        InterfaceC3489i0 l10 = c3507s2.l();
                        InterfaceC4837r c4 = AbstractC4820a.c(c3507s2, a10);
                        InterfaceC0877l.f14859d0.getClass();
                        C0874j c0874j = C0876k.f14845b;
                        c3507s2.Z();
                        if (c3507s2.f45925S) {
                            c3507s2.k(c0874j);
                        } else {
                            c3507s2.j0();
                        }
                        C3474b.q(c3507s2, a11, C0876k.f14849f);
                        C3474b.q(c3507s2, l10, C0876k.f14848e);
                        C0872i c0872i = C0876k.f14850g;
                        if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                            AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
                        }
                        C3474b.q(c3507s2, c4, C0876k.f14847d);
                        C3088B g8 = AbstractC3106f1.g(j10, c3507s2, 0);
                        float f6 = AbstractC4790a.f54844b;
                        final long j12 = j11;
                        C0248v a12 = AbstractC5192a.a(f6, j12);
                        final SnapshotStateList snapshotStateList2 = snapshotStateList;
                        final Context context2 = context;
                        final Map map2 = map;
                        final ComponentName componentName2 = componentName;
                        final f fVar3 = fVar;
                        final C0230c c0230c2 = c0230c;
                        final p8.c cVar2 = cVar;
                        AbstractC3106f1.f(fVar2, g8, null, a12, p0.h.d(653278995, new Kj.n() { // from class: n8.e
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, java.util.Map] */
                            @Override // Kj.n
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                String str;
                                PaymentMethodName.Companion companion;
                                String str2;
                                boolean z5;
                                C0476t OutlinedCard = (C0476t) obj3;
                                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj4;
                                int intValue2 = ((Integer) obj5).intValue();
                                Intrinsics.d(OutlinedCard, "$this$OutlinedCard");
                                int i12 = 1;
                                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                                if (c3507s3.N(intValue2 & 1, (intValue2 & 17) != 16)) {
                                    ListIterator listIterator = SnapshotStateList.this.listIterator();
                                    int i13 = 0;
                                    while (true) {
                                        C0885u c0885u = (C0885u) listIterator;
                                        if (!c0885u.hasNext()) {
                                            break;
                                        }
                                        Object next = c0885u.next();
                                        int i14 = i13 + 1;
                                        if (i13 < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        Pair pair = (Pair) next;
                                        ComponentName componentName3 = (ComponentName) pair.f50799a;
                                        PaymentMethodComponent paymentMethodComponent = (PaymentMethodComponent) pair.f50800b;
                                        Object obj6 = AbstractC4864c.f55144a;
                                        Intrinsics.d(componentName3, "<this>");
                                        Context context3 = context2;
                                        Intrinsics.d(context3, "context");
                                        PaymentMethodName.Companion companion2 = PaymentMethodName.INSTANCE;
                                        if (Intrinsics.areEqual(componentName3, companion2.getCard())) {
                                            Map map3 = map2;
                                            if (map3 == null || (str = (String) map3.get(ComponentTranslationKey.Card)) == null) {
                                                str = context3.getString(R.string.cko_card);
                                                Intrinsics.c(str, "getString(...)");
                                            }
                                        } else if (Intrinsics.areEqual(componentName3, companion2.getGooglePay())) {
                                            str = context3.getString(R.string.cko_google_pay);
                                            Intrinsics.c(str, "getString(...)");
                                        } else if (Intrinsics.areEqual(componentName3, AbstractC4791b.f54846b)) {
                                            str = context3.getString(R.string.cko_tamara);
                                            Intrinsics.c(str, "getString(...)");
                                        } else if (Intrinsics.areEqual(componentName3, AbstractC4791b.f54845a)) {
                                            str = context3.getString(R.string.cko_tabby);
                                            Intrinsics.c(str, "getString(...)");
                                        } else if (Intrinsics.areEqual(componentName3, AbstractC4791b.f54847c)) {
                                            str = context3.getString(R.string.cko_stcpay);
                                            Intrinsics.c(str, "getString(...)");
                                        } else if (Intrinsics.areEqual(componentName3, AbstractC4791b.f54848d)) {
                                            str = context3.getString(R.string.cko_klarna);
                                            Intrinsics.c(str, "getString(...)");
                                        } else {
                                            str = componentName3.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String();
                                            if (str.length() > 0) {
                                                StringBuilder sb2 = new StringBuilder();
                                                String valueOf = String.valueOf(str.charAt(0));
                                                Intrinsics.b(valueOf, "null cannot be cast to non-null type java.lang.String");
                                                String upperCase = valueOf.toUpperCase(Locale.ROOT);
                                                Intrinsics.c(upperCase, "toUpperCase(...)");
                                                sb2.append((Object) upperCase);
                                                String substring = str.substring(i12);
                                                Intrinsics.c(substring, "substring(...)");
                                                sb2.append(substring);
                                                str = sb2.toString();
                                            }
                                        }
                                        PaymentMethodName paymentMethodName = AbstractC4791b.f54846b;
                                        String str3 = null;
                                        String string = Intrinsics.areEqual(componentName3, paymentMethodName) ? context3.getString(R.string.cko_tamara_split_payments) : null;
                                        if (Intrinsics.areEqual(componentName3, companion2.getGooglePay()) || Intrinsics.areEqual(componentName3, AbstractC4791b.f54845a) || Intrinsics.areEqual(componentName3, paymentMethodName) || Intrinsics.areEqual(componentName3, AbstractC4791b.f54847c) || Intrinsics.areEqual(componentName3, AbstractC4791b.f54848d)) {
                                            companion = companion2;
                                            str2 = str;
                                            z5 = 0;
                                        } else {
                                            companion = companion2;
                                            str2 = str;
                                            z5 = i12;
                                        }
                                        boolean areEqual = Intrinsics.areEqual(componentName3, componentName2);
                                        f fVar4 = fVar3;
                                        boolean h6 = c3507s3.h(fVar4) | c3507s3.h(componentName3);
                                        C0230c c0230c3 = c0230c2;
                                        boolean f10 = h6 | c3507s3.f(c0230c3) | c3507s3.h(paymentMethodComponent);
                                        int i15 = i12;
                                        Object K5 = c3507s3.K();
                                        if (f10 || K5 == C3498n.f45850a) {
                                            L l11 = new L(fVar4, componentName3, c0230c3, paymentMethodComponent, 6);
                                            c3507s3.g0(l11);
                                            K5 = l11;
                                        }
                                        Function0 function0 = (Function0) K5;
                                        C4557b d7 = p0.h.d(-1503151961, new m7.e(2, paymentMethodComponent), c3507s3);
                                        Integer num = (Integer) AbstractC4864c.f55144a.get(componentName3);
                                        int intValue3 = num != null ? num.intValue() : R.drawable.cko_ic_card;
                                        if (Intrinsics.areEqual(componentName3, companion.getGooglePay())) {
                                            str3 = "google_apple_pay_button";
                                        } else if (Intrinsics.areEqual(componentName3, companion.getCard())) {
                                            str3 = "card_button";
                                        } else if (componentName3 instanceof PaymentMethodName) {
                                            str3 = j0.f.h(((PaymentMethodName) componentName3).getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), "_button");
                                        }
                                        C3507s c3507s4 = c3507s3;
                                        Mj.a.b(str2, string, z5, areEqual, function0, d7, intValue3, cVar2, str3, c3507s4, 196608);
                                        c3507s3 = c3507s4;
                                        if (i13 < r1.size() - 1) {
                                            c3507s3.W(-1984265557);
                                            AbstractC3106f1.c(null, AbstractC4790a.f54843a, j12, c3507s3, 48);
                                        } else {
                                            c3507s3.W(-1993068782);
                                        }
                                        c3507s3.p(false);
                                        i12 = i15;
                                        i13 = i14;
                                    }
                                } else {
                                    c3507s3.Q();
                                }
                                return Unit.INSTANCE;
                            }
                        }, c3507s2), c3507s2, 196614);
                        c3507s2.p(true);
                    } else {
                        c3507s2.Q();
                    }
                    return Unit.INSTANCE;
                }
            }, c3507s), c3507s, 56);
        } else {
            tVar2 = tVar;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new T9.c(snapshotStateList, cVar, fVar, context, tVar2, map, c0230c, i10, 2);
        }
    }

    public static final Object q(InterfaceC0879n interfaceC0879n, Function0 function0, Cj.c cVar) {
        Object obj;
        NodeCoordinator f6;
        Object m02;
        C0871h0 c0871h0;
        AbstractC4836q abstractC4836q = (AbstractC4836q) interfaceC0879n;
        boolean z5 = abstractC4836q.f54998a.n;
        if (!z5) {
            return Unit.INSTANCE;
        }
        if (!z5) {
            P0.a.b("visitAncestors called on an unattached node");
        }
        AbstractC4836q abstractC4836q2 = abstractC4836q.f54998a.f55002e;
        LayoutNode g8 = AbstractC0880o.g(interfaceC0879n);
        loop0: while (true) {
            obj = null;
            if (g8 == null) {
                break;
            }
            if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 524288) != 0) {
                while (abstractC4836q2 != null) {
                    if ((abstractC4836q2.f55000c & 524288) != 0) {
                        AbstractC4836q abstractC4836q3 = abstractC4836q2;
                        j0.e eVar = null;
                        while (abstractC4836q3 != null) {
                            if (abstractC4836q3 instanceof X0.a) {
                                obj = abstractC4836q3;
                                break loop0;
                            }
                            if ((abstractC4836q3.f55000c & 524288) != 0 && (abstractC4836q3 instanceof AbstractC0881p)) {
                                int i10 = 0;
                                for (AbstractC4836q abstractC4836q4 = ((AbstractC0881p) abstractC4836q3).f14868p; abstractC4836q4 != null; abstractC4836q4 = abstractC4836q4.f55003f) {
                                    if ((abstractC4836q4.f55000c & 524288) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            abstractC4836q3 = abstractC4836q4;
                                        } else {
                                            if (eVar == null) {
                                                eVar = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC4836q3 != null) {
                                                eVar.b(abstractC4836q3);
                                                abstractC4836q3 = null;
                                            }
                                            eVar.b(abstractC4836q4);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            abstractC4836q3 = AbstractC0880o.b(eVar);
                        }
                    }
                    abstractC4836q2 = abstractC4836q2.f55002e;
                }
            }
            g8 = g8.v();
            abstractC4836q2 = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
        }
        X0.a aVar = (X0.a) obj;
        return (aVar != null && (m02 = aVar.m0((f6 = AbstractC0880o.f(interfaceC0879n)), new C0585d(15, function0, f6), cVar)) == Bj.h.getCOROUTINE_SUSPENDED()) ? m02 : Unit.INSTANCE;
    }

    public static v r(List from, Function1 function1, Function2 function2) {
        Object obj;
        Intrinsics.d(from, "from");
        List list = from;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Comparable comparable = (Comparable) function1.invoke(next);
                do {
                    Object next2 = it.next();
                    Comparable comparable2 = (Comparable) function1.invoke(next2);
                    if (comparable.compareTo(comparable2) < 0) {
                        next = next2;
                        comparable = comparable2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        if (obj == null) {
            throw new NoSuchElementException("Unable to build char tree from an empty list");
        }
        ((Number) function1.invoke(obj)).intValue();
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((Number) function1.invoke(it2.next())).intValue() == 0) {
                    throw new IllegalArgumentException("There should be no empty entries");
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        s(arrayList, from, 0, function1, function2);
        arrayList.trimToSize();
        new Hi.a((char) 0, CollectionsKt.emptyList(), arrayList);
        return new v(17);
    }

    public static void s(ArrayList arrayList, List list, int i10, Function1 function1, Function2 function2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Character ch2 = (Character) function2.invoke(obj, Integer.valueOf(i10));
            ch2.getClass();
            Object obj2 = linkedHashMap.get(ch2);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(ch2, obj2);
            }
            ((List) obj2).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            char charValue = ((Character) entry.getKey()).charValue();
            List list2 = (List) entry.getValue();
            int i11 = i10 + 1;
            ArrayList arrayList2 = new ArrayList();
            List list3 = list2;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list3) {
                if (((Number) function1.invoke(obj3)).intValue() > i11) {
                    arrayList3.add(obj3);
                }
            }
            s(arrayList2, arrayList3, i11, function1, function2);
            arrayList2.trimToSize();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : list3) {
                if (((Number) function1.invoke(obj4)).intValue() == i11) {
                    arrayList4.add(obj4);
                }
            }
            arrayList.add(new Hi.a(charValue, arrayList4, arrayList2));
        }
    }

    public static F2.l t(M2.m mVar, String str, M2.j jVar, int i10) {
        Map map = Collections.EMPTY_MAP;
        Uri F5 = AbstractC2205j0.F(str, jVar.f10105c);
        long j10 = jVar.f10103a;
        long j11 = jVar.f10104b;
        String b7 = mVar.b();
        if (b7 == null) {
            b7 = AbstractC2205j0.F(((M2.b) mVar.f10111b.get(0)).f10059a, jVar.f10105c).toString();
        }
        String str2 = b7;
        P4.y.s(F5, "The uri must be set.");
        return new F2.l(F5, 0L, 1, null, q0.f46321g, j10, j11, str2, i10);
    }

    public static byte[] u(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length = j0.f.c(uuidArr.length, 16, 4, length);
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(uuidArr != null ? 16777216 : 0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            allocate.putInt(0);
        } else {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    public static final Mi.e v(String str) {
        Intrinsics.d(str, "<this>");
        return new Mi.e(str);
    }

    public static int w(int i10, int i11) {
        long j10 = i10 + i11;
        int i12 = (int) j10;
        if (j10 == ((long) i12)) {
            return i12;
        }
        throw new ArithmeticException(j0.f.e(i10, i11, "overflow: checkedAdd(", ", ", ")"));
    }

    public static char x(long j10) {
        char c2 = (char) j10;
        P4.y.h("Out of range: %s", j10, ((long) c2) == j10);
        return c2;
    }

    public static boolean y(char[] cArr, char c2) {
        for (char c4 : cArr) {
            if (c4 == c2) {
                return true;
            }
        }
        return false;
    }

    public static final Object z(Class annotationClass, Map map, List methods) {
        Intrinsics.d(annotationClass, "annotationClass");
        Intrinsics.d(methods, "methods");
        Lazy lazy = LazyKt.lazy(new o0(3, map));
        Object newProxyInstance = Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new Vj.b(annotationClass, map, LazyKt.lazy(new C0585d(13, annotationClass, map)), lazy, methods));
        Intrinsics.b(newProxyInstance, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return newProxyInstance;
    }

    public abstract a I(le.c cVar);

    public abstract int P(int i10);

    public abstract le.r Q();

    public abstract int V(int i10);

    @Override // f1.InterfaceC3250d
    public int b(int i10) {
        int P5 = P(i10);
        if (P5 == -1 || P(P5) == -1) {
            return -1;
        }
        return P5;
    }

    @Override // f1.InterfaceC3250d
    public int d(int i10) {
        return V(i10);
    }

    @Override // f1.InterfaceC3250d
    public int f(int i10) {
        return P(i10);
    }

    @Override // f1.InterfaceC3250d
    public int m(int i10) {
        int V10 = V(i10);
        if (V10 == -1 || V(V10) == -1) {
            return -1;
        }
        return V10;
    }
}
