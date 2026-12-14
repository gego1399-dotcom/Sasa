package com.google.android.gms.internal.measurement;

import A.AbstractC0032a;
import A0.C0076u;
import Fi.C0376a;
import Fi.C0382g;
import Fi.C0386k;
import I.AbstractC0461d;
import I.AbstractC0467j;
import I.C0475s;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import V3.AbstractC0990u;
import Vl.C1017h;
import Vl.C1019j;
import aa.C1135a;
import aa.C1138d;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ci.C1633k0;
import ci.C1641o0;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import f0.C3232A;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import ha.C3563b;
import i4.C3687f;
import java.io.File;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
import ji.C3954d;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import oi.C4529e;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONArray;
import org.json.JSONObject;
import org.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import p0.C4557b;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import x8.AbstractC5192a;

/* renamed from: com.google.android.gms.internal.measurement.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2205j0 {

    /* renamed from: a, reason: collision with root package name */
    public static Class f30262a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f30263b;

    public static final C3687f A(V2.r rVar, String fileName, int i10) {
        Intrinsics.d(fileName, "fileName");
        return new C3687f(rVar, fileName, i10);
    }

    public static final C3687f B(V2.r rVar) {
        return new C3687f(rVar);
    }

    public static C0382g C(String value) {
        Intrinsics.d(value, "value");
        if (StringsKt.G1(value)) {
            return C0382g.f5224f;
        }
        C0386k c0386k = (C0386k) CollectionsKt.V(io.sentry.config.a.R(value));
        String str = c0386k.f5229a;
        List list = c0386k.f5230b;
        int D12 = StringsKt.D1(str, '/', 0, 6);
        if (D12 == -1) {
            if (Intrinsics.areEqual(StringsKt.g2(str).toString(), "*")) {
                return C0382g.f5224f;
            }
            throw new C0376a(value);
        }
        String substring = str.substring(0, D12);
        Intrinsics.c(substring, "substring(...)");
        String obj = StringsKt.g2(substring).toString();
        if (obj.length() == 0) {
            throw new C0376a(value);
        }
        String substring2 = str.substring(D12 + 1);
        Intrinsics.c(substring2, "substring(...)");
        String obj2 = StringsKt.g2(substring2).toString();
        if (StringsKt.x1(obj, ' ') || StringsKt.x1(obj2, ' ')) {
            throw new C0376a(value);
        }
        if (obj2.length() == 0 || StringsKt.x1(obj2, '/')) {
            throw new C0376a(value);
        }
        return new C0382g(obj, obj2, list);
    }

    public static String D(int i10, int i11, StringBuilder sb2) {
        int i12;
        int i13;
        if (i10 >= i11) {
            return sb2.toString();
        }
        if (sb2.charAt(i10) == '/') {
            i10++;
        }
        int i14 = i10;
        int i15 = i14;
        while (i14 <= i11) {
            if (i14 == i11) {
                i12 = i14;
            } else if (sb2.charAt(i14) == '/') {
                i12 = i14 + 1;
            } else {
                i14++;
            }
            int i16 = i15 + 1;
            if (i14 == i16 && sb2.charAt(i15) == '.') {
                sb2.delete(i15, i12);
                i11 -= i12 - i15;
            } else {
                if (i14 == i15 + 2 && sb2.charAt(i15) == '.' && sb2.charAt(i16) == '.') {
                    i13 = sb2.lastIndexOf("/", i15 - 2) + 1;
                    int i17 = i13 > i10 ? i13 : i10;
                    sb2.delete(i17, i12);
                    i11 -= i12 - i17;
                } else {
                    i13 = i14 + 1;
                }
                i15 = i13;
            }
            i14 = i15;
        }
        return sb2.toString();
    }

    public static String E(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] w6 = w(str2);
        if (w6[0] != -1) {
            sb2.append(str2);
            D(w6[1], w6[2], sb2);
            return sb2.toString();
        }
        int[] w10 = w(str);
        if (w6[3] == 0) {
            sb2.append((CharSequence) str, 0, w10[3]);
            sb2.append(str2);
            return sb2.toString();
        }
        if (w6[2] == 0) {
            sb2.append((CharSequence) str, 0, w10[2]);
            sb2.append(str2);
            return sb2.toString();
        }
        int i10 = w6[1];
        if (i10 != 0) {
            int i11 = w10[0] + 1;
            sb2.append((CharSequence) str, 0, i11);
            sb2.append(str2);
            return D(w6[1] + i11, i11 + w6[2], sb2);
        }
        if (str2.charAt(i10) == '/') {
            sb2.append((CharSequence) str, 0, w10[1]);
            sb2.append(str2);
            int i12 = w10[1];
            return D(i12, w6[2] + i12, sb2);
        }
        int i13 = w10[0] + 2;
        int i14 = w10[1];
        if (i13 >= i14 || i14 != w10[2]) {
            int lastIndexOf = str.lastIndexOf(47, w10[2] - 1);
            int i15 = lastIndexOf == -1 ? w10[1] : lastIndexOf + 1;
            sb2.append((CharSequence) str, 0, i15);
            sb2.append(str2);
            return D(w10[1], i15 + w6[2], sb2);
        }
        sb2.append((CharSequence) str, 0, i14);
        sb2.append('/');
        sb2.append(str2);
        int i16 = w10[1];
        return D(i16, w6[2] + i16 + 1, sb2);
    }

    public static Uri F(String str, String str2) {
        return Uri.parse(E(str, str2));
    }

    public static final boolean G(io.sentry.util.k kVar, Double d7) {
        return d7 != null && d7.doubleValue() >= kVar.c();
    }

    public static void H(C1017h cursor, byte[] key) {
        long j10;
        Intrinsics.d(cursor, "cursor");
        Intrinsics.d(key, "key");
        int length = key.length;
        int i10 = 0;
        do {
            byte[] bArr = cursor.f17156e;
            int i11 = cursor.f17157f;
            int i12 = cursor.f17158g;
            if (bArr != null) {
                while (i11 < i12) {
                    int i13 = i10 % length;
                    bArr[i11] = (byte) (bArr[i11] ^ key[i13]);
                    i11++;
                    i10 = i13 + 1;
                }
            }
            long j11 = cursor.f17155d;
            C1019j c1019j = cursor.f17152a;
            Intrinsics.checkNotNull(c1019j);
            if (j11 == c1019j.f17162b) {
                throw new IllegalStateException("no more bytes");
            }
            j10 = cursor.f17155d;
        } while (cursor.b(j10 == -1 ? 0L : j10 + (cursor.f17158g - cursor.f17157f)) != -1);
    }

    public static byte I(Boolean bool) {
        if (bool != null) {
            return !bool.booleanValue() ? (byte) 0 : (byte) 1;
        }
        return (byte) -1;
    }

    public static String J(com.google.android.gms.internal.auth.T t9) {
        StringBuilder sb2 = new StringBuilder(t9.r());
        for (int i10 = 0; i10 < t9.r(); i10++) {
            byte f6 = t9.f(i10);
            if (f6 == 34) {
                sb2.append("\\\"");
            } else if (f6 == 39) {
                sb2.append("\\'");
            } else if (f6 != 92) {
                switch (f6) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (f6 < 32 || f6 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((f6 >>> 6) & 3) + 48));
                            sb2.append((char) (((f6 >>> 3) & 7) + 48));
                            sb2.append((char) ((f6 & 7) + 48));
                            break;
                        } else {
                            sb2.append((char) f6);
                            break;
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static C2155e0 K() {
        ClassLoader classLoader = AbstractC2205j0.class.getClassLoader();
        if (C2155e0.class.equals(C2155e0.class)) {
            try {
                try {
                    if (Class.forName("com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader", true, classLoader).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ReflectiveOperationException e10) {
                    throw new IllegalStateException(e10);
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            Iterator it = Arrays.asList(new AbstractC2205j0[0]).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ServiceConfigurationError e11) {
                    Logger.getLogger(AbstractC2135c0.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", TrackLoadSettingsAtom.TYPE, "Unable to load ".concat(C2155e0.class.getSimpleName()), (Throwable) e11);
                }
            }
            if (arrayList.size() == 1) {
                return (C2155e0) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (C2155e0) C2155e0.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (ReflectiveOperationException e12) {
                throw new IllegalStateException(e12);
            }
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    public static Boolean L(byte b7) {
        if (b7 == 0) {
            return Boolean.FALSE;
        }
        if (b7 != 1) {
            return null;
        }
        return Boolean.TRUE;
    }

    public static final void a(c9.c cVar, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-492957453);
        if (c3507s.N(i10 & 1, (i10 & 3) != 2)) {
            float f6 = 1;
            AbstractC0461d.a(c3507s, androidx.compose.foundation.layout.c.b(C4834o.f54997a, f6).d(androidx.compose.foundation.layout.c.f20740a).d(new BorderModifierNodeElement(f6, new A0.T(A0.M.d(cVar.f23613a.f23608i)), A0.M.f243a)));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new B.F(i10, 22, cVar);
        }
    }

    public static final void b(final Function0 onBottomSheetDismissed, final AbstractC0990u navController, final long j10, final String pickerScreenTestTag, final C4557b c4557b, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        C3507s c3507s;
        dl.G g8;
        e0.t1 t1Var;
        Intrinsics.d(onBottomSheetDismissed, "onBottomSheetDismissed");
        Intrinsics.d(navController, "navController");
        Intrinsics.d(pickerScreenTestTag, "pickerScreenTestTag");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(1954348016);
        if ((i10 & 6) == 0) {
            i11 = (c3507s2.h(onBottomSheetDismissed) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.h(navController) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.e(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.f(pickerScreenTestTag) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s2.h(c4557b) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        int i12 = i11;
        if (c3507s2.N(i12 & 1, (i12 & 9363) != 9362)) {
            e0.t1 f6 = e0.I0.f(true, c3507s2, 6, 2);
            Object K5 = c3507s2.K();
            h0.W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = C3474b.k(c3507s2);
                c3507s2.g0(K5);
            }
            dl.G g9 = (dl.G) K5;
            float f10 = 24;
            O.f c2 = O.g.c(f10, f10);
            InterfaceC4837r a2 = AbstractC4820a.a(androidx.compose.ui.platform.a.a(androidx.compose.foundation.layout.c.f20741b, pickerScreenTestTag), T0.G0.f15252a, new I.s0(2));
            boolean h6 = c3507s2.h(g9) | c3507s2.f(f6) | c3507s2.h(navController) | ((i12 & 14) == 4);
            Object K9 = c3507s2.K();
            if (h6 || K9 == w6) {
                g8 = g9;
                t1Var = f6;
                B.L l10 = new B.L(g8, t1Var, navController, onBottomSheetDismissed, 4);
                c3507s2.g0(l10);
                K9 = l10;
            } else {
                g8 = g9;
                t1Var = f6;
            }
            e0.t1 t1Var2 = t1Var;
            c3507s = c3507s2;
            e0.I0.a((Function0) K9, a2, t1Var2, BitmapDescriptorFactory.HUE_RED, c2, j10, 0L, BitmapDescriptorFactory.HUE_RED, 0L, null, null, null, p0.h.d(1792352909, new J9.q(c4557b, g8, t1Var2, navController, onBottomSheetDismissed), c3507s2), c3507s, (i12 << 9) & 458752);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: ba.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AbstractC2205j0.b(Function0.this, navController, j10, pickerScreenTestTag, c4557b, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void c(W9.p labelItem, W9.p pVar, W9.p pVar2, Function0 function0, String str, InterfaceC3500o interfaceC3500o, int i10) {
        String str2;
        Intrinsics.d(labelItem, "labelItem");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-2001762483);
        int i11 = i10 | (c3507s.f(labelItem) ? 4 : 2) | (c3507s.f(pVar) ? 32 : 16) | (c3507s.f(pVar2) ? 256 : 128) | (c3507s.h(function0) ? 2048 : 1024);
        if (c3507s.N(i11 & 1, (i11 & 9363) != 9362)) {
            FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
            I.i0 a2 = I.g0.a(AbstractC0467j.f6831g, C4822c.f54981k, c3507s, 54);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, fillElement);
            C0876k c0876k = InterfaceC0877l.f14859d0;
            c0876k.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d7 = q1.q.d(c0876k, c3507s, a2, c3507s, l10);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                q1.s.b(hashCode, c3507s, hashCode, d7);
            }
            C0872i c0872i = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i);
            if (1.0f <= 0.0d) {
                J.a.a("invalid weight; must be greater than zero");
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            C0475s a10 = I.r.a(AbstractC0467j.g(8), C4822c.m, c3507s, 6);
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, layoutWeightElement);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d8 = q1.q.d(c0876k, c3507s, a10, c3507s, l11);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode2))) {
                q1.s.b(hashCode2, c3507s, hashCode2, d8);
            }
            C3474b.q(c3507s, c4, c0872i);
            Ol.d.c(labelItem.f17848a, labelItem.f17849b, c3507s, 0);
            Ol.d.c(pVar.f17848a, pVar.f17849b, c3507s, 0);
            c3507s.p(true);
            Y9.d dVar = pVar2.f17849b;
            C1138d c1138d = pVar2.f17848a;
            InterfaceC4837r interfaceC4837r = c1138d.f19884a;
            boolean z5 = (i11 & 7168) == 2048;
            Object K5 = c3507s.K();
            if (z5 || K5 == C3498n.f45850a) {
                K5 = new B5.b0(2, function0);
                c3507s.g0(K5);
            }
            InterfaceC4837r e10 = androidx.compose.foundation.a.e(interfaceC4837r, null, null, (Function0) K5, 15);
            str2 = str;
            Ol.d.c(C1138d.a(c1138d, K0.c.K(e10, str2), null, 126), dVar, c3507s, 0);
            c3507s.p(true);
        } else {
            str2 = str;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new J9.f(labelItem, pVar, pVar2, function0, str2, i10);
        }
    }

    public static final void d(long j10, d1.M m, Function2 function2, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-716124955);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.e(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(m) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(function2) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && c3507s.z()) {
            c3507s.Q();
        } else {
            h0.C c2 = e0.E1.f43192a;
            C3474b.b(new C4529e[]{e0.W.f43478a.a(new C0076u(j10)), c2.a(((d1.M) c3507s.j(c2)).d(m))}, function2, c3507s, ((i11 >> 3) & 112) | 8);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3232A(j10, m, function2, i10, 0);
        }
    }

    public static final void e(DesignTokens designTokens, InterfaceC4837r interfaceC4837r, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        InterfaceC4837r interfaceC4837r2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1027184741);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | 48;
        if ((i10 & 384) == 0) {
            i12 |= c3507s.h(c4557b) ? 256 : 128;
        }
        if (c3507s.N(i12 & 1, (i12 & 147) != 146)) {
            FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
            Utils utils = Utils.INSTANCE;
            e0.x1.a(fillElement, utils.toFormShape(designTokens), utils.m15toComposeColorvNxB06k(utils.backgroundColor(designTokens)), utils.m15toComposeColorvNxB06k(utils.primaryColor(designTokens)), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, AbstractC5192a.a(1, utils.m15toComposeColorvNxB06k(utils.borderColor(designTokens))), p0.h.d(697823200, new L.H(c4557b, 4), c3507s), c3507s, 12582912, 48);
            interfaceC4837r2 = C4834o.f54997a;
        } else {
            c3507s.Q();
            interfaceC4837r2 = interfaceC4837r;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(designTokens, interfaceC4837r2, c4557b, i10, 14);
        }
    }

    public static final void f(DesignTokens designTokens, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-2000369213);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            InterfaceC4837r b7 = androidx.compose.foundation.layout.c.b(androidx.compose.foundation.layout.c.f20740a, 1);
            Utils utils = Utils.INSTANCE;
            InterfaceC4837r a2 = androidx.compose.foundation.a.a(b7, utils.m15toComposeColorvNxB06k(utils.borderColor(designTokens)), A0.M.f243a);
            C0475s a10 = I.r.a(AbstractC0467j.f6827c, C4822c.m, c3507s, 0);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, a2);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, a10, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new L9.a(designTokens, i10, 1);
        }
    }

    public static final void g(J8.a aVar, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-560577952);
        int i11 = (c3507s.h(aVar) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            Context context = (Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b);
            boolean h6 = c3507s.h(context) | ((i11 & 14) == 4 || c3507s.h(aVar));
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new U.l(22, aVar, context);
                c3507s.g0(K5);
            }
            C3474b.h((Function0) K5, c3507s);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new B.F(i10, 21, aVar);
        }
    }

    public static String h(String str) {
        Context context = com.bumptech.glide.d.f25488b;
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            AbstractC2093y.k("f", "getVersion NameNotFoundException : " + e10.getMessage());
            return "";
        } catch (Exception e11) {
            AbstractC2093y.k("f", "getVersion: " + e11.getMessage());
            return "";
        } catch (Throwable unused) {
            AbstractC2093y.k("f", "throwable");
            return "";
        }
    }

    public static final void i(int i10, Y9.a state, C1135a c1135a, Function2 onValueChange, InterfaceC3500o interfaceC3500o, int i11) {
        int i12;
        Intrinsics.d(state, "state");
        Intrinsics.d(onValueChange, "onValueChange");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1077915852);
        if ((i11 & 6) == 0) {
            i12 = (c3507s.d(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? c3507s.f(state) : c3507s.h(state) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= (i11 & 512) == 0 ? c3507s.f(c1135a) : c3507s.h(c1135a) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c3507s.h(onValueChange) ? 2048 : 1024;
        }
        if (c3507s.N(i12 & 1, (i12 & 1171) != 1170)) {
            boolean z5 = ((i12 & 7168) == 2048) | ((i12 & 14) == 4);
            Object K5 = c3507s.K();
            if (z5 || K5 == C3498n.f45850a) {
                K5 = new C3563b(i10, 2, onValueChange);
                c3507s.g0(K5);
            }
            kotlin.jvm.internal.k.e(c1135a, state, (Function1) K5, null, null, c3507s, ((i12 >> 6) & 14) | (i12 & 112), 24);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new l7.c(i10, state, c1135a, onValueChange, i11, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0011, code lost:
    
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0015, code lost:
    
        return r2 - r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int j(int r2, int r3, int r4, boolean r5) {
        /*
            r0 = 0
            if (r3 < r4) goto L8
            if (r5 == 0) goto L6
            return r0
        L6:
            int r4 = r4 - r3
            return r4
        L8:
            if (r5 != 0) goto Ld
            if (r3 > r2) goto L16
            goto L11
        Ld:
            int r1 = r4 - r3
            if (r1 <= r2) goto L16
        L11:
            if (r5 == 0) goto L14
            goto L21
        L14:
            int r2 = r2 - r3
            return r2
        L16:
            if (r5 == 0) goto L1b
            if (r3 > r2) goto L24
            goto L1f
        L1b:
            int r1 = r4 - r3
            if (r1 <= r2) goto L24
        L1f:
            if (r5 != 0) goto L22
        L21:
            return r2
        L22:
            int r2 = r2 - r3
            return r2
        L24:
            if (r5 != 0) goto L27
            return r0
        L27:
            int r4 = r4 - r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC2205j0.j(int, int, int, boolean):int");
    }

    public static final Pa.c k(String str, String str2) {
        Pa.c cVar = new Pa.c();
        cVar.f12430b = Pa.a.f12423c;
        Context a2 = ya.o.a();
        String str3 = null;
        try {
            PackageInfo packageInfo = a2.getPackageManager().getPackageInfo(a2.getPackageName(), 0);
            if (packageInfo != null) {
                str3 = packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        cVar.f12432d = str3;
        cVar.f12433e = str;
        cVar.f12434f = str2;
        Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        cVar.f12435g = valueOf;
        StringBuffer stringBuffer = new StringBuffer("anr_log_");
        stringBuffer.append(String.valueOf(valueOf));
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.c(stringBuffer2, "StringBuffer()\n            .append(InstrumentUtility.ANR_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
        cVar.f12429a = stringBuffer2;
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e A[LOOP:1: B:13:0x004c->B:14:0x004e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final Pa.c l(java.lang.Throwable r7) {
        /*
            Pa.c r0 = new Pa.c
            r0.<init>()
            Pa.a r1 = Pa.a.f12424d
            r0.f12430b = r1
            android.content.Context r1 = ya.o.a()
            java.lang.String r2 = r1.getPackageName()
            r3 = 0
            r4 = 0
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1d
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1d
            if (r1 != 0) goto L1f
        L1d:
            r1 = r4
            goto L21
        L1f:
            java.lang.String r1 = r1.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1d
        L21:
            r0.f12432d = r1
            java.lang.Throwable r1 = r7.getCause()
            if (r1 != 0) goto L2e
            java.lang.String r1 = r7.toString()
            goto L36
        L2e:
            java.lang.Throwable r1 = r7.getCause()
            java.lang.String r1 = java.lang.String.valueOf(r1)
        L36:
            r0.f12433e = r1
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
        L3d:
            if (r7 == 0) goto L61
            if (r7 == r4) goto L61
            java.lang.StackTraceElement[] r2 = r7.getStackTrace()
            java.lang.String r4 = "t.stackTrace"
            kotlin.jvm.internal.Intrinsics.c(r2, r4)
            int r4 = r2.length
            r5 = r3
        L4c:
            if (r5 >= r4) goto L5a
            r6 = r2[r5]
            int r5 = r5 + 1
            java.lang.String r6 = r6.toString()
            r1.put(r6)
            goto L4c
        L5a:
            java.lang.Throwable r2 = r7.getCause()
            r4 = r7
            r7 = r2
            goto L3d
        L61:
            java.lang.String r7 = r1.toString()
            r0.f12434f = r7
            long r1 = java.lang.System.currentTimeMillis()
            r7 = 1000(0x3e8, float:1.401E-42)
            long r3 = (long) r7
            long r1 = r1 / r3
            java.lang.Long r7 = java.lang.Long.valueOf(r1)
            r0.f12435g = r7
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            r1.<init>()
            java.lang.String r2 = "crash_log_"
            r1.append(r2)
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r1.append(r7)
            java.lang.String r7 = ".json"
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            java.lang.String r1 = "StringBuffer().append(t.logPrefix).append(timestamp.toString()).append(\".json\").toString()"
            kotlin.jvm.internal.Intrinsics.c(r7, r1)
            r0.f12429a = r7
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC2205j0.l(java.lang.Throwable):Pa.c");
    }

    public static final Pa.c m(JSONArray jSONArray) {
        Pa.c cVar = new Pa.c();
        cVar.f12430b = Pa.a.f12422b;
        Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        cVar.f12435g = valueOf;
        cVar.f12431c = jSONArray;
        StringBuffer stringBuffer = new StringBuffer("analysis_log_");
        stringBuffer.append(String.valueOf(valueOf));
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.c(stringBuffer2, "StringBuffer()\n            .append(InstrumentUtility.ANALYSIS_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
        cVar.f12429a = stringBuffer2;
        return cVar;
    }

    public static final Collection n(Collection collection, Collection collection2) {
        Intrinsics.d(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (com.google.android.gms.internal.auth.AbstractC2083t.o(r9, r1, kotlin.jvm.internal.Intrinsics.areEqual(r7, r2) ? r0.getWidth() : n5.f.e(r7.f50532a, r8), kotlin.jvm.internal.Intrinsics.areEqual(r7, r2) ? r0.getHeight() : n5.f.e(r7.f50533b, r8), r8) == 1.0d) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap o(android.graphics.drawable.Drawable r5, android.graphics.Bitmap.Config r6, k5.f r7, int r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC2205j0.o(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, k5.f, int, boolean):android.graphics.Bitmap");
    }

    public static void p(Mi.o oVar, Function2 function2) {
        for (Map.Entry entry : oVar.d()) {
            function2.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }

    public static ai.c q(List list) {
        return new ai.c((Boolean) list.get(0), (Long) list.get(1), (Boolean) list.get(2), (String) list.get(3), (Long) list.get(4));
    }

    public static ci.O r(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.ByteArray");
        return new ci.O((byte[]) obj, (C1633k0) list.get(1));
    }

    public static C1641o0 s(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformColor>");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Double>");
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
        return new C1641o0((List) obj, (List) obj2, ((Long) obj3).longValue());
    }

    public static C3954d t(List list) {
        return new C3954d((String) list.get(0));
    }

    public static final String u(String codeVerifier) {
        Intrinsics.d(codeVerifier, "codeVerifier");
        if (!x(codeVerifier)) {
            throw new ya.i("Invalid Code Verifier.");
        }
        try {
            byte[] bytes = codeVerifier.getBytes(kotlin.text.a.f50920b);
            Intrinsics.c(bytes, "(this as java.lang.String).getBytes(charset)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            String encodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            Intrinsics.c(encodeToString, "{\n      // try to generate challenge with S256\n      val bytes: ByteArray = codeVerifier.toByteArray(Charsets.US_ASCII)\n      val messageDigest = MessageDigest.getInstance(\"SHA-256\")\n      messageDigest.update(bytes, 0, bytes.size)\n      val digest = messageDigest.digest()\n\n      Base64.encodeToString(digest, Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP)\n    }");
            return encodeToString;
        } catch (Exception e10) {
            throw new ya.i(e10);
        }
    }

    public static final int v(h1.s sVar, int i10) {
        boolean z5 = sVar.compareTo(h1.s.f46064d) >= 0;
        boolean z6 = i10 == 1;
        if (z6 && z5) {
            return 3;
        }
        if (z5) {
            return 1;
        }
        return z6 ? 2 : 0;
    }

    public static int[] w(String str) {
        int i10;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int indexOf = str.indexOf(35);
        if (indexOf != -1) {
            length = indexOf;
        }
        int indexOf2 = str.indexOf(63);
        if (indexOf2 == -1 || indexOf2 > length) {
            indexOf2 = length;
        }
        int indexOf3 = str.indexOf(47);
        if (indexOf3 == -1 || indexOf3 > indexOf2) {
            indexOf3 = indexOf2;
        }
        int indexOf4 = str.indexOf(58);
        if (indexOf4 > indexOf3) {
            indexOf4 = -1;
        }
        int i11 = indexOf4 + 2;
        if (i11 < indexOf2 && str.charAt(indexOf4 + 1) == '/' && str.charAt(i11) == '/') {
            i10 = str.indexOf(47, indexOf4 + 3);
            if (i10 == -1 || i10 > indexOf2) {
                i10 = indexOf2;
            }
        } else {
            i10 = indexOf4 + 1;
        }
        iArr[0] = indexOf4;
        iArr[1] = i10;
        iArr[2] = indexOf2;
        iArr[3] = length;
        return iArr;
    }

    public static final boolean x(String str) {
        if (str == null || str.length() == 0 || str.length() < 43 || str.length() > 128) {
            return false;
        }
        return new Regex("^[-._~A-Za-z0-9]+$").c(str);
    }

    public static final Zk.l y(ArrayList arrayList) {
        Zk.l lVar = new Zk.l();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Jk.o oVar = (Jk.o) next;
            if (oVar != null && oVar != Jk.n.f8587b) {
                lVar.add(next);
            }
        }
        return lVar;
    }

    public static final Pa.c z(File file) {
        Intrinsics.d(file, "file");
        Pa.c cVar = new Pa.c();
        String name = file.getName();
        Intrinsics.c(name, "file.name");
        cVar.f12429a = name;
        cVar.f12430b = kotlin.text.p.m1(name, "crash_log_", false) ? Pa.a.f12424d : kotlin.text.p.m1(name, "shield_log_", false) ? Pa.a.f12425e : kotlin.text.p.m1(name, "thread_check_log_", false) ? Pa.a.f12426f : kotlin.text.p.m1(name, "analysis_log_", false) ? Pa.a.f12422b : kotlin.text.p.m1(name, "anr_log_", false) ? Pa.a.f12423c : Pa.a.f12421a;
        JSONObject S6 = A2.k.S(name);
        if (S6 != null) {
            cVar.f12435g = Long.valueOf(S6.optLong("timestamp", 0L));
            cVar.f12432d = S6.optString("app_version", null);
            cVar.f12433e = S6.optString(Param.REASON, null);
            cVar.f12434f = S6.optString("callstack", null);
            cVar.f12431c = S6.optJSONArray("feature_names");
        }
        return cVar;
    }
}
