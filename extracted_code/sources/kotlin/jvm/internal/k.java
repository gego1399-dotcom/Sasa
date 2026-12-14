package kotlin.jvm.internal;

import B.C0174z0;
import B.L0;
import B.V0;
import Fi.D;
import Fi.G;
import Fi.N;
import I.AbstractC0471n;
import Na.C0626w;
import Q0.M;
import Qk.AbstractC0722c;
import Qk.AbstractC0744z;
import Qk.F;
import Qk.Q;
import Qk.V;
import Qk.a0;
import Qk.c0;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import a1.C1108h;
import aa.C1135a;
import aa.C1136b;
import aa.C1138d;
import ae.C1147a;
import ak.InterfaceC1173Q;
import android.graphics.Typeface;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Range;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import ci.C1633k0;
import ci.C1643p0;
import ci.C1646r0;
import ci.K;
import ci.x0;
import ci.z0;
import com.checkout.components.ui.model.CountryPickerType;
import com.google.android.gms.internal.measurement.U;
import com.google.android.gms.internal.measurement.Z;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import f4.C3271a;
import g0.AbstractC3328c;
import h0.C3474b;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import ha.AbstractC3562a;
import ii.C3766a;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kg.C4044d;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C4073c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import mg.InterfaceC4255b;
import nc.C4413s;
import og.HandlerThreadC4522d;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONArray;
import org.json.JSONObject;
import pl.InterfaceC4609i;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.InterfaceC4837r;
import x8.AbstractC5192a;

/* loaded from: classes4.dex */
public abstract class k {
    public static double[] A(int i10, double d7) {
        double[] dArr = new double[(i10 * 2) + 1];
        int i11 = -i10;
        if (i11 <= i10) {
            while (true) {
                dArr[i11 + i10] = Math.exp(((-i11) * i11) / ((2 * d7) * d7));
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        return dArr;
    }

    public static final long G(InterfaceC4609i interfaceC4609i) {
        Intrinsics.d(interfaceC4609i, "<this>");
        return interfaceC4609i.y().f54034c;
    }

    public static int J(Object obj) {
        return ((O1.k) obj).f11039c;
    }

    public static boolean K(Object obj) {
        return ((O1.k) obj).f11040d;
    }

    public static int L(int i10, int[] iArr) {
        int collectionSizeOrDefault;
        int abs = Math.abs(iArr[0] - i10);
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 1; i12 < length; i12++) {
            int abs2 = Math.abs(iArr[i12] - i10);
            if (abs2 < abs) {
                i11 = i12;
                abs = abs2;
            }
        }
        if (i10 != iArr[i11]) {
            Qj.g gVar = new Qj.g(0, iArr.length - 1, 1);
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(gVar, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it = gVar.iterator();
            while (((Qj.f) it).f12962c) {
                arrayList.add(Integer.valueOf(iArr[((kotlin.collections.x) it).nextInt()]));
            }
            arrayList.toString();
            int i13 = iArr[i11];
        }
        return iArr[i11];
    }

    public static void S(B2.a aVar) {
        aVar.f1419k = -3.4028235E38f;
        aVar.f1418j = LinearLayoutManager.INVALID_OFFSET;
        CharSequence charSequence = aVar.f1409a;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                aVar.f1409a = SpannableString.valueOf(charSequence);
                aVar.f1410b = null;
            }
            CharSequence charSequence2 = aVar.f1409a;
            charSequence2.getClass();
            Spannable spannable = (Spannable) charSequence2;
            for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                if ((obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
                    spannable.removeSpan(obj);
                }
            }
        }
    }

    public static final AbstractC0744z T(AbstractC0744z abstractC0744z, ArrayList arrayList) {
        int collectionSizeOrDefault;
        V v10;
        abstractC0744z.t().size();
        arrayList.size();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Vk.d dVar = (Vk.d) it.next();
            dVar.getClass();
            AbstractC0744z abstractC0744z2 = dVar.f17100c;
            AbstractC0744z abstractC0744z3 = dVar.f17099b;
            InterfaceC1173Q interfaceC1173Q = dVar.f17098a;
            Rk.d.f14586a.b(abstractC0744z3, abstractC0744z2);
            if (!Intrinsics.areEqual(abstractC0744z3, abstractC0744z2)) {
                if (interfaceC1173Q.X() != 2) {
                    if (Xj.h.D(abstractC0744z3) && interfaceC1173Q.X() != 2) {
                        v10 = new V(3 != interfaceC1173Q.X() ? 3 : 1, abstractC0744z2);
                    } else {
                        if (abstractC0744z2 == null) {
                            Xj.h.a(140);
                            throw null;
                        }
                        if (Xj.h.w(abstractC0744z2) && abstractC0744z2.y()) {
                            v10 = new V(2 == interfaceC1173Q.X() ? 1 : 2, abstractC0744z3);
                        } else {
                            v10 = new V(3 != interfaceC1173Q.X() ? 3 : 1, abstractC0744z2);
                        }
                    }
                    arrayList2.add(v10);
                }
            }
            v10 = new V(abstractC0744z3);
            arrayList2.add(v10);
        }
        return AbstractC0722c.p(abstractC0744z, arrayList2, null, 6);
    }

    public static float U(int i10, float f6, int i11, int i12) {
        float f10;
        if (f6 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i10 == 0) {
            f10 = i12;
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    return -3.4028235E38f;
                }
                return f6;
            }
            f10 = i11;
        }
        return f6 * f10;
    }

    public static void V(io.sentry.rrweb.d dVar, ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.q("source").I(iLogger, dVar.f49474a);
    }

    public static final long W(float f6, long j10) {
        float max = Math.max(BitmapDescriptorFactory.HUE_RED, Float.intBitsToFloat((int) (j10 >> 32)) - f6);
        float max2 = Math.max(BitmapDescriptorFactory.HUE_RED, Float.intBitsToFloat((int) (j10 & 4294967295L)) - f6);
        return (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
    }

    public static String X(Throwable th2) {
        Intrinsics.d(th2, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        String stringWriter2 = stringWriter.toString();
        Intrinsics.c(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    public static final void Y(D d7, D url) {
        Intrinsics.d(d7, "<this>");
        Intrinsics.d(url, "url");
        d7.f5177d = url.f5177d;
        String str = url.f5174a;
        Intrinsics.d(str, "<set-?>");
        d7.f5174a = str;
        d7.d(url.f5176c);
        List list = url.f5181h;
        Intrinsics.d(list, "<set-?>");
        d7.f5181h = list;
        d7.f5178e = url.f5178e;
        d7.f5179f = url.f5179f;
        Fi.q qVar = new Fi.q(1);
        im.c.i(qVar, url.f5182i);
        d7.f5182i = qVar;
        d7.f5183j = new N(0, qVar);
        String str2 = url.f5180g;
        Intrinsics.d(str2, "<set-?>");
        d7.f5180g = str2;
        d7.f5175b = url.f5175b;
    }

    public static final CancellationException a(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    public static final U a0(Z z5, byte[] bArr) {
        z5.p0();
        return new U(bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cb, code lost:
    
        if (r5 == r3) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(d9.C2876h r30, c9.c r31, final b9.C1483C r32, b9.C1483C r33, final b9.C1483C r34, boolean r35, final kotlin.jvm.functions.Function1 r36, h0.InterfaceC3500o r37, int r38) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.k.b(d9.h, c9.c, b9.C, b9.C, b9.C, boolean, kotlin.jvm.functions.Function1, h0.o, int):void");
    }

    public static final void c(W9.p pVar, Function0 onContinueWithoutSavedDetailsClick, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Intrinsics.d(onContinueWithoutSavedDetailsClick, "onContinueWithoutSavedDetailsClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(393632874);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(onContinueWithoutSavedDetailsClick) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            float f6 = 8;
            InterfaceC4837r g8 = androidx.compose.foundation.layout.b.g(androidx.compose.foundation.layout.c.f20740a, BitmapDescriptorFactory.HUE_RED, f6, 1);
            M d7 = AbstractC0471n.d(C4822c.f54975e, false);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, g8);
            C0876k c0876k = InterfaceC0877l.f14859d0;
            c0876k.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d8 = q1.q.d(c0876k, c3507s, d7, c3507s, l10);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                q1.s.b(hashCode, c3507s, hashCode, d8);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            C1138d c1138d = pVar.f17848a;
            Ol.d.c(C1138d.a(c1138d, androidx.compose.foundation.layout.b.f(androidx.compose.foundation.a.e(androidx.compose.ui.platform.a.a(c1138d.f19884a, "rm_continue_without_saved_details"), null, new C1108h(0), onContinueWithoutSavedDetailsClick, 11), f6, 2), null, 126), pVar.f17849b, c3507s, 0);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(pVar, onContinueWithoutSavedDetailsClick, i10, 5);
        }
    }

    public static final void d(Y9.a state, C1135a style, Function0 goToCountryPickerScreen, String testTag, CountryPickerType type, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        int i12;
        Intrinsics.d(state, "state");
        Intrinsics.d(style, "style");
        Intrinsics.d(goToCountryPickerScreen, "goToCountryPickerScreen");
        Intrinsics.d(testTag, "testTag");
        Intrinsics.d(type, "type");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1141578090);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(style) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(goToCountryPickerScreen) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.f(testTag) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.d(type.ordinal()) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if (c3507s.N(i11 & 1, (i11 & 9363) != 9362)) {
            C1136b c1136b = style.f19861a;
            d1.M m = c1136b.f19867d;
            d1.M m6 = m == null ? new d1.M(0L, 0L, null, null, null, 0L, 0, 0L, 0, 16777215) : m;
            int i13 = AbstractC3562a.f46188a[type.ordinal()];
            if (i13 == 1) {
                i12 = 3;
            } else {
                if (i13 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i12 = 5;
            }
            za.i.d(state, C1135a.a(style, C1136b.a(c1136b, null, d1.M.a(m6, 0L, 0L, null, null, 0L, i12, 0L, null, null, 16744447), null, null, 32759)), goToCountryPickerScreen, testTag, c3507s, i11 & 8078);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new L0(state, style, goToCountryPickerScreen, testTag, type, i10, 7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(aa.C1135a r14, Y9.a r15, kotlin.jvm.functions.Function1 r16, kotlin.jvm.functions.Function1 r17, java.lang.String r18, h0.InterfaceC3500o r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.k.e(aa.a, Y9.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, h0.o, int, int):void");
    }

    public static le.r f(Object obj, le.r rVar) {
        HashMap hashMap;
        try {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (map.containsKey(".priority")) {
                    rVar = AbstractC5192a.J(null, map.get(".priority"));
                }
                if (map.containsKey(".value")) {
                    obj = map.get(".value");
                }
            }
            if (obj == null) {
                return le.j.f51404e;
            }
            if (obj instanceof String) {
                return new le.v((String) obj, rVar);
            }
            if (obj instanceof Long) {
                return new le.o((Long) obj, rVar);
            }
            if (obj instanceof Integer) {
                return new le.o(Long.valueOf(((Integer) obj).intValue()), rVar);
            }
            if (obj instanceof Double) {
                return new le.i((Double) obj, rVar);
            }
            if (obj instanceof Boolean) {
                return new le.a((Boolean) obj, rVar);
            }
            if (!(obj instanceof Map) && !(obj instanceof List)) {
                throw new Yd.d("Failed to parse node with class " + obj.getClass().toString());
            }
            if (obj instanceof Map) {
                Map map2 = (Map) obj;
                if (map2.containsKey(".sv")) {
                    return new le.h(map2, rVar);
                }
                hashMap = new HashMap(map2.size());
                for (String str : map2.keySet()) {
                    if (!str.startsWith(".")) {
                        le.r f6 = f(map2.get(str), le.j.f51404e);
                        if (!f6.isEmpty()) {
                            hashMap.put(le.c.b(str), f6);
                        }
                    }
                }
            } else {
                List list = (List) obj;
                hashMap = new HashMap(list.size());
                for (int i10 = 0; i10 < list.size(); i10++) {
                    String str2 = "" + i10;
                    le.r f10 = f(list.get(i10), le.j.f51404e);
                    if (!f10.isEmpty()) {
                        hashMap.put(le.c.b(str2), f10);
                    }
                }
            }
            if (hashMap.isEmpty()) {
                return le.j.f51404e;
            }
            C1.g gVar = le.f.f51397d;
            return new le.f(hashMap.size() < 25 ? C1147a.A(new ArrayList(hashMap.keySet()), hashMap, gVar) : V0.m(new ArrayList(hashMap.keySet()), hashMap, gVar), rVar);
        } catch (ClassCastException e10) {
            throw new Yd.d("Failed to parse node", e10);
        }
    }

    public static final Fi.M g(D builder) {
        Intrinsics.d(builder, "builder");
        D d7 = new D();
        Y(d7, builder);
        return d7.b();
    }

    public static final Fi.M h(String urlString) {
        Intrinsics.d(urlString, "urlString");
        D d7 = new D();
        G.b(d7, urlString);
        return d7.b();
    }

    public static void i(Throwable th2, Throwable exception) {
        Intrinsics.d(th2, "<this>");
        Intrinsics.d(exception, "exception");
        if (th2 != exception) {
            Integer num = Fj.a.f5266a;
            if (num == null || num.intValue() >= 19) {
                th2.addSuppressed(exception);
                return;
            }
            Method method = Ej.a.f4292a;
            if (method != null) {
                method.invoke(th2, exception);
            }
        }
    }

    public static final Vk.a m(AbstractC0744z type) {
        Vk.d dVar;
        Intrinsics.d(type, "type");
        if (AbstractC0722c.k(type)) {
            Vk.a m = m(AbstractC0722c.l(type));
            Vk.a m6 = m(AbstractC0722c.z(type));
            return new Vk.a(AbstractC0722c.h(Qk.C.a(AbstractC0722c.l((AbstractC0744z) m.f17095a), AbstractC0722c.z((AbstractC0744z) m6.f17095a)), type), AbstractC0722c.h(Qk.C.a(AbstractC0722c.l((AbstractC0744z) m.f17096b), AbstractC0722c.z((AbstractC0744z) m6.f17096b)), type));
        }
        Q x10 = type.x();
        boolean z5 = true;
        if (type.x() instanceof Dk.b) {
            Intrinsics.b(x10, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            Qk.U projection = ((Dk.b) x10).getProjection();
            AbstractC0744z b7 = projection.b();
            Intrinsics.c(b7, "typeProjection.type");
            AbstractC0744z i10 = c0.i(b7, type.y());
            Intrinsics.c(i10, "makeNullableIfNeeded(this, type.isMarkedNullable)");
            int d7 = AbstractC3328c.d(projection.a());
            if (d7 == 1) {
                return new Vk.a(i10, Ol.l.D(type).n());
            }
            if (d7 == 2) {
                AbstractC0744z i11 = c0.i(Ol.l.D(type).m(), type.y());
                Intrinsics.c(i11, "makeNullableIfNeeded(this, type.isMarkedNullable)");
                return new Vk.a(i11, i10);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + projection);
        }
        if (type.t().isEmpty() || type.t().size() != x10.getParameters().size()) {
            return new Vk.a(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List t9 = type.t();
        List parameters = x10.getParameters();
        Intrinsics.c(parameters, "typeConstructor.parameters");
        Iterator it = CollectionsKt.O0(t9, parameters).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Qk.U u = (Qk.U) pair.f50799a;
            InterfaceC1173Q typeParameter = (InterfaceC1173Q) pair.f50800b;
            Intrinsics.c(typeParameter, "typeParameter");
            int X10 = typeParameter.X();
            if (X10 == 0) {
                a0.a(35);
                throw null;
            }
            if (u == null) {
                a0.a(36);
                throw null;
            }
            a0 a0Var = a0.f13017b;
            int d8 = AbstractC3328c.d(u.c() ? 3 : a0.b(X10, u.a()));
            if (d8 == 0) {
                AbstractC0744z type2 = u.b();
                Intrinsics.c(type2, "type");
                AbstractC0744z type3 = u.b();
                Intrinsics.c(type3, "type");
                dVar = new Vk.d(typeParameter, type2, type3);
            } else if (d8 == 1) {
                AbstractC0744z type4 = u.b();
                Intrinsics.c(type4, "type");
                dVar = new Vk.d(typeParameter, type4, Gk.e.e(typeParameter).n());
            } else {
                if (d8 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                F m8 = Gk.e.e(typeParameter).m();
                AbstractC0744z type5 = u.b();
                Intrinsics.c(type5, "type");
                dVar = new Vk.d(typeParameter, m8, type5);
            }
            if (u.c()) {
                arrayList.add(dVar);
                arrayList2.add(dVar);
            } else {
                Vk.a m10 = m(dVar.f17099b);
                AbstractC0744z abstractC0744z = (AbstractC0744z) m10.f17095a;
                AbstractC0744z abstractC0744z2 = (AbstractC0744z) m10.f17096b;
                Vk.a m11 = m(dVar.f17100c);
                AbstractC0744z abstractC0744z3 = (AbstractC0744z) m11.f17095a;
                AbstractC0744z abstractC0744z4 = (AbstractC0744z) m11.f17096b;
                InterfaceC1173Q interfaceC1173Q = dVar.f17098a;
                Vk.d dVar2 = new Vk.d(interfaceC1173Q, abstractC0744z2, abstractC0744z3);
                Vk.d dVar3 = new Vk.d(interfaceC1173Q, abstractC0744z, abstractC0744z4);
                arrayList.add(dVar2);
                arrayList2.add(dVar3);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Vk.d dVar4 = (Vk.d) it2.next();
                dVar4.getClass();
                if (!Rk.d.f14586a.b(dVar4.f17099b, dVar4.f17100c)) {
                    break;
                }
            }
        }
        z5 = false;
        return new Vk.a(z5 ? Ol.l.D(type).m() : T(type, arrayList), T(type, arrayList2));
    }

    public static final Bundle n(Ja.b bVar, String str, List appEvents) {
        boolean areEqual;
        Intrinsics.d(appEvents, "appEvents");
        Bundle bundle = new Bundle();
        bundle.putString("event", bVar.f8436a);
        bundle.putString(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        if (Ja.b.CUSTOM_APP_EVENTS == bVar) {
            JSONArray jSONArray = new JSONArray();
            ArrayList I02 = CollectionsKt.I0(appEvents);
            Ea.b.a(I02);
            C0626w f6 = Na.z.f(str, false);
            boolean z5 = f6 != null ? f6.f10720a : false;
            Iterator it = I02.iterator();
            while (it.hasNext()) {
                za.e eVar = (za.e) it.next();
                String str2 = eVar.f59093e;
                JSONObject jSONObject = eVar.f59089a;
                if (str2 == null) {
                    areEqual = true;
                } else {
                    String jSONObject2 = jSONObject.toString();
                    Intrinsics.c(jSONObject2, "jsonObject.toString()");
                    areEqual = Intrinsics.areEqual(C4413s.a(jSONObject2), str2);
                }
                if (areEqual) {
                    boolean z6 = eVar.f59090b;
                    if (!z6 || (z6 && z5)) {
                        jSONArray.put(jSONObject);
                    }
                } else {
                    Intrinsics.j(eVar, "Event with invalid checksum: ");
                    HashSet hashSet = ya.o.f58431a;
                }
            }
            if (jSONArray.length() == 0) {
                return null;
            }
            bundle.putString("custom_events", jSONArray.toString());
        }
        return bundle;
    }

    public static void o(boolean z5) {
        if (!z5) {
            throw new IllegalStateException("Failed to spawn new JNI connected shell from existing shell.");
        }
    }

    public static N1.d r(Handler handler) {
        return new N1.d(0, handler);
    }

    public static final long s(InterfaceC4609i interfaceC4609i, long j10) {
        Intrinsics.d(interfaceC4609i, "<this>");
        interfaceC4609i.request(j10);
        long min = Math.min(j10, G(interfaceC4609i));
        interfaceC4609i.y().skip(min);
        return min;
    }

    public static byte[] t(String str, String str2, String str3, byte[] bArr, int i10, boolean z5) {
        byte[] C9 = AbstractC5192a.C(str);
        byte[] C10 = AbstractC5192a.C(str2);
        byte[] C11 = AbstractC5192a.C(str3);
        int length = C9.length;
        int length2 = C10.length;
        int length3 = C11.length;
        if (length2 < length) {
            length = length2;
        }
        if (length3 >= length) {
            length3 = length;
        }
        if (!(bArr.length >= 16) || !(length3 >= 16)) {
            throw new IllegalArgumentException("key length must be more than 128bit.");
        }
        char[] cArr = new char[length3];
        for (int i11 = 0; i11 < length3; i11++) {
            cArr[i11] = (char) ((C9[i11] ^ C10[i11]) ^ C11[i11]);
        }
        if (z5) {
            za.i.e("BaseKeyUtil");
            return Cf.a.a(cArr, bArr, i10 * 8, true);
        }
        za.i.e("BaseKeyUtil");
        return Cf.a.a(cArr, bArr, i10 * 8, false);
    }

    public static Xh.a u(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        return new Xh.a((String) obj, (Map) list.get(1));
    }

    public static ai.r v(List list) {
        Object obj = list.get(0);
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        return new ai.r(obj, booleanValue, ((Boolean) obj3).booleanValue());
    }

    public static ci.V w(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Any");
        return new ci.V(obj);
    }

    public static x0 x(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue = ((Double) obj).doubleValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformDoublePair");
        C1633k0 c1633k0 = (C1633k0) obj2;
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj3).booleanValue();
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue2 = ((Boolean) obj4).booleanValue();
        Object obj5 = list.get(4);
        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue3 = ((Boolean) obj5).booleanValue();
        Object obj6 = list.get(5);
        Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformBitmap");
        K k10 = (K) obj6;
        Object obj7 = list.get(6);
        Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformInfoWindow");
        C1643p0 c1643p0 = (C1643p0) obj7;
        Object obj8 = list.get(7);
        Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
        C1646r0 c1646r0 = (C1646r0) obj8;
        Object obj9 = list.get(8);
        Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue2 = ((Double) obj9).doubleValue();
        Object obj10 = list.get(9);
        Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue4 = ((Boolean) obj10).booleanValue();
        Object obj11 = list.get(10);
        Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue3 = ((Double) obj11).doubleValue();
        Object obj12 = list.get(11);
        Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj12;
        String str2 = (String) list.get(12);
        Object obj13 = list.get(13);
        Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMarkerCollisionBehavior");
        return new x0(doubleValue, c1633k0, booleanValue, booleanValue2, booleanValue3, k10, c1643p0, c1646r0, doubleValue2, booleanValue4, doubleValue3, str, str2, (z0) obj13);
    }

    public static C3766a y(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Boolean");
        return new C3766a(((Boolean) obj).booleanValue());
    }

    public static ji.o z(List list) {
        return new ji.o((List) list.get(0));
    }

    public abstract InterfaceC4255b B(String str);

    public Pair C(C4044d c4044d, C3271a c3271a) {
        String str;
        MediaFormat D10 = D(c4044d);
        if (F()) {
            return new Pair(new og.e(c4044d, this, D10, c3271a), D10);
        }
        C4073c g8 = A.g(new MediaCodecList(0).getCodecInfos());
        while (true) {
            if (!g8.hasNext()) {
                str = null;
                break;
            }
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) g8.next();
            if (mediaCodecInfo.isEncoder()) {
                try {
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(E());
                    if (capabilitiesForType != null && j(capabilitiesForType, c4044d, D10)) {
                        str = mediaCodecInfo.getName();
                        break;
                    }
                } catch (IllegalArgumentException unused) {
                    continue;
                }
            }
        }
        String str2 = str;
        if (str2 != null) {
            return new Pair(new HandlerThreadC4522d(c4044d, this, D10, c3271a, str2), D10);
        }
        throw new Exception("No codec found for given config " + D10 + ". You should try with other values.");
    }

    public abstract MediaFormat D(C4044d c4044d);

    public abstract String E();

    public abstract boolean F();

    public int H(View view) {
        return 0;
    }

    public int I() {
        return 0;
    }

    public abstract void M(int i10);

    public abstract void N(Typeface typeface, boolean z5);

    public void O(View view, int i10) {
    }

    public abstract void P(int i10);

    public abstract void Q(View view, int i10, int i11);

    public abstract void R(View view, float f6, float f10);

    public abstract boolean Z(View view, int i10);

    public boolean j(MediaCodecInfo.CodecCapabilities codecCapabilities, C4044d c4044d, MediaFormat mediaFormat) {
        if (codecCapabilities.isFormatSupported(mediaFormat)) {
            return true;
        }
        Range<Integer> bitrateRange = codecCapabilities.getAudioCapabilities().getBitrateRange();
        Intrinsics.c(bitrateRange, "getBitrateRange(...)");
        int i10 = c4044d.f50685b;
        if (bitrateRange.getLower().intValue() > i10) {
            Integer lower = bitrateRange.getLower();
            Intrinsics.c(lower, "getLower(...)");
            i10 = lower.intValue();
        } else if (bitrateRange.getUpper().intValue() < i10) {
            Integer upper = bitrateRange.getUpper();
            Intrinsics.c(upper, "getUpper(...)");
            i10 = upper.intValue();
        }
        mediaFormat.setInteger("bitrate", i10);
        if (codecCapabilities.getAudioCapabilities().getSupportedSampleRates() != null) {
            int[] supportedSampleRates = codecCapabilities.getAudioCapabilities().getSupportedSampleRates();
            Intrinsics.c(supportedSampleRates, "getSupportedSampleRates(...)");
            l(mediaFormat, L(c4044d.f50686c, supportedSampleRates));
        }
        k(mediaFormat, L(c4044d.f50697p, new int[]{1, codecCapabilities.getAudioCapabilities().getMaxInputChannelCount()}));
        return codecCapabilities.isFormatSupported(mediaFormat);
    }

    public void k(MediaFormat format, int i10) {
        Intrinsics.d(format, "format");
        format.setInteger("channel-mask", i10);
    }

    public void l(MediaFormat format, int i10) {
        Intrinsics.d(format, "format");
        format.setInteger("sample-rate", i10);
    }

    public abstract int p(View view, int i10);

    public abstract int q(View view, int i10);
}
