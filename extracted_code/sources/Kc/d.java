package kc;

import A.AbstractC0032a;
import B.C0149m0;
import B.F;
import B.S;
import B5.b0;
import C2.P;
import Ca.i;
import Cm.l;
import D.C0230c;
import I.AbstractC0461d;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.C0459b;
import I.C0460c;
import I.C0465h;
import I.C0475s;
import I.g0;
import I.i0;
import I.r;
import J9.C0535b;
import J9.u;
import Mk.x;
import Q0.M;
import Q0.j0;
import Re.j;
import Rj.InterfaceC0848d;
import Rj.InterfaceC0851g;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import V7.C1001f;
import a.AbstractC1046a;
import a1.AbstractC1110j;
import a1.C1109i;
import a1.C1111k;
import a1.C1117q;
import a1.t;
import a1.v;
import aa.C1135a;
import aa.C1138d;
import ai.n;
import ai.o;
import ak.AbstractC1196o;
import ak.C1195n;
import am.y;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.animation.c;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.n0;
import androidx.room.I;
import bd.C1517c;
import c9.m;
import ci.A0;
import ci.C1635l0;
import ci.C1646r0;
import ci.C1652u0;
import ci.EnumC1654v0;
import ci.T;
import ci.U;
import com.adjust.sdk.Constants;
import com.checkout.components.interfaces.model.CardholderNamePosition;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.AbstractC2176g1;
import com.google.android.gms.internal.measurement.AbstractC2245n0;
import com.google.android.gms.internal.measurement.C2255o0;
import com.google.android.gms.internal.measurement.C2364z0;
import com.google.android.gms.internal.measurement.InterfaceC2344x0;
import com.google.android.gms.internal.measurement.L0;
import com.google.android.gms.internal.measurement.T0;
import com.google.android.gms.internal.measurement.V;
import com.google.android.gms.internal.measurement.Z0;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.O2;
import d9.AbstractC2870b;
import d9.C2876h;
import d9.EnumC2872d;
import da.AbstractC2879c;
import dl.C0;
import dl.C3034c;
import dl.C3036d;
import dl.C3038e;
import dl.C3056n;
import dl.J;
import e0.AbstractC3091a1;
import e0.AbstractC3105f0;
import e0.N0;
import e0.y1;
import em.C3224a;
import gl.C3434V;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import h1.AbstractC3530i;
import hd.E;
import hd.l0;
import i9.C3710e;
import io.sentry.ILogger;
import io.sentry.ScopesAdapter;
import io.sentry.SentryLevel;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import kc.d;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import mi.AbstractC4307q;
import n7.InterfaceC4344b;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;
import p0.C4557b;
import q1.AbstractC4629a;
import q1.p;
import q1.q;
import q1.s;
import s1.AbstractC4768a;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4829j;
import t0.C4834o;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;
import uk.EnumC5006z;
import uk.f0;
import x8.AbstractC5192a;
import z0.C5364b;
import z2.X;
import z2.Y;

/* loaded from: classes3.dex */
public abstract class d {
    public static final i A(Da.c cVar, View view, View view2) {
        return new i(cVar, view, view2);
    }

    public static boolean B(TextPaint textPaint, String str) {
        return textPaint.hasGlyph(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object C(java.util.Collection r4, Cj.c r5) {
        /*
            boolean r0 = r5 instanceof dl.C3042g
            if (r0 == 0) goto L13
            r0 = r5
            dl.g r0 = (dl.C3042g) r0
            int r1 = r0.f42998l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f42998l = r1
            goto L18
        L13:
            dl.g r0 = new dl.g
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f42997k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f42998l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.util.Iterator r4 = r0.f42996j
            kotlin.ResultKt.a(r5)
            goto L3c
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.a(r5)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L3c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L53
            java.lang.Object r5 = r4.next()
            dl.p0 r5 = (dl.InterfaceC3061p0) r5
            r0.f42996j = r4
            r0.f42998l = r3
            java.lang.Object r5 = r5.p(r0)
            if (r5 != r1) goto L3c
            return r1
        L53:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kc.d.C(java.util.Collection, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:10:0x0055). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object D(dl.InterfaceC3061p0[] r6, Cj.c r7) {
        /*
            boolean r0 = r7 instanceof dl.C3040f
            if (r0 == 0) goto L13
            r0 = r7
            dl.f r0 = (dl.C3040f) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            dl.f r0 = new dl.f
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            int r6 = r0.f42992l
            int r2 = r0.f42991k
            java.lang.Object[] r4 = r0.f42990j
            dl.p0[] r4 = (dl.InterfaceC3061p0[]) r4
            kotlin.ResultKt.a(r7)
            r7 = r4
            goto L55
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            kotlin.ResultKt.a(r7)
            int r7 = r6.length
            r2 = 0
            r5 = r7
            r7 = r6
            r6 = r5
        L42:
            if (r2 >= r6) goto L57
            r4 = r7[r2]
            r0.f42990j = r7
            r0.f42991k = r2
            r0.f42992l = r6
            r0.n = r3
            java.lang.Object r4 = r4.p(r0)
            if (r4 != r1) goto L55
            return r1
        L55:
            int r2 = r2 + r3
            goto L42
        L57:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kc.d.D(dl.p0[], Cj.c):java.lang.Object");
    }

    public static void E(ILogger iLogger) {
        try {
            Iterator it = ServiceLoader.load(io.sentry.profiling.a.class).iterator();
            if ((it.hasNext() ? it.next() : null) != null) {
                throw new ClassCastException();
            }
            iLogger.n(SentryLevel.DEBUG, "No continuous profiler provider found, using NoOpContinuousProfiler", new Object[0]);
        } catch (Throwable th2) {
            iLogger.j(SentryLevel.ERROR, "Failed to load continuous profiler provider, using NoOpContinuousProfiler", th2);
        }
    }

    public static void F() {
        ILogger logger = ScopesAdapter.getInstance().getGlobalScope().getOptions().getLogger();
        try {
            Iterator it = ServiceLoader.load(io.sentry.profiling.b.class).iterator();
            if ((it.hasNext() ? it.next() : null) != null) {
                throw new ClassCastException();
            }
            logger.n(SentryLevel.DEBUG, "No profile converter provider found, using NoOpProfileConverter", new Object[0]);
        } catch (Throwable th2) {
            logger.j(SentryLevel.ERROR, "Failed to load profile converter provider, using NoOpProfileConverter", th2);
        }
    }

    public static final int G(EnumC5006z enumC5006z) {
        int i10 = enumC5006z == null ? -1 : x.f10433a[enumC5006z.ordinal()];
        if (i10 != 1) {
            int i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    i11 = 4;
                    if (i10 != 4) {
                    }
                }
            }
            return i11;
        }
        return 1;
    }

    public static HashMap H(String str) {
        try {
            return S(new JSONObject(str));
        } catch (JSONException e10) {
            throw new IOException(e10);
        }
    }

    public static TypedValue I(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean J(Context context, int i10, boolean z5) {
        TypedValue I10 = I(context, i10);
        return (I10 == null || I10.type != 18) ? z5 : I10.data != 0;
    }

    public static TypedValue K(Context context, int i10, String str) {
        TypedValue I10 = I(context, i10);
        if (I10 != null) {
            return I10;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i10)));
    }

    public static String L(Object obj) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof String) {
            return JSONObject.quote((String) obj);
        }
        if (obj instanceof Number) {
            try {
                return JSONObject.numberToString((Number) obj);
            } catch (JSONException e10) {
                throw new IOException("Could not serialize number", e10);
            }
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? "true" : "false";
        }
        try {
            JSONStringer jSONStringer = new JSONStringer();
            M(obj, jSONStringer);
            return jSONStringer.toString();
        } catch (JSONException e11) {
            throw new IOException("Failed to serialize JSON", e11);
        }
    }

    public static void M(Object obj, JSONStringer jSONStringer) {
        if (obj instanceof Map) {
            jSONStringer.object();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                jSONStringer.key((String) entry.getKey());
                M(entry.getValue(), jSONStringer);
            }
            jSONStringer.endObject();
            return;
        }
        if (!(obj instanceof Collection)) {
            jSONStringer.value(obj);
            return;
        }
        jSONStringer.array();
        Iterator it = ((Collection) obj).iterator();
        while (it.hasNext()) {
            M(it.next(), jSONStringer);
        }
        jSONStringer.endArray();
    }

    public static int N(byte b7) {
        return b7 & 255;
    }

    public static long O(int i10, long j10, long j11, long j12) {
        long j13 = i10;
        String str = P.f2293a;
        return j10 + P.Z((j11 - j12) & 4294967295L, 1000000L, j13, RoundingMode.DOWN);
    }

    public static final int P(int i10, int i11, String str) {
        while (i11 > i10 && I.o1(str.charAt(i11 - 1))) {
            i11--;
        }
        return i11;
    }

    public static final int Q(int i10, int i11, String str) {
        while (i10 < i11 && I.o1(str.charAt(i10))) {
            i10++;
        }
        return i10;
    }

    public static Object R(Object obj) {
        if (obj instanceof JSONObject) {
            return S((JSONObject) obj);
        }
        if (!(obj instanceof JSONArray)) {
            if (obj.equals(JSONObject.NULL)) {
                return null;
            }
            return obj;
        }
        JSONArray jSONArray = (JSONArray) obj;
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            arrayList.add(R(jSONArray.get(i10)));
        }
        return arrayList;
    }

    public static HashMap S(JSONObject jSONObject) {
        HashMap hashMap = new HashMap(jSONObject.length());
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, R(jSONObject.get(next)));
        }
        return hashMap;
    }

    public static final void T(C1117q c1117q, int i10, C1001f c1001f) {
        C1117q c1117q2;
        j0.e eVar = new j0.e(new C1117q[16]);
        List i11 = c1117q.i(false, false);
        while (true) {
            eVar.d(eVar.f49737c, i11);
            while (true) {
                int i12 = eVar.f49737c;
                if (i12 == 0) {
                    return;
                }
                c1117q2 = (C1117q) eVar.n(i12 - 1);
                boolean e10 = t.e(c1117q2);
                C1111k c1111k = c1117q2.f19669d;
                if (!e10) {
                    if (c1111k.f19655a.c(v.f19720i)) {
                        continue;
                    } else {
                        NodeCoordinator d7 = c1117q2.d();
                        if (d7 == null) {
                            throw AbstractC4307q.j("Expected semantics node to have a coordinator.");
                        }
                        p h6 = q.h(j0.f(d7));
                        if (h6.f54254a < h6.f54256c && h6.f54255b < h6.f54257d) {
                            Function2 function2 = (Function2) t.d(c1111k, AbstractC1110j.f19636e);
                            C1109i c1109i = (C1109i) t.d(c1111k, v.u);
                            if (function2 != null && c1109i != null && ((Number) c1109i.f19629b.invoke()).floatValue() > BitmapDescriptorFactory.HUE_RED) {
                                int i13 = i10 + 1;
                                c1001f.invoke(new Z0.h(c1117q2, i13, h6, d7));
                                T(c1117q2, i13, c1001f);
                            }
                        }
                    }
                }
            }
            i11 = c1117q2.i(false, false);
        }
    }

    public static List U(Throwable th2) {
        if (th2 instanceof o) {
            o oVar = (o) th2;
            return CollectionsKt.listOf(oVar.f19977a, oVar.f19978b, oVar.f19979c);
        }
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
    }

    public static int V(byte[] bArr, int i10, com.google.android.gms.internal.measurement.P p10) {
        int i11 = i10 + 1;
        byte b7 = bArr[i10];
        if (b7 < 0) {
            return X(b7, bArr, i11, p10);
        }
        p10.f29856a = b7;
        return i11;
    }

    public static Parcelable W(Bundle bundle, String str) {
        ClassLoader classLoader = (ClassLoader) Preconditions.checkNotNull(d.class.getClassLoader());
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            return null;
        }
        bundle2.setClassLoader(classLoader);
        return bundle2.getParcelable(str);
    }

    public static int X(int i10, byte[] bArr, int i11, com.google.android.gms.internal.measurement.P p10) {
        byte b7 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b7 >= 0) {
            p10.f29856a = i13 | (b7 << 7);
            return i12;
        }
        int i14 = i13 | ((b7 & Byte.MAX_VALUE) << 7);
        int i15 = i11 + 2;
        byte b8 = bArr[i12];
        if (b8 >= 0) {
            p10.f29856a = i14 | (b8 << 14);
            return i15;
        }
        int i16 = i14 | ((b8 & Byte.MAX_VALUE) << 14);
        int i17 = i11 + 3;
        byte b10 = bArr[i15];
        if (b10 >= 0) {
            p10.f29856a = i16 | (b10 << 21);
            return i17;
        }
        int i18 = i16 | ((b10 & Byte.MAX_VALUE) << 21);
        int i19 = i11 + 4;
        byte b11 = bArr[i17];
        if (b11 >= 0) {
            p10.f29856a = i18 | (b11 << 28);
            return i19;
        }
        int i20 = i18 | ((b11 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                p10.f29856a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static void Y(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        Parcelable W5 = W(bundle, "MapOptions");
        if (W5 != null) {
            a0(bundle2, "MapOptions", W5);
        }
        Parcelable W10 = W(bundle, "StreetViewPanoramaOptions");
        if (W10 != null) {
            a0(bundle2, "StreetViewPanoramaOptions", W10);
        }
        Parcelable W11 = W(bundle, "camera");
        if (W11 != null) {
            a0(bundle2, "camera", W11);
        }
        if (bundle.containsKey(Param.POSITION)) {
            bundle2.putString(Param.POSITION, bundle.getString(Param.POSITION));
        }
        if (bundle.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT")) {
            bundle2.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", bundle.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
        }
    }

    public static int Z(byte[] bArr, int i10, com.google.android.gms.internal.measurement.P p10) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            p10.f29857b = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b7 = bArr[i11];
        long j11 = (j10 & 127) | ((b7 & Byte.MAX_VALUE) << 7);
        int i13 = 7;
        while (b7 < 0) {
            int i14 = i12 + 1;
            i13 += 7;
            j11 |= (r10 & Byte.MAX_VALUE) << i13;
            b7 = bArr[i12];
            i12 = i14;
        }
        p10.f29857b = j11;
        return i12;
    }

    public static final void a(String url, S9.f webViewState, Context context, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(url, "url");
        Intrinsics.d(webViewState, "webViewState");
        Intrinsics.d(context, "context");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(799703294);
        int i11 = (c3507s.f(url) ? 4 : 2) | i10;
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(webViewState) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(context) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            InterfaceC4837r c2 = androidx.compose.foundation.layout.c.c(androidx.compose.foundation.layout.b.i(androidx.compose.foundation.layout.c.f20740a.d(androidx.compose.foundation.layout.c.f20741b), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 16, 7), Constants.MINIMAL_ERROR_STATUS_CODE, 600);
            M d7 = AbstractC0471n.d(C4822c.f54971a, false);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, c2);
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
                s.b(hashCode, c3507s, hashCode, d8);
            }
            C3474b.q(c3507s, c4, C0876k.f14847d);
            c(url, webViewState, context, c3507s, i11 & 1022);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new S9.b(url, webViewState, context, i10, 0);
        }
    }

    public static void a0(Bundle bundle, String str, Parcelable parcelable) {
        ClassLoader classLoader = (ClassLoader) Preconditions.checkNotNull(d.class.getClassLoader());
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.setClassLoader(classLoader);
        bundle2.putParcelable(str, parcelable);
        bundle.putBundle("map_state", bundle2);
    }

    public static final void b(String url, Function0 onDismiss, S9.f webViewState, Context context, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(url, "url");
        Intrinsics.d(onDismiss, "onDismiss");
        Intrinsics.d(webViewState, "webViewState");
        Intrinsics.d(context, "context");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-978162259);
        int i11 = i10 | (c3507s.f(url) ? 4 : 2) | (c3507s.h(onDismiss) ? 32 : 16) | (c3507s.f(webViewState) ? 256 : 128) | (c3507s.h(context) ? 2048 : 1024);
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
            InterfaceC4837r g8 = androidx.compose.foundation.layout.b.g(fillElement, 16, BitmapDescriptorFactory.HUE_RED, 2);
            C0475s a2 = r.a(AbstractC0467j.f6827c, C4822c.m, c3507s, 0);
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
            C0872i d7 = q.d(c0876k, c3507s, a2, c3507s, l10);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                s.b(hashCode, c3507s, hashCode, d7);
            }
            C0872i c0872i = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i);
            InterfaceC4837r i12 = androidx.compose.foundation.layout.b.i(fillElement, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 8, 7);
            M d8 = AbstractC0471n.d(C4822c.f54976f, false);
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, i12);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d10 = q.d(c0876k, c3507s, d8, c3507s, l11);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode2))) {
                s.b(hashCode2, c3507s, hashCode2, d10);
            }
            C3474b.q(c3507s, c4, c0872i);
            float f6 = 24;
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r g9 = androidx.compose.foundation.layout.c.g(c4834o, f6);
            boolean z5 = (i11 & 112) == 32;
            Object K5 = c3507s.K();
            if (z5 || K5 == C3498n.f45850a) {
                K5 = new b0(3, onDismiss);
                c3507s.g0(K5);
            }
            InterfaceC4837r a10 = androidx.compose.ui.platform.a.a(androidx.compose.foundation.a.e(g9, null, null, (Function0) K5, 15), "webview_close_button");
            M d11 = AbstractC0471n.d(C4822c.f54975e, false);
            int hashCode3 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l12 = c3507s.l();
            InterfaceC4837r c10 = AbstractC4820a.c(c3507s, a10);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d12 = q.d(c0876k, c3507s, d11, c3507s, l12);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode3))) {
                s.b(hashCode3, c3507s, hashCode3, d12);
            }
            C3474b.q(c3507s, c10, c0872i);
            AbstractC3105f0.b(K0.c.C(), "Close webview", androidx.compose.foundation.layout.c.g(c4834o, f6), 0L, c3507s, 432, 8);
            c3507s.p(true);
            c3507s.p(true);
            int i13 = i11 & 14;
            int i14 = i11 >> 3;
            a(url, webViewState, context, c3507s, (i14 & 896) | i13 | (i14 & 112));
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new G7.a(url, onDismiss, webViewState, context, i10, 4);
        }
    }

    public static int b0(int i10, byte[] bArr) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public static final void c(String url, S9.f webViewState, Context context, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(url, "url");
        Intrinsics.d(webViewState, "webViewState");
        Intrinsics.d(context, "context");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1802419911);
        int i11 = i10 | (c3507s.f(url) ? 4 : 2);
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(webViewState) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            Object K5 = c3507s.K();
            Object obj = C3498n.f45850a;
            if (K5 == obj) {
                K5 = new S9.a(new S9.c(webViewState, 0), new S9.c(webViewState, 1));
                c3507s.g0(K5);
            }
            S9.a aVar = (S9.a) K5;
            FillElement fillElement = androidx.compose.foundation.layout.c.f20741b;
            int i12 = i11 & 112;
            int i13 = i11 & 14;
            boolean h6 = (i12 == 32) | c3507s.h(aVar) | (i13 == 4);
            Object K9 = c3507s.K();
            if (h6 || K9 == obj) {
                K9 = new S9.d(webViewState, aVar, url);
                c3507s.g0(K9);
            }
            Function1 function1 = (Function1) K9;
            Object K10 = c3507s.K();
            if (K10 == obj) {
                K10 = new Mi.c(23);
                c3507s.g0(K10);
            }
            Function1 function12 = (Function1) K10;
            boolean h10 = (i13 == 4) | c3507s.h(aVar) | (i12 == 32);
            Object K11 = c3507s.K();
            if (h10 || K11 == obj) {
                K11 = new S9.d(aVar, url, webViewState);
                c3507s.g0(K11);
            }
            androidx.compose.ui.viewinterop.a.b(function1, fillElement, function12, (Function1) K11, c3507s, 3120);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new S9.b(url, webViewState, context, i10, 1);
        }
    }

    public static long c0(int i10, byte[] bArr) {
        return (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48) | ((bArr[i10 + 7] & 255) << 56);
    }

    public static final void d(final InterfaceC4344b injector, final boolean z5, final boolean z6, final boolean z10, final String paymentSessionId, final CardholderNamePosition cardholderNamePosition, final boolean z11, q1.t tVar, InterfaceC3500o interfaceC3500o, final int i10) {
        q1.t tVar2;
        Intrinsics.d(injector, "injector");
        Intrinsics.d(paymentSessionId, "paymentSessionId");
        Intrinsics.d(cardholderNamePosition, "cardholderNamePosition");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-431662291);
        int i11 = (c3507s.f(injector) ? 4 : 2) | i10;
        if ((i10 & 48) == 0) {
            i11 |= c3507s.g(z5) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.g(false) ? 256 : 128;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.g(z10) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        int i12 = i11 | (c3507s.f(paymentSessionId) ? 131072 : 65536) | (c3507s.d(cardholderNamePosition.ordinal()) ? 1048576 : 524288);
        if ((12582912 & i10) == 0) {
            i12 |= c3507s.g(z11) ? 8388608 : 4194304;
        }
        int i13 = i12 | (c3507s.d(tVar.ordinal()) ? 67108864 : 33554432);
        if (c3507s.N(i13 & 1, (38347923 & i13) != 38347922)) {
            tVar2 = tVar;
            C3474b.a(AbstractC0931u0.n.a(tVar2), p0.h.d(-151592979, new Function2() { // from class: E7.a
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r14v6 */
                /* JADX WARN: Type inference failed for: r14v7, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r14v9 */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    boolean z12;
                    int i14;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                    int intValue = ((Integer) obj2).intValue();
                    C3507s c3507s2 = (C3507s) interfaceC3500o2;
                    if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                        C0460c c0460c = AbstractC0467j.f6825a;
                        C0465h c0465h = new C0465h(10, false, new C0459b(C4822c.f54981k, 0));
                        C0149m0 c0149m0 = AbstractC2879c.f41877c;
                        C4834o c4834o = C4834o.f54997a;
                        InterfaceC4837r d7 = c.a(c4834o, c0149m0, 2).d(androidx.compose.foundation.layout.c.f20740a);
                        C0475s a2 = r.a(c0465h, C4822c.m, c3507s2, 6);
                        int hashCode = Long.hashCode(c3507s2.f45926T);
                        InterfaceC3489i0 l10 = c3507s2.l();
                        InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, d7);
                        InterfaceC0877l.f14859d0.getClass();
                        C0874j c0874j = C0876k.f14845b;
                        c3507s2.Z();
                        if (c3507s2.f45925S) {
                            c3507s2.k(c0874j);
                        } else {
                            c3507s2.j0();
                        }
                        C0872i c0872i = C0876k.f14849f;
                        C3474b.q(c3507s2, a2, c0872i);
                        C0872i c0872i2 = C0876k.f14848e;
                        C3474b.q(c3507s2, l10, c0872i2);
                        C0872i c0872i3 = C0876k.f14850g;
                        if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                            AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i3);
                        }
                        C0872i c0872i4 = C0876k.f14847d;
                        C3474b.q(c3507s2, c2, c0872i4);
                        CardholderNamePosition cardholderNamePosition2 = CardholderNamePosition.TOP;
                        CardholderNamePosition cardholderNamePosition3 = CardholderNamePosition.this;
                        InterfaceC4344b interfaceC4344b = injector;
                        String str = paymentSessionId;
                        if (cardholderNamePosition3 == cardholderNamePosition2) {
                            c3507s2.W(5167291);
                            Zl.b.a(interfaceC4344b, str, c3507s2, 0);
                        } else {
                            c3507s2.W(2444127);
                        }
                        c3507s2.p(false);
                        AbstractC5192a.b(interfaceC4344b, str, c3507s2, 0);
                        i0 a10 = g0.a(AbstractC0467j.f6825a, C4822c.f54980j, c3507s2, 0);
                        int hashCode2 = Long.hashCode(c3507s2.f45926T);
                        InterfaceC3489i0 l11 = c3507s2.l();
                        InterfaceC4837r c4 = AbstractC4820a.c(c3507s2, c4834o);
                        c3507s2.Z();
                        if (c3507s2.f45925S) {
                            c3507s2.k(c0874j);
                        } else {
                            c3507s2.j0();
                        }
                        C3474b.q(c3507s2, a10, c0872i);
                        C3474b.q(c3507s2, l11, c0872i2);
                        if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode2))) {
                            AbstractC0032a.k(hashCode2, c3507s2, hashCode2, c0872i3);
                        }
                        C3474b.q(c3507s2, c4, c0872i4);
                        InterfaceC4837r a11 = I.j0.a(c4834o, 1.0f);
                        C4829j c4829j = C4822c.f54971a;
                        M d8 = AbstractC0471n.d(c4829j, false);
                        int hashCode3 = Long.hashCode(c3507s2.f45926T);
                        InterfaceC3489i0 l12 = c3507s2.l();
                        InterfaceC4837r c10 = AbstractC4820a.c(c3507s2, a11);
                        c3507s2.Z();
                        if (c3507s2.f45925S) {
                            c3507s2.k(c0874j);
                        } else {
                            c3507s2.j0();
                        }
                        C3474b.q(c3507s2, d8, c0872i);
                        C3474b.q(c3507s2, l12, c0872i2);
                        if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode3))) {
                            AbstractC0032a.k(hashCode3, c3507s2, hashCode3, c0872i3);
                        }
                        C3474b.q(c3507s2, c10, c0872i4);
                        ?? r14 = 0;
                        d.g(interfaceC4344b, str, c3507s2, 0);
                        c3507s2.p(true);
                        if (z11) {
                            c3507s2.W(-1409156634);
                            InterfaceC4837r a12 = I.j0.a(c4834o, 1.0f);
                            M d10 = AbstractC0471n.d(c4829j, false);
                            int hashCode4 = Long.hashCode(c3507s2.f45926T);
                            InterfaceC3489i0 l13 = c3507s2.l();
                            InterfaceC4837r c11 = AbstractC4820a.c(c3507s2, a12);
                            c3507s2.Z();
                            if (c3507s2.f45925S) {
                                c3507s2.k(c0874j);
                            } else {
                                c3507s2.j0();
                            }
                            C3474b.q(c3507s2, d10, c0872i);
                            C3474b.q(c3507s2, l13, c0872i2);
                            if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode4))) {
                                AbstractC0032a.k(hashCode4, c3507s2, hashCode4, c0872i3);
                            }
                            C3474b.q(c3507s2, c11, c0872i4);
                            r14 = 0;
                            com.bumptech.glide.d.a(interfaceC4344b, str, c3507s2, 0);
                            z12 = true;
                            c3507s2.p(true);
                        } else {
                            z12 = true;
                            c3507s2.W(-1412266213);
                        }
                        c3507s2.p(r14);
                        c3507s2.p(z12);
                        if (cardholderNamePosition3 == CardholderNamePosition.BOTTOM) {
                            c3507s2.W(5796219);
                            Zl.b.a(interfaceC4344b, str, c3507s2, r14);
                            c3507s2.p(r14);
                            i14 = 2444127;
                        } else {
                            i14 = 2444127;
                            c3507s2.W(2444127);
                            c3507s2.p(r14);
                        }
                        c3507s2.W(i14);
                        c3507s2.p(r14);
                        if (z6) {
                            c3507s2.W(6074909);
                            l.h(interfaceC4344b, str, c3507s2, r14);
                        } else {
                            c3507s2.W(i14);
                        }
                        c3507s2.p(r14);
                        if (z10) {
                            c3507s2.W(6222004);
                            Hf.c.h(interfaceC4344b, str, c3507s2, r14);
                        } else {
                            c3507s2.W(i14);
                        }
                        c3507s2.p(r14);
                        if (z5) {
                            c3507s2.W(6360512);
                            AbstractC1046a.d(interfaceC4344b, str, c3507s2, r14);
                        } else {
                            c3507s2.W(i14);
                        }
                        c3507s2.p(r14);
                        android.support.v4.media.session.a.a(interfaceC4344b, str, c3507s2, r14);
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
            final q1.t tVar3 = tVar2;
            r5.f45846d = new Function2() { // from class: E7.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    d.d(InterfaceC4344b.this, z5, z6, z10, paymentSessionId, cardholderNamePosition, z11, tVar3, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static int d0(byte[] bArr, int i10, com.google.android.gms.internal.measurement.P p10) {
        int V10 = V(bArr, i10, p10);
        int i11 = p10.f29856a;
        if (i11 < 0) {
            throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 == 0) {
            p10.f29858c = "";
            return V10;
        }
        p10.f29858c = AbstractC2176g1.d(V10, i11, bArr);
        return V10 + i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens r19, final W9.p r20, final boolean r21, final kotlin.jvm.functions.Function1 r22, t0.InterfaceC4837r r23, final java.lang.String r24, kotlin.jvm.functions.Function2 r25, h0.InterfaceC3500o r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kc.d.e(com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens, W9.p, boolean, kotlin.jvm.functions.Function1, t0.r, java.lang.String, kotlin.jvm.functions.Function2, h0.o, int, int):void");
    }

    public static int e0(byte[] bArr, int i10, com.google.android.gms.internal.measurement.P p10) {
        int V10 = V(bArr, i10, p10);
        int i11 = p10.f29856a;
        if (i11 < 0) {
            throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - V10) {
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i11 == 0) {
            p10.f29858c = V.f30011b;
            return V10;
        }
        p10.f29858c = V.y(V10, i11, bArr);
        return V10 + i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final boolean r20, final kotlin.jvm.functions.Function1 r21, final aa.C1138d r22, final Y9.d r23, final long r24, final long r26, final long r28, final t0.InterfaceC4837r r30, java.lang.String r31, kotlin.jvm.functions.Function2 r32, h0.InterfaceC3500o r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kc.d.f(boolean, kotlin.jvm.functions.Function1, aa.d, Y9.d, long, long, long, t0.r, java.lang.String, kotlin.jvm.functions.Function2, h0.o, int, int):void");
    }

    public static int f0(T0 t02, byte[] bArr, int i10, int i11, com.google.android.gms.internal.measurement.P p10) {
        AbstractC2245n0 b7 = t02.b();
        int h02 = h0(b7, t02, bArr, i10, i11, p10);
        t02.d(b7);
        p10.f29858c = b7;
        return h02;
    }

    public static final void g(InterfaceC4344b injector, String key, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(injector, "injector");
        Intrinsics.d(key, "key");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1457698418);
        int i11 = (c3507s.f(injector) ? 4 : 2) | i10 | (c3507s.f(key) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            G7.e eVar = new G7.e(injector);
            String concat = "ExpiryDateViewModel-".concat(key);
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            G7.d dVar = (G7.d) AbstractC4629a.i(w.f50902a.b(L7.a.class), a2, concat, eVar, a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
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
                W w6 = C3498n.f45850a;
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
            r5.f45846d = new H7.a(injector, key, i10, 4);
        }
    }

    public static int g0(T0 t02, byte[] bArr, int i10, int i11, int i12, com.google.android.gms.internal.measurement.P p10) {
        AbstractC2245n0 b7 = t02.b();
        int i02 = i0(b7, t02, bArr, i10, i11, i12, p10);
        t02.d(b7);
        p10.f29858c = b7;
        return i02;
    }

    public static final void h(C2876h resourceProvider, c9.c designTokens, String email, List list, EnumC2872d enumC2872d, boolean z5, boolean z6, int i10, Function0 resendChallenge, Function2 function2, Function1 function1, Function0 goToChallengeView, InterfaceC3500o interfaceC3500o, int i11, int i12) {
        int i13;
        C2876h c2876h;
        C3507s c3507s;
        int i14;
        Object obj;
        y1 a2;
        int i15;
        boolean z10;
        y1 y1Var;
        long l10;
        C4834o c4834o;
        String str;
        List otpCodes = list;
        boolean z11 = z5;
        Function2 updateOTPCode = function2;
        Function1 pasteOTPCode = function1;
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(designTokens, "designTokens");
        c9.b bVar = designTokens.f23613a;
        m mVar = designTokens.f23614b;
        c9.d dVar = mVar.f23649e;
        Intrinsics.d(email, "email");
        Intrinsics.d(otpCodes, "otpCodes");
        Intrinsics.d(resendChallenge, "resendChallenge");
        Intrinsics.d(updateOTPCode, "updateOTPCode");
        Intrinsics.d(pasteOTPCode, "pasteOTPCode");
        Intrinsics.d(goToChallengeView, "goToChallengeView");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-498910639);
        int i16 = (c3507s2.d(enumC2872d == null ? -1 : enumC2872d.ordinal()) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | i11 | (c3507s2.h(resourceProvider) ? 4 : 2) | (c3507s2.f(email) ? 256 : 128) | (c3507s2.h(otpCodes) ? 2048 : 1024) | (c3507s2.g(z11) ? 131072 : 65536) | (c3507s2.g(z6) ? 1048576 : 524288) | (c3507s2.d(i10) ? 8388608 : 4194304) | (c3507s2.h(resendChallenge) ? 67108864 : 33554432) | (c3507s2.h(updateOTPCode) ? 536870912 : 268435456);
        if ((i12 & 6) == 0) {
            i13 = i12 | (c3507s2.h(pasteOTPCode) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c3507s2.h(goToChallengeView) ? 32 : 16;
        }
        int i17 = i13;
        if (c3507s2.N(i16 & 1, ((i16 & 306783379) == 306783378 && (i17 & 19) == 18) ? false : true)) {
            boolean z12 = (i16 & 896) == 256;
            Object K5 = c3507s2.K();
            if (z12 || K5 == C3498n.f45850a) {
                int size = otpCodes.size();
                ArrayList arrayList = new ArrayList(size);
                int i18 = 0;
                while (i18 < size) {
                    arrayList.add(new y0.q());
                    i18++;
                    i16 = i16;
                }
                i14 = i16;
                c3507s2.g0(arrayList);
                obj = arrayList;
            } else {
                i14 = i16;
                obj = K5;
            }
            List list2 = (List) obj;
            boolean z13 = enumC2872d != null;
            long d7 = A0.M.d(bVar.f23601b);
            N0 n02 = N0.f43364a;
            y1 c2 = N0.c(c3507s2, 6);
            long g8 = z13 ? d7 : AbstractC2870b.g(designTokens);
            long g9 = z13 ? d7 : AbstractC2870b.g(designTokens);
            long c4 = z13 ? d7 : AbstractC2870b.c(designTokens);
            long d8 = z13 ? d7 : A0.M.d(bVar.f23607h);
            a2 = c2.a(g8, g9, AbstractC2870b.c(designTokens), z13 ? d7 : AbstractC2870b.g(designTokens), A0.M.d(bVar.f23610k), A0.M.d(bVar.f23610k), c2.f43834g, A0.M.d(bVar.f23610k), AbstractC2870b.g(designTokens), d7, c2.f43838k, z13 ? d7 : AbstractC2870b.a(designTokens), d8, c4, c2.f43840o, c2.f43841p, c2.f43842q, c2.f43843r, c2.f43844s, c2.f43845t, c2.u, c2.f43846v, c2.f43847w, c2.f43848x, c2.f43849y, c2.f43850z, c2.f43811A, c2.f43812B, c2.f43813C, c2.f43814D, c2.f43815E, c2.f43816F, c2.f43817G, c2.f43818H, c2.f43819I, c2.f43820J, c2.f43821K, c2.f43822L, c2.f43823M, c2.f43824N, c2.f43825O, c2.f43826P, c2.f43827Q);
            if (!z11) {
                d7 = AbstractC2870b.c(designTokens);
            } else if (!z13) {
                d7 = AbstractC2870b.g(designTokens);
            }
            long j10 = d7;
            c9.k kVar = dVar.f23618b;
            Intrinsics.d(kVar, "<this>");
            int ordinal = kVar.ordinal();
            if (ordinal == 0) {
                i15 = 0;
            } else {
                if (ordinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                i15 = 1;
            }
            long g10 = q1.w.g(dVar.f23620d);
            AbstractC3530i i19 = AbstractC2870b.i(dVar.f23617a);
            h1.s j11 = AbstractC2870b.j(dVar.f23619c);
            Integer num = dVar.f23621e;
            int i20 = dVar.f23620d;
            if (num == null) {
                l10 = q1.v.f54264c;
                z10 = z13;
                y1Var = a2;
            } else {
                z10 = z13;
                y1Var = a2;
                l10 = num.intValue() < i20 ? q1.w.l(i20, 4294967296L) : q1.w.l(num.intValue(), 4294967296L);
            }
            d1.M m = new d1.M(j10, g10, j11, new h1.o(i15), i19, 0L, 3, l10, 0, 16613328);
            FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
            C0460c c0460c = AbstractC0467j.f6825a;
            i0 a10 = g0.a(new C0465h(6, true, new Aj.c(5, (byte) 0)), C4822c.f54980j, c3507s2, 6);
            int hashCode = Long.hashCode(c3507s2.f45926T);
            InterfaceC3489i0 l11 = c3507s2.l();
            InterfaceC4837r c10 = AbstractC4820a.c(c3507s2, fillElement);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s2.Z();
            if (c3507s2.f45925S) {
                c3507s2.k(c0874j);
            } else {
                c3507s2.j0();
            }
            C3474b.q(c3507s2, a10, C0876k.f14849f);
            C3474b.q(c3507s2, l11, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
            }
            C3474b.q(c3507s2, c10, C0876k.f14847d);
            c3507s2.W(-502966253);
            int i21 = 0;
            C3507s c3507s3 = c3507s2;
            while (true) {
                c4834o = C4834o.f54997a;
                if (i21 >= 6) {
                    break;
                }
                int i22 = i21 + 1;
                y1 y1Var2 = y1Var;
                C3507s c3507s4 = c3507s3;
                boolean z14 = z10;
                jc.g.b(((Number) otpCodes.get(i21)).intValue() == -1 ? "" : String.valueOf(((Number) otpCodes.get(i21)).intValue()), updateOTPCode, pasteOTPCode, i21, z11, otpCodes, z14, y1Var2, m, list2, androidx.compose.ui.platform.a.a(c4834o, "rm_otp_code_input_" + i22), c3507s4, 6 | ((i14 >> 21) & 896) | ((i17 << 9) & 7168) | (i14 & 458752) | ((i14 << 9) & 3670016));
                z11 = z5;
                updateOTPCode = function2;
                pasteOTPCode = function1;
                i21 = i22;
                mVar = mVar;
                z10 = z14;
                y1Var = y1Var2;
                otpCodes = list;
                c3507s3 = c3507s4;
            }
            m mVar2 = mVar;
            C3507s c3507s5 = c3507s3;
            c3507s5.p(false);
            c3507s5.p(true);
            if (enumC2872d == null) {
                c3507s5.W(1838164766);
                c3507s5.p(false);
                c3507s = c3507s5;
            } else {
                c3507s5.W(1838164767);
                int ordinal2 = enumC2872d.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 == 1) {
                        c3507s5.W(2095380233);
                        str = resourceProvider.a((y) W8.d.f17781g.getValue(), c3507s5, (i14 << 3) & 112);
                        c3507s5.p(false);
                    } else if (ordinal2 == 2) {
                        c3507s5.W(2095383658);
                        str = resourceProvider.a((y) W8.d.f17787o.getValue(), c3507s5, (i14 << 3) & 112);
                        c3507s5.p(false);
                    } else if (ordinal2 == 3) {
                        c3507s5.W(2095386731);
                        str = resourceProvider.a((y) W8.d.f17782h.getValue(), c3507s5, (i14 << 3) & 112);
                        c3507s5.p(false);
                    } else if (ordinal2 != 4) {
                        c3507s5.W(2095378074);
                        c3507s5.p(false);
                        throw new NoWhenBranchMatchedException();
                    }
                    com.bumptech.glide.d.d(null, A0.M.d(bVar.f23601b), mVar2.f23647c, str, 0, null, c3507s5, 0, 49);
                    c3507s = c3507s5;
                    Unit unit = Unit.INSTANCE;
                    c3507s.p(false);
                }
                c3507s5.W(2095391208);
                c3507s5.p(false);
                str = enumC2872d.f41865a;
                com.bumptech.glide.d.d(null, A0.M.d(bVar.f23601b), mVar2.f23647c, str, 0, null, c3507s5, 0, 49);
                c3507s = c3507s5;
                Unit unit2 = Unit.INSTANCE;
                c3507s.p(false);
            }
            if (z6) {
                c3507s.W(1838793571);
                AbstractC3091a1.a(androidx.compose.foundation.layout.c.k(c4834o, 24), AbstractC2870b.h(designTokens), BitmapDescriptorFactory.HUE_RED, A0.M.d(bVar.f23611l), 0, c3507s, 6);
                c3507s.p(false);
                c2876h = resourceProvider;
            } else {
                c3507s.W(1839000589);
                int i23 = i14 >> 15;
                io.sentry.config.a.h(resourceProvider, designTokens, i10, resendChallenge, c3507s, (i14 & 126) | (i23 & 896) | (i23 & 7168));
                c2876h = resourceProvider;
                c3507s.p(false);
            }
            com.bumptech.glide.c.d(c2876h.a((y) W8.d.m.getValue(), c3507s, (i14 << 3) & 112), designTokens, androidx.compose.ui.platform.a.a(c4834o, "rm_challenge_different_method_button"), goToChallengeView, c3507s, 432 | ((i17 << 6) & 7168));
        } else {
            c2876h = resourceProvider;
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new J9.p(c2876h, designTokens, email, list, enumC2872d, z5, z6, i10, resendChallenge, function2, function1, goToChallengeView, i11, i12);
        }
    }

    public static int h0(Object obj, T0 t02, byte[] bArr, int i10, int i11, com.google.android.gms.internal.measurement.P p10) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = X(i13, bArr, i12, p10);
            i13 = p10.f29856a;
        }
        int i14 = i12;
        if (i13 < 0 || i13 > i11 - i14) {
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i15 = p10.f29859d + 1;
        p10.f29859d = i15;
        if (i15 >= 100) {
            throw new C2364z0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i16 = i14 + i13;
        t02.f(obj, bArr, i14, i16, p10);
        p10.f29859d--;
        p10.f29858c = obj;
        return i16;
    }

    public static final void i(Function0 goToChallengeView, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(goToChallengeView, "goToChallengeView");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-2063555550);
        int i11 = (c3507s.h(goToChallengeView) ? 4 : 2) | i10;
        boolean z5 = false;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            Object K5 = c3507s.K();
            Object obj = C3498n.f45850a;
            if (K5 == obj) {
                C3224a c3224a = V8.a.f16904e;
                A8.a aVar = c3224a != null ? c3224a.f44247a : null;
                if (aVar == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K5 = (C2876h) ((nm.a) aVar.f693e).f53315d.a(w.f50902a.b(C2876h.class), null);
                    c3507s.g0(K5);
                } catch (Exception e10) {
                    throw new IllegalStateException(j.p("Failed to resolve dependency ", w.f50902a.b(C2876h.class).v(), ": ", e10.getMessage()));
                }
            }
            C2876h c2876h = (C2876h) K5;
            Object K9 = c3507s.K();
            if (K9 == obj) {
                C3224a c3224a2 = V8.a.f16904e;
                A8.a aVar2 = c3224a2 != null ? c3224a2.f44247a : null;
                if (aVar2 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K9 = (c9.c) ((nm.a) aVar2.f693e).f53315d.a(w.f50902a.b(c9.c.class), null);
                    c3507s.g0(K9);
                } catch (Exception e11) {
                    throw new IllegalStateException(j.p("Failed to resolve dependency ", w.f50902a.b(c9.c.class).v(), ": ", e11.getMessage()));
                }
            }
            c9.c cVar = (c9.c) K9;
            Object K10 = c3507s.K();
            if (K10 == obj) {
                C3224a c3224a3 = V8.a.f16904e;
                A8.a aVar3 = c3224a3 != null ? c3224a3.f44247a : null;
                if (aVar3 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K10 = (T8.a) ((nm.a) aVar3.f693e).f53315d.a(w.f50902a.b(T8.a.class), null);
                    c3507s.g0(K10);
                } catch (Exception e12) {
                    throw new IllegalStateException(j.p("Failed to resolve dependency ", w.f50902a.b(T8.a.class).v(), ": ", e12.getMessage()));
                }
            }
            T8.a aVar4 = (T8.a) K10;
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(aVar4.f15670b, c3507s, 0);
            InterfaceC3475b0 b8 = androidx.compose.runtime.d.b(aVar4.f15672d, c3507s, 0);
            Object obj2 = (String) b7.getValue();
            boolean f6 = c3507s.f((String) b8.getValue()) | c3507s.f(obj2);
            Object K11 = c3507s.K();
            if (f6 || K11 == obj) {
                C3224a c3224a4 = V8.a.f16904e;
                A8.a aVar5 = c3224a4 != null ? c3224a4.f44247a : null;
                if (aVar5 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K11 = (C3710e) ((nm.a) aVar5.f693e).f53315d.a(w.f50902a.b(C3710e.class), null);
                    c3507s.g0(K11);
                } catch (Exception e13) {
                    throw new IllegalStateException(j.p("Failed to resolve dependency ", w.f50902a.b(C3710e.class).v(), ": ", e13.getMessage()));
                }
            }
            C3710e c3710e = (C3710e) K11;
            InterfaceC3475b0 b10 = androidx.compose.runtime.d.b(new C3434V(c3710e.x()), c3507s, 0);
            String str = (String) b7.getValue();
            List list = ((Z8.d) b10.getValue()).f19166a;
            EnumC2872d enumC2872d = ((Z8.d) b10.getValue()).f19168c;
            Z8.d dVar = (Z8.d) b10.getValue();
            if (!dVar.f19167b && !CollectionsKt.D((List) Z8.d.f19165e.getValue(), dVar.f19168c)) {
                z5 = true;
            }
            boolean z6 = ((Z8.d) b10.getValue()).f19167b;
            int i12 = ((Z8.d) b10.getValue()).f19169d;
            boolean h6 = c3507s.h(c3710e);
            Object K12 = c3507s.K();
            if (h6 || K12 == obj) {
                K12 = new com.deliveryhero.perseus.e(11, c3710e);
                c3507s.g0(K12);
            }
            Function0 function0 = (Function0) K12;
            boolean h10 = c3507s.h(c3710e);
            Object K13 = c3507s.K();
            if (h10 || K13 == obj) {
                K13 = new F(26, c3710e);
                c3507s.g0(K13);
            }
            Function2 function2 = (Function2) K13;
            boolean h11 = c3507s.h(c3710e);
            Object K14 = c3507s.K();
            if (h11 || K14 == obj) {
                K14 = new W7.p(20, c3710e);
                c3507s.g0(K14);
            }
            h(c2876h, cVar, str, list, enumC2872d, z5, z6, i12, function0, function2, (Function1) K14, goToChallengeView, c3507s, 48, (i11 << 3) & 112);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new F(i10, 27, goToChallengeView);
        }
    }

    public static int i0(Object obj, T0 t02, byte[] bArr, int i10, int i11, int i12, com.google.android.gms.internal.measurement.P p10) {
        L0 l02 = (L0) t02;
        int i13 = p10.f29859d + 1;
        p10.f29859d = i13;
        if (i13 >= 100) {
            throw new C2364z0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int y6 = l02.y(obj, bArr, i10, i11, i12, p10);
        p10.f29859d--;
        p10.f29858c = obj;
        return y6;
    }

    public static final void j(final DesignTokens designTokens, final u state, final Function1 onCheckedChange, final F9.d dVar, final Function0 goToCountryPicker, final Function1 goToLegalWebView, final boolean z5, final CheckoutKMPRememberMe kmpRememberMe, final W9.p pVar, final W9.p legalTextViewItem, final boolean z6, final Function0 function0, InterfaceC3500o interfaceC3500o, final int i10, final int i11) {
        int i12;
        int i13;
        C3507s c3507s;
        int i14;
        S s6;
        boolean z10;
        Intrinsics.d(state, "state");
        W9.p pVar2 = state.f8392b;
        Intrinsics.d(onCheckedChange, "onCheckedChange");
        Intrinsics.d(goToCountryPicker, "goToCountryPicker");
        Intrinsics.d(goToLegalWebView, "goToLegalWebView");
        Intrinsics.d(kmpRememberMe, "kmpRememberMe");
        Intrinsics.d(legalTextViewItem, "legalTextViewItem");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1639028734);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c3507s2.f(designTokens) : c3507s2.h(designTokens) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= (i10 & 64) == 0 ? c3507s2.f(state) : c3507s2.h(state) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c3507s2.h(onCheckedChange) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c3507s2.f(dVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c3507s2.h(goToCountryPicker) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((i10 & 196608) == 0) {
            i12 |= c3507s2.h(goToLegalWebView) ? 131072 : 65536;
        }
        int i15 = i12 | 1572864;
        if ((12582912 & i10) == 0) {
            i15 |= c3507s2.g(z5) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i15 |= (i10 & 134217728) == 0 ? c3507s2.f(kmpRememberMe) : c3507s2.h(kmpRememberMe) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i15 |= (i10 & 1073741824) == 0 ? c3507s2.f(pVar) : c3507s2.h(pVar) ? 536870912 : 268435456;
        }
        int i16 = i15;
        if ((i11 & 6) == 0) {
            i13 = ((i11 & 8) == 0 ? c3507s2.f(legalTextViewItem) : c3507s2.h(legalTextViewItem) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c3507s2.g(z6) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= c3507s2.h(function0) ? 256 : 128;
        }
        if (c3507s2.N(i16 & 1, ((i16 & 306783379) == 306783378 && (i13 & 147) == 146) ? false : true)) {
            Object K5 = c3507s2.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                i14 = 0;
                K5 = new S(false);
                c3507s2.g0(K5);
            } else {
                i14 = 0;
            }
            S s10 = (S) K5;
            ((H0) s10.f1069c).setValue(Boolean.valueOf(state.f8391a));
            boolean f6 = c3507s2.f(pVar2);
            Object K9 = c3507s2.K();
            if (f6 || K9 == w6) {
                C1138d c1138d = pVar2.f17848a;
                s6 = s10;
                K9 = W9.p.a(pVar2, C1138d.a(c1138d, androidx.compose.foundation.layout.b.i(c1138d.f19884a, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 16, BitmapDescriptorFactory.HUE_RED, 11), null, 126), null, 2);
                c3507s2.g0(K9);
            } else {
                s6 = s10;
            }
            W9.p pVar3 = (W9.p) K9;
            float f10 = 16;
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r i17 = androidx.compose.foundation.layout.b.i(c4834o, BitmapDescriptorFactory.HUE_RED, f10, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
            C0475s a2 = r.a(AbstractC0467j.f6827c, C4822c.m, c3507s2, i14);
            int hashCode = Long.hashCode(c3507s2.f45926T);
            InterfaceC3489i0 l10 = c3507s2.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, i17);
            C0876k c0876k = InterfaceC0877l.f14859d0;
            c0876k.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s2.Z();
            int i18 = i13;
            if (c3507s2.f45925S) {
                c3507s2.k(c0874j);
            } else {
                c3507s2.j0();
            }
            C0872i d7 = q.d(c0876k, c3507s2, a2, c3507s2, l10);
            if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                s.b(hashCode, c3507s2, hashCode, d7);
            }
            C3474b.q(c3507s2, c2, C0876k.f14847d);
            boolean z11 = state.f8391a;
            C4557b d8 = p0.h.d(1492409191, new G7.a(pVar3, function0, onCheckedChange, state, 2), c3507s2);
            int i19 = DesignTokens.$stable;
            int i20 = i16 & 14;
            e(designTokens, pVar3, z11, onCheckedChange, null, "rm_save_card_checkbox", d8, c3507s2, i19 | 1769472 | i20 | ((i16 << 3) & 7168), 16);
            androidx.compose.animation.b.b(s6, null, AbstractC2879c.f41875a, AbstractC2879c.f41876b, null, p0.h.d(1798007156, new J9.q(state, dVar, goToCountryPicker, legalTextViewItem, goToLegalWebView, 0), c3507s2), c3507s2, 1572870);
            c3507s = c3507s2;
            if (z6) {
                c3507s.W(1587791091);
                AbstractC0461d.a(c3507s, androidx.compose.foundation.layout.c.b(c4834o, f10));
                kotlin.jvm.internal.j.d(designTokens, c3507s, i19 | i20);
                float f11 = 0;
                InterfaceC4837r i21 = androidx.compose.foundation.layout.b.i(c4834o, f11, f10, f11, BitmapDescriptorFactory.HUE_RED, 8);
                int i22 = i16 >> 21;
                AbstractC1046a.e(z5, kmpRememberMe, designTokens, pVar, function0, i21, c3507s, (i22 & 112) | (i22 & 14) | 196608 | (CheckoutKMPRememberMe.$stable << 3) | (i19 << 6) | ((i16 << 6) & 896) | ((i16 >> 18) & 7168) | ((i18 << 6) & 57344));
                z10 = false;
            } else {
                z10 = false;
                c3507s.W(1581100950);
            }
            c3507s.p(z10);
            c3507s.p(true);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: J9.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int t9 = C3474b.t(i10 | 1);
                    int t10 = C3474b.t(i11);
                    kc.d.j(DesignTokens.this, state, onCheckedChange, dVar, goToCountryPicker, goToLegalWebView, z5, kmpRememberMe, pVar, legalTextViewItem, z6, function0, (InterfaceC3500o) obj, t9, t10);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static int j0(int i10, byte[] bArr, int i11, int i12, InterfaceC2344x0 interfaceC2344x0, com.google.android.gms.internal.measurement.P p10) {
        C2255o0 c2255o0 = (C2255o0) interfaceC2344x0;
        int V10 = V(bArr, i11, p10);
        c2255o0.s(p10.f29856a);
        while (V10 < i12) {
            int V11 = V(bArr, V10, p10);
            if (i10 != p10.f29856a) {
                break;
            }
            V10 = V(bArr, V11, p10);
            c2255o0.s(p10.f29856a);
        }
        return V10;
    }

    public static final void k(DesignTokens designTokens, P8.a checkIsAccountAvailableUseCase, J9.v repository, Function0 goToCountryPicker, Function1 goToLegalWebView, boolean z5, CheckoutKMPRememberMe kmpRememberMe, W9.p pVar, W9.p legalTextViewItem, boolean z6, Function0 function0, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        boolean z10;
        boolean z11;
        Function0 function02;
        int i13;
        J9.t tVar;
        Intrinsics.d(checkIsAccountAvailableUseCase, "checkIsAccountAvailableUseCase");
        Intrinsics.d(repository, "repository");
        Intrinsics.d(goToCountryPicker, "goToCountryPicker");
        Intrinsics.d(goToLegalWebView, "goToLegalWebView");
        Intrinsics.d(kmpRememberMe, "kmpRememberMe");
        Intrinsics.d(legalTextViewItem, "legalTextViewItem");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1986938069);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s.h(checkIsAccountAvailableUseCase) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c3507s.h(repository) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c3507s.h(goToCountryPicker) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c3507s.h(goToLegalWebView) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            z10 = z5;
            i12 |= c3507s.g(z10) ? 131072 : 65536;
        } else {
            z10 = z5;
        }
        if ((1572864 & i10) == 0) {
            i12 |= (2097152 & i10) == 0 ? c3507s.f(kmpRememberMe) : c3507s.h(kmpRememberMe) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= (16777216 & i10) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i12 |= (134217728 & i10) == 0 ? c3507s.f(legalTextViewItem) : c3507s.h(legalTextViewItem) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            z11 = z6;
            i12 |= c3507s.g(z11) ? 536870912 : 268435456;
        } else {
            z11 = z6;
        }
        if ((i11 & 6) == 0) {
            function02 = function0;
            i13 = i11 | (c3507s.h(function02) ? 4 : 2);
        } else {
            function02 = function0;
            i13 = i11;
        }
        if (c3507s.N(i12 & 1, ((i12 & 306783379) == 306783378 && (i13 & 3) == 2) ? false : true)) {
            boolean h6 = c3507s.h(checkIsAccountAvailableUseCase) | c3507s.h(repository);
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (h6 || K5 == w6) {
                K5 = new C0535b(checkIsAccountAvailableUseCase, repository, 1);
                c3507s.g0(K5);
            }
            Function1 function1 = (Function1) K5;
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            kotlin.jvm.internal.x xVar = w.f50902a;
            int i14 = i12;
            InterfaceC0848d b7 = xVar.b(J9.t.class);
            n nVar = new n(4);
            nVar.a(xVar.b(J9.t.class), function1);
            J9.t tVar2 = (J9.t) AbstractC4629a.i(b7, a2, null, nVar.b(), a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            u uVar = (u) androidx.compose.runtime.d.b(tVar2.f8390z.f8412i, c3507s, 0).getValue();
            boolean h10 = c3507s.h(tVar2);
            Object K9 = c3507s.K();
            if (h10 || K9 == w6) {
                tVar = tVar2;
                K9 = new O2(1, tVar, J9.t.class, "onCheckedChange", "onCheckedChange$rememberme_standardRelease(Z)V", 0, 26);
                c3507s.g0(K9);
            } else {
                tVar = tVar2;
            }
            Function1 function12 = (Function1) ((InterfaceC0851g) K9);
            F9.d x10 = tVar.x();
            int i15 = i14 << 3;
            int i16 = DesignTokens.$stable | (i14 & 14) | (57344 & i15) | (i15 & 458752);
            int i17 = i14 << 6;
            j(designTokens, uVar, function12, x10, goToCountryPicker, goToLegalWebView, z10, kmpRememberMe, pVar, legalTextViewItem, z11, function02, c3507s, i16 | (29360128 & i17) | (CheckoutKMPRememberMe.$stable << 24) | (234881024 & i17) | (i17 & 1879048192), ((i14 >> 24) & 126) | ((i13 << 6) & 896));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new J9.p(designTokens, checkIsAccountAvailableUseCase, repository, goToCountryPicker, goToLegalWebView, z5, kmpRememberMe, pVar, legalTextViewItem, z6, function0, i10, i11);
        }
    }

    public static int k0(byte[] bArr, int i10, InterfaceC2344x0 interfaceC2344x0, com.google.android.gms.internal.measurement.P p10) {
        C2255o0 c2255o0 = (C2255o0) interfaceC2344x0;
        int V10 = V(bArr, i10, p10);
        int i11 = p10.f29856a + V10;
        while (V10 < i11) {
            V10 = V(bArr, V10, p10);
            c2255o0.s(p10.f29856a);
        }
        if (V10 == i11) {
            return V10;
        }
        throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(final com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens r31, final com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem r32, final boolean r33, kotlin.jvm.functions.Function2 r34, W9.p r35, boolean r36, kotlin.jvm.functions.Function1 r37, java.lang.String r38, final java.lang.String r39, final kotlin.jvm.functions.Function2 r40, kotlin.jvm.functions.Function2 r41, boolean r42, boolean r43, kotlin.jvm.functions.Function2 r44, h0.InterfaceC3500o r45, final int r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kc.d.l(com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens, com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem, boolean, kotlin.jvm.functions.Function2, W9.p, boolean, kotlin.jvm.functions.Function1, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, boolean, kotlin.jvm.functions.Function2, h0.o, int, int, int):void");
    }

    public static int l0(T0 t02, int i10, byte[] bArr, int i11, int i12, InterfaceC2344x0 interfaceC2344x0, com.google.android.gms.internal.measurement.P p10) {
        int f02 = f0(t02, bArr, i11, i12, p10);
        interfaceC2344x0.add(p10.f29858c);
        while (f02 < i12) {
            int V10 = V(bArr, f02, p10);
            if (i10 != p10.f29856a) {
                break;
            }
            f02 = f0(t02, bArr, V10, i12, p10);
            interfaceC2344x0.add(p10.f29858c);
        }
        return f02;
    }

    public static final void m(Fi.q qVar, String str, int i10, int i11, int i12) {
        if (i11 == -1) {
            int Q7 = Q(i10, i12, str);
            int P5 = P(Q7, i12, str);
            if (P5 > Q7) {
                String substring = str.substring(Q7, P5);
                Intrinsics.c(substring, "substring(...)");
                qVar.G0(substring, CollectionsKt.emptyList());
                return;
            }
            return;
        }
        int Q10 = Q(i10, i11, str);
        int P7 = P(Q10, i11, str);
        if (P7 > Q10) {
            String substring2 = str.substring(Q10, P7);
            Intrinsics.c(substring2, "substring(...)");
            int Q11 = Q(i11 + 1, i12, str);
            String substring3 = str.substring(Q11, P(Q11, i12, str));
            Intrinsics.c(substring3, "substring(...)");
            qVar.w2(substring2, substring3);
        }
    }

    public static int m0(int i10, byte[] bArr, int i11, int i12, Z0 z02, com.google.android.gms.internal.measurement.P p10) {
        if ((i10 >>> 3) == 0) {
            throw new C2364z0("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int Z10 = Z(bArr, i11, p10);
            z02.d(i10, Long.valueOf(p10.f29857b));
            return Z10;
        }
        if (i13 == 1) {
            z02.d(i10, Long.valueOf(c0(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int V10 = V(bArr, i11, p10);
            int i14 = p10.f29856a;
            if (i14 < 0) {
                throw new C2364z0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i14 > bArr.length - V10) {
                throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i14 == 0) {
                z02.d(i10, V.f30011b);
            } else {
                z02.d(i10, V.y(V10, i14, bArr));
            }
            return V10 + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C2364z0("Protocol message contained an invalid tag (zero).");
            }
            z02.d(i10, Integer.valueOf(b0(i11, bArr)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        Z0 a2 = Z0.a();
        int i16 = p10.f29859d + 1;
        p10.f29859d = i16;
        if (i16 >= 100) {
            throw new C2364z0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i17 = 0;
        while (true) {
            if (i11 >= i12) {
                break;
            }
            int V11 = V(bArr, i11, p10);
            int i18 = p10.f29856a;
            if (i18 == i15) {
                i17 = i18;
                i11 = V11;
                break;
            }
            i11 = m0(i18, bArr, V11, i12, a2, p10);
            i17 = i18;
        }
        p10.f29859d--;
        if (i11 > i12 || i17 != i15) {
            throw new C2364z0("Failed to parse the message.");
        }
        z02.d(i10, a2);
        return i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object n(Collection collection, Cj.i iVar) {
        if (collection.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        dl.M[] mArr = (dl.M[]) collection.toArray(new dl.M[0]);
        C3038e c3038e = new C3038e(mArr);
        C3056n c3056n = new C3056n(1, Bj.g.intercepted(iVar));
        c3056n.s();
        int length = mArr.length;
        C3034c[] c3034cArr = new C3034c[length];
        for (int i10 = 0; i10 < length; i10++) {
            dl.S s6 = mArr[i10];
            s6.start();
            C3034c c3034c = new C3034c(c3038e, c3056n);
            c3034c.f42981f = J.t(s6, c3034c);
            Unit unit = Unit.INSTANCE;
            c3034cArr[i10] = c3034c;
        }
        C3036d c3036d = new C3036d(c3034cArr);
        for (int i11 = 0; i11 < length; i11++) {
            C3034c c3034c2 = c3034cArr[i11];
            c3034c2.getClass();
            C3034c.f42979h.set(c3034c2, c3036d);
        }
        if (C3056n.f43014g.get(c3056n) instanceof C0) {
            c3056n.v(c3036d);
        } else {
            c3036d.b();
        }
        Object r5 = c3056n.r();
        Bj.h.getCOROUTINE_SUSPENDED();
        return r5;
    }

    public static int n0(int i10, byte[] bArr, int i11, int i12, com.google.android.gms.internal.measurement.P p10) {
        if ((i10 >>> 3) == 0) {
            throw new C2364z0("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return Z(bArr, i11, p10);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return V(bArr, i11, p10) + p10.f29856a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new C2364z0("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = V(bArr, i11, p10);
            i15 = p10.f29856a;
            if (i15 == i14) {
                break;
            }
            i11 = n0(i15, bArr, i11, i12, p10);
        }
        if (i11 > i12 || i15 != i14) {
            throw new C2364z0("Failed to parse the message.");
        }
        return i11;
    }

    public static Y o(f3.u uVar, f3.t[] tVarArr) {
        List[] listArr;
        boolean z5;
        l0 l0Var;
        int[][][] iArr = uVar.f44531e;
        List[] listArr2 = new List[tVarArr.length];
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            f3.t tVar = tVarArr[i10];
            if (tVar != null) {
                l0Var = hd.J.H(tVar);
            } else {
                hd.F f6 = hd.J.f46228b;
                l0Var = l0.f46302e;
            }
            listArr2[i10] = l0Var;
        }
        int i11 = 4;
        E e10 = new E(4);
        int i12 = 0;
        while (true) {
            int i13 = uVar.f44527a;
            c3.n0[] n0VarArr = uVar.f44529c;
            if (i12 >= i13) {
                break;
            }
            c3.n0 n0Var = n0VarArr[i12];
            List list = listArr2[i12];
            int i14 = 0;
            while (i14 < n0Var.f23489a) {
                z2.S a2 = n0Var.a(i14);
                int i15 = a2.f58807a;
                int i16 = n0VarArr[i12].a(i14).f58807a;
                int[] iArr2 = new int[i16];
                int i17 = 0;
                int i18 = 0;
                while (i18 < i16) {
                    int[][][] iArr3 = iArr;
                    if ((iArr[i12][i14][i18] & 7) == i11) {
                        iArr2[i17] = i18;
                        i17++;
                    }
                    i18++;
                    iArr = iArr3;
                }
                int[][][] iArr4 = iArr;
                int[] copyOf = Arrays.copyOf(iArr2, i17);
                int i19 = 16;
                String str = null;
                int i20 = 0;
                boolean z6 = false;
                int i21 = 0;
                while (i20 < copyOf.length) {
                    int[] iArr5 = copyOf;
                    String str2 = n0VarArr[i12].a(i14).f58810d[copyOf[i20]].n;
                    int i22 = i21 + 1;
                    if (i21 == 0) {
                        str = str2;
                    } else {
                        z6 |= !Objects.equals(str, str2);
                    }
                    i19 = Math.min(i19, iArr4[i12][i14][i20] & 24);
                    i20++;
                    i21 = i22;
                    copyOf = iArr5;
                }
                if (z6) {
                    i19 = Math.min(i19, uVar.f44530d[i12]);
                }
                boolean z10 = i19 != 0;
                int[] iArr6 = new int[i15];
                boolean[] zArr = new boolean[i15];
                int i23 = 0;
                while (i23 < i15) {
                    iArr6[i23] = iArr4[i12][i14][i23] & 7;
                    int i24 = 0;
                    while (true) {
                        if (i24 >= list.size()) {
                            listArr = listArr2;
                            z5 = false;
                            break;
                        }
                        f3.t tVar2 = (f3.t) list.get(i24);
                        listArr = listArr2;
                        if (tVar2.n().equals(a2) && tVar2.l(i23) != -1) {
                            z5 = true;
                            break;
                        }
                        i24++;
                        listArr2 = listArr;
                    }
                    zArr[i23] = z5;
                    i23++;
                    listArr2 = listArr;
                }
                e10.b(new X(a2, z10, iArr6, zArr));
                i14++;
                listArr2 = listArr2;
                iArr = iArr4;
                i11 = 4;
            }
            i12++;
            i11 = 4;
        }
        c3.n0 n0Var2 = uVar.f44532f;
        for (int i25 = 0; i25 < n0Var2.f23489a; i25++) {
            z2.S a10 = n0Var2.a(i25);
            int i26 = a10.f58807a;
            int[] iArr7 = new int[i26];
            Arrays.fill(iArr7, 0);
            e10.b(new X(a10, false, iArr7, new boolean[i26]));
        }
        return new Y(e10.g());
    }

    public static final boolean p(ArrayList arrayList) {
        List list;
        long j10;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int O6 = CollectionsKt.O(arrayList);
                int i10 = 0;
                while (i10 < O6) {
                    i10++;
                    Object obj2 = arrayList.get(i10);
                    C1117q c1117q = (C1117q) obj2;
                    C1117q c1117q2 = (C1117q) obj;
                    float abs = Math.abs(Float.intBitsToFloat((int) (c1117q2.g().a() >> 32)) - Float.intBitsToFloat((int) (c1117q.g().a() >> 32)));
                    float abs2 = Math.abs(Float.intBitsToFloat((int) (c1117q2.g().a() & 4294967295L)) - Float.intBitsToFloat((int) (c1117q.g().a() & 4294967295L)));
                    arrayList2.add(new C5364b((Float.floatToRawIntBits(abs) << 32) | (Float.floatToRawIntBits(abs2) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j10 = ((C5364b) CollectionsKt.J(list)).f58658a;
            } else {
                if (list.isEmpty()) {
                    AbstractC4768a.b("Empty collection can't be reduced.");
                }
                Object J10 = CollectionsKt.J(list);
                int O10 = CollectionsKt.O(list);
                if (1 <= O10) {
                    int i11 = 1;
                    while (true) {
                        J10 = new C5364b(C5364b.f(((C5364b) J10).f58658a, ((C5364b) list.get(i11)).f58658a));
                        if (i11 == O10) {
                            break;
                        }
                        i11++;
                    }
                }
                j10 = ((C5364b) J10).f58658a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j10)) >= Float.intBitsToFloat((int) (j10 >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static byte q(long j10) {
        P4.y.h("out of range: %s", j10, (j10 >> 8) == 0);
        return (byte) j10;
    }

    public static com.google.android.play.core.review.b r(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new com.google.android.play.core.review.b(new C1517c(context));
    }

    public static g3.h s(f3.t tVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int length = tVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (tVar.a(i11, elapsedRealtime)) {
                i10++;
            }
        }
        return new g3.h(1, 0, length, i10);
    }

    public static boolean t(Object obj, Object obj2) {
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            Object[] objArr = (Object[]) obj;
            Object[] objArr2 = (Object[]) obj2;
            if (objArr.length != objArr2.length) {
                return false;
            }
            Iterable K5 = ArraysKt.K(objArr);
            if ((K5 instanceof Collection) && ((Collection) K5).isEmpty()) {
                return true;
            }
            Iterator it = K5.iterator();
            while (((Qj.f) it).f12962c) {
                int nextInt = ((kotlin.collections.x) it).nextInt();
                if (!t(objArr[nextInt], objArr2[nextInt])) {
                    return false;
                }
            }
            return true;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() != list2.size()) {
                return false;
            }
            Iterable N4 = CollectionsKt.N((Collection) obj);
            if ((N4 instanceof Collection) && ((Collection) N4).isEmpty()) {
                return true;
            }
            Iterator it2 = N4.iterator();
            while (((Qj.f) it2).f12962c) {
                int nextInt2 = ((kotlin.collections.x) it2).nextInt();
                if (!t(list.get(nextInt2), list2.get(nextInt2))) {
                    return false;
                }
            }
            return true;
        }
        if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            return Intrinsics.areEqual(obj, obj2);
        }
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        if (map.size() != map2.size()) {
            return false;
        }
        if (map.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !t(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public static final C1195n u(f0 f0Var) {
        switch (f0Var == null ? -1 : x.f10434b[f0Var.ordinal()]) {
            case 1:
                C1195n INTERNAL = AbstractC1196o.f20041d;
                Intrinsics.c(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                C1195n PRIVATE = AbstractC1196o.f20038a;
                Intrinsics.c(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                C1195n PRIVATE_TO_THIS = AbstractC1196o.f20039b;
                Intrinsics.c(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                C1195n PROTECTED = AbstractC1196o.f20040c;
                Intrinsics.c(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                C1195n PUBLIC = AbstractC1196o.f20042e;
                Intrinsics.c(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                C1195n LOCAL = AbstractC1196o.f20043f;
                Intrinsics.c(LOCAL, "LOCAL");
                return LOCAL;
            default:
                C1195n PRIVATE2 = AbstractC1196o.f20038a;
                Intrinsics.c(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    public static T v(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue = ((Double) obj).doubleValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
        C1646r0 c1646r0 = (C1646r0) obj2;
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue2 = ((Double) obj3).doubleValue();
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Double");
        return new T(doubleValue, c1646r0, doubleValue2, ((Double) obj4).doubleValue());
    }

    public static C1652u0 w(List list) {
        Boolean bool = (Boolean) list.get(0);
        U u = (U) list.get(1);
        EnumC1654v0 enumC1654v0 = (EnumC1654v0) list.get(2);
        ci.L0 l02 = (ci.L0) list.get(3);
        Boolean bool2 = (Boolean) list.get(4);
        Boolean bool3 = (Boolean) list.get(5);
        Boolean bool4 = (Boolean) list.get(6);
        Boolean bool5 = (Boolean) list.get(7);
        Boolean bool6 = (Boolean) list.get(8);
        Boolean bool7 = (Boolean) list.get(9);
        Boolean bool8 = (Boolean) list.get(10);
        Boolean bool9 = (Boolean) list.get(11);
        Boolean bool10 = (Boolean) list.get(12);
        C1635l0 c1635l0 = (C1635l0) list.get(13);
        Boolean bool11 = (Boolean) list.get(14);
        Boolean bool12 = (Boolean) list.get(15);
        Boolean bool13 = (Boolean) list.get(16);
        Boolean bool14 = (Boolean) list.get(17);
        Object obj = list.get(18);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMarkerType");
        return new C1652u0(bool, u, enumC1654v0, l02, bool2, bool3, bool4, bool5, bool6, bool7, bool8, bool9, bool10, c1635l0, bool11, bool12, bool13, bool14, (A0) obj, (String) list.get(19), (String) list.get(20));
    }

    public static ji.k x(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Boolean");
        return new ji.k(((Boolean) obj).booleanValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kg.C4044d y(io.flutter.plugin.common.MethodCall r32, android.content.Context r33) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kc.d.y(io.flutter.plugin.common.MethodCall, android.content.Context):kg.d");
    }

    public static final int z(Vj.e eVar) {
        Intrinsics.d(eVar, "<this>");
        return eVar.a().size();
    }
}
