package Mj;

import A.AbstractC0032a;
import A.B;
import A.InterfaceC0049s;
import A0.C0070n;
import A0.M;
import A0.Q;
import B.C0132e;
import B.W0;
import B5.T;
import B5.b0;
import C2.y;
import D.x0;
import F.C0358t;
import F.EnumC0338i0;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.C0475s;
import I.g0;
import I.i0;
import I.r;
import I9.i;
import Ia.c;
import Ia.e;
import J9.k;
import Kj.o;
import M5.C;
import O.g;
import Ol.l;
import P9.j;
import Qk.AbstractC0744z;
import Rj.InterfaceC0848d;
import Rj.J;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.P;
import Uj.C0949f;
import V3.A;
import V3.C0983m;
import V3.L;
import V3.Y;
import V3.Z;
import W3.C1035a;
import W3.q;
import W9.n;
import Yb.d;
import a0.C1092u;
import a0.C1093v;
import a0.EnumC1081j;
import a0.InterfaceC1080i;
import a1.AbstractC1115o;
import aa.C1138d;
import ak.InterfaceC1160D;
import ak.InterfaceC1183b;
import ak.InterfaceC1201t;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.inputmethod.ExtractedText;
import androidx.compose.foundation.ScrollingLayoutElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.f0;
import androidx.lifecycle.n0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.room.I;
import ci.C1615b0;
import ci.I0;
import com.checkout.components.interfaces.data.PrimitiveSharedFlowRepository;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.interfaces.uicustomisation.BorderRadius;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.rememberme.model.RememberMeScreen$WebViewDialog;
import com.checkout.components.rememberme.model.f;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.google.android.gms.internal.measurement.C2130b5;
import com.google.android.gms.internal.measurement.C2284r0;
import com.google.android.gms.internal.measurement.C2305t1;
import com.google.android.gms.internal.measurement.D2;
import com.google.android.gms.internal.measurement.G2;
import com.google.android.gms.internal.measurement.H2;
import com.google.android.gms.internal.measurement.J2;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.V;
import com.talabat.R;
import d1.C2843n;
import da.AbstractC2879c;
import dk.AbstractC3003C;
import dk.S;
import dl.N;
import e0.AbstractC3100d1;
import e0.AbstractC3106f1;
import fa.AbstractC3290e;
import gk.AbstractC3410e;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.O0;
import h0.W;
import ik.b;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;
import kotlin.text.StringsKt;
import kotlin.text.p;
import oi.C4529e;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import p0.h;
import q0.AbstractC4628k;
import q0.InterfaceC4620c;
import q1.AbstractC4629a;
import q1.s;
import q1.t;
import r2.AbstractC4687a;
import r2.AbstractC4691e;
import sk.C4814j;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;
import v1.m;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f10349a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f10350b;

    public static I0 A(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue = ((Double) obj3).doubleValue();
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Double");
        return new I0(booleanValue, booleanValue2, doubleValue, ((Double) obj4).doubleValue());
    }

    public static final Bundle B(Bundle bundle, String key) {
        Intrinsics.d(key, "key");
        Bundle bundle2 = bundle.getBundle(key);
        if (bundle2 != null) {
            return bundle2;
        }
        throw new IllegalArgumentException(B.m("No valid saved state was found for the key '", key, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    public static final Bundle C(Bundle bundle, String str) {
        return bundle.getBundle(str);
    }

    public static int D(long j10) {
        return Long.signum(j10);
    }

    public static d E(Activity activity) {
        return new d((Activity) Preconditions.checkNotNull(activity), new Ab.a());
    }

    public static final ArrayList F(Bundle bundle) {
        return bundle.getStringArrayList("classes_to_restore");
    }

    public static final boolean G(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static boolean H(byte[] bArr, int i10, int i11, int i12) {
        int i13 = 0;
        for (int i14 = -4; i14 <= 4; i14++) {
            int i15 = (i14 * 188) + i12;
            if (i15 < i10 || i15 >= i11 || bArr[i15] != 71) {
                i13 = 0;
            } else {
                i13++;
                if (i13 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object I(am.y r7, am.t r8, am.n r9, Cj.c r10) {
        /*
            boolean r0 = r10 instanceof am.z
            if (r0 == 0) goto L13
            r0 = r10
            am.z r0 = (am.z) r0
            int r1 = r0.f20165k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20165k = r1
            goto L18
        L13:
            am.z r0 = new am.z
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f20164j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f20165k
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r10)
            goto L74
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            kotlin.ResultKt.a(r10)
            am.r r7 = am.q.a(r7, r9)
            r0.f20165k = r3
            Ve.a r9 = am.AbstractC1210B.f20110b
            java.lang.String r10 = r7.f20152b
            long r2 = r7.f20153c
            long r4 = r7.f20154d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r10)
            java.lang.String r10 = "/"
            r6.append(r10)
            r6.append(r2)
            java.lang.String r10 = "-"
            r6.append(r10)
            r6.append(r4)
            java.lang.String r10 = r6.toString()
            U.f r2 = new U.f
            r3 = 4
            r4 = 0
            r2.<init>(r8, r7, r4, r3)
            r9.getClass()
            F.C r7 = new F.C
            r7.<init>(r9, r10, r2, r4)
            java.lang.Object r10 = dl.J.k(r7, r0)
            if (r10 != r1) goto L74
            return r1
        L74:
            java.lang.String r7 = "null cannot be cast to non-null type org.jetbrains.compose.resources.StringItem.Value"
            kotlin.jvm.internal.Intrinsics.b(r10, r7)
            am.x r10 = (am.x) r10
            java.lang.String r7 = r10.f20163a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Mj.a.I(am.y, am.t, am.n, Cj.c):java.lang.Object");
    }

    public static void J(Class cls, Object obj, ILogger iLogger) {
        iLogger.n(SentryLevel.DEBUG, "%s is not %s", obj != null ? obj.getClass().getCanonicalName() : "Hint", cls.getCanonicalName());
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00bf, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(((sk.C4813i) r4).f54926i, "java/lang/Object") != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0117, code lost:
    
        r6 = r7.getType();
        kotlin.jvm.internal.Intrinsics.c(r6, "valueParameterDescriptor.type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0128, code lost:
    
        return qd.AbstractC4660e.j(Ol.l.S(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0115, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(Gk.e.g(r0), Gk.e.g(r2)) == false) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static sk.k K(ak.InterfaceC1201t r6, dk.S r7) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Mj.a.K(ak.t, dk.S):sk.k");
    }

    public static void L(Lh.d dVar, MediaExtractor mediaExtractor) {
        try {
            int trackCount = mediaExtractor.getTrackCount();
            for (int i10 = 0; i10 < trackCount; i10++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i10);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("image/")) {
                    int integer = trackFormat.containsKey("rotation-degrees") ? trackFormat.getInteger("rotation-degrees") : 0;
                    int i11 = dVar.f9853g;
                    int i12 = dVar.f9852f;
                    if (integer != 90 && integer != 270) {
                        i12 = i11;
                        i11 = i12;
                    }
                    dVar.f9849c = i11;
                    dVar.f9847a = i12;
                    dVar.f9850d = integer;
                    return;
                }
            }
        } catch (Exception e10) {
            Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e10);
        }
    }

    public static long M(y yVar, int i10, int i11) {
        yVar.M(i10);
        if (yVar.a() < 5) {
            return -9223372036854775807L;
        }
        int m = yVar.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i11 || (m & 32) == 0 || yVar.z() < 7 || yVar.a() < 7 || (yVar.z() & 16) != 16) {
            return -9223372036854775807L;
        }
        yVar.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }

    public static final void N(ik.a aVar, b from, InterfaceC1160D scopeOwner, C5435f name) {
        Intrinsics.d(aVar, "<this>");
        Intrinsics.d(from, "from");
        Intrinsics.d(scopeOwner, "scopeOwner");
        Intrinsics.d(name, "name");
        ((AbstractC3003C) scopeOwner).f42759e.b();
        Intrinsics.c(name.b(), "name.asString()");
    }

    public static Intent O(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i10) {
        return (i10 & 4) != 0 ? context.registerReceiver(broadcastReceiver, intentFilter, F1.b.i(context), null) : context.registerReceiver(broadcastReceiver, intentFilter, null, null, 0);
    }

    public static final x0 P(InterfaceC3500o interfaceC3500o) {
        Object[] objArr = new Object[0];
        boolean d7 = ((C3507s) interfaceC3500o).d(0);
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        if (d7 || K5 == C3498n.f45850a) {
            K5 = new T(26);
            c3507s.g0(K5);
        }
        return (x0) AbstractC4628k.d(objArr, x0.f3024i, (Function0) K5, c3507s, 0);
    }

    public static int Q(double d7) {
        if (Double.isNaN(d7)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d7 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        return d7 < -2.147483648E9d ? LinearLayoutManager.INVALID_OFFSET : (int) Math.round(d7);
    }

    public static int R(float f6) {
        if (Float.isNaN(f6)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f6);
    }

    public static long S(double d7) {
        if (Double.isNaN(d7)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d7);
    }

    public static boolean T(String str) {
        String str2;
        float[] fArr = new float[30];
        for (int i10 = 0; i10 < 30; i10++) {
            fArr[i10] = 0.0f;
        }
        ConcurrentHashMap concurrentHashMap = e.f7752a;
        String[] c2 = e.c(c.f7741a, new float[][]{fArr}, new String[]{str});
        if (c2 == null || (str2 = c2[0]) == null) {
            str2 = "none";
        }
        return !Intrinsics.areEqual("none", str2);
    }

    public static final Q U(n nVar, BorderRadius borderRadius) {
        Intrinsics.d(nVar, "<this>");
        Intrinsics.d(borderRadius, "borderRadius");
        int i10 = AbstractC3290e.f44647a[nVar.ordinal()];
        if (i10 == 1) {
            return g.f11000a;
        }
        if (i10 == 2) {
            return g.b(borderRadius.getTopStart(), borderRadius.getTopEnd(), borderRadius.getBottomEnd(), borderRadius.getBottomStart());
        }
        if (i10 != 3) {
            return M.f243a;
        }
        return new O.c(new O.d(borderRadius.getTopStart()), new O.d(borderRadius.getTopEnd()), new O.d(borderRadius.getBottomEnd()), new O.d(borderRadius.getBottomStart()));
    }

    public static final int V(String str) {
        UInt W5 = W(16, str);
        if (W5 != null) {
            return W5.f50805a;
        }
        p.g1(str);
        throw null;
    }

    public static final UInt W(int i10, String str) {
        int i11;
        I.P(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char charAt = str.charAt(0);
        if (Intrinsics.e(charAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        } else {
            i11 = 0;
        }
        int m78constructorimpl = UInt.m78constructorimpl(i10);
        int i13 = 119304647;
        while (i11 < length) {
            int digit = Character.digit((int) str.charAt(i11), i10);
            if (digit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i12, i13) > 0) {
                if (i13 != 119304647) {
                    return null;
                }
                i13 = Integer.divideUnsigned(-1, m78constructorimpl);
                if (Integer.compareUnsigned(i12, i13) > 0) {
                    return null;
                }
            }
            int m78constructorimpl2 = UInt.m78constructorimpl(i12 * m78constructorimpl);
            int m78constructorimpl3 = UInt.m78constructorimpl(UInt.m78constructorimpl(digit) + m78constructorimpl2);
            if (Integer.compareUnsigned(m78constructorimpl3, m78constructorimpl2) < 0) {
                return null;
            }
            i11++;
            i12 = m78constructorimpl3;
        }
        return new UInt(i12);
    }

    public static final kotlin.p X(String str) {
        Intrinsics.d(str, "<this>");
        I.P(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i10 = 0;
        char charAt = str.charAt(0);
        if (Intrinsics.e(charAt, 48) < 0) {
            i10 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        }
        long j10 = 10;
        long j11 = 0;
        long j12 = 512409557603043100L;
        while (i10 < length) {
            if (Character.digit((int) str.charAt(i10), 10) < 0) {
                return null;
            }
            if (Long.compareUnsigned(j11, j12) > 0) {
                if (j12 != 512409557603043100L) {
                    return null;
                }
                j12 = Long.divideUnsigned(-1L, j10);
                if (Long.compareUnsigned(j11, j12) > 0) {
                    return null;
                }
            }
            long j13 = j11 * j10;
            long m78constructorimpl = (UInt.m78constructorimpl(r11) & 4294967295L) + j13;
            if (Long.compareUnsigned(m78constructorimpl, j13) < 0) {
                return null;
            }
            i10++;
            j11 = m78constructorimpl;
        }
        return new kotlin.p(j11);
    }

    public static InterfaceC4837r Y(InterfaceC4837r interfaceC4837r, x0 x0Var) {
        return androidx.compose.foundation.a.j(interfaceC4837r, x0Var, EnumC0338i0.f4684a, true, null, x0Var.f3027c, true, null).d(new ScrollingLayoutElement(x0Var));
    }

    public static G2 Z(Object obj) {
        if (obj == null) {
            return G2.f29675o0;
        }
        if (obj instanceof String) {
            return new J2((String) obj);
        }
        if (obj instanceof Double) {
            return new C2305t1((Double) obj);
        }
        if (obj instanceof Long) {
            return new C2305t1(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C2305t1(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new com.google.android.gms.internal.measurement.I0((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C2284r0 c2284r0 = new C2284r0();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c2284r0.E(c2284r0.B(), Z(it.next()));
            }
            return c2284r0;
        }
        D2 d22 = new D2();
        Map map = (Map) obj;
        for (Object obj2 : map.keySet()) {
            G2 Z10 = Z(map.get(obj2));
            if (obj2 != null) {
                if (!(obj2 instanceof String)) {
                    obj2 = obj2.toString();
                }
                d22.s((String) obj2, Z10);
            }
        }
        return d22;
    }

    public static final void a(final Country country, final boolean z5, final boolean z6, final Function0 onClick, final C1138d emojiStyle, C1138d c1138d, final C1138d dialingCodeStyle, final boolean z10, long j10, long j11, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        int i12;
        boolean z11;
        final C1138d countryNameStyle = c1138d;
        final long j12 = j10;
        final long j13 = j11;
        Intrinsics.d(country, "country");
        Intrinsics.d(onClick, "onClick");
        Intrinsics.d(emojiStyle, "emojiStyle");
        Intrinsics.d(countryNameStyle, "countryNameStyle");
        Intrinsics.d(dialingCodeStyle, "dialingCodeStyle");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1123754060);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.d(country.ordinal()) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.g(z5) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.g(z6) ? 256 : 128;
        }
        int i13 = i11;
        if ((i10 & 3072) == 0) {
            i12 = i13 | (c3507s.h(onClick) ? 2048 : 1024);
        } else {
            i12 = i13;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c3507s.f(emojiStyle) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i12 |= c3507s.f(countryNameStyle) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c3507s.f(dialingCodeStyle) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= c3507s.g(z10) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i12 |= c3507s.e(j12) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i12 |= c3507s.e(j13) ? 536870912 : 268435456;
        }
        if (c3507s.N(i12 & 1, (306783379 & i12) != 306783378)) {
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = androidx.compose.runtime.d.j(country.emoji());
                c3507s.g0(K5);
            }
            InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = androidx.compose.runtime.d.j(Utils.INSTANCE.dialingCode(country, z10));
                c3507s.g0(K9);
            }
            InterfaceC3475b0 interfaceC3475b02 = (InterfaceC3475b0) K9;
            Object K10 = c3507s.K();
            if (K10 == w6) {
                K10 = androidx.compose.runtime.d.j(country.displayName());
                c3507s.g0(K10);
            }
            InterfaceC3475b0 interfaceC3475b03 = (InterfaceC3475b0) K10;
            boolean z12 = (i12 & 7168) == 2048;
            Object K11 = c3507s.K();
            if (z12 || K11 == w6) {
                K11 = new b0(4, onClick);
                c3507s.g0(K11);
            }
            C4834o c4834o = C4834o.f54997a;
            int i14 = i12;
            InterfaceC4837r e10 = androidx.compose.foundation.a.e(c4834o, null, null, (Function0) K11, 15);
            Object K12 = c3507s.K();
            if (K12 == w6) {
                K12 = new Mi.c(24);
                c3507s.g0(K12);
            }
            InterfaceC4837r a2 = AbstractC1115o.a(e10, false, (Function1) K12);
            String lowerCase = ((String) interfaceC3475b03.getValue()).toLowerCase(Locale.ROOT);
            Intrinsics.c(lowerCase, "toLowerCase(...)");
            InterfaceC4837r d7 = androidx.compose.ui.platform.a.a(a2, lowerCase).d(androidx.compose.foundation.layout.c.f20740a);
            Q0.M d8 = AbstractC0471n.d(C4822c.f54971a, false);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, d7);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i c0872i = C0876k.f14849f;
            C3474b.q(c3507s, d8, c0872i);
            C0872i c0872i2 = C0876k.f14848e;
            C3474b.q(c3507s, l10, c0872i2);
            C0872i c0872i3 = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i3);
            }
            C0872i c0872i4 = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i4);
            InterfaceC4837r e11 = androidx.compose.foundation.layout.b.e(c4834o, 16);
            i0 a10 = g0.a(AbstractC0467j.g(12), C4822c.f54981k, c3507s, 54);
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, e11);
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
            int i15 = 6;
            Ol.d.c(emojiStyle, new Y9.d(interfaceC3475b0, i15), c3507s, (i14 >> 12) & 14);
            if (z6) {
                c3507s.W(-2020995958);
                Ol.d.c(dialingCodeStyle, new Y9.d(interfaceC3475b02, i15), c3507s, (i14 >> 18) & 14);
                z11 = false;
            } else {
                z11 = false;
                c3507s.W(-2023516072);
            }
            c3507s.p(z11);
            Y9.d dVar = new Y9.d(interfaceC3475b03, i15);
            countryNameStyle = c1138d;
            InterfaceC4837r interfaceC4837r = countryNameStyle.f19884a;
            if (1.0f <= 0.0d) {
                J.a.a("invalid weight; must be greater than zero");
            }
            Ol.d.c(C1138d.a(countryNameStyle, interfaceC4837r.d(new LayoutWeightElement(1.0f, true)), null, 126), dVar, c3507s, 0);
            j12 = j10;
            j13 = j11;
            AbstractC3100d1.a(z5, null, null, false, AbstractC3106f1.h(j12, j13, c3507s), c3507s, ((i14 >> 3) & 14) | 48, 44);
            c3507s.p(true);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: T9.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    Mj.a.a(Country.this, z5, z6, onClick, emojiStyle, countryNameStyle, dialingCodeStyle, z10, j12, j13, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static G2 a0(C2130b5 c2130b5) {
        if (c2130b5 == null) {
            return G2.f29674n0;
        }
        int A9 = c2130b5.A() - 1;
        if (A9 == 1) {
            return c2130b5.u() ? new J2(c2130b5.v()) : G2.f29681u0;
        }
        if (A9 == 2) {
            return c2130b5.y() ? new C2305t1(Double.valueOf(c2130b5.z())) : new C2305t1(null);
        }
        if (A9 == 3) {
            return c2130b5.w() ? new com.google.android.gms.internal.measurement.I0(Boolean.valueOf(c2130b5.x())) : new com.google.android.gms.internal.measurement.I0(null);
        }
        if (A9 != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List s6 = c2130b5.s();
        ArrayList arrayList = new ArrayList();
        Iterator it = s6.iterator();
        while (it.hasNext()) {
            arrayList.add(a0((C2130b5) it.next()));
        }
        return new H2(c2130b5.t(), arrayList);
    }

    public static final void b(final String paymentComponentName, final String str, final boolean z5, final boolean z6, final Function0 onSelectPaymentComponent, C4557b c4557b, final int i10, final p8.c style, final String str2, InterfaceC3500o interfaceC3500o, final int i11) {
        C4557b c4557b2;
        Intrinsics.d(paymentComponentName, "paymentComponentName");
        Intrinsics.d(onSelectPaymentComponent, "onSelectPaymentComponent");
        Intrinsics.d(style, "style");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1501532011);
        int i12 = (c3507s.f(str2) ? 67108864 : 33554432) | i11 | (c3507s.f(paymentComponentName) ? 4 : 2) | (c3507s.f(str) ? 32 : 16) | (c3507s.g(z5) ? 256 : 128) | (c3507s.g(z6) ? 2048 : 1024) | (c3507s.h(onSelectPaymentComponent) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | (c3507s.d(i10) ? 1048576 : 524288) | (c3507s.f(style) ? 8388608 : 4194304);
        if (c3507s.N(i12 & 1, (38347923 & i12) != 38347922)) {
            C0475s a2 = r.a(AbstractC0467j.f6827c, C4822c.m, c3507s, 0);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, C4834o.f54997a);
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
            int i13 = i12 >> 3;
            l.g(paymentComponentName, str, z5, z6, onSelectPaymentComponent, i10, style, str2, c3507s, (65534 & i12) | (458752 & i13) | (3670016 & i13) | (i13 & 29360128));
            c4557b2 = c4557b;
            androidx.compose.animation.b.d(z6, null, AbstractC2879c.f41875a, AbstractC2879c.f41876b, null, h.d(-2058370467, new C0358t(13, c4557b2), c3507s), c3507s, ((i12 >> 6) & 112) | 1572870, 18);
            c3507s.p(true);
        } else {
            c4557b2 = c4557b;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            final C4557b c4557b3 = c4557b2;
            r5.f45846d = new Function2(paymentComponentName, str, z5, z6, onSelectPaymentComponent, c4557b3, i10, style, str2, i11) { // from class: o8.a

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f53433a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f53434b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f53435c;

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f53436d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f53437e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ C4557b f53438f;

                /* renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f53439g;

                /* renamed from: h, reason: collision with root package name */
                public final /* synthetic */ p8.c f53440h;

                /* renamed from: i, reason: collision with root package name */
                public final /* synthetic */ String f53441i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int t9 = C3474b.t(196609);
                    Mj.a.b(this.f53433a, this.f53434b, this.f53435c, this.f53436d, this.f53437e, this.f53438f, this.f53439g, this.f53440h, this.f53441i, (InterfaceC3500o) obj, t9);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void c(InterfaceC4837r interfaceC4837r, F0.a aVar, Z9.c cVar, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-68087275);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(aVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.f(cVar) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            String d02 = l.d0(c3507s, R.string.cko_content_description_image);
            Long l10 = cVar.f19185b;
            K0.c.c(aVar, d02, interfaceC4837r, null, null, BitmapDescriptorFactory.HUE_RED, l10 != null ? new C0070n(M.d(l10.longValue()), 5) : null, c3507s, ((i11 >> 3) & 14) | ((i11 << 6) & 896), 56);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(interfaceC4837r, aVar, cVar, i10, 11);
        }
    }

    public static final void d(C0983m c0983m, InterfaceC4620c interfaceC4620c, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1579360880);
        if ((((c3507s.h(c0983m) ? 4 : 2) | i10 | (c3507s.h(interfaceC4620c) ? 32 : 16)) & 147) == 146 && c3507s.z()) {
            c3507s.Q();
        } else {
            C3474b.b(new C4529e[]{AbstractC4902a.f55379a.a(c0983m), AbstractC4691e.f54517a.a(c0983m), AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner().a(c0983m)}, h.d(-52928304, new Ck.b(6, interfaceC4620c, c4557b), c3507s), c3507s, 56);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new P(c0983m, interfaceC4620c, c4557b, i10, 2);
        }
    }

    public static final void e(final InterfaceC4837r modifier, final DiComponent di2, final Function2 function2, final Function2 function22, final o oVar, final Function2 function23, final Function0 function0, final Function0 function02, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        C3507s c3507s;
        f fVar;
        C3507s c3507s2;
        final L l10;
        Intrinsics.d(modifier, "modifier");
        Intrinsics.d(di2, "di");
        C3507s c3507s3 = (C3507s) interfaceC3500o;
        c3507s3.X(1859759450);
        if ((i10 & 6) == 0) {
            i11 = (c3507s3.f(modifier) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s3.f(di2) : c3507s3.h(di2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s3.h(function2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s3.h(function22) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s3.h(oVar) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s3.h(function23) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c3507s3.h(function0) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c3507s3.h(function02) ? 8388608 : 4194304;
        }
        if (c3507s3.N(i11 & 1, (i11 & 4793491) != 4793490)) {
            L K5 = Ol.d.K(new Y[0], c3507s3);
            InterfaceC3475b0 b7 = AbstractC4687a.b(di2.isAccountAvailableRepository().getFlow(), c3507s3);
            PrimitiveSharedFlowRepository<f> screenEventNavigationRepository = di2.screenEventNavigationRepository();
            int i12 = i11 & 112;
            boolean z5 = i12 == 32 || ((i11 & 64) != 0 && c3507s3.f(di2));
            Object K9 = c3507s3.K();
            W w6 = C3498n.f45850a;
            if (z5 || K9 == w6) {
                F9.c config = di2.config();
                K9 = Boolean.valueOf(config != null ? config.f5008e : true);
                c3507s3.g0(K9);
            }
            final boolean booleanValue = ((Boolean) K9).booleanValue();
            f fVar2 = ((Boolean) b7.getValue()).booleanValue() ? com.checkout.components.rememberme.model.b.INSTANCE : com.checkout.components.rememberme.model.a.INSTANCE;
            Object K10 = c3507s3.K();
            if (K10 == w6) {
                K10 = new P9.l(fVar2, K5, di2.screenRepository());
                c3507s3.g0(K10);
            }
            final P9.l lVar = (P9.l) K10;
            Unit unit = Unit.INSTANCE;
            boolean h6 = c3507s3.h(screenEventNavigationRepository) | c3507s3.h(lVar);
            Object K11 = c3507s3.K();
            if (h6 || K11 == w6) {
                fVar = fVar2;
                K11 = new V(screenEventNavigationRepository, lVar, null, 28);
                c3507s3.g0(K11);
            } else {
                fVar = fVar2;
            }
            C3474b.f(c3507s3, unit, (Function2) K11);
            String valueOf = String.valueOf(di2.hashCode());
            boolean h10 = (i12 == 32 || ((i11 & 64) != 0 && c3507s3.h(di2))) | c3507s3.h(screenEventNavigationRepository);
            Object K12 = c3507s3.K();
            if (h10 || K12 == w6) {
                K12 = new B.M(16, di2, screenEventNavigationRepository);
                c3507s3.g0(K12);
            }
            Function1 function1 = (Function1) K12;
            n0 a2 = AbstractC4902a.a(c3507s3);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            x xVar = w.f50902a;
            InterfaceC0848d b8 = xVar.b(i.class);
            ai.n nVar = new ai.n(4);
            nVar.a(xVar.b(i.class), function1);
            final i iVar = (i) AbstractC4629a.i(b8, a2, valueOf, nVar.b(), a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s3);
            final InterfaceC3475b0 b10 = AbstractC4687a.b(di2.walletRepository().getFlow(), c3507s3);
            boolean z6 = i12 == 32 || ((i11 & 64) != 0 && c3507s3.f(di2));
            Object K13 = c3507s3.K();
            if (z6 || K13 == w6) {
                K13 = di2.isRTL() ? t.f54260b : t.f54259a;
                c3507s3.g0(K13);
            }
            final t tVar = (t) K13;
            boolean h11 = (i12 == 32 || ((i11 & 64) != 0 && c3507s3.h(di2))) | c3507s3.h(K5) | c3507s3.g(booleanValue) | c3507s3.d(tVar.ordinal()) | c3507s3.h(iVar) | ((i11 & 14) == 4) | ((i11 & 896) == 256) | c3507s3.f(b10) | c3507s3.h(lVar) | ((i11 & 7168) == 2048) | c3507s3.h(oVar) | c3507s3.h(function23) | ((3670016 & i11) == 1048576) | ((i11 & 29360128) == 8388608);
            Object K14 = c3507s3.K();
            if (h11 || K14 == w6) {
                c3507s2 = c3507s3;
                l10 = K5;
                Function1 function12 = new Function1() { // from class: I9.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        V3.I NavHost = (V3.I) obj;
                        Intrinsics.d(NavHost, "$this$NavHost");
                        ArrayList arrayList = NavHost.f16597j;
                        final L l11 = L.this;
                        final boolean z10 = booleanValue;
                        final t tVar2 = tVar;
                        final InterfaceC4837r interfaceC4837r = modifier;
                        final DiComponent diComponent = di2;
                        C4557b c4557b = new C4557b(true, 1724650843, new d(l11, z10, tVar2, interfaceC4837r, diComponent, iVar));
                        List emptyList = CollectionsKt.emptyList();
                        Z z11 = NavHost.f16594g;
                        z11.getClass();
                        W3.j jVar = new W3.j((W3.i) z11.b(com.bumptech.glide.d.A(W3.i.class)), w.f50902a.b(com.checkout.components.rememberme.model.b.class), c4557b);
                        Iterator it = emptyList.iterator();
                        while (it.hasNext()) {
                            jVar.b((A) it.next());
                        }
                        arrayList.add(jVar.a());
                        final Function2 function24 = function2;
                        final O0 o02 = b10;
                        final P9.l lVar2 = lVar;
                        C4557b c4557b2 = new C4557b(true, -1005319534, new Kj.o() { // from class: I9.e
                            @Override // Kj.o
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                InterfaceC0049s composable = (InterfaceC0049s) obj2;
                                C0983m it2 = (C0983m) obj3;
                                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj4;
                                ((Integer) obj5).getClass();
                                Intrinsics.d(composable, "$this$composable");
                                Intrinsics.d(it2, "it");
                                InterfaceC4837r d7 = androidx.compose.animation.c.a(InterfaceC4837r.this, null, 3).d(androidx.compose.foundation.layout.c.f20741b);
                                C0475s a10 = I.r.a(AbstractC0467j.g(16), C4822c.n, interfaceC3500o2, 54);
                                C3507s c3507s4 = (C3507s) interfaceC3500o2;
                                int hashCode = Long.hashCode(c3507s4.f45926T);
                                InterfaceC3489i0 l12 = c3507s4.l();
                                InterfaceC4837r c2 = AbstractC4820a.c(interfaceC3500o2, d7);
                                C0876k c0876k = InterfaceC0877l.f14859d0;
                                c0876k.getClass();
                                C0874j c0874j = C0876k.f14845b;
                                c3507s4.Z();
                                if (c3507s4.f45925S) {
                                    c3507s4.k(c0874j);
                                } else {
                                    c3507s4.j0();
                                }
                                C0872i d8 = q1.q.d(c0876k, interfaceC3500o2, a10, interfaceC3500o2, l12);
                                if (c3507s4.f45925S || !Intrinsics.areEqual(c3507s4.K(), Integer.valueOf(hashCode))) {
                                    s.b(hashCode, interfaceC3500o2, hashCode, d8);
                                }
                                C3474b.q(interfaceC3500o2, c2, C0876k.f14847d);
                                function24.invoke(interfaceC3500o2, 0);
                                if (o02.getValue() != null) {
                                    c3507s4.W(-149140348);
                                    AbstractC2093y.d(tVar2, p0.h.d(-824996858, new Aj.b(6, diComponent, lVar2), interfaceC3500o2), interfaceC3500o2, 48);
                                } else {
                                    c3507s4.W(-155634662);
                                }
                                c3507s4.p(false);
                                c3507s4.p(true);
                                return Unit.INSTANCE;
                            }
                        });
                        List emptyList2 = CollectionsKt.emptyList();
                        W3.j jVar2 = new W3.j((W3.i) z11.b(com.bumptech.glide.d.A(W3.i.class)), w.f50902a.b(com.checkout.components.rememberme.model.a.class), c4557b2);
                        Iterator it2 = emptyList2.iterator();
                        while (it2.hasNext()) {
                            jVar2.b((A) it2.next());
                        }
                        arrayList.add(jVar2.a());
                        final Function2 function25 = function22;
                        final Kj.o oVar2 = oVar;
                        final Function2 function26 = function23;
                        final Function0 function03 = function0;
                        final Function0 function04 = function02;
                        C4557b c4557b3 = new C4557b(true, 1347538707, new Kj.o() { // from class: I9.f
                            @Override // Kj.o
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                InterfaceC0049s composable = (InterfaceC0049s) obj2;
                                C0983m unused$var$ = (C0983m) obj3;
                                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj4;
                                ((Integer) obj5).getClass();
                                Intrinsics.d(composable, "$this$composable");
                                Intrinsics.d(unused$var$, "$unused$var$");
                                AbstractC2093y.d(t.this, p0.h.d(-858974794, new h(interfaceC4837r, diComponent, lVar2, function25, oVar2, function26, function03, function04), interfaceC3500o2), interfaceC3500o2, 48);
                                return Unit.INSTANCE;
                            }
                        });
                        List emptyList3 = CollectionsKt.emptyList();
                        W3.j jVar3 = new W3.j((W3.i) z11.b(com.bumptech.glide.d.A(W3.i.class)), w.f50902a.b(com.checkout.components.rememberme.model.d.class), c4557b3);
                        Iterator it3 = emptyList3.iterator();
                        while (it3.hasNext()) {
                            jVar3.b((A) it3.next());
                        }
                        arrayList.add(jVar3.a());
                        C4557b c4557b4 = new C4557b(true, -96674114, new C0358t(3, l11));
                        List emptyList4 = CollectionsKt.emptyList();
                        W3.p pVar = new W3.p((W3.o) z11.b(com.bumptech.glide.d.A(W3.o.class)), w.f50902a.b(RememberMeScreen$WebViewDialog.class), new u1.o(), c4557b4);
                        Iterator it4 = emptyList4.iterator();
                        while (it4.hasNext()) {
                            pVar.b((A) it4.next());
                        }
                        arrayList.add(pVar.a());
                        C4557b c4557b5 = new C4557b(true, 1048053557, new Kj.n() { // from class: I9.g
                            @Override // Kj.n
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                C0983m it5 = (C0983m) obj2;
                                ((Integer) obj4).intValue();
                                Intrinsics.d(it5, "it");
                                J.a(L.this, z10, diComponent, tVar2, (InterfaceC3500o) obj3, 0);
                                return Unit.INSTANCE;
                            }
                        });
                        List emptyList5 = CollectionsKt.emptyList();
                        W3.p pVar2 = new W3.p((W3.o) z11.b(com.bumptech.glide.d.A(W3.o.class)), w.f50902a.b(com.checkout.components.rememberme.model.c.class), new u1.o(), c4557b5);
                        Iterator it5 = emptyList5.iterator();
                        while (it5.hasNext()) {
                            pVar2.b((A) it5.next());
                        }
                        arrayList.add(pVar2.a());
                        return Unit.INSTANCE;
                    }
                };
                c3507s2.g0(function12);
                K14 = function12;
            } else {
                c3507s2 = c3507s3;
                l10 = K5;
            }
            C3507s c3507s4 = c3507s2;
            l.d(l10, fVar, null, null, null, null, null, null, null, (Function1) K14, c3507s4, 0);
            c3507s = c3507s4;
        } else {
            c3507s = c3507s3;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: I9.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    Mj.a.e(InterfaceC4837r.this, di2, function2, function22, oVar, function23, function0, function02, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void f(Z9.c cVar, String str, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        String str2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-277095315);
        int i12 = i10 | (c3507s.f(cVar) ? 4 : 2);
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c3507s.f(str) ? 32 : 16;
        }
        if (c3507s.N(i12 & 1, (i12 & 19) != 18)) {
            Unit unit = null;
            String str3 = i13 != 0 ? null : str;
            Integer num = cVar != null ? cVar.f19184a : null;
            if (num == null) {
                c3507s.W(-19201120);
                c3507s.p(false);
            } else {
                c3507s.W(-19201119);
                F0.a G5 = Ol.d.G(num.intValue(), c3507s, 0);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.f50892a = androidx.compose.foundation.layout.c.o(cVar.f19191h, null, 3);
                Float f6 = cVar.f19189f;
                if (f6 != null) {
                    objectRef.f50892a = pj.c.c((InterfaceC4837r) objectRef.f50892a, f6.floatValue());
                }
                if (cVar.f19188e != null) {
                    objectRef.f50892a = androidx.compose.foundation.layout.b.h((InterfaceC4837r) objectRef.f50892a, r2.f17836c, r2.f17834a, r2.f17837d, r2.f17835b);
                }
                if (cVar.f19186c != null) {
                    objectRef.f50892a = androidx.compose.foundation.layout.c.b((InterfaceC4837r) objectRef.f50892a, r2.intValue());
                }
                if (cVar.f19187d != null) {
                    objectRef.f50892a = androidx.compose.foundation.layout.c.k((InterfaceC4837r) objectRef.f50892a, r2.intValue());
                }
                Function0 function0 = cVar.f19190g;
                if (function0 == null) {
                    c3507s.W(-1008204227);
                    c3507s.p(false);
                } else {
                    c3507s.W(-1008204226);
                    AbstractC3106f1.d(function0, K0.c.K(C4834o.f54997a, str3), false, null, h.d(553264102, new D9.i(objectRef, G5, cVar, 13), c3507s), c3507s, 196608, 28);
                    c3507s.p(false);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    c3507s.W(-1008011995);
                    c((InterfaceC4837r) objectRef.f50892a, G5, cVar, c3507s, (i12 << 6) & 896);
                    c3507s.p(false);
                } else {
                    c3507s.W(1075855569);
                    c3507s.p(false);
                }
                c3507s.p(false);
            }
            str2 = str3;
        } else {
            c3507s.Q();
            str2 = str;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new k(cVar, str2, i10, i11, 2);
        }
    }

    public static String g(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String o3;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            length = objArr.length;
            if (i11 >= length) {
                break;
            }
            Object obj = objArr[i11];
            if (obj == null) {
                o3 = "null";
            } else {
                try {
                    o3 = obj.toString();
                } catch (Exception e10) {
                    String i12 = j0.f.i(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(i12), (Throwable) e10);
                    o3 = B.o("<", i12, " threw ", e10.getClass().getName(), ">");
                }
            }
            objArr[i11] = o3;
            i11++;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + (length * 16));
        int i13 = 0;
        while (true) {
            length2 = objArr.length;
            if (i10 >= length2 || (indexOf = str.indexOf("%s", i13)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i13, indexOf);
            sb2.append(objArr[i10]);
            i10++;
            i13 = indexOf + 2;
        }
        sb2.append((CharSequence) str, i13, str.length());
        if (i10 < length2) {
            sb2.append(" [");
            sb2.append(objArr[i10]);
            for (int i14 = i10 + 1; i14 < objArr.length; i14++) {
                sb2.append(", ");
                sb2.append(objArr[i14]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static final void h(W9.p pVar, f fVar, P9.l lVar, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(450015654);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(fVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(lVar) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            C1138d c1138d = pVar.f17848a;
            InterfaceC4837r interfaceC4837r = c1138d.f19884a;
            boolean h6 = c3507s.h(lVar) | ((i11 & 112) == 32);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new C0132e(7, lVar, fVar);
                c3507s.g0(K5);
            }
            Ol.d.c(C1138d.a(c1138d, androidx.compose.foundation.a.e(interfaceC4837r, null, null, (Function0) K5, 15), null, 126), pVar.f17849b, c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(pVar, fVar, lVar, i10, 4);
        }
    }

    public static final void i(InterfaceC4837r interfaceC4837r, DiComponent diComponent, Function0 navigator, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(96334413);
        if ((i10 & 48) == 0) {
            i11 = ((i10 & 64) == 0 ? c3507s.f(diComponent) : c3507s.h(diComponent) ? 32 : 16) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(navigator) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 145) != 144)) {
            j kmpRememberMeClickHandler = diComponent.kmpRememberMeClickHandler();
            kmpRememberMeClickHandler.getClass();
            Intrinsics.d(navigator, "navigator");
            kmpRememberMeClickHandler.f12414c = navigator;
            diComponent.kmpRememberMe().AuthenticationView(c3507s, CheckoutKMPRememberMe.$stable);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h((Object) interfaceC4837r, (Object) diComponent, navigator, i10, 3);
        }
    }

    public static final void j(InterfaceC4620c interfaceC4620c, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1211832233);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(interfaceC4620c) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(c4557b) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c3507s.z()) {
            c3507s.Q();
        } else {
            c3507s.R(null, 1729797275, null, 0);
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            f0 i12 = AbstractC4629a.i(w.f50902a.b(C1035a.class), a2, null, null, a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            c3507s.p(false);
            C1035a c1035a = (C1035a) i12;
            c1035a.f17473z = new WeakReference(interfaceC4620c);
            interfaceC4620c.b(c1035a.f17472y, c4557b, c3507s, ((i11 << 6) & 896) | (i11 & 112));
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new q(interfaceC4620c, c4557b, i10, 0);
        }
    }

    public static final C1093v k(R6.p pVar, InterfaceC1080i interfaceC1080i) {
        EnumC1081j t9 = pVar.t();
        Ac.h hVar = (Ac.h) pVar.f13782d;
        boolean z5 = t9 == EnumC1081j.f19552a;
        return new C1093v(p(hVar, z5, true, interfaceC1080i), p(hVar, z5, false, interfaceC1080i), z5);
    }

    public static final String l(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.c(parameterTypes, "parameterTypes");
        sb2.append(ArraysKt.S(parameterTypes, "", "(", ")", C0949f.f16315j, 24));
        Class<?> returnType = method.getReturnType();
        Intrinsics.c(returnType, "returnType");
        sb2.append(AbstractC3410e.b(returnType));
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m(am.y r4, java.util.ArrayList r5, am.t r6, am.n r7, Cj.c r8) {
        /*
            boolean r0 = r8 instanceof am.C1209A
            if (r0 == 0) goto L13
            r0 = r8
            am.A r0 = (am.C1209A) r0
            int r1 = r0.f20108l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20108l = r1
            goto L18
        L13:
            am.A r0 = new am.A
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f20107k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f20108l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.util.ArrayList r5 = r0.f20106j
            kotlin.ResultKt.a(r8)
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.a(r8)
            r0.f20106j = r5
            r0.f20108l = r3
            java.lang.Object r8 = I(r4, r6, r7, r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            java.lang.String r8 = (java.lang.String) r8
            kotlin.text.Regex r4 = am.AbstractC1210B.f20109a
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r8, r4)
            java.lang.String r4 = "args"
            kotlin.jvm.internal.Intrinsics.d(r5, r4)
            kotlin.text.Regex r4 = am.AbstractC1210B.f20109a
            W7.p r6 = new W7.p
            r7 = 3
            r6.<init>(r7, r5)
            java.lang.String r4 = r4.e(r8, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Mj.a.m(am.y, java.util.ArrayList, am.t, am.n, Cj.c):java.lang.Object");
    }

    public static final ExtractedText n(i1.w wVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = wVar.f46637a.f41673b;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j10 = wVar.f46638b;
        extractedText.selectionStart = d1.L.f(j10);
        extractedText.selectionEnd = d1.L.e(j10);
        extractedText.flags = !StringsKt.x1(wVar.f46637a.f41673b, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final C1092u o(final R6.p pVar, final Ac.h hVar, C1092u c1092u) {
        int i10 = hVar.f747c;
        int i11 = hVar.f746b;
        boolean z5 = pVar.f13780b;
        final int i12 = z5 ? i11 : i10;
        d1.J j10 = (d1.J) hVar.f749e;
        int i13 = hVar.f748d;
        kotlin.j jVar = kotlin.j.f50884b;
        final Lazy a2 = LazyKt.a(jVar, new C(hVar, i12));
        final int i14 = z5 ? i10 : i11;
        Lazy a10 = LazyKt.a(jVar, new Function0() { // from class: a0.x
            /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.Lazy] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Ac.h hVar2 = Ac.h.this;
                d1.J j11 = (d1.J) hVar2.f749e;
                int intValue = ((Number) a2.getValue()).intValue();
                R6.p pVar2 = pVar;
                boolean z6 = pVar2.f13780b;
                boolean z10 = pVar2.t() == EnumC1081j.f19552a;
                int i15 = i12;
                long i16 = j11.i(i15);
                C2843n c2843n = j11.f41636b;
                int i17 = d1.L.f41646c;
                int i18 = (int) (i16 >> 32);
                int d7 = c2843n.d(i18);
                int i19 = c2843n.f41694f;
                if (d7 != intValue) {
                    i18 = intValue >= i19 ? j11.f(i19 - 1) : j11.f(intValue);
                }
                int i20 = (int) (i16 & 4294967295L);
                if (c2843n.d(i20) != intValue) {
                    i20 = intValue >= i19 ? c2843n.c(i19 - 1, false) : c2843n.c(intValue, false);
                }
                int i21 = i14;
                if (i18 == i21) {
                    return hVar2.d(i20);
                }
                if (i20 == i21) {
                    return hVar2.d(i18);
                }
                if (!(z6 ^ z10) ? i15 >= i18 : i15 > i20) {
                    i18 = i20;
                }
                return hVar2.d(i18);
            }
        });
        if (1 != c1092u.f19588c) {
            return (C1092u) a10.getValue();
        }
        if (i12 == i13) {
            return c1092u;
        }
        if (((Number) a2.getValue()).intValue() != j10.f41636b.d(i13)) {
            return (C1092u) a10.getValue();
        }
        int i15 = c1092u.f19587b;
        long i16 = j10.i(i15);
        if (i13 != -1) {
            if (i12 != i13) {
                if (!(((i11 < i10 ? EnumC1081j.f19553b : i11 > i10 ? EnumC1081j.f19552a : EnumC1081j.f19554c) == EnumC1081j.f19552a) ^ z5)) {
                }
            }
            return hVar.d(i12);
        }
        int i17 = d1.L.f41646c;
        return (i15 == ((int) (i16 >> 32)) || i15 == ((int) (4294967295L & i16))) ? (C1092u) a10.getValue() : hVar.d(i12);
    }

    public static final C1092u p(Ac.h hVar, boolean z5, boolean z6, InterfaceC1080i interfaceC1080i) {
        long j10;
        long a2 = interfaceC1080i.a(hVar, z6 ? hVar.f746b : hVar.f747c);
        if (z5 ^ z6) {
            int i10 = d1.L.f41646c;
            j10 = a2 >> 32;
        } else {
            int i11 = d1.L.f41646c;
            j10 = 4294967295L & a2;
        }
        return hVar.d((int) j10);
    }

    public static m q(N n) {
        return Vb.c.B(new Va.j(11, n));
    }

    public static final C1092u r(C1092u c1092u, Ac.h hVar, int i10) {
        return new C1092u(((d1.J) hVar.f749e).a(i10), i10, c1092u.f19588c);
    }

    public static void s(Bundle source) {
        Intrinsics.d(source, "source");
    }

    public static final boolean t(Bundle bundle, String key) {
        Intrinsics.d(key, "key");
        return bundle.containsKey(key);
    }

    public static io.sentry.protocol.profiling.a u(W0 w02) {
        Iterator it;
        ArrayList arrayList = (ArrayList) w02.f1085c;
        io.sentry.protocol.profiling.a aVar = new io.sentry.protocol.profiling.a();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        HashMap hashMap2 = new HashMap();
        Iterator it2 = arrayList.iterator();
        while (true) {
            int i10 = 0;
            if (!it2.hasNext()) {
                break;
            }
            StackTraceElement[] stackTraceElementArr = ((io.sentry.android.core.anr.f) it2.next()).f48322a;
            ArrayList arrayList4 = new ArrayList();
            int length = stackTraceElementArr.length;
            while (i10 < length) {
                StackTraceElement stackTraceElement = stackTraceElementArr[i10];
                String str = stackTraceElement.getClassName() + "#" + stackTraceElement.getMethodName() + "#" + stackTraceElement.getFileName() + "#" + stackTraceElement.getLineNumber();
                Integer num = (Integer) hashMap.get(str);
                if (num == null) {
                    num = Integer.valueOf(arrayList2.size());
                    io.sentry.protocol.r rVar = new io.sentry.protocol.r();
                    it = it2;
                    rVar.f49421d = stackTraceElement.getFileName();
                    rVar.f49422e = stackTraceElement.getMethodName();
                    rVar.f49423f = stackTraceElement.getClassName();
                    rVar.f49424g = stackTraceElement.getLineNumber() > 0 ? Integer.valueOf(stackTraceElement.getLineNumber()) : null;
                    if (stackTraceElement.isNativeMethod()) {
                        rVar.m = Boolean.TRUE;
                    }
                    arrayList2.add(rVar);
                    hashMap.put(str, num);
                } else {
                    it = it2;
                }
                arrayList4.add(num);
                i10++;
                it2 = it;
            }
            Iterator it3 = it2;
            StringBuilder sb2 = new StringBuilder();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                Integer num2 = (Integer) it4.next();
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(num2);
            }
            String sb3 = sb2.toString();
            Integer num3 = (Integer) hashMap2.get(sb3);
            if (num3 == null) {
                num3 = Integer.valueOf(arrayList3.size());
                arrayList3.add(new ArrayList(arrayList4));
                hashMap2.put(sb3, num3);
            }
            io.sentry.protocol.profiling.b bVar = new io.sentry.protocol.profiling.b();
            bVar.f49399a = r6.f48323b / 1000.0d;
            bVar.f49400b = num3.intValue();
            bVar.f49401c = "0";
            aVar.f49394a.add(bVar);
            it2 = it3;
        }
        if (aVar.f49394a.size() == 1) {
            io.sentry.protocol.profiling.b bVar2 = (io.sentry.protocol.profiling.b) aVar.f49394a.get(0);
            io.sentry.protocol.profiling.b bVar3 = new io.sentry.protocol.profiling.b();
            bVar3.f49399a = bVar2.f49399a;
            bVar3.f49400b = bVar2.f49400b;
            bVar3.f49401c = bVar2.f49401c;
            bVar3.f49402d = io.sentry.util.a.m(bVar2.f49402d);
            bVar3.f49399a = bVar2.f49399a + 0.033d;
            aVar.f49394a.add(bVar3);
        }
        aVar.f49396c = arrayList2;
        aVar.f49395b = arrayList3;
        io.sentry.protocol.profiling.c cVar = new io.sentry.protocol.profiling.c();
        cVar.f49403a = "main";
        cVar.f49404b = 5;
        aVar.f49397d = Collections.singletonMap("0", cVar);
        return aVar;
    }

    public static Jk.o v(String message, Collection types) {
        int collectionSizeOrDefault;
        Intrinsics.d(message, "message");
        Intrinsics.d(types, "types");
        Collection collection = types;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC0744z) it.next()).n0());
        }
        Zk.l y6 = AbstractC2205j0.y(arrayList);
        int i10 = y6.f19406a;
        Jk.o aVar = i10 != 0 ? i10 != 1 ? new Jk.a(message, (Jk.o[]) y6.toArray(new Jk.o[0])) : (Jk.o) y6.get(0) : Jk.n.f8587b;
        return y6.f19406a <= 1 ? aVar : new Jk.k(aVar);
    }

    public static N1.d w(Handler handler) {
        return new N1.d(1, handler);
    }

    public static boolean x(InterfaceC1183b superDescriptor, InterfaceC1183b subDescriptor) {
        Intrinsics.d(superDescriptor, "superDescriptor");
        Intrinsics.d(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof lk.e) || !(superDescriptor instanceof InterfaceC1201t)) {
            return false;
        }
        lk.e eVar = (lk.e) subDescriptor;
        eVar.o0().size();
        InterfaceC1201t interfaceC1201t = (InterfaceC1201t) superDescriptor;
        interfaceC1201t.o0().size();
        List o02 = eVar.c3().o0();
        Intrinsics.c(o02, "subDescriptor.original.valueParameters");
        List o03 = interfaceC1201t.c3().o0();
        Intrinsics.c(o03, "superDescriptor.original.valueParameters");
        Iterator it = CollectionsKt.O0(o02, o03).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            S subParameter = (S) pair.f50799a;
            S superParameter = (S) pair.f50800b;
            Intrinsics.c(subParameter, "subParameter");
            boolean z5 = K((InterfaceC1201t) subDescriptor, subParameter) instanceof C4814j;
            Intrinsics.c(superParameter, "superParameter");
            if (z5 != (K(interfaceC1201t, superParameter) instanceof C4814j)) {
                return true;
            }
        }
        return false;
    }

    public static int y(int i10, int i11, byte[] bArr) {
        while (i10 < i11 && bArr[i10] != 71) {
            i10++;
        }
        return i10;
    }

    public static C1615b0 z(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Boolean");
        return new C1615b0(((Boolean) obj).booleanValue());
    }
}
