package a;

import A.AbstractC0032a;
import A0.C0076u;
import A0.E;
import A0.K;
import A0.M;
import A0.O;
import A0.U;
import B5.A;
import C2.C0216i;
import C2.P;
import D.I;
import F4.h;
import I.AbstractC0467j;
import I.C0475s;
import I.g0;
import I.i0;
import R1.W;
import Rj.InterfaceC0851g;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import Sh.n;
import T0.AbstractC0931u0;
import V3.C0978h;
import W9.p;
import Yg.b;
import Z9.g;
import aa.C1137c;
import aa.C1138d;
import ak.InterfaceC1187f;
import al.m;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.foundation.layout.FillElement;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.n0;
import bk.InterfaceC1536h;
import c9.c;
import ci.C1629i0;
import ci.C1658z;
import ci.r;
import cm.C1669b;
import cm.C1670c;
import com.checkout.components.interfaces.insight.Constants;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.checkout.components.rememberme.di.DiComponent;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d9.C2876h;
import dm.C3074a;
import ei.q;
import fj.C3316a;
import gf.EnumC3373a;
import gf.d;
import gl.j0;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h9.C3558b;
import h9.C3559c;
import io.sentry.android.replay.ReplayLifecycleState;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import k5.e;
import k5.f;
import kf.C4039b;
import kk.C4053b;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlin.text.StringsKt;
import kotlin.text.l;
import mk.C4327a;
import mk.InterfaceC4331e;
import n7.InterfaceC4344b;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.w3c.dom.Node;
import q1.AbstractC4629a;
import q1.s;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;
import x8.AbstractC5192a;
import y0.j;
import z0.C5365c;
import za.i;

/* renamed from: a.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1046a implements d {
    public static q A(List list) {
        Double d7 = (Double) list.get(0);
        Double d8 = (Double) list.get(1);
        Object obj = list.get(2);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
        return new q(d7, d8, ((Long) obj).longValue());
    }

    public static Yg.d B(Map arguments) {
        String obj;
        Intrinsics.d(arguments, "arguments");
        Object obj2 = arguments.get("liveActivityContent");
        Map map = obj2 instanceof Map ? (Map) obj2 : null;
        boolean z5 = !arguments.containsKey("isRTL");
        Object obj3 = arguments.get("orderId");
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj3;
        b v10 = map != null ? Zl.b.v(map) : null;
        Object obj4 = arguments.get("dismissalTimeInSeconds");
        Number number = obj4 instanceof Number ? (Number) obj4 : null;
        Integer valueOf = number != null ? Integer.valueOf(number.intValue()) : null;
        Object obj5 = arguments.get("isRTL");
        Boolean bool = obj5 instanceof Boolean ? (Boolean) obj5 : null;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Object obj6 = arguments.get("vendorLogo");
        String str2 = obj6 instanceof String ? (String) obj6 : null;
        return new Yg.d(str, v10, valueOf, booleanValue, z5, (str2 == null || (obj = StringsKt.g2(str2).toString()) == null || obj.length() <= 0) ? null : obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Yg.d C(java.util.LinkedHashMap r10) {
        /*
            java.lang.String r0 = "order_id"
            java.lang.Object r0 = r10.get(r0)
            boolean r1 = r0 instanceof java.lang.String
            r2 = 0
            if (r1 == 0) goto Le
            java.lang.String r0 = (java.lang.String) r0
            goto Lf
        Le:
            r0 = r2
        Lf:
            if (r0 == 0) goto L1a
            java.lang.CharSequence r0 = kotlin.text.StringsKt.g2(r0)
            java.lang.String r0 = r0.toString()
            goto L1b
        L1a:
            r0 = r2
        L1b:
            if (r0 != 0) goto L1f
            java.lang.String r0 = ""
        L1f:
            r4 = r0
            int r0 = r4.length()
            java.lang.String r1 = "LiveNotificationData"
            if (r0 != 0) goto L2e
            java.lang.String r10 = "Dropping live activity push: missing order_id"
            android.util.Log.w(r1, r10)
            return r2
        L2e:
            java.lang.String r0 = "live_activity_content"
            java.lang.Object r0 = r10.get(r0)
            boolean r3 = r0 instanceof java.lang.String
            if (r3 == 0) goto L4d
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L44
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L44
            r3.<init>(r0)     // Catch: java.lang.Exception -> L44
            Yg.b r0 = Zl.b.s(r3)     // Catch: java.lang.Exception -> L44
            goto L4b
        L44:
            r0 = move-exception
            java.lang.String r3 = "Failed parsing live_activity_content JSON string"
            android.util.Log.e(r1, r3, r0)
        L4a:
            r0 = r2
        L4b:
            r5 = r0
            goto L60
        L4d:
            boolean r3 = r0 instanceof java.util.Map
            if (r3 == 0) goto L5f
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Exception -> L58
            Yg.b r0 = Zl.b.v(r0)     // Catch: java.lang.Exception -> L58
            goto L4b
        L58:
            r0 = move-exception
            java.lang.String r3 = "Failed parsing live_activity_content map"
            android.util.Log.e(r1, r3, r0)
            goto L4a
        L5f:
            r5 = r2
        L60:
            java.lang.String r0 = "is_rtl"
            java.lang.Object r0 = r10.get(r0)
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L6d
            java.lang.String r0 = (java.lang.String) r0
            goto L6e
        L6d:
            r0 = r2
        L6e:
            r1 = 0
            r3 = 1
            if (r0 != 0) goto L74
            r8 = r3
            goto L75
        L74:
            r8 = r1
        L75:
            if (r0 == 0) goto L81
            java.lang.String r6 = "true"
            boolean r0 = r0.equalsIgnoreCase(r6)
            if (r0 != r3) goto L81
            r7 = r3
            goto L82
        L81:
            r7 = r1
        L82:
            Yg.d r3 = new Yg.d
            java.lang.String r0 = "dismissal_time_in_seconds"
            java.lang.Object r10 = r10.get(r0)
            boolean r0 = r10 instanceof java.lang.String
            if (r0 == 0) goto L91
            java.lang.String r10 = (java.lang.String) r10
            goto L92
        L91:
            r10 = r2
        L92:
            if (r10 == 0) goto L98
            java.lang.Integer r2 = kotlin.text.p.o1(r10)
        L98:
            r6 = r2
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: a.AbstractC1046a.C(java.util.LinkedHashMap):Yg.d");
    }

    public static n D() {
        return (n) C1658z.f24094c.getValue();
    }

    public static SharedPreferences F(Context context) {
        return context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
    }

    public static Zl.b G(int i10, int i11, int i12) {
        if (i10 == -2) {
            return k5.b.f50528a;
        }
        int i13 = i10 - i12;
        if (i13 > 0) {
            return new k5.a(i13);
        }
        int i14 = i11 - i12;
        if (i14 > 0) {
            return new k5.a(i14);
        }
        return null;
    }

    public static f H(e eVar) {
        View view = eVar.f50530a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Zl.b G5 = G(layoutParams == null ? -1 : layoutParams.width, view.getWidth(), view.getPaddingRight() + view.getPaddingLeft());
        if (G5 == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        Zl.b G10 = G(layoutParams2 != null ? layoutParams2.height : -1, view.getHeight(), view.getPaddingBottom() + view.getPaddingTop());
        if (G10 == null) {
            return null;
        }
        return new f(G5, G10);
    }

    public static final boolean I(ReplayLifecycleState replayLifecycleState, ReplayLifecycleState newState) {
        Intrinsics.d(replayLifecycleState, "<this>");
        Intrinsics.d(newState, "newState");
        switch (io.sentry.android.replay.q.f48860a[replayLifecycleState.ordinal()]) {
            case 1:
                return newState == ReplayLifecycleState.STARTED || newState == ReplayLifecycleState.CLOSED;
            case 2:
                return newState == ReplayLifecycleState.PAUSED || newState == ReplayLifecycleState.STOPPED || newState == ReplayLifecycleState.CLOSED;
            case 3:
                return newState == ReplayLifecycleState.PAUSED || newState == ReplayLifecycleState.STOPPED || newState == ReplayLifecycleState.CLOSED;
            case 4:
                return newState == ReplayLifecycleState.RESUMED || newState == ReplayLifecycleState.STOPPED || newState == ReplayLifecycleState.CLOSED;
            case 5:
                return newState == ReplayLifecycleState.STARTED || newState == ReplayLifecycleState.CLOSED;
            case 6:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final String J(Collection collection) {
        return l.X0(CollectionsKt.T(collection, ",", null, null, null, 62)) + l.X0(" }");
    }

    public static final String K(Collection collection) {
        return l.X0(CollectionsKt.T(collection, ",", null, null, null, 62)) + l.X0("},");
    }

    public static final ArrayList L(Map map, Function1 function1) {
        Intrinsics.d(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            C0978h c0978h = (C0978h) entry.getValue();
            Boolean valueOf = c0978h != null ? Boolean.valueOf(c0978h.f16660b) : null;
            Intrinsics.checkNotNull(valueOf);
            if (!valueOf.booleanValue() && !c0978h.f16661c) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set keySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (((Boolean) function1.invoke((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void M(Wi.d dVar, AtomicInteger atomicInteger, C3316a c3316a) {
        if (atomicInteger.getAndIncrement() == 0) {
            c3316a.b(dVar);
        }
    }

    public static h N(String str) {
        String group;
        if (str == null || StringsKt.G1(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
        if (!matcher.matches() || (group = matcher.group(1)) == null) {
            return null;
        }
        int parseInt = Integer.parseInt(group);
        String group2 = matcher.group(2);
        if (group2 == null) {
            return null;
        }
        int parseInt2 = Integer.parseInt(group2);
        String group3 = matcher.group(3);
        if (group3 == null) {
            return null;
        }
        int parseInt3 = Integer.parseInt(group3);
        String description = matcher.group(4) != null ? matcher.group(4) : "";
        Intrinsics.c(description, "description");
        return new h(parseInt, parseInt2, parseInt3, description);
    }

    public static final Pair[] O(C3074a c3074a) {
        List p22 = m.p2(m.e2(m.e2(new al.n(new C1670c(c3074a, null)), C1669b.f24122c), new r(9)));
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : p22) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            C3074a c3074a2 = (C3074a) obj;
            float f6 = i10;
            int O6 = CollectionsKt.O(p22);
            if (O6 < 1) {
                O6 = 1;
            }
            float f10 = f6 / O6;
            String l10 = l(c3074a2, "offset");
            if (l10 != null) {
                f10 = Float.parseFloat(l10);
            }
            String l11 = l(c3074a2, "color");
            Pair pair = l11 != null ? new Pair(Float.valueOf(f10), new C0076u(M.c(Zl.b.C(l11)))) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
            i10 = i11;
        }
        if (arrayList.isEmpty()) {
            String l12 = l(c3074a, "startColor");
            Integer valueOf = l12 != null ? Integer.valueOf(Zl.b.C(l12)) : null;
            String l13 = l(c3074a, "centerColor");
            Integer valueOf2 = l13 != null ? Integer.valueOf(Zl.b.C(l13)) : null;
            String l14 = l(c3074a, "endColor");
            Integer valueOf3 = l14 != null ? Integer.valueOf(Zl.b.C(l14)) : null;
            if (valueOf != null) {
                arrayList.add(new Pair(Float.valueOf(BitmapDescriptorFactory.HUE_RED), new C0076u(M.c(valueOf.intValue()))));
            }
            if (valueOf2 != null) {
                arrayList.add(new Pair(Float.valueOf(0.5f), new C0076u(M.c(valueOf2.intValue()))));
            }
            if (valueOf3 != null) {
                arrayList.add(new Pair(Float.valueOf(1.0f), new C0076u(M.c(valueOf3.intValue()))));
            }
        }
        return (Pair[]) arrayList.toArray(new Pair[0]);
    }

    public static final O P(C3074a c3074a) {
        Object obj;
        String l10;
        al.e eVar = new al.e(m.e2(new al.n(new C1670c(c3074a, null)), C1669b.f24123d));
        while (true) {
            if (!eVar.hasNext()) {
                obj = null;
                break;
            }
            obj = eVar.next();
            String nodeName = ((Node) ((C3074a) obj).f29522b).getNodeName();
            Intrinsics.c(nodeName, "getNodeName(...)");
            if (Intrinsics.areEqual(nodeName, Param.GRADIENT)) {
                break;
            }
        }
        C3074a c3074a2 = (C3074a) obj;
        if (c3074a2 != null && (l10 = l(c3074a2, "type")) != null) {
            int hashCode = l10.hashCode();
            int i10 = 0;
            float f6 = BitmapDescriptorFactory.HUE_RED;
            if (hashCode != -1102672091) {
                if (hashCode != -938579425) {
                    if (hashCode == 109850348 && l10.equals("sweep")) {
                        Pair[] O6 = O(c3074a2);
                        Pair[] pairArr = (Pair[]) Arrays.copyOf(O6, O6.length);
                        String l11 = l(c3074a2, "centerX");
                        float parseFloat = l11 != null ? Float.parseFloat(l11) : 0.0f;
                        String l12 = l(c3074a2, "centerY");
                        if (l12 != null) {
                            f6 = Float.parseFloat(l12);
                        }
                        long floatToRawIntBits = (Float.floatToRawIntBits(parseFloat) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
                        ArrayList arrayList = new ArrayList(pairArr.length);
                        for (Pair pair : pairArr) {
                            arrayList.add(new C0076u(((C0076u) pair.getSecond()).f328a));
                        }
                        int length = pairArr.length;
                        ArrayList arrayList2 = new ArrayList(length);
                        while (i10 < length) {
                            arrayList2.add(Float.valueOf(((Number) pairArr[i10].getFirst()).floatValue()));
                            i10++;
                        }
                        return new U(floatToRawIntBits, arrayList, arrayList2);
                    }
                } else if (l10.equals("radial")) {
                    Pair[] O10 = O(c3074a2);
                    Pair[] pairArr2 = (Pair[]) Arrays.copyOf(O10, O10.length);
                    String l13 = l(c3074a2, "centerX");
                    float parseFloat2 = l13 != null ? Float.parseFloat(l13) : 0.0f;
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(parseFloat2) << 32) | (Float.floatToRawIntBits(l(c3074a2, "centerY") != null ? Float.parseFloat(r3) : 0.0f) & 4294967295L);
                    String l14 = l(c3074a2, "gradientRadius");
                    if (l14 != null) {
                        f6 = Float.parseFloat(l14);
                    }
                    float f10 = f6;
                    String l15 = l(c3074a2, "tileMode");
                    int E10 = l15 != null ? Zl.b.E(l15) : 0;
                    ArrayList arrayList3 = new ArrayList(pairArr2.length);
                    for (Pair pair2 : pairArr2) {
                        arrayList3.add(new C0076u(((C0076u) pair2.getSecond()).f328a));
                    }
                    int length2 = pairArr2.length;
                    ArrayList arrayList4 = new ArrayList(length2);
                    while (i10 < length2) {
                        arrayList4.add(Float.valueOf(((Number) pairArr2[i10].getFirst()).floatValue()));
                        i10++;
                    }
                    return new K(arrayList3, arrayList4, floatToRawIntBits2, f10, E10);
                }
            } else if (l10.equals("linear")) {
                Pair[] O11 = O(c3074a2);
                Pair[] pairArr3 = (Pair[]) Arrays.copyOf(O11, O11.length);
                String l16 = l(c3074a2, "startX");
                float parseFloat3 = l16 != null ? Float.parseFloat(l16) : 0.0f;
                long floatToRawIntBits3 = (Float.floatToRawIntBits(parseFloat3) << 32) | (Float.floatToRawIntBits(l(c3074a2, "startY") != null ? Float.parseFloat(r3) : 0.0f) & 4294967295L);
                String l17 = l(c3074a2, "endX");
                float parseFloat4 = l17 != null ? Float.parseFloat(l17) : 0.0f;
                String l18 = l(c3074a2, "endY");
                if (l18 != null) {
                    f6 = Float.parseFloat(l18);
                }
                long floatToRawIntBits4 = (Float.floatToRawIntBits(parseFloat4) << 32) | (4294967295L & Float.floatToRawIntBits(f6));
                String l19 = l(c3074a2, "tileMode");
                int E11 = l19 != null ? Zl.b.E(l19) : 0;
                ArrayList arrayList5 = new ArrayList(pairArr3.length);
                for (Pair pair3 : pairArr3) {
                    arrayList5.add(new C0076u(((C0076u) pair3.getSecond()).f328a));
                }
                int length3 = pairArr3.length;
                ArrayList arrayList6 = new ArrayList(length3);
                while (i10 < length3) {
                    arrayList6.add(Float.valueOf(((Number) pairArr3[i10].getFirst()).floatValue()));
                    i10++;
                }
                return new E(arrayList5, arrayList6, floatToRawIntBits3, floatToRawIntBits4, E11);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Q(dm.C3074a r21, G0.C0396e r22, G0.C0398g r23) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.AbstractC1046a.Q(dm.a, G0.e, G0.g):void");
    }

    public static ByteBuffer R(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13) {
        float f6;
        float f10;
        int i14;
        int i15;
        byte b7;
        int i16;
        ByteBuffer order = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
        int position = byteBuffer.position();
        int i17 = i12;
        while (byteBuffer.hasRemaining() && i17 < i13) {
            if (i10 == 2) {
                f6 = 2.14748365E9f;
                f10 = -2.14748365E9f;
                i14 = ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 24);
            } else if (i10 == 3) {
                f6 = 2.14748365E9f;
                f10 = -2.14748365E9f;
                i14 = (byteBuffer.get() & 255) << 24;
            } else if (i10 != 4) {
                if (i10 == 21) {
                    f6 = 2.14748365E9f;
                    i15 = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                    b7 = byteBuffer.get();
                } else if (i10 != 22) {
                    if (i10 == 268435456) {
                        f6 = 2.14748365E9f;
                        i15 = (byteBuffer.get() & 255) << 24;
                        i16 = (byteBuffer.get() & 255) << 16;
                    } else if (i10 == 1342177280) {
                        f6 = 2.14748365E9f;
                        i15 = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                        i16 = (byteBuffer.get() & 255) << 8;
                    } else {
                        if (i10 != 1610612736) {
                            throw new IllegalStateException();
                        }
                        f6 = 2.14748365E9f;
                        i15 = ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 8);
                        i16 = byteBuffer.get() & 255;
                    }
                    i14 = i15 | i16;
                    f10 = -2.14748365E9f;
                } else {
                    f6 = 2.14748365E9f;
                    i15 = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                    b7 = byteBuffer.get();
                }
                i16 = (b7 & 255) << 24;
                i14 = i15 | i16;
                f10 = -2.14748365E9f;
            } else {
                f6 = 2.14748365E9f;
                f10 = -2.14748365E9f;
                float i18 = P.i(byteBuffer.getFloat(), -1.0f, 1.0f);
                i14 = (int) (i18 < BitmapDescriptorFactory.HUE_RED ? (-i18) * (-2.14748365E9f) : i18 * 2.14748365E9f);
            }
            int i19 = (int) ((i14 * i17) / i13);
            if (i10 == 2) {
                order.put((byte) (i19 >> 16));
                order.put((byte) (i19 >> 24));
            } else if (i10 == 3) {
                order.put((byte) (i19 >> 24));
            } else if (i10 != 4) {
                if (i10 == 21) {
                    order.put((byte) (i19 >> 8));
                    order.put((byte) (i19 >> 16));
                    order.put((byte) (i19 >> 24));
                } else if (i10 == 22) {
                    order.put((byte) i19);
                    order.put((byte) (i19 >> 8));
                    order.put((byte) (i19 >> 16));
                    order.put((byte) (i19 >> 24));
                } else if (i10 == 268435456) {
                    order.put((byte) (i19 >> 24));
                    order.put((byte) (i19 >> 16));
                } else if (i10 == 1342177280) {
                    order.put((byte) (i19 >> 24));
                    order.put((byte) (i19 >> 16));
                    order.put((byte) (i19 >> 8));
                } else {
                    if (i10 != 1610612736) {
                        throw new IllegalStateException();
                    }
                    order.put((byte) (i19 >> 24));
                    order.put((byte) (i19 >> 16));
                    order.put((byte) (i19 >> 8));
                    order.put((byte) i19);
                }
            } else if (i19 < 0) {
                order.putFloat((-i19) / f10);
            } else {
                order.putFloat(i19 / f6);
            }
            if (byteBuffer.position() == position + i11) {
                i17++;
                position = byteBuffer.position();
            }
        }
        order.put(byteBuffer);
        order.flip();
        return order;
    }

    public static void S(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
        Drawable mutate = drawable.mutate();
        mutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(mutate);
    }

    public static void T(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = W.f13115a;
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z5 = onLongClickListener != null;
        boolean z6 = hasOnClickListeners || z5;
        checkableImageButton.setFocusable(z6);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z5);
        checkableImageButton.setImportantForAccessibility(z6 ? 1 : 2);
    }

    public static String U(String str, Map map) {
        if (str == null || str.length() == 0) {
            return "Environment is empty";
        }
        if (!CollectionsKt.listOf("dev", "prod", "mock").contains(str)) {
            return "Wrong environment passed";
        }
        if (map == null || map.isEmpty()) {
            return "Missing Config";
        }
        if (map.get("gatewayMerchantId") == null) {
            return "MerchantID is missing";
        }
        if (map.get("transactionInfo") == null) {
            return "transactionInfo is missing";
        }
        return null;
    }

    public static ArrayList V(Throwable th2) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th2.toString());
        arrayList.add(th2.getClass().getSimpleName());
        arrayList.add("Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
        return arrayList;
    }

    public static void W(int i10) {
        boolean z5 = true;
        if (i10 != 100 && i10 != 102 && i10 != 104) {
            if (i10 == 105) {
                i10 = 105;
            } else {
                z5 = false;
            }
        }
        Preconditions.checkArgument(z5, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i10));
    }

    public static String X(int i10) {
        if (i10 == 100) {
            return "HIGH_ACCURACY";
        }
        if (i10 == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i10 == 104) {
            return "LOW_POWER";
        }
        if (i10 == 105) {
            return "PASSIVE";
        }
        throw new IllegalArgumentException();
    }

    public static final void a(int i10, c designTokens, C2876h resourceProvider, InterfaceC3500o interfaceC3500o, Function0 onClick, InterfaceC4837r interfaceC4837r) {
        int i11;
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(designTokens, "designTokens");
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-317544003);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(resourceProvider) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(designTokens) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.f(interfaceC4837r) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(onClick) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            Zl.b.b(p0.h.d(1085901631, new C3558b(interfaceC4837r, onClick, designTokens, resourceProvider), c3507s), c3507s, 6);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3559c(resourceProvider, designTokens, interfaceC4837r, onClick, i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x00e1, code lost:
    
        if (r7 == null) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(O8.a r38, com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens r39, G9.b r40, int r41, kotlin.jvm.functions.Function0 r42, h0.InterfaceC3500o r43, int r44) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.AbstractC1046a.b(O8.a, com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens, G9.b, int, kotlin.jvm.functions.Function0, h0.o, int):void");
    }

    public static final void c(C1137c style, Y9.c state, Function0 function0, j0 j0Var, j0 isReadyForTokenizationStateFlow, InterfaceC3500o interfaceC3500o, int i10) {
        Function0 onClick = function0;
        Intrinsics.d(style, "style");
        Intrinsics.d(state, "state");
        Intrinsics.d(onClick, "onClick");
        Intrinsics.d(isReadyForTokenizationStateFlow, "isReadyForTokenizationStateFlow");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1830620071);
        int i11 = i10 | (c3507s.f(style) ? 4 : 2) | (c3507s.f(state) ? 32 : 16) | (c3507s.h(onClick) ? 256 : 128) | (c3507s.h(j0Var) ? 2048 : 1024) | (c3507s.h(isReadyForTokenizationStateFlow) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        if (c3507s.N(i11 & 1, (i11 & 9363) != 9362)) {
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(j0Var, c3507s, (i11 >> 9) & 14);
            j jVar = (j) c3507s.j(AbstractC0931u0.f15470i);
            InterfaceC3475b0 b8 = androidx.compose.runtime.d.b(isReadyForTokenizationStateFlow, c3507s, (i11 >> 12) & 14);
            FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
            C0475s a2 = I.r.a(AbstractC0467j.f6827c, C4822c.m, c3507s, 0);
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
            PaymentState paymentState = (PaymentState) b7.getValue();
            boolean f6 = ((i11 & 896) == 256) | c3507s.f(b8) | c3507s.h(jVar);
            Object K5 = c3507s.K();
            if (f6 || K5 == C3498n.f45850a) {
                onClick = function0;
                K5 = new A(jVar, onClick, b8, 5);
                c3507s.g0(K5);
            } else {
                onClick = function0;
            }
            Cm.l.e(style, state, paymentState, (Function0) K5, Constants.PAY_BUTTON_NAME, c3507s, (i11 & 112) | (i11 & 14) | 24576 | (PaymentState.$stable << 6), 0);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new J9.f(style, state, onClick, j0Var, isReadyForTokenizationStateFlow, i10);
        }
    }

    public static final void d(InterfaceC4344b injector, String key, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(injector, "injector");
        Intrinsics.d(key, "key");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-292176043);
        int i11 = (c3507s.f(injector) ? 4 : 2) | i10 | (c3507s.f(key) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            M7.b bVar = new M7.b(injector);
            String concat = "PayButtonViewModel-".concat(key);
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            M7.d dVar = (M7.d) AbstractC4629a.i(w.f50902a.b(M7.d.class), a2, concat, bVar, a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            C1137c c1137c = dVar.f10221I;
            Y9.c cVar = dVar.f10220H;
            boolean h6 = c3507s.h(dVar);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                I i12 = new I(0, dVar, M7.d.class, "pay", "pay()V", 0, 22);
                c3507s.g0(i12);
                K5 = i12;
            }
            c(c1137c, cVar, (Function0) ((InterfaceC0851g) K5), dVar.f10224y.f11189c, dVar.f10223K, c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H7.a(injector, key, i10, 5);
        }
    }

    public static final void e(boolean z5, CheckoutKMPRememberMe kmpRememberMe, DesignTokens designTokens, p pVar, Function0 onInfoClick, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        boolean z6;
        Intrinsics.d(kmpRememberMe, "kmpRememberMe");
        Intrinsics.d(onInfoClick, "onInfoClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-2121813688);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.g(z5) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(kmpRememberMe) : c3507s.h(kmpRememberMe) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.h(onInfoClick) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.f(interfaceC4837r) ? 131072 : 65536;
        }
        if (c3507s.N(i11 & 1, (74899 & i11) != 74898)) {
            InterfaceC4837r d7 = interfaceC4837r.d(androidx.compose.foundation.layout.c.f20740a);
            i0 a2 = g0.a(AbstractC0467j.f6830f, C4822c.f54981k, c3507s, 54);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, d7);
            C0876k c0876k = InterfaceC0877l.f14859d0;
            c0876k.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d8 = q1.q.d(c0876k, c3507s, a2, c3507s, l10);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                s.b(hashCode, c3507s, hashCode, d8);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            if (z5) {
                c3507s.W(130656697);
                int i12 = i11 >> 6;
                int i13 = DesignTokens.$stable | (i12 & 14);
                com.bumptech.glide.d.b(designTokens, null, c3507s, i13);
                com.bumptech.glide.c.a(designTokens, pVar, onInfoClick, null, c3507s, (i12 & 112) | i13 | (i12 & 896));
                c3507s.p(false);
                z6 = true;
            } else {
                c3507s.W(130878006);
                int i14 = (CheckoutKMPRememberMe.$stable << 3) | (i11 & 112);
                z6 = true;
                kmpRememberMe.SecuredTextView(null, c3507s, i14, 1);
                kmpRememberMe.InfoTextView(null, c3507s, i14, 1);
                c3507s.p(false);
            }
            c3507s.p(z6);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.j(z5, kmpRememberMe, designTokens, pVar, onInfoClick, interfaceC4837r, i10);
        }
    }

    public static Object f(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static final p h(g gVar, DiComponent diComponent) {
        diComponent.textLabelStateMapper().getClass();
        return new p((C1138d) diComponent.textLabelViewStyleMapper().a(gVar), V9.h.b(gVar));
    }

    public static int i(boolean[] zArr, int i10, int[] iArr, boolean z5) {
        int i11 = 0;
        for (int i12 : iArr) {
            int i13 = 0;
            while (i13 < i12) {
                zArr[i10] = z5;
                i13++;
                i10++;
            }
            i11 += i12;
            z5 = !z5;
        }
        return i11;
    }

    public static void j(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static final C3074a k(C3074a c3074a, String str) {
        C3074a c3074a2 = c3074a;
        c3074a2.getClass();
        String lookupPrefix = ((Node) c3074a2.f29522b).lookupPrefix("http://schemas.android.com/apk/res/android");
        Intrinsics.c(lookupPrefix, "lookupPrefix(...)");
        Object obj = null;
        al.e eVar = new al.e(m.e2(new al.n(new C1670c(c3074a, null)), C1669b.f24121b));
        while (true) {
            if (!eVar.hasNext()) {
                break;
            }
            Object next = eVar.next();
            C3074a c3074a3 = (C3074a) next;
            C3074a c3074a4 = c3074a3;
            String namespaceURI = ((Node) c3074a4.f29522b).getNamespaceURI();
            Intrinsics.c(namespaceURI, "getNamespaceURI(...)");
            if (Intrinsics.areEqual(namespaceURI, "http://schemas.android.com/aapt")) {
                String localName = ((Node) c3074a4.f29522b).getLocalName();
                Intrinsics.c(localName, "getLocalName(...)");
                if (Intrinsics.areEqual(localName, "attr")) {
                    String attribute = c3074a3.f43048c.getAttribute("name");
                    Intrinsics.c(attribute, "getAttribute(...)");
                    if (Intrinsics.areEqual(attribute, lookupPrefix + ":" + str)) {
                        obj = next;
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return (C3074a) obj;
    }

    public static final String l(C3074a c3074a, String str) {
        c3074a.getClass();
        String attributeNS = c3074a.f43048c.getAttributeNS("http://schemas.android.com/apk/res/android", str);
        Intrinsics.c(attributeNS, "getAttributeNS(...)");
        if (StringsKt.G1(attributeNS)) {
            return null;
        }
        return attributeNS;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (java.lang.Integer.parseInt(r1) >= 9) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Ol.j m() {
        /*
            java.lang.Class<javax.net.ssl.SSLSocket> r0 = javax.net.ssl.SSLSocket.class
            java.lang.String r1 = "java.specification.version"
            java.lang.String r2 = "unknown"
            java.lang.String r1 = java.lang.System.getProperty(r1, r2)
            r2 = 0
            java.lang.String r3 = "jvmVersion"
            kotlin.jvm.internal.Intrinsics.c(r1, r3)     // Catch: java.lang.NumberFormatException -> L19
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L19
            r3 = 9
            if (r1 < r3) goto L19
            goto L6f
        L19:
            java.lang.String r1 = "org.eclipse.jetty.alpn.ALPN"
            r3 = 1
            java.lang.Class r1 = java.lang.Class.forName(r1, r3, r2)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r4 = "org.eclipse.jetty.alpn.ALPN$Provider"
            java.lang.Class r4 = java.lang.Class.forName(r4, r3, r2)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r5 = "org.eclipse.jetty.alpn.ALPN$ClientProvider"
            java.lang.Class r10 = java.lang.Class.forName(r5, r3, r2)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r5 = "org.eclipse.jetty.alpn.ALPN$ServerProvider"
            java.lang.Class r11 = java.lang.Class.forName(r5, r3, r2)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r3 = "put"
            java.lang.Class[] r4 = new java.lang.Class[]{r0, r4}     // Catch: java.lang.Throwable -> L6f
            java.lang.reflect.Method r7 = r1.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r3 = "get"
            java.lang.Class[] r4 = new java.lang.Class[]{r0}     // Catch: java.lang.Throwable -> L6f
            java.lang.reflect.Method r8 = r1.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r3 = "remove"
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch: java.lang.Throwable -> L6f
            java.lang.reflect.Method r9 = r1.getMethod(r3, r0)     // Catch: java.lang.Throwable -> L6f
            Ol.j r6 = new Ol.j     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "putMethod"
            kotlin.jvm.internal.Intrinsics.c(r7, r0)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "getMethod"
            kotlin.jvm.internal.Intrinsics.c(r8, r0)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "removeMethod"
            kotlin.jvm.internal.Intrinsics.c(r9, r0)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "clientProviderClass"
            kotlin.jvm.internal.Intrinsics.c(r10, r0)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "serverProviderClass"
            kotlin.jvm.internal.Intrinsics.c(r11, r0)     // Catch: java.lang.Throwable -> L6f
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L6f
            return r6
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: a.AbstractC1046a.m():Ol.j");
    }

    public static Km.f n(Km.f fVar, InterfaceC1187f interfaceC1187f, gk.r rVar, int i10) {
        if ((i10 & 2) != 0) {
            rVar = null;
        }
        Intrinsics.d(fVar, "<this>");
        return new Km.f((C4327a) fVar.f9360b, rVar != null ? new C0216i(fVar, interfaceC1187f, rVar, 0) : (InterfaceC4331e) fVar.f9361c, LazyKt.a(kotlin.j.f50884b, new C4053b(1, fVar, interfaceC1187f)));
    }

    public static final boolean o(C5365c c5365c, float f6, float f10) {
        float f11 = c5365c.f58660a;
        if (f6 > c5365c.f58662c || f11 > f6) {
            return false;
        }
        return f10 <= c5365c.f58663d && c5365c.f58661b <= f10;
    }

    public static ImageView.ScaleType p(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 5 ? i10 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    public static final Km.f q(Km.f fVar, InterfaceC1536h additionalAnnotations) {
        Intrinsics.d(fVar, "<this>");
        Intrinsics.d(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? fVar : new Km.f((C4327a) fVar.f9360b, (InterfaceC4331e) fVar.f9361c, LazyKt.a(kotlin.j.f50884b, new C4053b(2, fVar, additionalAnnotations)));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String r(java.lang.String r11, byte[] r12) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.AbstractC1046a.r(java.lang.String, byte[]):java.lang.String");
    }

    public static byte[] s(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr.length == 0) {
            i.f("CBC", "decrypt 6 content length is 0");
            return new byte[0];
        }
        if (bArr2 == null) {
            i.f("CBC", "decrypt 6 key is null");
            return new byte[0];
        }
        if (bArr2.length < 16) {
            i.f("CBC", "decrypt 6 key error: 6 key length less than 16 bytes.");
            return new byte[0];
        }
        if (bArr3 == null) {
            i.f("CBC", "decrypt 6 iv is null");
            return new byte[0];
        }
        if (bArr3.length < 16) {
            i.f("CBC", "decrypt 6 iv error: 6 iv length less than 16 bytes.");
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (NullPointerException e10) {
            i.f("CBC", "NullPointerException: " + e10.getMessage());
            return new byte[0];
        } catch (InvalidAlgorithmParameterException e11) {
            i.f("CBC", "InvalidAlgorithmParameterException: " + e11.getMessage());
            return new byte[0];
        } catch (InvalidKeyException e12) {
            i.f("CBC", "InvalidKeyException: " + e12.getMessage());
            return new byte[0];
        } catch (NoSuchAlgorithmException e13) {
            i.f("CBC", "NoSuchAlgorithmException: " + e13.getMessage());
            return new byte[0];
        } catch (BadPaddingException e14) {
            i.f("CBC", "BadPaddingException: " + e14.getMessage());
            i.f("CBC", "key is not right");
            return new byte[0];
        } catch (IllegalBlockSizeException e15) {
            i.f("CBC", "IllegalBlockSizeException: " + e15.getMessage());
            return new byte[0];
        } catch (NoSuchPaddingException e16) {
            i.f("CBC", "NoSuchPaddingException: " + e16.getMessage());
            return new byte[0];
        }
    }

    public static final boolean t(String current, String str) {
        Intrinsics.d(current, "current");
        if (Intrinsics.areEqual(current, str)) {
            return true;
        }
        if (current.length() != 0) {
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i10 < current.length()) {
                    char charAt = current.charAt(i10);
                    int i13 = i12 + 1;
                    if (i12 == 0 && charAt != '(') {
                        break;
                    }
                    if (charAt == '(') {
                        i11++;
                    } else if (charAt == ')' && i11 - 1 == 0 && i12 != current.length() - 1) {
                        break;
                    }
                    i10++;
                    i12 = i13;
                } else if (i11 == 0) {
                    String substring = current.substring(1, current.length() - 1);
                    Intrinsics.c(substring, "substring(...)");
                    return Intrinsics.areEqual(StringsKt.g2(substring).toString(), str);
                }
            }
        }
        return false;
    }

    public static String v(String str, byte[] bArr) {
        byte[] bArr2;
        if (TextUtils.isEmpty(str)) {
            i.f("CBC", "encrypt 2 content is null");
            return "";
        }
        if (bArr == null) {
            i.f("CBC", "encrypt 2 key is null");
            return "";
        }
        if (bArr.length < 16) {
            i.f("CBC", "encrypt 2 key error: 2 key length less than 16 bytes.");
            return "";
        }
        byte[] b7 = Ef.a.b(16);
        if (TextUtils.isEmpty(str)) {
            i.f("CBC", "encrypt 5 content is null");
            bArr2 = new byte[0];
        } else if (bArr.length < 16) {
            i.f("CBC", "encrypt 5 key error: 5 key length less than 16 bytes.");
            bArr2 = new byte[0];
        } else if (b7.length < 16) {
            i.f("CBC", "encrypt 5 iv error: 5 iv length less than 16 bytes.");
            bArr2 = new byte[0];
        } else {
            try {
                bArr2 = w(str.getBytes(com.adjust.sdk.Constants.ENCODING), bArr, b7);
            } catch (UnsupportedEncodingException e10) {
                i.f("CBC", " cbc encrypt data error" + e10.getMessage());
                bArr2 = new byte[0];
            }
        }
        if (bArr2 == null || bArr2.length == 0) {
            return "";
        }
        String k10 = AbstractC5192a.k(b7);
        String k11 = AbstractC5192a.k(bArr2);
        if (TextUtils.isEmpty(k10) || TextUtils.isEmpty(k11)) {
            return "";
        }
        try {
            return k11.substring(0, 6) + k10.substring(0, 6) + k11.substring(6, 10) + k10.substring(6, 16) + k11.substring(10, 16) + k10.substring(16) + k11.substring(16);
        } catch (Exception e11) {
            i.f("CBC", "mix exception: " + e11.getMessage());
            return "";
        }
    }

    public static byte[] w(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            i.f("CBC", "encrypt 6 content is null");
            return new byte[0];
        }
        if (bArr.length == 0) {
            i.f("CBC", "encrypt 6 content length is 0");
            return new byte[0];
        }
        if (bArr2 == null) {
            i.f("CBC", "encrypt 6 key is null");
            return new byte[0];
        }
        if (bArr2.length < 16) {
            i.f("CBC", "encrypt 6 key error: 6 key length less than 16 bytes.");
            return new byte[0];
        }
        if (bArr3.length < 16) {
            i.f("CBC", "encrypt 6 iv error: 6 iv length less than 16 bytes.");
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (NullPointerException e10) {
            i.f("CBC", "NullPointerException: " + e10.getMessage());
            return new byte[0];
        } catch (InvalidAlgorithmParameterException e11) {
            i.f("CBC", "InvalidAlgorithmParameterException: " + e11.getMessage());
            return new byte[0];
        } catch (InvalidKeyException e12) {
            i.f("CBC", "InvalidKeyException: " + e12.getMessage());
            return new byte[0];
        } catch (NoSuchAlgorithmException e13) {
            i.f("CBC", "NoSuchAlgorithmException: " + e13.getMessage());
            return new byte[0];
        } catch (BadPaddingException e14) {
            i.f("CBC", "BadPaddingException: " + e14.getMessage());
            return new byte[0];
        } catch (IllegalBlockSizeException e15) {
            i.f("CBC", "IllegalBlockSizeException: " + e15.getMessage());
            return new byte[0];
        } catch (NoSuchPaddingException e16) {
            i.f("CBC", "NoSuchPaddingException: " + e16.getMessage());
            return new byte[0];
        }
    }

    public static final String x(Collection collection) {
        Intrinsics.d(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return l.X0(CollectionsKt.T(collection, ",\n", "\n", "\n", null, 56)) + "},";
    }

    public static defpackage.a y(List list) {
        return new defpackage.a((Boolean) list.get(0));
    }

    public static C1629i0 z(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        return new C1629i0((String) obj);
    }

    public int E() {
        return 10;
    }

    @Override // gf.d
    public C4039b g(String str, int i10, EnumMap enumMap) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        int E10 = E();
        EnumC3373a enumC3373a = EnumC3373a.f45339f;
        if (enumMap.containsKey(enumC3373a)) {
            E10 = Integer.parseInt(enumMap.get(enumC3373a).toString());
        }
        boolean[] u = u(str);
        int length = u.length;
        int i11 = E10 + length;
        int max = Math.max(200, i11);
        int max2 = Math.max(1, 200);
        int i12 = max / i11;
        int i13 = (max - (length * i12)) / 2;
        C4039b c4039b = new C4039b(max, max2);
        int i14 = 0;
        while (i14 < length) {
            if (u[i14]) {
                c4039b.c(i13, 0, i12, max2);
            }
            i14++;
            i13 += i12;
        }
        return c4039b;
    }

    public abstract boolean[] u(String str);
}
