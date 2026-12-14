package com.google.android.gms.internal.auth;

import A.InterfaceC0049s;
import Fi.C0377b;
import I.AbstractC0461d;
import I.AbstractC0467j;
import I.C0475s;
import Qk.C0741w;
import Rj.InterfaceC0848d;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import V3.C0983m;
import V3.I;
import V3.L;
import V3.Z;
import aa.C1135a;
import aa.C1137c;
import aa.C1138d;
import ak.AbstractC1196o;
import ak.InterfaceC1170N;
import ak.InterfaceC1173Q;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.Display;
import android.view.View;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import bk.C1535g;
import ca.C1599a;
import ci.C1639n0;
import ci.C1641o0;
import ci.EnumC1650t0;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.utils.extensions.Utils;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.Shake;
import com.shakebugs.shake.chat.ChatNotification;
import com.talabat.R;
import e.InterfaceC3078D;
import f.AbstractC3228d;
import f.C3227c;
import f.C3229e;
import f.C3230f;
import g.C3325b;
import g0.AbstractC3328c;
import gk.AbstractC3410e;
import gk.C3411f;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h1.AbstractC3533l;
import ha.C3564c;
import j6.C3927b;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.C4073c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import m9.C4217c;
import nc.C4417u;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONException;
import org.json.JSONObject;
import p0.C4557b;
import r2.AbstractC4689c;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import wl.C5136I;
import wl.C5146e;
import ya.EnumC5330d;
import z0.C5365c;
import z2.C5382h;
import zk.C5432c;
import zk.C5435f;

/* renamed from: com.google.android.gms.internal.auth.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2093y {

    /* renamed from: a, reason: collision with root package name */
    public static volatile F f29476a;

    public static final KSerializer A(Object obj, C4417u module) {
        Intrinsics.d(module, "module");
        if (obj == null) {
            return za.f.Z(wl.y0.f57262a);
        }
        if (obj instanceof List) {
            return new C5146e(t((Collection) obj, module));
        }
        if (obj instanceof Object[]) {
            Object I10 = ArraysKt.I((Object[]) obj);
            return I10 != null ? A(I10, module) : new C5146e(wl.y0.f57262a);
        }
        if (obj instanceof Set) {
            return new C5136I(t((Collection) obj, module), 1);
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            return new wl.Q(t(map.keySet(), module), t(map.values(), module));
        }
        Class<?> cls = obj.getClass();
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        C4417u.c(module, xVar.b(cls));
        return r0.m.i(xVar.b(obj.getClass()));
    }

    public static void B(MediaFormat mediaFormat, C5382h c5382h) {
        if (c5382h != null) {
            D(mediaFormat, "color-transfer", c5382h.f58891c);
            D(mediaFormat, "color-standard", c5382h.f58889a);
            D(mediaFormat, "color-range", c5382h.f58890b);
            byte[] bArr = c5382h.f58892d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
    }

    public static void C(MediaFormat mediaFormat, float f6) {
        if (f6 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f6);
        }
    }

    public static void D(MediaFormat mediaFormat, String str, int i10) {
        if (i10 != -1) {
            mediaFormat.setInteger(str, i10);
        }
    }

    public static final CheckoutError E(CheckoutError checkoutError, ComponentName type) {
        Intrinsics.d(checkoutError, "<this>");
        Intrinsics.d(type, "type");
        if (checkoutError instanceof CheckoutError.Submit) {
            CheckoutError.Submit submit = (CheckoutError.Submit) checkoutError;
            return CheckoutError.Submit.copy$default(submit, null, null, CheckoutErrorDetails.Submit.copy$default(submit.getDetails(), null, null, type, 3, null), 3, null);
        }
        if (checkoutError instanceof CheckoutError.Request) {
            CheckoutError.Request request = (CheckoutError.Request) checkoutError;
            return CheckoutError.Request.copy$default(request, null, null, CheckoutErrorDetails.Request.copy$default(request.getDetails(), null, null, type, null, null, null, null, 123, null), 3, null);
        }
        if (checkoutError instanceof CheckoutError.Internal) {
            CheckoutError.Internal internal = (CheckoutError.Internal) checkoutError;
            return CheckoutError.Internal.copy$default(internal, null, null, CheckoutErrorDetails.Internal.copy$default(internal.getDetails(), null, null, type, 3, null), 3, null);
        }
        if (checkoutError instanceof CheckoutError.Integration) {
            CheckoutError.Integration integration = (CheckoutError.Integration) checkoutError;
            return CheckoutError.Integration.copy$default(integration, null, null, CheckoutErrorDetails.Integration.copy$default(integration.getDetails(), null, null, type, 3, null), 3, null);
        }
        if (checkoutError instanceof CheckoutError.PaymentMethod) {
            CheckoutError.PaymentMethod paymentMethod = (CheckoutError.PaymentMethod) checkoutError;
            return CheckoutError.PaymentMethod.copy$default(paymentMethod, null, null, CheckoutErrorDetails.PaymentMethod.copy$default(paymentMethod.getDetails(), null, null, type, null, 11, null), 3, null);
        }
        if (!(checkoutError instanceof CheckoutError.Validation)) {
            throw new NoWhenBranchMatchedException();
        }
        CheckoutError.Validation validation = (CheckoutError.Validation) checkoutError;
        return CheckoutError.Validation.copy$default(validation, null, null, CheckoutErrorDetails.PaymentMethod.copy$default(validation.getDetails(), null, null, type, null, 11, null), 3, null);
    }

    public static Uri F(Uri uri) {
        if (!uri.isHierarchical() || uri.getQueryParameter("CMCD") == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!str.equals("CMCD")) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    buildUpon.appendQueryParameter(str, it.next());
                }
            }
        }
        return buildUpon.build();
    }

    public static final KSerializer G(C4417u c4417u, Qi.a typeInfo) {
        Intrinsics.d(c4417u, "<this>");
        Intrinsics.d(typeInfo, "typeInfo");
        InterfaceC0848d interfaceC0848d = typeInfo.f12948a;
        Rj.y yVar = typeInfo.f12949b;
        if (yVar != null) {
            KSerializer k10 = yVar.e().isEmpty() ? null : r0.m.k(c4417u, yVar);
            if (k10 != null) {
                return k10;
            }
        }
        C4417u.c(c4417u, interfaceC0848d);
        KSerializer i10 = r0.m.i(interfaceC0848d);
        return (yVar == null || !yVar.a()) ? i10 : za.f.Z(i10);
    }

    public static void H(MediaFormat mediaFormat, List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            mediaFormat.setByteBuffer(j0.f.f(i10, "csd-"), ByteBuffer.wrap((byte[]) list.get(i10)));
        }
    }

    public static final Rect I(C5365c c5365c) {
        return new Rect((int) Math.floor(c5365c.f58660a), (int) Math.floor(c5365c.f58661b), (int) Math.ceil(c5365c.f58662c), (int) Math.ceil(c5365c.f58663d));
    }

    public static Qk.X J(Qk.X x10) {
        int collectionSizeOrDefault;
        if (!(x10 instanceof C0741w)) {
            return new Dk.d(x10, 0);
        }
        C0741w c0741w = (C0741w) x10;
        InterfaceC1173Q[] interfaceC1173QArr = c0741w.f13058b;
        ArrayList p02 = ArraysKt.p0(c0741w.f13059c, interfaceC1173QArr);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(p02, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = p02.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(q((Qk.U) pair.getFirst(), (InterfaceC1173Q) pair.getSecond()));
        }
        return new C0741w(interfaceC1173QArr, (Qk.U[]) arrayList.toArray(new Qk.U[0]), true);
    }

    public static int K(byte[] bArr, int i10, P p10) {
        int O6 = O(bArr, i10, p10);
        int i11 = p10.f29375a;
        if (i11 < 0) {
            throw C2051c0.b();
        }
        if (i11 > bArr.length - O6) {
            throw C2051c0.c();
        }
        if (i11 == 0) {
            p10.f29377c = T.f29385c;
            return O6;
        }
        p10.f29377c = T.t(O6, i11, bArr);
        return O6 + i11;
    }

    public static int L(int i10, byte[] bArr) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public static int M(InterfaceC2092x0 interfaceC2092x0, int i10, byte[] bArr, int i11, int i12, Z z5, P p10) {
        Y f6 = interfaceC2092x0.f();
        InterfaceC2092x0 interfaceC2092x02 = interfaceC2092x0;
        byte[] bArr2 = bArr;
        int i13 = i12;
        P p11 = p10;
        int R5 = R(f6, interfaceC2092x02, bArr2, i11, i13, p11);
        interfaceC2092x02.a(f6);
        p11.f29377c = f6;
        z5.add(f6);
        while (R5 < i13) {
            P p12 = p11;
            int i14 = i13;
            int O6 = O(bArr2, R5, p12);
            if (i10 != p12.f29375a) {
                break;
            }
            byte[] bArr3 = bArr2;
            InterfaceC2092x0 interfaceC2092x03 = interfaceC2092x02;
            Y f10 = interfaceC2092x03.f();
            R5 = R(f10, interfaceC2092x03, bArr3, O6, i14, p12);
            interfaceC2092x02 = interfaceC2092x03;
            bArr2 = bArr3;
            i13 = i14;
            p11 = p12;
            interfaceC2092x02.a(f10);
            p11.f29377c = f10;
            z5.add(f10);
        }
        return R5;
    }

    public static int N(int i10, byte[] bArr, int i11, int i12, A0 a02, P p10) {
        if ((i10 >>> 3) == 0) {
            throw new C2051c0("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int Q7 = Q(bArr, i11, p10);
            a02.b(i10, Long.valueOf(p10.f29376b));
            return Q7;
        }
        if (i13 == 1) {
            a02.b(i10, Long.valueOf(S(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int O6 = O(bArr, i11, p10);
            int i14 = p10.f29375a;
            if (i14 < 0) {
                throw C2051c0.b();
            }
            if (i14 > bArr.length - O6) {
                throw C2051c0.c();
            }
            if (i14 == 0) {
                a02.b(i10, T.f29385c);
            } else {
                a02.b(i10, T.t(O6, i14, bArr));
            }
            return O6 + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C2051c0("Protocol message contained an invalid tag (zero).");
            }
            a02.b(i10, Integer.valueOf(L(i11, bArr)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        A0 a2 = A0.a();
        int i16 = 0;
        while (true) {
            if (i11 >= i12) {
                break;
            }
            int O10 = O(bArr, i11, p10);
            i16 = p10.f29375a;
            if (i16 == i15) {
                i11 = O10;
                break;
            }
            i11 = N(i16, bArr, O10, i12, a2, p10);
        }
        if (i11 > i12 || i16 != i15) {
            throw new C2051c0("Failed to parse the message.");
        }
        a02.b(i10, a2);
        return i11;
    }

    public static int O(byte[] bArr, int i10, P p10) {
        int i11 = i10 + 1;
        byte b7 = bArr[i10];
        if (b7 < 0) {
            return P(b7, bArr, i11, p10);
        }
        p10.f29375a = b7;
        return i11;
    }

    public static int P(int i10, byte[] bArr, int i11, P p10) {
        byte b7 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b7 >= 0) {
            p10.f29375a = i13 | (b7 << 7);
            return i12;
        }
        int i14 = i13 | ((b7 & Byte.MAX_VALUE) << 7);
        int i15 = i11 + 2;
        byte b8 = bArr[i12];
        if (b8 >= 0) {
            p10.f29375a = i14 | (b8 << 14);
            return i15;
        }
        int i16 = i14 | ((b8 & Byte.MAX_VALUE) << 14);
        int i17 = i11 + 3;
        byte b10 = bArr[i15];
        if (b10 >= 0) {
            p10.f29375a = i16 | (b10 << 21);
            return i17;
        }
        int i18 = i16 | ((b10 & Byte.MAX_VALUE) << 21);
        int i19 = i11 + 4;
        byte b11 = bArr[i17];
        if (b11 >= 0) {
            p10.f29375a = i18 | (b11 << 28);
            return i19;
        }
        int i20 = i18 | ((b11 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                p10.f29375a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static int Q(byte[] bArr, int i10, P p10) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            p10.f29376b = j10;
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
        p10.f29376b = j11;
        return i12;
    }

    public static int R(Object obj, InterfaceC2092x0 interfaceC2092x0, byte[] bArr, int i10, int i11, P p10) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = P(i13, bArr, i12, p10);
            i13 = p10.f29375a;
        }
        int i14 = i12;
        if (i13 < 0 || i13 > i11 - i14) {
            throw C2051c0.c();
        }
        int i15 = i14 + i13;
        interfaceC2092x0.d(obj, bArr, i14, i15, p10);
        p10.f29377c = obj;
        return i15;
    }

    public static long S(int i10, byte[] bArr) {
        return (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48) | ((bArr[i10 + 7] & 255) << 56);
    }

    public static final void a(String text, boolean z5, Function0 onClick, DesignTokens designTokens, PaymentState paymentState, String str, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s;
        int i12;
        Object obj;
        Object obj2;
        Intrinsics.d(text, "text");
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(2031653698);
        if ((i10 & 6) == 0) {
            i11 = (c3507s2.f(text) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.g(z5) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.h(onClick) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s2.f(designTokens) : c3507s2.h(designTokens) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (32768 & i10) == 0 ? c3507s2.f(paymentState) : c3507s2.h(paymentState) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s2.f(str) ? 131072 : 65536;
        }
        if (c3507s2.N(i11 & 1, (74899 & i11) != 74898)) {
            Object obj3 = (y0.j) c3507s2.j(AbstractC0931u0.f15470i);
            boolean z6 = ((i11 & 14) == 4) | ((i11 & 7168) == 2048 || ((i11 & 4096) != 0 && c3507s2.f(designTokens)));
            Object K5 = c3507s2.K();
            Object obj4 = C3498n.f45850a;
            if (z6 || K5 == obj4) {
                Utils utils = Utils.INSTANCE;
                long inverseColor = utils.inverseColor(designTokens);
                long actionColor = utils.actionColor(designTokens);
                i12 = i11;
                obj = obj4;
                obj2 = obj3;
                K5 = C1599a.g(text, Long.valueOf(inverseColor), Long.valueOf(actionColor), Long.valueOf(utils.successColor(designTokens)), utils.borderButtonRadius(designTokens), utils.buttonFont(designTokens), null, 562);
                c3507s2.g0(K5);
            } else {
                i12 = i11;
                obj2 = obj3;
                obj = obj4;
            }
            Z9.a from = (Z9.a) K5;
            boolean f6 = c3507s2.f(from);
            Object K9 = c3507s2.K();
            if (f6 || K9 == obj) {
                K9 = ((V9.b) V9.b.f16911c.getValue()).a(from);
                c3507s2.g0(K9);
            }
            C1137c c1137c = (C1137c) K9;
            boolean f10 = c3507s2.f(from) | ((i12 & 112) == 32);
            Object K10 = c3507s2.K();
            if (f10 || K10 == obj) {
                Intrinsics.d(from, "from");
                Y9.d b7 = V9.h.b(from.f19178h);
                InterfaceC3475b0 j10 = androidx.compose.runtime.d.j(Boolean.FALSE);
                K10 = new Y9.c(b7, j10);
                ((h0.H0) j10).setValue(Boolean.valueOf(z5));
                c3507s2.g0(K10);
            }
            Y9.c cVar = (Y9.c) K10;
            FillElement modifier = androidx.compose.foundation.layout.c.f20740a;
            long j11 = c1137c.f19876a;
            long j12 = c1137c.f19877b;
            long j13 = c1137c.f19878c;
            long j14 = c1137c.f19879d;
            long j15 = c1137c.f19880e;
            C1138d textStyle = c1137c.f19881f;
            A0.Q shape = c1137c.f19882g;
            Intrinsics.d(textStyle, "textStyle");
            Intrinsics.d(shape, "shape");
            Intrinsics.d(modifier, "modifier");
            C1137c c1137c2 = new C1137c(j11, j12, j13, j14, j15, textStyle, shape, modifier);
            Object obj5 = obj2;
            boolean h6 = c3507s2.h(obj5) | ((i12 & 896) == 256);
            Object K11 = c3507s2.K();
            if (h6 || K11 == obj) {
                K11 = new C3927b(8, obj5, onClick);
                c3507s2.g0(K11);
            }
            c3507s = c3507s2;
            Cm.l.e(c1137c2, cVar, paymentState, (Function0) K11, str, c3507s, (PaymentState.$stable << 6) | ((i12 >> 6) & 896) | ((i12 >> 3) & 57344), 0);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.j(text, z5, onClick, designTokens, paymentState, str, i10);
        }
    }

    public static final void b(final DiComponent di2, boolean z5, Function0 function0, final boolean z6, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        boolean z10;
        final Function0 function02;
        C3507s c3507s;
        final V3.L l10;
        Intrinsics.d(di2, "di");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1411889012);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s2.f(di2) : c3507s2.h(di2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            z10 = z5;
            i11 |= c3507s2.g(z10) ? 32 : 16;
        } else {
            z10 = z5;
        }
        if ((i10 & 384) == 0) {
            function02 = function0;
            i11 |= c3507s2.h(function02) ? 256 : 128;
        } else {
            function02 = function0;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.g(z6) ? 2048 : 1024;
        }
        if (c3507s2.N(i11 & 1, (i11 & 1171) != 1170)) {
            V3.L K5 = Ol.d.K(new V3.Y[0], c3507s2);
            q1.t tVar = di2.isRTL() ? q1.t.f54260b : q1.t.f54259a;
            com.checkout.components.rememberme.model.i iVar = com.checkout.components.rememberme.model.i.INSTANCE;
            boolean h6 = ((i11 & 14) == 4 || ((i11 & 8) != 0 && c3507s2.h(di2))) | ((i11 & 112) == 32) | c3507s2.h(K5) | ((i11 & 896) == 256) | ((i11 & 7168) == 2048) | c3507s2.d(tVar.ordinal());
            Object K9 = c3507s2.K();
            if (h6 || K9 == C3498n.f45850a) {
                final boolean z11 = z10;
                l10 = K5;
                final q1.t tVar2 = tVar;
                Function1 function1 = new Function1() { // from class: J9.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        I NavHost = (I) obj;
                        Intrinsics.d(NavHost, "$this$NavHost");
                        final DiComponent diComponent = di2;
                        final boolean z12 = z11;
                        final L l11 = L.this;
                        final Function0 function03 = function02;
                        final boolean z13 = z6;
                        C4557b c4557b = new C4557b(true, -505854771, new Kj.o() { // from class: J9.d
                            @Override // Kj.o
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                F9.c config;
                                InterfaceC0049s composable = (InterfaceC0049s) obj2;
                                C0983m it = (C0983m) obj3;
                                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj4;
                                ((Integer) obj5).getClass();
                                Intrinsics.d(composable, "$this$composable");
                                Intrinsics.d(it, "it");
                                DiComponent diComponent2 = DiComponent.this;
                                B9.c styleProvider = diComponent2.styleProvider();
                                Z9.g a2 = Z9.g.a((Z9.g) styleProvider.f1704i.getValue(), styleProvider.f1696a.a(z12 ? R.string.cko_remember_me_implicit_consent_terms_flow : R.string.cko_remember_me_implicit_consent_terms), null, 14);
                                W9.p pVar = new W9.p((C1138d) styleProvider.f1699d.a(a2), V9.h.b(a2));
                                C3507s c3507s3 = (C3507s) interfaceC3500o2;
                                L l12 = l11;
                                boolean h10 = c3507s3.h(l12);
                                Object K10 = c3507s3.K();
                                Object obj6 = C3498n.f45850a;
                                if (h10 || K10 == obj6) {
                                    K10 = new I9.a(l12, 2);
                                    c3507s3.g0(K10);
                                }
                                Function0 function04 = (Function0) K10;
                                boolean h11 = c3507s3.h(l12);
                                Object K11 = c3507s3.K();
                                if (h11 || K11 == obj6) {
                                    K11 = new I9.a(l12, 3);
                                    c3507s3.g0(K11);
                                }
                                Function0 function05 = (Function0) K11;
                                boolean z14 = z13 && ((config = diComponent2.config()) == null || !config.f5011h);
                                F9.c config2 = diComponent2.config();
                                boolean z15 = config2 != null ? config2.f5008e : true;
                                CheckoutKMPRememberMe kmpRememberMe = diComponent2.kmpRememberMe();
                                DesignTokens designTokens = diComponent2.designTokens();
                                W9.p e10 = diComponent2.styleProvider().e();
                                boolean h12 = c3507s3.h(l12);
                                Object K12 = c3507s3.K();
                                if (h12 || K12 == obj6) {
                                    K12 = new I9.a(l12, 4);
                                    c3507s3.g0(K12);
                                }
                                AbstractC2093y.c(pVar, function04, function05, function03, z14, z15, kmpRememberMe, designTokens, e10, (Function0) K12, c3507s3, (CheckoutKMPRememberMe.$stable << 18) | (DesignTokens.$stable << 21));
                                return Unit.INSTANCE;
                            }
                        });
                        List emptyList = CollectionsKt.emptyList();
                        Z z14 = NavHost.f16594g;
                        z14.getClass();
                        W3.j jVar = new W3.j((W3.i) z14.b(com.bumptech.glide.d.A(W3.i.class)), kotlin.jvm.internal.w.f50902a.b(com.checkout.components.rememberme.model.i.class), c4557b);
                        Iterator it = emptyList.iterator();
                        while (it.hasNext()) {
                            jVar.b((V3.A) it.next());
                        }
                        NavHost.f16597j.add(jVar.a());
                        jc.g.R(NavHost, l11);
                        jc.g.C(NavHost, l11, diComponent, tVar2);
                        return Unit.INSTANCE;
                    }
                };
                c3507s2.g0(function1);
                K9 = function1;
            } else {
                l10 = K5;
            }
            c3507s = c3507s2;
            Ol.l.d(l10, iVar, null, null, null, null, null, null, null, (Function1) K9, c3507s, 48);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new I9.j(di2, z5, function0, z6, i10, 1);
        }
    }

    public static final void c(final W9.p pVar, final Function0 onTermsClick, final Function0 onPrivacyNoticeClick, final Function0 function0, final boolean z5, final boolean z6, final CheckoutKMPRememberMe kmpRememberMe, final DesignTokens designTokens, final W9.p pVar2, final Function0 onCheckoutInfoClick, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        Intrinsics.d(onTermsClick, "onTermsClick");
        Intrinsics.d(onPrivacyNoticeClick, "onPrivacyNoticeClick");
        Intrinsics.d(kmpRememberMe, "kmpRememberMe");
        Intrinsics.d(onCheckoutInfoClick, "onCheckoutInfoClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(376861906);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(onTermsClick) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(onPrivacyNoticeClick) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(function0) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.g(z5) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.g(z6) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= (2097152 & i10) == 0 ? c3507s.f(kmpRememberMe) : c3507s.h(kmpRememberMe) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= (16777216 & i10) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= (134217728 & i10) == 0 ? c3507s.f(pVar2) : c3507s.h(pVar2) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i11 |= c3507s.h(onCheckoutInfoClick) ? 536870912 : 268435456;
        }
        int i12 = i11;
        if (c3507s.N(i12 & 1, (306783379 & i12) != 306783378)) {
            FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
            C0475s a2 = I.r.a(AbstractC0467j.f6827c, C4822c.m, c3507s, 0);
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
            C3474b.q(c3507s, c2, C0876k.f14847d);
            float f6 = 24;
            C4834o c4834o = C4834o.f54997a;
            int i13 = i12 << 3;
            D9.f.a(androidx.compose.foundation.layout.b.g(c4834o, f6, BitmapDescriptorFactory.HUE_RED, 2), pVar, onTermsClick, onPrivacyNoticeClick, function0, c3507s, 6 | (i13 & 112) | (i13 & 896) | (i13 & 7168) | (i13 & 57344), 0);
            if (z5) {
                c3507s.W(1108457811);
                int i14 = i12 >> 12;
                kotlin.jvm.internal.j.f(f6, z6, kmpRememberMe, designTokens, pVar2, onCheckoutInfoClick, c3507s, (i14 & 112) | 6 | (CheckoutKMPRememberMe.$stable << 6) | (i14 & 896) | (DesignTokens.$stable << 9) | (i14 & 7168) | (i14 & 57344) | (i14 & 458752));
                c3507s = c3507s;
                c3507s.p(false);
            } else {
                c3507s.W(1108872932);
                AbstractC0461d.a(c3507s, androidx.compose.foundation.layout.c.b(c4834o, f6));
                c3507s.p(false);
            }
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: J9.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    AbstractC2093y.c(W9.p.this, onTermsClick, onPrivacyNoticeClick, function0, z5, z6, kmpRememberMe, designTokens, pVar2, onCheckoutInfoClick, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void d(q1.t layoutDirection, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(layoutDirection, "layoutDirection");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1490663745);
        int i11 = (c3507s.d(layoutDirection.ordinal()) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            C3474b.a(AbstractC0931u0.n.a(layoutDirection), p0.h.d(-1614029953, new L.H(c4557b, 1), c3507s), c3507s, 56);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Aj.b(layoutDirection, c4557b, i10, 8);
        }
    }

    public static final void e(boolean z5, Function2 function2, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-642000585);
        int i11 = (c3507s.g(z5) ? 4 : 2) | i10 | (c3507s.h(function2) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            Object obj = (Y3.d) c3507s.j(Z3.a.f19147a);
            if (obj == null) {
                c3507s.W(950836184);
                View view = (View) c3507s.j(AndroidCompositionLocals_androidKt.f21103f);
                Intrinsics.d(view, "<this>");
                while (true) {
                    if (view == null) {
                        obj = null;
                        break;
                    }
                    Object tag = view.getTag(R.id.view_tree_navigation_event_dispatcher_owner);
                    Y3.d dVar = tag instanceof Y3.d ? (Y3.d) tag : null;
                    if (dVar != null) {
                        obj = dVar;
                        break;
                    } else {
                        Object y6 = Zl.b.y(view);
                        view = y6 instanceof View ? (View) y6 : null;
                    }
                }
                c3507s.p(false);
            } else {
                c3507s.W(950834231);
                c3507s.p(false);
            }
            if (obj == null) {
                c3507s.W(1512740606);
                obj = (InterfaceC3078D) c3507s.j(AbstractC3228d.f44260a);
                if (obj == null) {
                    c3507s.W(1208426157);
                    View view2 = (View) c3507s.j(AndroidCompositionLocals_androidKt.f21103f);
                    Intrinsics.d(view2, "<this>");
                    while (true) {
                        if (view2 == null) {
                            obj = null;
                            break;
                        }
                        Object tag2 = view2.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                        InterfaceC3078D interfaceC3078D = tag2 instanceof InterfaceC3078D ? (InterfaceC3078D) tag2 : null;
                        if (interfaceC3078D != null) {
                            obj = interfaceC3078D;
                            break;
                        } else {
                            Object y10 = Zl.b.y(view2);
                            view2 = y10 instanceof View ? (View) y10 : null;
                        }
                    }
                    c3507s.p(false);
                } else {
                    c3507s.W(1208423708);
                    c3507s.p(false);
                }
                if (obj == null) {
                    c3507s.W(1208428160);
                    Object obj2 = (Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b);
                    while (true) {
                        if (!(obj2 instanceof ContextWrapper)) {
                            obj2 = null;
                            break;
                        } else if (obj2 instanceof InterfaceC3078D) {
                            break;
                        } else {
                            obj2 = ((ContextWrapper) obj2).getBaseContext();
                        }
                    }
                    obj = (InterfaceC3078D) obj2;
                    c3507s.p(false);
                } else {
                    c3507s.W(1208423789);
                    c3507s.p(false);
                }
                c3507s.p(false);
            } else {
                c3507s.W(1512737723);
                c3507s.p(false);
            }
            if (obj == null) {
                throw new IllegalStateException("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
            }
            boolean f6 = c3507s.f(obj);
            Object K5 = c3507s.K();
            h0.W w6 = C3498n.f45850a;
            if (f6 || K5 == w6) {
                Y3.d dVar2 = obj instanceof Y3.d ? (Y3.d) obj : null;
                Y3.c navigationEventDispatcher = dVar2 != null ? dVar2.getNavigationEventDispatcher() : null;
                InterfaceC3078D interfaceC3078D2 = obj instanceof InterfaceC3078D ? (InterfaceC3078D) obj : null;
                K5 = new C3325b(navigationEventDispatcher, interfaceC3078D2 != null ? interfaceC3078D2.getOnBackPressedDispatcher() : null);
                c3507s.g0(K5);
            }
            C3325b c3325b = (C3325b) K5;
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = C3474b.k(c3507s);
                c3507s.g0(K9);
            }
            dl.G g8 = (dl.G) K9;
            long j10 = c3507s.f45926T;
            boolean f10 = c3507s.f(c3325b) | c3507s.e(j10);
            Object K10 = c3507s.K();
            if (f10 || K10 == w6) {
                K10 = new C3227c(g8, new C3229e(obj, j10));
                c3507s.g0(K10);
            }
            C3227c c3227c = (C3227c) K10;
            c3507s.W(-348514256);
            boolean h6 = c3507s.h(c3227c) | c3507s.h(function2);
            Object K11 = c3507s.K();
            if (h6 || K11 == w6) {
                K11 = new U.l(24, c3227c, function2);
                c3507s.g0(K11);
            }
            C3474b.h((Function0) K11, c3507s);
            Boolean valueOf = Boolean.valueOf(z5);
            int i12 = i11 & 14;
            boolean h10 = c3507s.h(c3227c) | (i12 == 4);
            Object K12 = c3507s.K();
            if (h10 || K12 == w6) {
                K12 = new C0377b(z5, 1, c3227c);
                c3507s.g0(K12);
            }
            AbstractC4689c.a(valueOf, c3227c, null, (Function1) K12, c3507s, i12);
            boolean h11 = c3507s.h(c3325b) | c3507s.h(c3227c);
            Object K13 = c3507s.K();
            if (h11 || K13 == w6) {
                K13 = new W7.h(8, c3325b, c3227c);
                c3507s.g0(K13);
            }
            C3474b.c(c3325b, c3227c, (Function1) K13, c3507s);
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3230f(z5, function2, i10);
        }
    }

    public static StoredCardInstrument f(List list, Function1 function1) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            StoredCardInstrument storedCardInstrument = (StoredCardInstrument) obj2;
            String instrumentReference = storedCardInstrument.getInstrumentReference();
            if (instrumentReference != null && !StringsKt.G1(instrumentReference) && ((C4217c) function1.invoke(storedCardInstrument)).a()) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i10);
            i10++;
            if (Intrinsics.areEqual(((StoredCardInstrument) obj).isDefault(), Boolean.TRUE)) {
                break;
            }
        }
        StoredCardInstrument storedCardInstrument2 = (StoredCardInstrument) obj;
        return storedCardInstrument2 == null ? (StoredCardInstrument) CollectionsKt.L(arrayList) : storedCardInstrument2;
    }

    public static String g(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == BitmapDescriptorFactory.HUE_RED) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static String h(String str) {
        return Rh.C.p("SecurityComp10200303: ", str);
    }

    public static final void i(Y9.a state, C1135a style, Function0 goToPickerScreen, String defaultText, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Intrinsics.d(state, "state");
        Y9.b bVar = state.f18687a;
        Intrinsics.d(style, "style");
        Intrinsics.d(goToPickerScreen, "goToPickerScreen");
        Intrinsics.d(defaultText, "defaultText");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-160693908);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(state) : c3507s.h(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(style) : c3507s.h(style) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(goToPickerScreen) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.f(defaultText) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            boolean z5 = ((CharSequence) bVar.f18689a.getValue()).length() == 0;
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = androidx.compose.runtime.d.j(defaultText);
                c3507s.g0(K5);
            }
            InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
            Y9.a aVar = !z5 ? state : null;
            if (aVar == null) {
                aVar = Y9.a.a(state, Y9.b.a(bVar, interfaceC3475b0, null, 30));
            }
            za.i.d(aVar, style, goToPickerScreen, "state_selector", c3507s, (i11 & 112) | 3072 | (i11 & 896));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3564c(state, style, goToPickerScreen, defaultText, i10, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(androidx.lifecycle.r r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof n5.C4341b
            if (r0 == 0) goto L13
            r0 = r6
            n5.b r0 = (n5.C4341b) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            n5.b r0 = new n5.b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f52149l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.jvm.internal.Ref$ObjectRef r5 = r0.f52148k
            androidx.lifecycle.r r0 = r0.f52147j
            kotlin.ResultKt.a(r6)     // Catch: java.lang.Throwable -> L2d
            goto L79
        L2d:
            r6 = move-exception
            goto L8b
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.a(r6)
            androidx.lifecycle.q r6 = r5.b()
            androidx.lifecycle.q r2 = androidx.lifecycle.EnumC1343q.f21743d
            int r6 = r6.compareTo(r2)
            if (r6 < 0) goto L49
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L49:
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            r0.f52147j = r5     // Catch: java.lang.Throwable -> L86
            r0.f52148k = r6     // Catch: java.lang.Throwable -> L86
            r0.m = r3     // Catch: java.lang.Throwable -> L86
            dl.n r2 = new dl.n     // Catch: java.lang.Throwable -> L86
            kotlin.coroutines.Continuation r0 = Bj.g.intercepted(r0)     // Catch: java.lang.Throwable -> L86
            r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L86
            r2.s()     // Catch: java.lang.Throwable -> L86
            n5.c r0 = new n5.c     // Catch: java.lang.Throwable -> L86
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L86
            r6.f50892a = r0     // Catch: java.lang.Throwable -> L86
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L86
            r5.a(r0)     // Catch: java.lang.Throwable -> L86
            java.lang.Object r0 = r2.r()     // Catch: java.lang.Throwable -> L86
            Bj.h.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> L86
            if (r0 != r1) goto L77
            return r1
        L77:
            r0 = r5
            r5 = r6
        L79:
            java.lang.Object r5 = r5.f50892a
            androidx.lifecycle.w r5 = (androidx.lifecycle.InterfaceC1348w) r5
            if (r5 != 0) goto L80
            goto L83
        L80:
            r0.c(r5)
        L83:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L86:
            r0 = move-exception
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L8b:
            java.lang.Object r5 = r5.f50892a
            androidx.lifecycle.w r5 = (androidx.lifecycle.InterfaceC1348w) r5
            if (r5 != 0) goto L92
            goto L95
        L92:
            r0.c(r5)
        L95:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.AbstractC2093y.j(androidx.lifecycle.r, Cj.c):java.lang.Object");
    }

    public static void k(String str, String str2) {
        Log.e(h(str), str2);
    }

    public static final int l(int i10) {
        AbstractC3533l.p(i10, "<this>");
        int d7 = AbstractC3328c.d(i10);
        if (d7 == 0) {
            return 3;
        }
        if (d7 == 1) {
            return 1;
        }
        if (d7 == 2) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static Yj.g m(Yj.c functionClass, boolean z5) {
        int collectionSizeOrDefault;
        String lowerCase;
        Intrinsics.d(functionClass, "functionClass");
        List list = functionClass.f18955k;
        Yj.g gVar = new Yj.g(functionClass, null, 1, z5);
        dk.u s22 = functionClass.s2();
        List emptyList = CollectionsKt.emptyList();
        List emptyList2 = CollectionsKt.emptyList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC1173Q) obj).X() != 2) {
                break;
            }
            arrayList.add(obj);
        }
        al.t N02 = CollectionsKt.N0(arrayList);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(N02, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = N02.iterator();
        while (true) {
            kotlin.collections.w wVar = (kotlin.collections.w) it;
            if (!wVar.f50857a.hasNext()) {
                gVar.i3(null, s22, emptyList, emptyList2, arrayList2, ((InterfaceC1173Q) CollectionsKt.V(list)).m(), 4, AbstractC1196o.f20042e);
                Yj.g gVar2 = gVar;
                gVar2.f42901w = true;
                return gVar2;
            }
            kotlin.collections.v vVar = (kotlin.collections.v) wVar.next();
            int i10 = vVar.f50855a;
            InterfaceC1173Q interfaceC1173Q = (InterfaceC1173Q) vVar.f50856b;
            String b7 = interfaceC1173Q.getName().b();
            Intrinsics.c(b7, "typeParameter.name.asString()");
            if (Intrinsics.areEqual(b7, "T")) {
                lowerCase = "instance";
            } else if (Intrinsics.areEqual(b7, "E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = b7.toLowerCase(Locale.ROOT);
                Intrinsics.c(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            Yj.g gVar3 = gVar;
            C5435f e10 = C5435f.e(lowerCase);
            Qk.F m = interfaceC1173Q.m();
            Intrinsics.c(m, "typeParameter.defaultType");
            ArrayList arrayList3 = arrayList2;
            arrayList3.add(new dk.S(gVar3, null, i10, C1535g.f23178a, e10, m, false, false, false, null, InterfaceC1170N.f20014i0));
            gVar = gVar3;
            arrayList2 = arrayList3;
        }
    }

    public static AccessToken n(Bundle bundle, String applicationId) {
        String string;
        Intrinsics.d(bundle, "bundle");
        Intrinsics.d(applicationId, "applicationId");
        Date Y10 = P4.y.Y(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
        ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
        String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        Date Y11 = P4.y.Y(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
        if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
            return null;
        }
        return new AccessToken(string2, applicationId, string, stringArrayList, null, null, EnumC5330d.FACEBOOK_APPLICATION_SERVICE, Y10, new Date(), Y11, bundle.getString("graph_domain"));
    }

    public static AccessToken o(Collection collection, Bundle bundle, EnumC5330d enumC5330d, String applicationId) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object[] array;
        Intrinsics.d(bundle, "bundle");
        Intrinsics.d(applicationId, "applicationId");
        Date Y10 = P4.y.Y(bundle, "expires_in", new Date());
        String string = bundle.getString("access_token");
        if (string != null) {
            Date Y11 = P4.y.Y(bundle, "data_access_expiration_time", new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            if (string2 != null && string2.length() > 0) {
                Object[] array2 = StringsKt.Q1(string2, new String[]{","}, 0, 6).toArray(new String[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr = (String[]) array2;
                collection = CollectionsKt.z(Arrays.copyOf(strArr, strArr.length));
            }
            String string3 = bundle.getString("denied_scopes");
            if (string3 == null || string3.length() <= 0) {
                arrayList = null;
            } else {
                Object[] array3 = StringsKt.Q1(string3, new String[]{","}, 0, 6).toArray(new String[0]);
                if (array3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr2 = (String[]) array3;
                arrayList = CollectionsKt.z(Arrays.copyOf(strArr2, strArr2.length));
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 == null || string4.length() <= 0) {
                arrayList2 = null;
            } else {
                Object[] array4 = StringsKt.Q1(string4, new String[]{","}, 0, 6).toArray(new String[0]);
                if (array4 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr3 = (String[]) array4;
                arrayList2 = CollectionsKt.z(Arrays.copyOf(strArr3, strArr3.length));
            }
            if (!P4.y.l0(string)) {
                String string5 = bundle.getString("graph_domain");
                String string6 = bundle.getString("signed_request");
                if (string6 == null || string6.length() == 0) {
                    throw new ya.i("Authorization response does not contain the signed_request");
                }
                try {
                    array = StringsKt.Q1(string6, new String[]{"."}, 0, 6).toArray(new String[0]);
                } catch (UnsupportedEncodingException | JSONException unused) {
                }
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr4 = (String[]) array;
                if (strArr4.length == 2) {
                    byte[] data = Base64.decode(strArr4[1], 0);
                    Intrinsics.c(data, "data");
                    String string7 = new JSONObject(new String(data, kotlin.text.a.f50919a)).getString(ChatNotification.USER);
                    Intrinsics.c(string7, "jsonObject.getString(\"user_id\")");
                    return new AccessToken(string, applicationId, string7, collection, arrayList, arrayList2, enumC5330d, Y10, new Date(), Y11, string5);
                }
                throw new ya.i("Failed to retrieve user_id from signed_request");
            }
        }
        return null;
    }

    public static AuthenticationToken p(Bundle bundle, String str) {
        Intrinsics.d(bundle, "bundle");
        String string = bundle.getString("id_token");
        if (string == null || string.length() == 0 || str == null || str.length() == 0) {
            return null;
        }
        try {
            return new AuthenticationToken(string, str);
        } catch (Exception e10) {
            throw new ya.i(e10.getMessage(), e10);
        }
    }

    public static final Qk.U q(Qk.U u, InterfaceC1173Q interfaceC1173Q) {
        if (interfaceC1173Q == null || u.a() == 1) {
            return u;
        }
        if (interfaceC1173Q.X() != u.a()) {
            Dk.c cVar = new Dk.c(u);
            Qk.M.f12994b.getClass();
            return new Qk.V(1, new Dk.a(u, cVar, false, Qk.M.f12995c));
        }
        if (!u.c()) {
            return new Qk.V(u.b());
        }
        Pk.b NO_LOCKS = Pk.l.f12504e;
        Intrinsics.c(NO_LOCKS, "NO_LOCKS");
        return new Qk.V(1, new Qk.D(NO_LOCKS, new A.D(2, u)));
    }

    public static void r(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        throw new IOException("Unable to create parent directories of " + file);
    }

    public static boolean s(Context context) {
        Display.HdrCapabilities hdrCapabilities;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null || !display.isHdr() || (hdrCapabilities = display.getHdrCapabilities()) == null) {
            return false;
        }
        for (int i10 : hdrCapabilities.getSupportedHdrTypes()) {
            if (i10 == 1) {
                return true;
            }
        }
        return false;
    }

    public static final KSerializer t(Collection collection, C4417u c4417u) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        Collection collection2 = collection;
        ArrayList H4 = CollectionsKt.H(collection2);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(H4, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = H4.iterator();
        while (it.hasNext()) {
            arrayList.add(A(it.next(), c4417u));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (hashSet.add(((KSerializer) next).getDescriptor().h())) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.size() > 1) {
            StringBuilder sb2 = new StringBuilder("Serializing collections of different element types is not yet supported. Selected serializers: ");
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10);
            ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((KSerializer) it3.next()).getDescriptor().h());
            }
            sb2.append(arrayList3);
            throw new IllegalStateException(sb2.toString().toString());
        }
        KSerializer kSerializer = (KSerializer) CollectionsKt.t0(arrayList2);
        if (kSerializer == null) {
            kSerializer = wl.y0.f57262a;
        }
        if (!kSerializer.getDescriptor().b() && (!(collection2 instanceof Collection) || !collection2.isEmpty())) {
            Iterator it4 = collection2.iterator();
            while (it4.hasNext()) {
                if (it4.next() == null) {
                    return za.f.Z(kSerializer);
                }
            }
        }
        return kSerializer;
    }

    public static final C3411f u(Annotation[] annotationArr, C5432c fqName) {
        Annotation annotation;
        Intrinsics.d(annotationArr, "<this>");
        Intrinsics.d(fqName, "fqName");
        int length = annotationArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                annotation = null;
                break;
            }
            annotation = annotationArr[i10];
            if (Intrinsics.areEqual(AbstractC3410e.a(A2.k.A(A2.k.r(annotation))).b(), fqName)) {
                break;
            }
            i10++;
        }
        if (annotation != null) {
            return new C3411f(annotation);
        }
        return null;
    }

    public static ai.b v(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) list.get(1);
        Object obj2 = list.get(2);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.DatabasePigeonSettings");
        return new ai.b((String) obj, str, (ai.c) obj2);
    }

    public static ci.N w(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapBitmapScaling");
        EnumC1650t0 enumC1650t0 = (EnumC1650t0) obj2;
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Double");
        return new ci.N(str, enumC1650t0, ((Double) obj3).doubleValue(), (Double) list.get(3), (Double) list.get(4));
    }

    public static C1639n0 x(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformWeightedLatLng>");
        List list2 = (List) obj2;
        C1641o0 c1641o0 = (C1641o0) list.get(2);
        Object obj3 = list.get(3);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue = ((Double) obj3).doubleValue();
        Object obj4 = list.get(4);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
        return new C1639n0(str, list2, c1641o0, doubleValue, ((Long) obj4).longValue(), (Double) list.get(5));
    }

    public static final ArrayList y(Annotation[] annotationArr) {
        Intrinsics.d(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new C3411f(annotation));
        }
        return arrayList;
    }

    public static Method z(String str, Class... clsArr) {
        C4073c g8 = kotlin.jvm.internal.A.g(Shake.class.getDeclaredMethods());
        while (g8.hasNext()) {
            Method method = (Method) g8.next();
            if (Intrinsics.areEqual(method.getName(), str) && method.getParameterTypes().length == clsArr.length) {
                if (clsArr.length == 0) {
                    method.setAccessible(true);
                    return method;
                }
                int length = clsArr.length;
                for (int i10 = 0; i10 < length && Intrinsics.areEqual(method.getParameterTypes()[i10], clsArr[i10]); i10++) {
                    if (i10 == method.getParameterTypes().length - 1) {
                        method.setAccessible(true);
                        return method;
                    }
                }
            }
        }
        return null;
    }
}
