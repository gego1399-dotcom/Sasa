package Qb;

import A.t0;
import A2.k;
import B.C0167w;
import B.L0;
import D.C0240m;
import D.I;
import D.n0;
import F.C0343l;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.C0460c;
import I.InterfaceC0464g;
import I.b0;
import I.c0;
import I.g0;
import K.c;
import K.s;
import K.u;
import L6.E;
import Of.h;
import Ol.l;
import P4.y;
import Q0.InterfaceC0716w;
import Q0.M;
import Q0.j0;
import Rd.A0;
import Rj.J;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.C0885u;
import S0.InterfaceC0877l;
import V7.C1007l;
import V7.C1009n;
import Vl.C1019j;
import W7.g;
import W7.m;
import W7.n;
import W7.r;
import W9.p;
import a1.AbstractC1115o;
import aa.C1138d;
import ak.AbstractC1196o;
import ak.C1195n;
import ak.i0;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.net.Uri;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.runtime.d;
import ci.C1621e0;
import ci.EnumC1623f0;
import ci.K;
import com.checkout.components.interfaces.model.paymentsession.StoredCardConsentType;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.checkout.components.rememberme.model.CustomerInfo;
import com.google.android.gms.internal.measurement.AbstractC2232l7;
import com.google.android.gms.internal.measurement.AbstractC2242m7;
import com.google.android.gms.internal.measurement.C2215k0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import de.C2959j;
import ei.C3217a;
import fd.C3301c;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3476c;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import jk.AbstractC3990s;
import k2.C4008h;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.o;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONArray;
import org.json.JSONObject;
import p0.C4557b;
import p8.e;
import q1.q;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4828i;
import t0.C4829j;
import t0.C4834o;
import t0.InterfaceC4837r;
import xj.C5218b;
import z0.C5365c;
import z2.F;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static E f12809a;

    /* JADX WARN: Removed duplicated region for block: B:35:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e6 A[EDGE_INSN: B:43:0x01e6->B:40:0x01e6 BREAK  A[LOOP:0: B:2:0x0005->B:42:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static S2.f A(com.google.firebase.messaging.C2637g r23, Va.j r24, Sd.a r25) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qb.a.A(com.google.firebase.messaging.g, Va.j, Sd.a):S2.f");
    }

    public static int D(Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static final C1195n E(i0 i0Var) {
        Intrinsics.d(i0Var, "<this>");
        C1195n c1195n = (C1195n) AbstractC3990s.f50254d.get(i0Var);
        return c1195n == null ? AbstractC1196o.f(i0Var) : c1195n;
    }

    public static final C5365c F(InterfaceC0716w interfaceC0716w) {
        C5365c f6 = j0.f(interfaceC0716w);
        long i10 = interfaceC0716w.i(f6.c());
        float f10 = f6.f58662c;
        float f11 = f6.f58663d;
        long i11 = interfaceC0716w.i((Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L));
        return new C5365c(Float.intBitsToFloat((int) (i10 >> 32)), Float.intBitsToFloat((int) (i10 & 4294967295L)), Float.intBitsToFloat((int) (i11 >> 32)), Float.intBitsToFloat((int) (i11 & 4294967295L)));
    }

    public static boolean H(C2215k0 c2215k0) {
        AbstractC2232l7.f30303a.getClass();
        c2215k0.getClass();
        String str = "false";
        try {
            str = (String) AbstractC2242m7.f30320a.invoke(null, "tiktok_systrace", "false");
        } catch (Exception e10) {
            Log.e("SystemProperties", "get error", e10);
        }
        return str.equals("true");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final t0.InterfaceC4837r r28, K.s r29, I.b0 r30, I.InterfaceC0466i r31, t0.InterfaceC4823d r32, F.C0343l r33, boolean r34, D.C0240m r35, final kotlin.jvm.functions.Function1 r36, h0.InterfaceC3500o r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qb.a.a(t0.r, K.s, I.b0, I.i, t0.d, F.l, boolean, D.m, kotlin.jvm.functions.Function1, h0.o, int, int):void");
    }

    public static final void b(InterfaceC4837r interfaceC4837r, s sVar, b0 b0Var, InterfaceC0464g interfaceC0464g, C4828i c4828i, C0343l c0343l, boolean z5, C0240m c0240m, Function1 function1, InterfaceC3500o interfaceC3500o, int i10) {
        s sVar2;
        b0 b0Var2;
        InterfaceC0464g interfaceC0464g2;
        C0343l c0343l2;
        boolean z6;
        C0240m c0240m2;
        int i11;
        s sVar3;
        InterfaceC0464g interfaceC0464g3;
        b0 b0Var3;
        C0343l c0343l3;
        C0240m a2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1884325601);
        int i12 = i10 | (c3507s.f(interfaceC4837r) ? 4 : 2) | 46673296 | (c3507s.h(function1) ? 536870912 : 268435456);
        boolean z10 = true;
        if (c3507s.N(i12 & 1, (306783379 & i12) != 306783378)) {
            c3507s.S();
            if ((i10 & 1) == 0 || c3507s.x()) {
                s a10 = u.a(c3507s);
                float f6 = 0;
                c0 c0Var = new c0(f6, f6, f6, f6);
                C0460c c0460c = AbstractC0467j.f6825a;
                C0167w a11 = t0.a(c3507s);
                boolean f10 = c3507s.f(a11);
                Object K5 = c3507s.K();
                if (f10 || K5 == C3498n.f45850a) {
                    K5 = new C0343l(a11);
                    c3507s.g0(K5);
                }
                i11 = i12 & (-238608497);
                sVar3 = a10;
                interfaceC0464g3 = c0460c;
                b0Var3 = c0Var;
                c0343l3 = (C0343l) K5;
                a2 = n0.a(c3507s);
            } else {
                c3507s.Q();
                b0Var3 = b0Var;
                interfaceC0464g3 = interfaceC0464g;
                c0343l3 = c0343l;
                z10 = z5;
                a2 = c0240m;
                i11 = i12 & (-238608497);
                sVar3 = sVar;
            }
            c3507s.q();
            J.b(interfaceC4837r, sVar3, b0Var3, false, c0343l3, z10, a2, null, null, c4828i, interfaceC0464g3, function1, c3507s, (i11 & 14) | 1600896, 48 | ((i11 >> 18) & 7168), 1792);
            sVar2 = sVar3;
            c0343l2 = c0343l3;
            z6 = z10;
            c0240m2 = a2;
            interfaceC0464g2 = interfaceC0464g3;
            b0Var2 = b0Var3;
        } else {
            c3507s.Q();
            sVar2 = sVar;
            b0Var2 = b0Var;
            interfaceC0464g2 = interfaceC0464g;
            c0343l2 = c0343l;
            z6 = z5;
            c0240m2 = c0240m;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new c(interfaceC4837r, sVar2, b0Var2, interfaceC0464g2, c4828i, c0343l2, z6, c0240m2, function1, i10);
        }
    }

    public static final void c(DesignTokens designTokens, p pVar, p pVar2, Z9.c overflowImageStyle, Function0 onLogoutClick, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Intrinsics.d(overflowImageStyle, "overflowImageStyle");
        Intrinsics.d(onLogoutClick, "onLogoutClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1898874647);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(pVar2) : c3507s.h(pVar2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s.f(overflowImageStyle) : c3507s.h(overflowImageStyle) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.h(onLogoutClick) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if (c3507s.N(i11 & 1, (i11 & 9363) != 9362)) {
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = d.j(Boolean.FALSE);
                c3507s.g0(K5);
            }
            InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r f6 = b.f(c4834o, 24, 12);
            C4829j c4829j = C4822c.f54971a;
            M d7 = AbstractC0471n.d(c4829j, false);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, f6);
            C0876k c0876k = InterfaceC0877l.f14859d0;
            c0876k.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d8 = q.d(c0876k, c3507s, d7, c3507s, l10);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                q1.s.b(hashCode, c3507s, hashCode, d8);
            }
            C0872i c0872i = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i);
            I.i0 a2 = g0.a(AbstractC0467j.f6826b, C4822c.f54981k, c3507s, 54);
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, c4834o);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d10 = q.d(c0876k, c3507s, a2, c3507s, l11);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode2))) {
                q1.s.b(hashCode2, c3507s, hashCode2, d10);
            }
            C3474b.q(c3507s, c4, c0872i);
            C1138d c1138d = pVar2.f17848a;
            InterfaceC4837r interfaceC4837r = c1138d.f19884a;
            if (!(((double) 1.0f) > 0.0d)) {
                J.a.a("invalid weight; must be greater than zero");
            }
            Ol.d.c(C1138d.a(c1138d, interfaceC4837r.d(new LayoutWeightElement(1.0f, true)), null, 126), pVar2.f17849b, c3507s, 0);
            InterfaceC4837r o3 = androidx.compose.foundation.layout.c.o(c4834o, C4822c.f54973c, 2);
            M d11 = AbstractC0471n.d(c4829j, false);
            int hashCode3 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l12 = c3507s.l();
            InterfaceC4837r c10 = AbstractC4820a.c(c3507s, o3);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d12 = q.d(c0876k, c3507s, d11, c3507s, l12);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode3))) {
                q1.s.b(hashCode3, c3507s, hashCode3, d12);
            }
            C3474b.q(c3507s, c10, c0872i);
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = new G7.b(interfaceC3475b0, 5);
                c3507s.g0(K9);
            }
            Mj.a.f(Z9.c.a(overflowImageStyle, null, null, null, null, (Function0) K9, null, 191), "rm_wallet_menu", c3507s, 48, 0);
            boolean booleanValue = ((Boolean) interfaceC3475b0.getValue()).booleanValue();
            Object K10 = c3507s.K();
            if (K10 == w6) {
                K10 = new Mi.c(19);
                c3507s.g0(K10);
            }
            InterfaceC4837r a10 = androidx.compose.ui.platform.a.a(AbstractC1115o.a(c4834o, false, (Function1) K10), "rm_wallet_menu_logout_button");
            Object K11 = c3507s.K();
            if (K11 == w6) {
                K11 = new G7.b(interfaceC3475b0, 6);
                c3507s.g0(K11);
            }
            Function0 function0 = (Function0) K11;
            int i12 = i11 >> 3;
            l.b(pVar, booleanValue, function0, onLogoutClick, designTokens, a10, c3507s, (i12 & 7168) | (i12 & 14) | 384 | (DesignTokens.$stable << 12) | ((i11 << 12) & 57344));
            c3507s.p(true);
            c3507s.p(true);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new L0(designTokens, pVar, pVar2, overflowImageStyle, onLogoutClick, i10, 5);
        }
    }

    public static void d(StringBuilder sb2, String str) {
        sb2.append('\"');
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '\n') {
                sb2.append("%0A");
            } else if (charAt == '\r') {
                sb2.append("%0D");
            } else if (charAt == '\"') {
                sb2.append("%22");
            } else {
                sb2.append(charAt);
            }
        }
        sb2.append('\"');
    }

    public static void e(Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter("method");
            if (TextUtils.isEmpty(queryParameter)) {
                com.bumptech.glide.c.i("OmidNativeUrlHandler failed to handle url [" + uri.toString() + "] as 'method' not available");
                return;
            }
            if (queryParameter.hashCode() == -1407254715 && queryParameter.equals("attest")) {
                HashMap hashMap = new HashMap();
                for (String str : uri.getQueryParameterNames()) {
                    hashMap.put(str, uri.getQueryParameter(str));
                }
                try {
                    android.support.v4.media.session.a.g(h.f11417c.f11418a.getApplicationContext(), (String) hashMap.get("mechanism"), new Mf.a(hashMap));
                    return;
                } catch (Exception e10) {
                    com.bumptech.glide.c.f(4, e10, "Error processing attestation request in OmidNativeUrlHandler");
                    return;
                }
            }
            com.bumptech.glide.c.i("Unknown method in OmidNativeUrlHandler.handle :".concat(queryParameter));
        } catch (Exception e11) {
            com.bumptech.glide.c.f(4, e11, "OmidNativeUrlHandler failed to handle url [" + uri.toString() + "]");
        }
    }

    public static C2959j f(Map map) {
        Object obj = null;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("toolbarColor");
        Integer valueOf = str != null ? Integer.valueOf(Color.parseColor(str) | (-16777216)) : null;
        String str2 = (String) map.get("navigationBarColor");
        Integer valueOf2 = str2 != null ? Integer.valueOf((-16777216) | Color.parseColor(str2)) : null;
        String str3 = (String) map.get("navigationBarDividerColor");
        return new C2959j((Object) valueOf, obj, (Object) valueOf2, (Object) (str3 != null ? Integer.valueOf(Color.parseColor(str3)) : null), 18, false);
    }

    public static final e g(final CheckoutRememberMe checkoutRememberMe, StoredCardConsentType consentType, final CustomerInfo customerInfo, boolean z5, g gVar, I i10) {
        Intrinsics.d(consentType, "consentType");
        int i11 = r.f17710a[consentType.ordinal()];
        Continuation continuation = null;
        if (i11 == 1) {
            final int i12 = 1;
            int i13 = 0;
            return new e(consentType, new C4557b(true, -1088278118, new Function2() { // from class: W7.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i14 = i12;
                    InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                    int intValue = ((Integer) obj2).intValue();
                    switch (i14) {
                        case 0:
                            C3507s c3507s = (C3507s) interfaceC3500o;
                            if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                                checkoutRememberMe.StoredCardExplicitConsentView(customerInfo, c3507s, CustomerInfo.$stable | (CheckoutRememberMe.$stable << 3), 0);
                            } else {
                                c3507s.Q();
                            }
                            break;
                        default:
                            C3507s c3507s2 = (C3507s) interfaceC3500o;
                            if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                                Object K5 = c3507s2.K();
                                if (K5 == C3498n.f45850a) {
                                    K5 = new V5.f(23);
                                    c3507s2.g0(K5);
                                }
                                checkoutRememberMe.ImplicitConsentFieldsView(customerInfo, (Function0) K5, c3507s2, CustomerInfo.$stable | 48 | (CheckoutRememberMe.$stable << 6), 0);
                            } else {
                                c3507s2.Q();
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }), new C4557b(true, -429895239, new n(checkoutRememberMe, z5, i10, 1)), new C4557b(true, 228487640, new n(checkoutRememberMe, z5, i10, 0)), new C1007l(checkoutRememberMe, gVar, continuation, i13), new C1009n(checkoutRememberMe, continuation, i13));
        }
        if (i11 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        final int i14 = 0;
        C4557b c4557b = new C4557b(true, -353994863, new Function2() { // from class: W7.q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i142 = i14;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                switch (i142) {
                    case 0:
                        C3507s c3507s = (C3507s) interfaceC3500o;
                        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                            checkoutRememberMe.StoredCardExplicitConsentView(customerInfo, c3507s, CustomerInfo.$stable | (CheckoutRememberMe.$stable << 3), 0);
                        } else {
                            c3507s.Q();
                        }
                        break;
                    default:
                        C3507s c3507s2 = (C3507s) interfaceC3500o;
                        if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                            Object K5 = c3507s2.K();
                            if (K5 == C3498n.f45850a) {
                                K5 = new V5.f(23);
                                c3507s2.g0(K5);
                            }
                            checkoutRememberMe.ImplicitConsentFieldsView(customerInfo, (Function0) K5, c3507s2, CustomerInfo.$stable | 48 | (CheckoutRememberMe.$stable << 6), 0);
                        } else {
                            c3507s2.Q();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        int i15 = 1;
        return new e(consentType, c4557b, new C4557b(true, 991759344, new m(checkoutRememberMe, 2)), null, new C1007l(checkoutRememberMe, gVar, continuation, i15), new C1009n(checkoutRememberMe, continuation, i15));
    }

    public static C3301c h(String str) {
        return new C3301c(str);
    }

    public static Bitmap i(int i10, int i11, byte[] bArr) {
        BitmapFactory.Options options;
        int i12 = 0;
        if (i11 != -1) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, i10, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
            for (int max = Math.max(options.outWidth, options.outHeight); max > i11; max /= 2) {
                options.inSampleSize *= 2;
            }
        } else {
            options = null;
        }
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i10, options);
        if (options != null) {
            options.inSampleSize = 1;
        }
        if (decodeByteArray == null) {
            throw F.a(new IllegalStateException(), "Could not decode image data");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            C4008h c4008h = new C4008h(byteArrayInputStream);
            byteArrayInputStream.close();
            switch (c4008h.c()) {
                case 3:
                case 4:
                    i12 = 180;
                    break;
                case 5:
                case 8:
                    i12 = 270;
                    break;
                case 6:
                case 7:
                    i12 = 90;
                    break;
            }
            if (i12 == 0) {
                return decodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i12);
            return Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, false);
        } finally {
        }
    }

    public static final void j(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        C5218b g8 = o.g();
        InterfaceC4645c p22 = connection.p2("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (p22.l2()) {
            try {
                g8.add(p22.M1(0));
            } finally {
            }
        }
        Unit unit = Unit.INSTANCE;
        A0.n(p22, null);
        ListIterator listIterator = o.a(g8).listIterator(0);
        while (true) {
            C0885u c0885u = (C0885u) listIterator;
            if (!c0885u.hasNext()) {
                return;
            }
            String str = (String) c0885u.next();
            if (kotlin.text.p.m1(str, "room_fts_content_sync_", false)) {
                y.S("DROP TRIGGER IF EXISTS ".concat(str), connection);
            }
        }
    }

    public static final void k() {
        File[] listFiles;
        HashSet hashSet = ya.o.f58431a;
        if (!ya.E.a() || y.j0()) {
            return;
        }
        File z5 = k.z();
        int i10 = 0;
        if (z5 == null) {
            listFiles = new File[0];
        } else {
            listFiles = z5.listFiles(new B5.I(2));
            Intrinsics.c(listFiles, "reportDir.listFiles { dir, name ->\n      name.matches(Regex(String.format(\"^%s[0-9]+.json$\", InstrumentUtility.ERROR_REPORT_PREFIX)))\n    }");
        }
        ArrayList arrayList = new ArrayList();
        int length = listFiles.length;
        int i11 = 0;
        while (i11 < length) {
            File file = listFiles[i11];
            i11++;
            Intrinsics.d(file, "file");
            Ta.a aVar = new Ta.a();
            String name = file.getName();
            Intrinsics.c(name, "file.name");
            aVar.f15719a = name;
            JSONObject S6 = k.S(name);
            if (S6 != null) {
                aVar.f15721c = Long.valueOf(S6.optLong("timestamp", 0L));
                aVar.f15720b = S6.optString("error_message", null);
            }
            if (aVar.f15720b != null && aVar.f15721c != null) {
                arrayList.add(aVar);
            }
        }
        kotlin.collections.p.n(new I3.d(9), arrayList);
        JSONArray jSONArray = new JSONArray();
        for (int i12 = 0; i12 < arrayList.size() && i12 < 1000; i12++) {
            jSONArray.put(arrayList.get(i12));
        }
        k.U("error_reports", jSONArray, new Ta.b(i10, arrayList));
    }

    public static View l(View view, int i10) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View findViewById = viewGroup.getChildAt(i11).findViewById(i10);
            if (findViewById != null) {
                return findViewById;
            }
        }
        return null;
    }

    public static final String m(Exception exc, Integer num) {
        if (num == null) {
            return "message=".concat(kotlin.jvm.internal.k.X(exc));
        }
        return "httpStatus=" + num + ", message=" + kotlin.jvm.internal.k.X(exc);
    }

    public static C1621e0 n(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCapType");
        return new C1621e0((EnumC1623f0) obj, (K) list.get(1), (Double) list.get(2));
    }

    public static ci.L0 o(List list) {
        return new ci.L0((Double) list.get(0), (Double) list.get(1));
    }

    public static C3217a p(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        return new C3217a((String) obj, (String) list.get(1));
    }

    public static final File r() {
        File file = new File(ya.o.a().getFilesDir(), "facebook_ml/");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static io.sentry.protocol.e s(int i10) {
        if (i10 == 1) {
            return io.sentry.protocol.e.PORTRAIT;
        }
        if (i10 != 2) {
            return null;
        }
        return io.sentry.protocol.e.LANDSCAPE;
    }

    public static boolean u(Activity activity) {
        return activity.isInMultiWindowMode();
    }

    public static boolean v(Uri uri) {
        return uri != null && RemoteMessageConst.Notification.CONTENT.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static final boolean w(C1019j c1019j) {
        C1019j c1019j2;
        int i10;
        Intrinsics.d(c1019j, "<this>");
        try {
            c1019j2 = new C1019j();
            long j10 = c1019j.f17162b;
            long j11 = 64;
            if (j10 <= 64) {
                j11 = j10;
            }
            c1019j.d(c1019j2, 0L, j11);
        } catch (EOFException unused) {
        }
        for (i10 = 0; i10 < 16; i10++) {
            if (c1019j2.n1()) {
                return true;
            }
            int o3 = c1019j2.o();
            if (Character.isISOControl(o3) && !Character.isWhitespace(o3)) {
                return false;
            }
        }
        return true;
    }

    public static final void x(h0.A0 a02, InterfaceC3476c interfaceC3476c, int i10) {
        while (true) {
            int i11 = a02.f45702v;
            if (i10 > i11 && i10 < a02.u) {
                return;
            }
            if (i11 == 0 && i10 == 0) {
                return;
            }
            a02.L();
            if (a02.x(a02.f45702v)) {
                interfaceC3476c.q();
            }
            a02.j();
        }
    }

    public static void z(Throwable th2) {
        if (th2 instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    public abstract void B(boolean z5);

    public abstract void C(boolean z5);

    public abstract TransformationMethod G(TransformationMethod transformationMethod);

    public abstract InputFilter[] q(InputFilter[] inputFilterArr);

    public abstract boolean t();

    public abstract long y();
}
