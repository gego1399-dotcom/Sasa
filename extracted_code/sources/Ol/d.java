package Ol;

import A.AbstractC0032a;
import A.B;
import B.C0174z0;
import B.L0;
import D.I;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.g0;
import I.i0;
import J9.q;
import L.H;
import M0.C0596o;
import M0.w;
import Q0.M;
import Qk.AbstractC0744z;
import Qk.C;
import Qk.F;
import Qk.Q;
import Rd.E;
import Rj.InterfaceC0848d;
import Rj.InterfaceC0849e;
import Rj.InterfaceC0851g;
import Rj.y;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import Uj.n0;
import Uj.o0;
import V3.AbstractC0990u;
import V3.L;
import V3.Y;
import V3.Z;
import W3.o;
import W3.r;
import W3.s;
import aa.C1138d;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import android.animation.TimeInterpolator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Path;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsListView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.ScrollingView;
import ci.C1617c0;
import ci.C1633k0;
import ci.J0;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.ui.model.CountryPickerType;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.google.android.recaptcha.internal.I7;
import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import e0.E1;
import ea.AbstractC3191b;
import gl.InterfaceC3448j;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import hl.C3609A;
import hl.C3610B;
import hl.v;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.File;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.x;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p0.C4557b;
import q0.AbstractC4628k;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class d implements W1.e {

    /* renamed from: a, reason: collision with root package name */
    public static Dm.a f11572a;

    public static final boolean A(String str) {
        Intrinsics.d(str, "<this>");
        return str.length() > 1 && str.charAt(0) == '1' && Intrinsics.e(str.charAt(1), 50) > 0;
    }

    public static boolean B(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static final boolean C(C0596o c0596o) {
        List list = c0596o.f10011a;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((w) list.get(i10)).f10034i != 2) {
                return false;
            }
        }
        return true;
    }

    public static final boolean D(String str) {
        Intrinsics.d(str, "<this>");
        return !StringsKt.G1(str) && Intrinsics.e(str.charAt(0), 49) > 0;
    }

    public static boolean E() {
        return e.f11573d;
    }

    public static void F(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final F0.a G(int r44, h0.InterfaceC3500o r45, int r46) {
        /*
            Method dump skipped, instructions count: 1314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ol.d.G(int, h0.o, int):F0.a");
    }

    public static E H(String str) {
        String str2;
        try {
            URI uri = new URI(str);
            if (uri.isAbsolute()) {
                try {
                    uri.toURL();
                } catch (Exception unused) {
                    return new E(null, null, null);
                }
            }
            String str3 = "";
            if (uri.getScheme() == null) {
                str2 = "";
            } else {
                str2 = uri.getScheme() + "://";
            }
            String rawAuthority = uri.getRawAuthority() == null ? "" : uri.getRawAuthority();
            if (uri.getRawPath() != null) {
                str3 = uri.getRawPath();
            }
            return new E(str2 + s(rawAuthority) + str3, uri.getRawQuery(), uri.getRawFragment());
        } catch (Exception unused2) {
            return new E(null, null, null);
        }
    }

    public static C5435f I(C5435f c5435f, String str, String str2, int i10) {
        char charAt;
        char charAt2;
        Object obj;
        boolean z5 = (i10 & 4) != 0;
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if (!c5435f.f59216b) {
            String c2 = c5435f.c();
            if (p.m1(c2, str, false) && c2.length() != str.length() && ('a' > (charAt = c2.charAt(str.length())) || charAt >= '{')) {
                if (str2 != null) {
                    return C5435f.e(str2.concat(StringsKt.N1(c2, str)));
                }
                if (!z5) {
                    return c5435f;
                }
                String N12 = StringsKt.N1(c2, str);
                if (N12.length() != 0 && Cm.l.E(0, N12)) {
                    if (N12.length() != 1 && Cm.l.E(1, N12)) {
                        Iterator it = new Qj.g(0, N12.length() - 1, 1).iterator();
                        while (true) {
                            if (!((Qj.f) it).f12962c) {
                                obj = null;
                                break;
                            }
                            obj = ((x) it).next();
                            if (!Cm.l.E(((Number) obj).intValue(), N12)) {
                                break;
                            }
                        }
                        Integer num = (Integer) obj;
                        if (num != null) {
                            int intValue = num.intValue() - 1;
                            String substring = N12.substring(0, intValue);
                            Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                            String K5 = Cm.l.K(substring);
                            String substring2 = N12.substring(intValue);
                            Intrinsics.c(substring2, "this as java.lang.String).substring(startIndex)");
                            N12 = K5.concat(substring2);
                        } else {
                            N12 = Cm.l.K(N12);
                        }
                    } else if (N12.length() != 0 && 'A' <= (charAt2 = N12.charAt(0)) && charAt2 < '[') {
                        char lowerCase = Character.toLowerCase(charAt2);
                        String substring3 = N12.substring(1);
                        Intrinsics.c(substring3, "this as java.lang.String).substring(startIndex)");
                        N12 = lowerCase + substring3;
                    }
                }
                if (C5435f.f(N12)) {
                    return C5435f.e(N12);
                }
            }
        }
        return null;
    }

    public static Intent J(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i10) {
        return context.registerReceiver(broadcastReceiver, intentFilter, null, null, i10);
    }

    public static final L K(Y[] yArr, InterfaceC3500o interfaceC3500o) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        Context context = (Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b);
        Object[] copyOf = Arrays.copyOf(yArr, yArr.length);
        I7 i72 = new I7(r.f17504c, new s(context, 0));
        boolean h6 = c3507s.h(context);
        Object K5 = c3507s.K();
        if (h6 || K5 == C3498n.f45850a) {
            K5 = new o0(4, context);
            c3507s.g0(K5);
        }
        L l10 = (L) AbstractC4628k.e(copyOf, i72, (Function0) K5, c3507s, 0, 4);
        for (Y y6 : yArr) {
            l10.f16730v.a(y6);
        }
        return l10;
    }

    public static int L(Context context, int i10, int i11) {
        TypedValue I10 = kc.d.I(context, i10);
        return (I10 == null || I10.type != 16) ? i11 : I10.data;
    }

    public static TimeInterpolator M(Context context, int i10, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String valueOf = String.valueOf(typedValue.string);
        if (!B(valueOf, "cubic-bezier") && !B(valueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (B(valueOf, "cubic-bezier")) {
            String[] split = valueOf.substring(13, valueOf.length() - 1).split(",");
            if (split.length == 4) {
                return new PathInterpolator(x(0, split), x(1, split), x(2, split), x(3, split));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
        }
        if (!B(valueOf, "path")) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(valueOf));
        }
        String i11 = B.i(1, 5, valueOf);
        Path path = new Path();
        try {
            I1.c.b(kotlin.jvm.internal.j.t(i11), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e10) {
            throw new RuntimeException("Error in parsing ".concat(i11), e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final d1.M N(Z9.h r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ol.d.N(Z9.h, boolean):d1.M");
    }

    public static final Object O(Aj.k kVar, Object obj, Object obj2, Function2 function2, Continuation continuation) {
        Object invoke;
        Object l10 = il.h.l(kVar, obj2);
        try {
            C3610B c3610b = new C3610B(kVar, continuation);
            if (function2 == null) {
                invoke = Bj.g.wrapWithContinuationImpl(function2, obj, c3610b);
            } else {
                A.e(2, function2);
                invoke = function2.invoke(obj, c3610b);
            }
            il.h.e(kVar, l10);
            if (invoke == Bj.h.getCOROUTINE_SUSPENDED()) {
                A2.k.Q(continuation);
            }
            return invoke;
        } catch (Throwable th2) {
            il.h.e(kVar, l10);
            throw th2;
        }
    }

    public static boolean Q(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final void a(T9.d dVar, AbstractC0990u navController, CountryPickerType type, Country country, Function1 onCountrySelected, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s;
        T9.d viewModel = dVar;
        Intrinsics.d(viewModel, "viewModel");
        Intrinsics.d(navController, "navController");
        Intrinsics.d(type, "type");
        Intrinsics.d(onCountrySelected, "onCountrySelected");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-853741181);
        int i11 = (c3507s2.h(viewModel) ? 4 : 2) | i10 | (c3507s2.h(navController) ? 32 : 16);
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.d(type.ordinal()) ? 256 : 128;
        }
        int i12 = i11 | (c3507s2.d(country == null ? -1 : country.ordinal()) ? 2048 : 1024) | (c3507s2.h(onCountrySelected) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        if (c3507s2.N(i12 & 1, (i12 & 9363) != 9362)) {
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(viewModel.f15714A, c3507s2, 0);
            Z9.d dVar2 = AbstractC3191b.f44011a;
            String str = "address_country_picker_screen_type_" + type + ".name";
            boolean h6 = c3507s2.h(viewModel);
            Object K5 = c3507s2.K();
            if (h6 || K5 == C3498n.f45850a) {
                I i13 = new I(0, dVar, T9.d.class, "onBottomSheetDismissed", "onBottomSheetDismissed()V", 0, 2);
                viewModel = dVar;
                c3507s2.g0(i13);
                K5 = i13;
            }
            c3507s = c3507s2;
            AbstractC2205j0.b((Function0) ((InterfaceC0851g) K5), navController, viewModel.f15716C, str, p0.h.d(988499614, new q(viewModel, country, type, onCountrySelected, b7), c3507s2), c3507s, (i12 & 112) | 24576);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new L0(dVar, navController, type, country, onCountrySelected, i10, 6);
        }
    }

    public static final void b(C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2002677556);
        int i11 = (c3507s.h(c4557b) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            InterfaceC4837r i12 = androidx.compose.foundation.layout.b.i(C4834o.f54997a, s8.c.f54850a, BitmapDescriptorFactory.HUE_RED, s8.c.f54851b, s8.c.f54852c, 2);
            M d7 = AbstractC0471n.d(C4822c.f54971a, false);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, i12);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, d7, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            c4557b.invoke(c3507s, Integer.valueOf(i11 & 14));
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H(c4557b, i10, 3);
        }
    }

    public static final void c(C1138d style, Y9.d state, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s;
        Intrinsics.d(style, "style");
        Intrinsics.d(state, "state");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(1285703365);
        if ((i10 & 6) == 0) {
            i11 = (c3507s2.f(style) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.f(state) ? 32 : 16;
        }
        if (c3507s2.N(i11 & 1, (i11 & 19) != 18)) {
            InterfaceC4837r interfaceC4837r = style.f19884a;
            i0 a2 = g0.a(AbstractC0467j.f6825a, C4822c.f54981k, c3507s2, 48);
            int hashCode = Long.hashCode(c3507s2.f45926T);
            InterfaceC3489i0 l10 = c3507s2.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, interfaceC4837r);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s2.Z();
            if (c3507s2.f45925S) {
                c3507s2.k(c0874j);
            } else {
                c3507s2.j0();
            }
            C3474b.q(c3507s2, a2, C0876k.f14849f);
            C3474b.q(c3507s2, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
            }
            C3474b.q(c3507s2, c2, C0876k.f14847d);
            c3507s2.W(-9206589);
            String str = (String) state.f18696a.getValue();
            int i12 = style.f19885b;
            boolean z5 = style.f19886c;
            int i13 = style.f19887d;
            Function1 function1 = style.f19888e;
            d1.M m = style.f19889f;
            if (m == null) {
                c3507s2.W(-52801727);
                m = (d1.M) c3507s2.j(E1.f43192a);
            } else {
                c3507s2.W(-52802626);
            }
            c3507s2.p(false);
            E1.b(str, C4834o.f54997a, 0L, 0L, 0L, 0L, i12, z5, i13, 0, function1, m, c3507s2, 0, 18428);
            c3507s = c3507s2;
            c3507s.p(false);
            c3507s.p(true);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(style, state, i10, 9);
        }
    }

    public static final ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ed.p pVar = (ed.p) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", pVar.f44057a);
            bundle.putLong("event_timestamp", pVar.f44058b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0040 -> B:10:0x0043). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(M0.N r7, Cj.a r8) {
        /*
            boolean r0 = r8 instanceof a0.C1096y
            if (r0 == 0) goto L13
            r0 = r8
            a0.y r0 = (a0.C1096y) r0
            int r1 = r0.f19606l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19606l = r1
            goto L18
        L13:
            a0.y r0 = new a0.y
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f19605k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f19606l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            M0.N r7 = r0.f19604j
            kotlin.ResultKt.a(r8)
            goto L43
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.a(r8)
        L36:
            M0.p r8 = M0.p.f10017b
            r0.f19604j = r7
            r0.f19606l = r3
            java.lang.Object r8 = r7.b(r8, r0)
            if (r8 != r1) goto L43
            return r1
        L43:
            M0.o r8 = (M0.C0596o) r8
            java.util.List r2 = r8.f10011a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
        L4f:
            if (r5 >= r4) goto L61
            java.lang.Object r6 = r2.get(r5)
            M0.w r6 = (M0.w) r6
            boolean r6 = M0.v.a(r6)
            if (r6 != 0) goto L5e
            goto L36
        L5e:
            int r5 = r5 + 1
            goto L4f
        L61:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Ol.d.e(M0.N, Cj.a):java.lang.Object");
    }

    public static final L f(Context context) {
        Intrinsics.d(context, "context");
        L l10 = new L(context);
        Z z5 = l10.f16730v;
        z5.a(new W3.g(z5));
        l10.f16730v.a(new W3.i());
        l10.f16730v.a(new o());
        return l10;
    }

    public static final void g(Jl.a aVar, Jl.c cVar, String str) {
        Jl.e.f8618i.fine(cVar.f8610b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + aVar.f8603a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(M0.N r16, R6.p r17, E6.m r18, M0.C0596o r19, Cj.a r20) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ol.d.h(M0.N, R6.p, E6.m, M0.o, Cj.a):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ac, code lost:
    
        if (r14 == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a A[Catch: CancellationException -> 0x0032, TryCatch #0 {CancellationException -> 0x0032, blocks: (B:12:0x002d, B:13:0x00af, B:15:0x00b7, B:17:0x00c6, B:19:0x00d2, B:21:0x00d5, B:24:0x00d8, B:28:0x00dc, B:32:0x0043, B:34:0x0066, B:36:0x006a, B:38:0x0076, B:39:0x0082, B:43:0x0095, B:47:0x007e, B:49:0x004d), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(M0.N r11, P.i0 r12, M0.C0596o r13, Cj.a r14) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ol.d.i(M0.N, P.i0, M0.o, Cj.a):java.lang.Object");
    }

    public static final InterfaceC3448j j(InterfaceC3448j interfaceC3448j, Aj.k kVar) {
        return ((interfaceC3448j instanceof C3609A) || (interfaceC3448j instanceof v)) ? interfaceC3448j : new A.E(interfaceC3448j, kVar);
    }

    public static final Qi.a k(Qi.a aVar) {
        Intrinsics.d(aVar, "<this>");
        y yVar = aVar.f12949b;
        Intrinsics.checkNotNull(yVar);
        y yVar2 = ((Rj.B) yVar.e().get(0)).f14557b;
        Intrinsics.checkNotNull(yVar2);
        InterfaceC0849e b7 = yVar2.b();
        Intrinsics.b(b7, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
        return new Qi.a((InterfaceC0848d) b7, yVar2);
    }

    public static Ia.d l(JSONObject jSONObject) {
        float[] fArr;
        if (jSONObject == null) {
            return null;
        }
        try {
            String useCase = jSONObject.getString("use_case");
            String assetUri = jSONObject.getString("asset_uri");
            String optString = jSONObject.optString("rules_uri", null);
            int i10 = jSONObject.getInt("version_id");
            ConcurrentHashMap concurrentHashMap = Ia.e.f7752a;
            JSONArray jSONArray = jSONObject.getJSONArray("thresholds");
            if (jSONArray == null) {
                fArr = null;
            } else {
                float[] fArr2 = new float[jSONArray.length()];
                int length = jSONArray.length();
                if (length > 0) {
                    int i11 = 0;
                    while (true) {
                        int i12 = i11 + 1;
                        try {
                            String string = jSONArray.getString(i11);
                            Intrinsics.c(string, "jsonArray.getString(i)");
                            fArr2[i11] = Float.parseFloat(string);
                        } catch (JSONException unused) {
                        }
                        if (i12 >= length) {
                            break;
                        }
                        i11 = i12;
                    }
                }
                fArr = fArr2;
            }
            Intrinsics.c(useCase, "useCase");
            Intrinsics.c(assetUri, "assetUri");
            return new Ia.d(useCase, assetUri, optString, i10, fArr);
        } catch (Exception unused2) {
            return null;
        }
    }

    public static e m() {
        if (e.f11573d) {
            return new e();
        }
        return null;
    }

    public static final n0 o(y type) {
        Intrinsics.d(type, "type");
        AbstractC0744z abstractC0744z = ((n0) type).f16355a;
        if (!(abstractC0744z instanceof F)) {
            throw new IllegalArgumentException(("Non-simple type cannot be a mutable collection type: " + type).toString());
        }
        InterfaceC1188g j10 = abstractC0744z.x().j();
        InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
        if (interfaceC1186e == null) {
            throw new IllegalArgumentException("Non-class type cannot be a mutable collection type: " + type);
        }
        F f6 = (F) abstractC0744z;
        String str = Zj.d.f19336a;
        C5432c c5432c = (C5432c) Zj.d.f19346k.get(Gk.e.h(interfaceC1186e));
        if (c5432c == null) {
            throw new IllegalArgumentException("Not a readonly collection: " + interfaceC1186e);
        }
        Q v10 = Gk.e.e(interfaceC1186e).i(c5432c).v();
        Intrinsics.c(v10, "classifier.readOnlyToMutable().typeConstructor");
        int i10 = C.f12976a;
        Qk.M annotations = f6.w();
        List arguments = f6.t();
        boolean y6 = f6.y();
        Intrinsics.d(annotations, "annotations");
        Intrinsics.d(arguments, "arguments");
        return new n0(C.c(annotations, v10, arguments, y6), null);
    }

    public static final String q(int i10, String str) {
        Object m66constructorimpl;
        Intrinsics.d(str, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(StringsKt.y1(i10, str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m72isFailureimpl(m66constructorimpl)) {
            m66constructorimpl = "0";
        }
        return (String) m66constructorimpl;
    }

    public static void r(Ia.d dVar, ArrayList arrayList) {
        File[] listFiles;
        String str = dVar.f7744a;
        int i10 = dVar.f7747d;
        File r5 = Qb.a.r();
        if (r5 != null && (listFiles = r5.listFiles()) != null && listFiles.length != 0) {
            String str2 = str + '_' + i10;
            int length = listFiles.length;
            int i11 = 0;
            while (i11 < length) {
                File file = listFiles[i11];
                i11++;
                String name = file.getName();
                Intrinsics.c(name, "name");
                if (p.m1(name, str, false) && !p.m1(name, str2, false)) {
                    file.delete();
                }
            }
        }
        String str3 = str + '_' + i10;
        String str4 = dVar.f7745b;
        Ch.d dVar2 = new Ch.d(14, arrayList);
        File file2 = new File(Qb.a.r(), str3);
        if (file2.exists()) {
            dVar2.a(file2);
        } else {
            new Ha.i(str4, file2, dVar2).execute(new String[0]);
        }
    }

    public static String s(String str) {
        if (!str.contains("@")) {
            return str;
        }
        if (str.startsWith("@")) {
            return "[Filtered]".concat(str);
        }
        StringBuilder m = j0.f.m(str.substring(0, str.indexOf(64)).contains(":") ? "[Filtered]:[Filtered]" : "[Filtered]");
        m.append(str.substring(str.indexOf(64)));
        return m.toString();
    }

    public static io.sentry.internal.gestures.b t(SentryAndroidOptions sentryAndroidOptions, View view, float f6, float f10, io.sentry.internal.gestures.a aVar) {
        String z5;
        io.sentry.internal.gestures.b bVar;
        List<io.sentry.android.core.internal.gestures.a> gestureTargetLocators = sentryAndroidOptions.getGestureTargetLocators();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new io.sentry.android.core.internal.gestures.i(view, f6, f10));
        io.sentry.internal.gestures.b bVar2 = null;
        while (!arrayDeque.isEmpty()) {
            io.sentry.android.core.internal.gestures.i iVar = (io.sentry.android.core.internal.gestures.i) arrayDeque.poll();
            View view2 = iVar.f48448a;
            float f11 = iVar.f48450c;
            float f12 = iVar.f48449b;
            int width = view2.getWidth();
            int height = view2.getHeight();
            if (f12 >= BitmapDescriptorFactory.HUE_RED && f12 <= width && f11 >= BitmapDescriptorFactory.HUE_RED && f11 <= height) {
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int scrollX = viewGroup.getScrollX();
                    int scrollY = viewGroup.getScrollY();
                    for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                        View childAt = viewGroup.getChildAt(i10);
                        if (childAt != null) {
                            float left = (scrollX + f12) - childAt.getLeft();
                            float top = (scrollY + f11) - childAt.getTop();
                            Matrix matrix = childAt.getMatrix();
                            if (matrix != null && !matrix.isIdentity()) {
                                Matrix matrix2 = new Matrix();
                                if (matrix.invert(matrix2)) {
                                    float[] fArr = {left, top};
                                    matrix2.mapPoints(fArr);
                                    left = fArr[0];
                                    top = fArr[1];
                                }
                            }
                            arrayDeque.add(new io.sentry.android.core.internal.gestures.i(childAt, left, top));
                        }
                    }
                }
                for (int i11 = 0; i11 < gestureTargetLocators.size(); i11++) {
                    io.sentry.android.core.internal.gestures.a aVar2 = gestureTargetLocators.get(i11);
                    aVar2.getClass();
                    io.sentry.internal.gestures.a aVar3 = io.sentry.internal.gestures.a.CLICKABLE;
                    if (aVar == aVar3 && view2.isClickable() && view2.getVisibility() == 0) {
                        String z6 = z(view2);
                        if (z6 != null) {
                            bVar = new io.sentry.internal.gestures.b(view2, l.E(view2), z6);
                        }
                        bVar = null;
                    } else {
                        if (aVar == io.sentry.internal.gestures.a.SCROLLABLE) {
                            if ((((!((Boolean) aVar2.f48417a.a()).booleanValue() ? false : ScrollingView.class.isAssignableFrom(view2.getClass())) || AbsListView.class.isAssignableFrom(view2.getClass()) || ScrollView.class.isAssignableFrom(view2.getClass())) && view2.getVisibility() == 0) && (z5 = z(view2)) != null) {
                                bVar = new io.sentry.internal.gestures.b(view2, l.E(view2), z5);
                            }
                        }
                        bVar = null;
                    }
                    if (bVar != null) {
                        if (aVar == aVar3) {
                            bVar2 = bVar;
                        } else if (aVar == io.sentry.internal.gestures.a.SCROLLABLE) {
                            return bVar;
                        }
                    }
                }
            }
        }
        return bVar2;
    }

    public static final String u(long j10) {
        String l10;
        if (j10 <= -999500000) {
            l10 = Rh.C.l((j10 - 500000000) / 1000000000, " s ", new StringBuilder());
        } else if (j10 <= -999500) {
            l10 = Rh.C.l((j10 - 500000) / 1000000, " ms", new StringBuilder());
        } else if (j10 <= 0) {
            l10 = Rh.C.l((j10 - ServiceStarter.ERROR_UNKNOWN) / 1000, " µs", new StringBuilder());
        } else if (j10 < 999500) {
            l10 = Rh.C.l((j10 + ServiceStarter.ERROR_UNKNOWN) / 1000, " µs", new StringBuilder());
        } else if (j10 < 999500000) {
            l10 = Rh.C.l((j10 + 500000) / 1000000, " ms", new StringBuilder());
        } else {
            l10 = Rh.C.l((j10 + 500000000) / 1000000000, " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{l10}, 1));
    }

    public static C1617c0 v(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Double");
        return new C1617c0(((Double) obj).doubleValue(), (C1633k0) list.get(1));
    }

    public static J0 w(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue = ((Double) obj3).doubleValue();
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj4).longValue();
        Object obj5 = list.get(4);
        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue2 = ((Boolean) obj5).booleanValue();
        Object obj6 = list.get(5);
        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
        return new J0(str, booleanValue, doubleValue, longValue, booleanValue2, ((Long) obj6).longValue());
    }

    public static float x(int i10, String[] strArr) {
        float parseFloat = Float.parseFloat(strArr[i10]);
        if (parseFloat >= BitmapDescriptorFactory.HUE_RED && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    public static Dm.a y() {
        Dm.a eVar;
        if (f11572a == null) {
            Dm.b d7 = Am.d.d();
            if (d7 != null) {
                eVar = d7.c();
                if (d7 instanceof Cm.j) {
                    Cm.g.d("Temporary mdcAdapter given by SubstituteServiceProvider.");
                    Cm.g.d("This mdcAdapter will be replaced after backend initialization has completed.");
                }
            } else {
                Cm.g.a("Failed to find provider.");
                Cm.g.a("Defaulting to no-operation MDCAdapter implementation.");
                eVar = new Tc.e(26);
            }
            f11572a = eVar;
        }
        return f11572a;
    }

    public static String z(View view) {
        int id2 = view.getId();
        if (id2 != -1 && (((-16777216) & id2) != 0 || (16777215 & id2) == 0)) {
            Resources resources = view.getContext().getResources();
            if (resources == null) {
                return "";
            }
            try {
                return resources.getResourceEntryName(id2);
            } catch (Resources.NotFoundException unused) {
            }
        }
        return null;
    }

    public abstract void n(md.C c2, Set set);

    public abstract int p(md.C c2);
}
