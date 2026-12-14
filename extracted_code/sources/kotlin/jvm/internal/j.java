package kotlin.jvm.internal;

import A.AbstractC0032a;
import A0.M;
import F.Z;
import Fi.D;
import Fi.G;
import I.AbstractC0461d;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.C0475s;
import I.c0;
import M0.C0584c;
import Qk.AbstractC0744z;
import Qk.F;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import Uj.A0;
import Uj.r0;
import a.AbstractC1046a;
import aa.C1138d;
import ak.InterfaceC1168L;
import ak.InterfaceC1179X;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1190i;
import ak.InterfaceC1191j;
import am.C1213b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ci.C1648s0;
import ci.C1652u0;
import ci.T;
import ci.U;
import ci.w0;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.utils.extensions.Utils;
import com.facebook.AccessToken;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.shakebugs.shake.internal.V;
import d9.AbstractC2870b;
import dk.C3013i;
import dk.S;
import dl.L;
import dl.Y;
import e0.AbstractC3106f1;
import e0.C3142v;
import e0.I0;
import e0.N;
import e0.P;
import e0.t1;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import java.io.File;
import java.lang.reflect.Method;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kg.EnumC4041a;
import kk.C4052a;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.C4073c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import z0.C5364b;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class j {
    public static final String A(Throwable th2, Integer num) {
        if (num == null) {
            return "message=".concat(k.X(th2));
        }
        return "httpStatus=" + num + ", message=" + k.X(th2);
    }

    public static ai.q B(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any?>>");
        return new ai.q((String) obj, (List) obj2, (Boolean) list.get(2));
    }

    public static U C(List list) {
        return new U((C1648s0) list.get(0));
    }

    public static w0 D(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraPosition");
        T t9 = (T) obj;
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
        C1652u0 c1652u0 = (C1652u0) obj2;
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
        List list2 = (List) obj3;
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
        List list3 = (List) obj4;
        Object obj5 = list.get(4);
        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
        List list4 = (List) obj5;
        Object obj6 = list.get(5);
        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
        List list5 = (List) obj6;
        Object obj7 = list.get(6);
        Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
        List list6 = (List) obj7;
        Object obj8 = list.get(7);
        Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
        List list7 = (List) obj8;
        Object obj9 = list.get(8);
        Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
        Object obj10 = list.get(9);
        Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
        return new w0(t9, c1652u0, list2, list3, list4, list5, list6, list7, (List) obj9, (List) obj10);
    }

    public static S E(C5435f c5435f, InterfaceC1186e interfaceC1186e) {
        if (c5435f == null) {
            a(19);
            throw null;
        }
        if (interfaceC1186e == null) {
            a(20);
            throw null;
        }
        Collection C9 = interfaceC1186e.C();
        if (C9.size() != 1) {
            return null;
        }
        for (S s6 : ((C3013i) C9.iterator().next()).o0()) {
            if (s6.getName().equals(c5435f)) {
                return s6;
            }
        }
        return null;
    }

    public static final String F(D d7) {
        Intrinsics.d(d7, "<this>");
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        String str = d7.f5178e;
        String str2 = d7.f5179f;
        if (str != null) {
            sb3.append(str);
            if (str2 != null) {
                sb3.append(':');
                sb3.append(str2);
            }
            sb3.append("@");
        }
        sb2.append(sb3.toString());
        sb2.append(d7.f5174a);
        int i10 = d7.f5176c;
        if (i10 != 0 && i10 != d7.c().f5189b) {
            sb2.append(":");
            sb2.append(String.valueOf(d7.f5176c));
        }
        return sb2.toString();
    }

    public static ColorStateList G(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        ColorStateList e10;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (e10 = F1.b.e(context, resourceId)) == null) ? typedArray.getColorStateList(i10) : e10;
    }

    public static ColorStateList H(Context context, com.google.android.gms.auth.api.signin.internal.i iVar, int i10) {
        int resourceId;
        ColorStateList e10;
        TypedArray typedArray = (TypedArray) iVar.f28678c;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (e10 = F1.b.e(context, resourceId)) == null) ? iVar.x(i10) : e10;
    }

    public static Drawable I(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        Drawable D10;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (D10 = Hf.c.D(context, resourceId)) == null) ? typedArray.getDrawable(i10) : D10;
    }

    public static final String J(D d7) {
        List list = d7.f5181h;
        return list.isEmpty() ? "" : list.size() == 1 ? ((CharSequence) CollectionsKt.J(list)).length() == 0 ? "/" : (String) CollectionsKt.J(list) : CollectionsKt.T(list, "/", null, null, null, 62);
    }

    public static final AbstractC0744z K(InterfaceC1184c interfaceC1184c) {
        dk.u A02 = interfaceC1184c.A0();
        dk.u x02 = interfaceC1184c.x0();
        if (A02 != null) {
            return A02.getType();
        }
        if (x02 != null) {
            if (interfaceC1184c instanceof InterfaceC1190i) {
                return x02.getType();
            }
            InterfaceC1191j j10 = interfaceC1184c.j();
            InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
            if (interfaceC1186e != null) {
                return interfaceC1186e.m();
            }
        }
        return null;
    }

    public static String L(String str) {
        EnumC4041a enumC4041a = EnumC4041a.f50664a;
        if (Intrinsics.areEqual(str, "aacLc") || Intrinsics.areEqual(str, "aacEld") || Intrinsics.areEqual(str, "aacHe")) {
            return "audio/mp4a-latm";
        }
        if (Intrinsics.areEqual(str, "amrNb")) {
            return "audio/3gpp";
        }
        if (Intrinsics.areEqual(str, "amrWb")) {
            return "audio/amr-wb";
        }
        if (Intrinsics.areEqual(str, "wav") || Intrinsics.areEqual(str, "pcm16bits")) {
            return "audio/raw";
        }
        if (Intrinsics.areEqual(str, "opus")) {
            return "audio/opus";
        }
        if (Intrinsics.areEqual(str, "flac")) {
            return "audio/flac";
        }
        return null;
    }

    public static final Bi.b M(Ci.c cVar) {
        Intrinsics.d(cVar, "<this>");
        return cVar.b().c();
    }

    public static final Method N(Class cls, InterfaceC1184c descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            Intrinsics.c(declaredMethod, "{\n        getDeclaredMet…LINE_CLASS_MEMBERS)\n    }");
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new r0("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    public static void O(boolean z5, String str, Object... objArr) {
        if (!z5) {
            throw new AssertionError("hardAssert failed: ".concat(String.format(str, objArr)));
        }
    }

    public static void P(char c2) {
        String hexString = Integer.toHexString(c2);
        throw new IllegalArgumentException("Illegal character: " + c2 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    public static Y Q(long j10, Runnable runnable, Aj.k kVar) {
        return L.f42954a.a(j10, runnable, kVar);
    }

    public static boolean R(int i10, Rect rect, Rect rect2) {
        if (i10 == 17) {
            int i11 = rect.right;
            int i12 = rect2.right;
            return (i11 > i12 || rect.left >= i12) && rect.left > rect2.left;
        }
        if (i10 == 33) {
            int i13 = rect.bottom;
            int i14 = rect2.bottom;
            return (i13 > i14 || rect.top >= i14) && rect.top > rect2.top;
        }
        if (i10 == 66) {
            int i15 = rect.left;
            int i16 = rect2.left;
            return (i15 < i16 || rect.right <= i16) && rect.right < rect2.right;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        return (i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom;
    }

    public static boolean S(char c2) {
        return c2 >= '0' && c2 <= '9';
    }

    public static boolean T(String str) {
        if (str != null) {
            if (!Intrinsics.areEqual(str, "audio/raw")) {
                C4073c g8 = A.g(new MediaCodecList(0).getCodecInfos());
                while (g8.hasNext()) {
                    MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) g8.next();
                    if (mediaCodecInfo.isEncoder()) {
                        C4073c g9 = A.g(mediaCodecInfo.getSupportedTypes());
                        while (g9.hasNext()) {
                            if (kotlin.text.p.e1((String) g9.next(), str, true)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean U(char c2) {
        return c2 >= 128 && c2 <= 255;
    }

    public static boolean V(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean W(char c2) {
        if (c2 == '\r' || c2 == '*' || c2 == '>' || c2 == ' ') {
            return true;
        }
        if (c2 < '0' || c2 > '9') {
            return c2 >= 'A' && c2 <= 'Z';
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0193, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a9, code lost:
    
        return 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b3, code lost:
    
        return 3;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int X(java.lang.CharSequence r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.j.X(java.lang.CharSequence, int, int):int");
    }

    public static int Y(int i10, Rect rect, Rect rect2) {
        int i11;
        int i12;
        if (i10 == 17) {
            i11 = rect.left;
            i12 = rect2.right;
        } else if (i10 == 33) {
            i11 = rect.top;
            i12 = rect2.bottom;
        } else if (i10 == 66) {
            i11 = rect2.left;
            i12 = rect.right;
        } else {
            if (i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i11 = rect2.top;
            i12 = rect.bottom;
        }
        return Math.max(0, i11 - i12);
    }

    public static int Z(int i10, Rect rect, Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static /* synthetic */ void a(int i10) {
        String str = i10 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 18 ? 3 : 2];
        switch (i10) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 == 18) {
            throw new IllegalStateException(format);
        }
    }

    public static final ya.v a0(AccessToken accessToken, Uri uri, Na.U u) {
        String path = uri.getPath();
        boolean equalsIgnoreCase = "file".equalsIgnoreCase(uri.getScheme());
        ya.z zVar = ya.z.f58475b;
        if (equalsIgnoreCase && path != null) {
            GraphRequest$ParcelableResourceWithMimeType graphRequest$ParcelableResourceWithMimeType = new GraphRequest$ParcelableResourceWithMimeType(ParcelFileDescriptor.open(new File(path), 268435456));
            Bundle bundle = new Bundle(1);
            bundle.putParcelable("file", graphRequest$ParcelableResourceWithMimeType);
            return new ya.v(accessToken, "me/staging_resources", bundle, zVar, u);
        }
        if (!RemoteMessageConst.Notification.CONTENT.equalsIgnoreCase(uri.getScheme())) {
            throw new ya.i("The image Uri must be either a file:// or content:// Uri");
        }
        GraphRequest$ParcelableResourceWithMimeType graphRequest$ParcelableResourceWithMimeType2 = new GraphRequest$ParcelableResourceWithMimeType(uri);
        Bundle bundle2 = new Bundle(1);
        bundle2.putParcelable("file", graphRequest$ParcelableResourceWithMimeType2);
        return new ya.v(accessToken, "me/staging_resources", bundle2, zVar, u);
    }

    public static final void b(String url, Function0 function0, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s;
        Function0 onDismiss = function0;
        Intrinsics.d(url, "url");
        Intrinsics.d(onDismiss, "onDismiss");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(931905460);
        int i11 = i10 | (c3507s2.f(url) ? 4 : 2) | (c3507s2.h(onDismiss) ? 32 : 16) | 384;
        if (c3507s2.N(i11 & 1, (i11 & 147) != 146)) {
            Context context = (Context) c3507s2.j(AndroidCompositionLocals_androidKt.f21099b);
            Object K5 = c3507s2.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = new S9.f();
                c3507s2.g0(K5);
            }
            S9.f fVar = (S9.f) K5;
            c3507s2.W(-2087004417);
            t1 f6 = I0.f(false, c3507s2, 6, 2);
            c3507s2.p(false);
            boolean f10 = c3507s2.f(fVar) | ((i11 & 14) == 4);
            Object K9 = c3507s2.K();
            Continuation continuation = null;
            if (f10 || K9 == w6) {
                K9 = new Qg.g(fVar, url, continuation, 22);
                c3507s2.g0(K9);
            }
            C3474b.f(c3507s2, url, (Function2) K9);
            boolean f11 = c3507s2.f(f6) | c3507s2.f(fVar);
            Object K10 = c3507s2.K();
            if (f11 || K10 == w6) {
                K10 = new V(f6, fVar, continuation, 29);
                c3507s2.g0(K10);
            }
            C3474b.f(c3507s2, f6, (Function2) K10);
            float f12 = 24;
            c3507s = c3507s2;
            onDismiss = function0;
            I0.a(onDismiss, androidx.compose.ui.platform.a.a(C4834o.f54997a, "webview_bottom_sheet"), f6, BitmapDescriptorFactory.HUE_RED, O.g.c(f12, f12), ((N) c3507s2.j(P.f43390a)).f43354p, 0L, BitmapDescriptorFactory.HUE_RED, 0L, null, null, null, p0.h.d(1500604177, new J9.m(url, function0, fVar, context, 2), c3507s2), c3507s, ((i11 >> 3) & 14) | 48);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Aj.b(url, onDismiss, i10, 9);
        }
    }

    public static String b0(List list) {
        if (list.isEmpty()) {
            return "/";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        boolean z5 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!z5) {
                sb2.append("/");
            }
            sb2.append(str);
            z5 = false;
        }
        return sb2.toString();
    }

    public static final void c(final C1213b iconRes, final c9.c designTokens, final String buttonText, final Function0 onClick, final long j10, final InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, final int i10) {
        Intrinsics.d(iconRes, "iconRes");
        Intrinsics.d(designTokens, "designTokens");
        Intrinsics.d(buttonText, "buttonText");
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1286259875);
        int i11 = i10 | (c3507s.f(iconRes) ? 4 : 2) | (c3507s.f(buttonText) ? 256 : 128) | (c3507s.h(onClick) ? 2048 : 1024) | (c3507s.e(j10) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        if (c3507s.N(i11 & 1, (74899 & i11) != 74898)) {
            InterfaceC4837r d7 = interfaceC4837r.d(androidx.compose.foundation.layout.c.f20740a);
            c9.a aVar = designTokens.f23616d;
            float f6 = 16;
            float f10 = 12;
            AbstractC3106f1.a(onClick, d7, false, O.g.b(aVar.f23598c, aVar.f23599d, aVar.f23597b, aVar.f23596a), new C3142v(j10, AbstractC2870b.f(designTokens), AbstractC2870b.c(designTokens), AbstractC2870b.c(designTokens)), null, new c0(f6, f10, f6, f10), p0.h.d(609472179, new J9.o(iconRes, designTokens, buttonText, 2), c3507s), c3507s, ((i11 >> 9) & 14) | 817889280, 356);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2(designTokens, buttonText, onClick, j10, interfaceC4837r, i10) { // from class: f9.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c9.c f44624b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f44625c;

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f44626d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f44627e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ InterfaceC4837r f44628f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int t9 = C3474b.t(196657);
                    j.c(C1213b.this, this.f44624b, this.f44625c, this.f44626d, this.f44627e, this.f44628f, (InterfaceC3500o) obj, t9);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void c0(float[] fArr, float[] fArr2, int i10, float[] fArr3) {
        if (i10 == 0) {
            P0.a.a("At least one point must be provided");
        }
        int i11 = 2 >= i10 ? i10 - 1 : 2;
        int i12 = i11 + 1;
        float[][] fArr4 = new float[i12][];
        for (int i13 = 0; i13 < i12; i13++) {
            fArr4[i13] = new float[i10];
        }
        for (int i14 = 0; i14 < i10; i14++) {
            fArr4[0][i14] = 1.0f;
            for (int i15 = 1; i15 < i12; i15++) {
                fArr4[i15][i14] = fArr4[i15 - 1][i14] * fArr[i14];
            }
        }
        float[][] fArr5 = new float[i12][];
        for (int i16 = 0; i16 < i12; i16++) {
            fArr5[i16] = new float[i10];
        }
        float[][] fArr6 = new float[i12][];
        for (int i17 = 0; i17 < i12; i17++) {
            fArr6[i17] = new float[i12];
        }
        int i18 = 0;
        while (i18 < i12) {
            float[] destination = fArr5[i18];
            float[] fArr7 = fArr4[i18];
            Intrinsics.d(fArr7, "<this>");
            Intrinsics.d(destination, "destination");
            System.arraycopy(fArr7, 0, destination, 0, i10);
            for (int i19 = 0; i19 < i18; i19++) {
                float[] fArr8 = fArr5[i19];
                float y6 = y(destination, fArr8);
                for (int i20 = 0; i20 < i10; i20++) {
                    destination[i20] = destination[i20] - (fArr8[i20] * y6);
                }
            }
            float sqrt = (float) Math.sqrt(y(destination, destination));
            if (sqrt < 1.0E-6f) {
                sqrt = 1.0E-6f;
            }
            float f6 = 1.0f / sqrt;
            for (int i21 = 0; i21 < i10; i21++) {
                destination[i21] = destination[i21] * f6;
            }
            float[] fArr9 = fArr6[i18];
            int i22 = 0;
            while (i22 < i12) {
                fArr9[i22] = i22 < i18 ? BitmapDescriptorFactory.HUE_RED : y(destination, fArr4[i22]);
                i22++;
            }
            i18++;
        }
        for (int i23 = i11; -1 < i23; i23--) {
            float y10 = y(fArr5[i23], fArr2);
            float[] fArr10 = fArr6[i23];
            int i24 = i23 + 1;
            if (i24 <= i11) {
                int i25 = i11;
                while (true) {
                    y10 -= fArr10[i25] * fArr3[i25];
                    if (i25 != i24) {
                        i25--;
                    }
                }
            }
            fArr3[i23] = y10 / fArr10[i23];
        }
    }

    public static final void d(DesignTokens designTokens, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(156193474);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            float f6 = 1;
            AbstractC0461d.a(c3507s, androidx.compose.foundation.layout.c.b(C4834o.f54997a, f6).d(androidx.compose.foundation.layout.c.f20740a).d(new BorderModifierNodeElement(f6, new A0.T(M.d(Utils.INSTANCE.borderColor(designTokens))), M.f243a)));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new L9.a(designTokens, i10, 0);
        }
    }

    public static LinkedHashSet d0(C5435f c5435f, Collection collection, Collection collection2, InterfaceC1186e interfaceC1186e, Mk.l lVar, Ck.m mVar, boolean z5) {
        if (c5435f == null) {
            a(12);
            throw null;
        }
        if (collection == null) {
            a(13);
            throw null;
        }
        if (collection2 == null) {
            a(14);
            throw null;
        }
        if (interfaceC1186e == null) {
            a(15);
            throw null;
        }
        if (lVar == null) {
            a(16);
            throw null;
        }
        if (mVar == null) {
            a(17);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        mVar.h(c5435f, collection, collection2, interfaceC1186e, new C4052a(lVar, linkedHashSet, z5));
        return linkedHashSet;
    }

    public static final void e(C1138d style, Y9.d state, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(style, "style");
        Intrinsics.d(state, "state");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1362362208);
        int i11 = (c3507s.f(style) ? 4 : 2) | i10 | (c3507s.f(state) ? 32 : 16) | (c3507s.f(interfaceC4837r) ? 256 : 128);
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            InterfaceC4837r d7 = interfaceC4837r.d(androidx.compose.foundation.layout.c.f20740a);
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
            C3474b.q(c3507s, d8, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            Ol.d.c(style, state, c3507s, i11 & 126);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.i(style, state, interfaceC4837r, i10, 11);
        }
    }

    public static LinkedHashSet e0(C5435f c5435f, AbstractCollection abstractCollection, Collection collection, InterfaceC1186e interfaceC1186e, Mk.l lVar, Ck.m mVar) {
        if (c5435f == null) {
            a(0);
            throw null;
        }
        if (collection == null) {
            a(2);
            throw null;
        }
        if (interfaceC1186e == null) {
            a(3);
            throw null;
        }
        if (lVar == null) {
            a(4);
            throw null;
        }
        if (mVar != null) {
            return d0(c5435f, abstractCollection, collection, interfaceC1186e, lVar, mVar, false);
        }
        a(5);
        throw null;
    }

    public static final void f(final float f6, final boolean z5, final CheckoutKMPRememberMe kmpRememberMe, final DesignTokens designTokens, final W9.p pVar, final Function0 onCheckoutInfoClick, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        boolean z6;
        Intrinsics.d(kmpRememberMe, "kmpRememberMe");
        Intrinsics.d(onCheckoutInfoClick, "onCheckoutInfoClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1816257218);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.c(f6) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            z6 = z5;
            i11 |= c3507s.g(z6) ? 32 : 16;
        } else {
            z6 = z5;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(kmpRememberMe) : c3507s.h(kmpRememberMe) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (32768 & i10) == 0 ? c3507s.f(pVar) : c3507s.h(pVar) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c3507s.h(onCheckoutInfoClick) ? 131072 : 65536;
        }
        if (c3507s.N(i11 & 1, (74899 & i11) != 74898)) {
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
            int compare = Float.compare(f6, 0);
            C4834o c4834o = C4834o.f54997a;
            if (compare > 0) {
                c3507s.W(-1188541493);
                AbstractC0461d.a(c3507s, androidx.compose.foundation.layout.c.b(c4834o, f6));
            } else {
                c3507s.W(1807993942);
            }
            c3507s.p(false);
            int i12 = DesignTokens.$stable;
            d(designTokens, c3507s, ((i11 >> 9) & 14) | i12);
            float f10 = 24;
            int i13 = i11 >> 3;
            AbstractC1046a.e(z6, kmpRememberMe, designTokens, pVar, onCheckoutInfoClick, androidx.compose.foundation.layout.b.h(c4834o, f10, 16, f10, f10), c3507s, (i12 << 6) | (i13 & 14) | 196608 | (CheckoutKMPRememberMe.$stable << 3) | (i13 & 112) | (i13 & 896) | (i13 & 7168) | (i13 & 57344));
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: J9.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    kotlin.jvm.internal.j.f(f6, z5, kmpRememberMe, designTokens, pVar, onCheckoutInfoClick, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static LinkedHashSet f0(C5435f c5435f, Collection collection, AbstractCollection abstractCollection, nk.j jVar, Mk.l lVar, Ck.m mVar) {
        if (c5435f == null) {
            a(6);
            throw null;
        }
        if (collection == null) {
            a(7);
            throw null;
        }
        if (jVar == null) {
            a(9);
            throw null;
        }
        if (lVar == null) {
            a(10);
            throw null;
        }
        if (mVar != null) {
            return d0(c5435f, collection, abstractCollection, jVar, lVar, mVar, true);
        }
        a(11);
        throw null;
    }

    public static final void g(DiComponent di2, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(di2, "di");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-946433188);
        int i11 = (c3507s.f(di2) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            j(di2, p0.h.d(241615779, new J9.w(di2, 1), c3507s), c3507s, (i11 & 14) | 48);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new J9.l(di2, i10, 2);
        }
    }

    public static final void g0(D d7, String value) {
        Intrinsics.d(d7, "<this>");
        Intrinsics.d(value, "value");
        List emptyList = StringsKt.G1(value) ? CollectionsKt.emptyList() : Intrinsics.areEqual(value, "/") ? G.f5184a : CollectionsKt.I0(StringsKt.R1(value, new char[]{'/'}));
        Intrinsics.d(emptyList, "<set-?>");
        d7.f5181h = emptyList;
    }

    public static final void h(boolean z5, CheckoutKMPRememberMe kmpRememberMe, DesignTokens designTokens, W9.p pVar, Function0 onCheckoutInfoClick, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        final Function0 function0;
        final W9.p pVar2;
        final DesignTokens designTokens2;
        final CheckoutKMPRememberMe checkoutKMPRememberMe;
        final boolean z6;
        Intrinsics.d(kmpRememberMe, "kmpRememberMe");
        Intrinsics.d(onCheckoutInfoClick, "onCheckoutInfoClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1046210532);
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
            i11 |= c3507s.h(onCheckoutInfoClick) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if (c3507s.N(i11 & 1, (i11 & 9363) != 9362)) {
            AbstractC1046a.e(z5, kmpRememberMe, designTokens, pVar, onCheckoutInfoClick, androidx.compose.foundation.layout.b.f(C4834o.f54997a, 24, 16), c3507s, (i11 & 14) | 196608 | (CheckoutKMPRememberMe.$stable << 3) | (i11 & 112) | (DesignTokens.$stable << 6) | (i11 & 896) | (i11 & 7168) | (i11 & 57344));
            z6 = z5;
            checkoutKMPRememberMe = kmpRememberMe;
            designTokens2 = designTokens;
            pVar2 = pVar;
            function0 = onCheckoutInfoClick;
        } else {
            function0 = onCheckoutInfoClick;
            pVar2 = pVar;
            designTokens2 = designTokens;
            checkoutKMPRememberMe = kmpRememberMe;
            z6 = z5;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: J9.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    kotlin.jvm.internal.j.h(z6, checkoutKMPRememberMe, designTokens2, pVar2, function0, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static ArrayList h0(String str) {
        ArrayList arrayList = new ArrayList();
        String[] split = str.split("/", -1);
        for (int i10 = 0; i10 < split.length; i10++) {
            if (!split[i10].isEmpty()) {
                arrayList.add(split[i10]);
            }
        }
        return arrayList;
    }

    public static final void i(DiComponent di2, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(di2, "di");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(12259294);
        int i11 = (c3507s.f(di2) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            j(di2, p0.h.d(131843237, new J9.w(di2, 0), c3507s), c3507s, (i11 & 14) | 48);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new J9.l(di2, i10, 1);
        }
    }

    public static String i0(int i10) {
        Object[] objArr = {Integer.valueOf(Color.red(i10)), Integer.valueOf(Color.green(i10)), Integer.valueOf(Color.blue(i10)), Double.valueOf(Color.alpha(i10) / 255.0d)};
        String str = C2.P.f2293a;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    public static final void j(final DiComponent diComponent, final C4557b c4557b, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        C3507s c3507s;
        Object a2;
        V3.L l10;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-648377361);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s2.f(diComponent) : c3507s2.h(diComponent) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.h(c4557b) ? 32 : 16;
        }
        boolean z5 = false;
        if (c3507s2.N(i11 & 1, (i11 & 19) != 18)) {
            F9.c config = diComponent.config();
            if (config != null && config.f5011h) {
                C3497m0 r5 = c3507s2.r();
                if (r5 != null) {
                    final int i12 = 0;
                    r5.f45846d = new Function2() { // from class: J9.z
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i13 = i12;
                            InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                            ((Integer) obj2).getClass();
                            switch (i13) {
                                case 0:
                                    kotlin.jvm.internal.j.j(diComponent, c4557b, interfaceC3500o2, C3474b.t(i10 | 1));
                                    break;
                                default:
                                    kotlin.jvm.internal.j.j(diComponent, c4557b, interfaceC3500o2, C3474b.t(i10 | 1));
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            V3.L K5 = Ol.d.K(new V3.Y[0], c3507s2);
            q1.t tVar = diComponent.isRTL() ? q1.t.f54260b : q1.t.f54259a;
            com.checkout.components.rememberme.model.i iVar = com.checkout.components.rememberme.model.i.INSTANCE;
            boolean h6 = ((i11 & 112) == 32) | c3507s2.h(K5);
            if ((i11 & 14) == 4 || ((i11 & 8) != 0 && c3507s2.h(diComponent))) {
                z5 = true;
            }
            boolean d7 = h6 | z5 | c3507s2.d(tVar.ordinal());
            Object K9 = c3507s2.K();
            if (d7 || K9 == C3498n.f45850a) {
                l10 = K5;
                a2 = new J9.A(l10, diComponent, tVar, c4557b, 0);
                c3507s2.g0(a2);
            } else {
                a2 = K9;
                l10 = K5;
            }
            c3507s = c3507s2;
            Ol.l.d(l10, iVar, null, null, null, null, null, null, null, (Function1) a2, c3507s, 48);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r6 = c3507s.r();
        if (r6 != null) {
            final int i13 = 1;
            r6.f45846d = new Function2() { // from class: J9.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i132 = i13;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                    ((Integer) obj2).getClass();
                    switch (i132) {
                        case 0:
                            kotlin.jvm.internal.j.j(diComponent, c4557b, interfaceC3500o2, C3474b.t(i10 | 1));
                            break;
                        default:
                            kotlin.jvm.internal.j.j(diComponent, c4557b, interfaceC3500o2, C3474b.t(i10 | 1));
                            break;
                    }
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final Class j0(AbstractC0744z abstractC0744z) {
        F f6;
        Intrinsics.d(abstractC0744z, "<this>");
        Class k02 = k0(abstractC0744z.x().j());
        if (k02 == null) {
            return null;
        }
        if (Qk.c0.f(abstractC0744z) && ((f6 = Ck.h.f(abstractC0744z)) == null || Qk.c0.f(f6) || Xj.h.E(f6))) {
            return null;
        }
        return k02;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void k(D d7, StringBuilder sb2) {
        int collectionSizeOrDefault;
        List list;
        sb2.append(d7.c().f5188a);
        String str = d7.c().f5188a;
        switch (str.hashCode()) {
            case -1081572750:
                if (str.equals("mailto")) {
                    StringBuilder sb3 = new StringBuilder();
                    String str2 = d7.f5178e;
                    String str3 = d7.f5179f;
                    if (str2 != null) {
                        sb3.append(str2);
                        if (str3 != null) {
                            sb3.append(':');
                            sb3.append(str3);
                        }
                        sb3.append("@");
                    }
                    CharSequence sb4 = sb3.toString();
                    CharSequence charSequence = d7.f5174a;
                    sb2.append(":");
                    sb2.append(sb4);
                    sb2.append(charSequence);
                    return;
                }
                break;
            case 114715:
                if (str.equals("tel")) {
                    CharSequence charSequence2 = d7.f5174a;
                    sb2.append(":");
                    sb2.append(charSequence2);
                    return;
                }
                break;
            case 3076010:
                if (str.equals("data")) {
                    CharSequence charSequence3 = d7.f5174a;
                    sb2.append(":");
                    sb2.append(charSequence3);
                    return;
                }
                break;
            case 3143036:
                if (str.equals("file")) {
                    CharSequence charSequence4 = d7.f5174a;
                    String J10 = J(d7);
                    sb2.append("://");
                    sb2.append(charSequence4);
                    if (!StringsKt.U1(J10, '/')) {
                        sb2.append('/');
                    }
                    sb2.append((CharSequence) J10);
                    return;
                }
                break;
            case 92611469:
                if (str.equals("about")) {
                    CharSequence charSequence5 = d7.f5174a;
                    sb2.append(":");
                    sb2.append(charSequence5);
                    return;
                }
                break;
        }
        sb2.append("://");
        sb2.append(F(d7));
        String encodedPath = J(d7);
        Fi.q encodedQueryParameters = d7.f5182i;
        boolean z5 = d7.f5175b;
        Intrinsics.d(encodedPath, "encodedPath");
        Intrinsics.d(encodedQueryParameters, "encodedQueryParameters");
        if (!StringsKt.G1(encodedPath) && !kotlin.text.p.m1(encodedPath, "/", false)) {
            sb2.append('/');
        }
        sb2.append((CharSequence) encodedPath);
        if (!((Map) encodedQueryParameters.f1059a).isEmpty() || z5) {
            sb2.append("?");
        }
        Set<Map.Entry> d8 = encodedQueryParameters.d();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : d8) {
            String str4 = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            if (list2.isEmpty()) {
                list = kotlin.collections.o.h(new Pair(str4, null));
            } else {
                List list3 = list2;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Pair(str4, (String) it.next()));
                }
                list = arrayList2;
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, list);
        }
        CollectionsKt.S(arrayList, sb2, ContainerUtils.FIELD_DELIMITER, null, null, new Z(4), 60);
        if (d7.f5180g.length() > 0) {
            sb2.append('#');
            sb2.append(d7.f5180g);
        }
    }

    public static final Class k0(InterfaceC1191j interfaceC1191j) {
        if (!(interfaceC1191j instanceof InterfaceC1186e) || !Ck.h.b(interfaceC1191j)) {
            return null;
        }
        InterfaceC1186e interfaceC1186e = (InterfaceC1186e) interfaceC1191j;
        Class l10 = A0.l(interfaceC1186e);
        if (l10 != null) {
            return l10;
        }
        throw new r0("Class object for the class " + interfaceC1186e.getName() + " cannot be found (classId=" + Gk.e.f((InterfaceC1188g) interfaceC1191j) + ')');
    }

    public static final void l(N0.d dVar, M0.w wVar, long j10) {
        N0.c cVar = (N0.c) dVar.f10481c;
        N0.c cVar2 = (N0.c) dVar.f10480b;
        boolean a2 = M0.v.a(wVar);
        long j11 = wVar.f10027b;
        if (a2) {
            ArraysKt.E(0, r6.length, null, (N0.a[]) cVar2.f10475e);
            cVar2.f10472b = 0;
            ArraysKt.E(0, r6.length, null, (N0.a[]) cVar.f10475e);
            cVar.f10472b = 0;
            dVar.f10479a = 0L;
        }
        if (!M0.v.c(wVar)) {
            List list = wVar.f10036k;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            int i10 = 0;
            for (int size = list.size(); i10 < size; size = size) {
                C0584c c0584c = (C0584c) list.get(i10);
                long j12 = c0584c.f9975a;
                long f6 = C5364b.f(c0584c.f9977c, j10);
                cVar2.a(Float.intBitsToFloat((int) (f6 >> 32)), j12);
                cVar.a(Float.intBitsToFloat((int) (f6 & 4294967295L)), j12);
                i10++;
            }
            long f10 = C5364b.f(wVar.f10037l, j10);
            cVar2.a(Float.intBitsToFloat((int) (f10 >> 32)), j11);
            cVar.a(Float.intBitsToFloat((int) (f10 & 4294967295L)), j11);
        }
        if (M0.v.c(wVar) && j11 - dVar.f10479a > 40) {
            ArraysKt.E(0, r1.length, null, (N0.a[]) cVar2.f10475e);
            cVar2.f10472b = 0;
            ArraysKt.E(0, r2.length, null, (N0.a[]) cVar.f10475e);
            cVar.f10472b = 0;
            dVar.f10479a = 0L;
        }
        dVar.f10479a = j11;
    }

    public static List l0(Throwable th2) {
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        if (r9.bottom <= r11.top) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r8 == 17) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r8 != 66) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        r10 = Y(r8, r9, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r8 == 17) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r8 == 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r8 == 66) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r8 != 130) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        r8 = r11.bottom;
        r9 = r9.bottom;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r10 >= java.lang.Math.max(1, r8 - r9)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        r8 = r11.right;
        r9 = r9.right;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
    
        r8 = r9.top;
        r9 = r11.top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
    
        r8 = r9.left;
        r9 = r11.left;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0032, code lost:
    
        if (r9.right <= r11.left) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0039, code lost:
    
        if (r9.top >= r11.bottom) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0040, code lost:
    
        if (r9.left >= r11.right) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m(int r8, android.graphics.Rect r9, android.graphics.Rect r10, android.graphics.Rect r11) {
        /*
            boolean r0 = n(r8, r9, r10)
            boolean r1 = n(r8, r9, r11)
            if (r1 != 0) goto L75
            if (r0 != 0) goto Le
            goto L75
        Le:
            java.lang.String r0 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1 = 130(0x82, float:1.82E-43)
            r2 = 33
            r3 = 66
            r4 = 17
            r5 = 1
            if (r8 == r4) goto L3c
            if (r8 == r2) goto L35
            if (r8 == r3) goto L2e
            if (r8 != r1) goto L28
            int r6 = r9.bottom
            int r7 = r11.top
            if (r6 > r7) goto L74
            goto L42
        L28:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r0)
            throw r8
        L2e:
            int r6 = r9.right
            int r7 = r11.left
            if (r6 > r7) goto L74
            goto L42
        L35:
            int r6 = r9.top
            int r7 = r11.bottom
            if (r6 < r7) goto L74
            goto L42
        L3c:
            int r6 = r9.left
            int r7 = r11.right
            if (r6 < r7) goto L74
        L42:
            if (r8 == r4) goto L74
            if (r8 != r3) goto L47
            goto L74
        L47:
            int r10 = Y(r8, r9, r10)
            if (r8 == r4) goto L69
            if (r8 == r2) goto L64
            if (r8 == r3) goto L5f
            if (r8 != r1) goto L59
            int r8 = r11.bottom
            int r9 = r9.bottom
        L57:
            int r8 = r8 - r9
            goto L6e
        L59:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r0)
            throw r8
        L5f:
            int r8 = r11.right
            int r9 = r9.right
            goto L57
        L64:
            int r8 = r9.top
            int r9 = r11.top
            goto L57
        L69:
            int r8 = r9.left
            int r9 = r11.left
            goto L57
        L6e:
            int r8 = java.lang.Math.max(r5, r8)
            if (r10 >= r8) goto L75
        L74:
            return r5
        L75:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.j.m(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    public static boolean n(int i10, Rect rect, Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object o(Ci.c r5, java.nio.charset.Charset r6, Cj.c r7) {
        /*
            boolean r0 = r7 instanceof Ci.e
            if (r0 == 0) goto L13
            r0 = r7
            Ci.e r0 = (Ci.e) r0
            int r1 = r0.f2754l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2754l = r1
            goto L18
        L13:
            Ci.e r0 = new Ci.e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f2753k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f2754l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.nio.charset.CharsetDecoder r5 = r0.f2752j
            kotlin.ResultKt.a(r7)
            goto L71
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.a(r7)
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r5, r7)
            Fi.g r7 = jc.g.p(r5)
            r2 = 0
            if (r7 == 0) goto L47
            java.nio.charset.Charset r7 = im.c.j(r7)
            goto L48
        L47:
            r7 = r2
        L48:
            if (r7 != 0) goto L4b
            goto L4c
        L4b:
            r6 = r7
        L4c:
            java.nio.charset.CharsetDecoder r6 = r6.newDecoder()
            pi.f r5 = r5.b()
            kotlin.jvm.internal.x r7 = kotlin.jvm.internal.w.f50902a
            java.lang.Class<pl.i> r4 = pl.InterfaceC4609i.class
            Rj.d r7 = r7.b(r4)
            Rj.y r2 = kotlin.jvm.internal.w.a(r4)     // Catch: java.lang.Throwable -> L60
        L60:
            Qi.a r4 = new Qi.a
            r4.<init>(r7, r2)
            r0.f2752j = r6
            r0.f2754l = r3
            java.lang.Object r7 = r5.a(r4, r0)
            if (r7 != r1) goto L70
            return r1
        L70:
            r5 = r6
        L71:
            if (r7 == 0) goto L7d
            pl.i r7 = (pl.InterfaceC4609i) r7
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r5 = com.bumptech.glide.d.q(r5, r7)
            return r5
        L7d:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "null cannot be cast to non-null type kotlinx.io.Source"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.j.o(Ci.c, java.nio.charset.Charset, Cj.c):java.lang.Object");
    }

    public static int p(long j10) {
        P4.y.h("out of range: %s", j10, (j10 >> 32) == 0);
        return (int) j10;
    }

    public static final Object q(Object obj, InterfaceC1184c interfaceC1184c) {
        AbstractC0744z K5;
        Class j02;
        return (((interfaceC1184c instanceof InterfaceC1168L) && Ck.h.d((InterfaceC1179X) interfaceC1184c)) || (K5 = K(interfaceC1184c)) == null || (j02 = j0(K5)) == null) ? obj : N(j02, interfaceC1184c).invoke(obj, null);
    }

    public static float[] r(int i10, float[] fArr) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int min = Math.min(i10, length);
        float[] fArr2 = new float[i10];
        System.arraycopy(fArr, 0, fArr2, 0, min);
        return fArr2;
    }

    public static final Vj.e s(Vj.e eVar, InterfaceC1184c descriptor, boolean z5) {
        AbstractC0744z K5;
        Intrinsics.d(descriptor, "descriptor");
        if (!Ck.h.a(descriptor)) {
            List o02 = descriptor.o0();
            Intrinsics.c(o02, "descriptor.valueParameters");
            List list = o02;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC0744z type = ((S) it.next()).getType();
                    Intrinsics.c(type, "it.type");
                    if (Ck.h.c(type)) {
                        break;
                    }
                }
            }
            AbstractC0744z returnType = descriptor.getReturnType();
            if ((returnType == null || !Ck.h.c(returnType)) && ((eVar instanceof Vj.d) || (K5 = K(descriptor)) == null || !Ck.h.c(K5))) {
                return eVar;
            }
        }
        return new Vj.u(eVar, descriptor, z5);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096 A[Catch: NumberFormatException -> 0x00aa, LOOP:3: B:25:0x0068->B:35:0x0096, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static I1.c[] t(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.j.t(java.lang.String):I1.c[]");
    }

    public static final long u() {
        return Thread.currentThread().getId();
    }

    public static I1.c[] v(I1.c[] cVarArr) {
        I1.c[] cVarArr2 = new I1.c[cVarArr.length];
        for (int i10 = 0; i10 < cVarArr.length; i10++) {
            cVarArr2[i10] = new I1.c(cVarArr[i10]);
        }
        return cVarArr2;
    }

    public static boolean w(Object obj, Object obj2) {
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
                if (!w(objArr[nextInt], objArr2[nextInt])) {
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
                if (!w(list.get(nextInt2), list2.get(nextInt2))) {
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
            if (!map2.containsKey(entry.getKey()) || !w(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public static boolean x(io.sentry.rrweb.d dVar, String str, ObjectReader objectReader, ILogger iLogger) {
        if (!str.equals("source")) {
            return false;
        }
        io.sentry.rrweb.c cVar = (io.sentry.rrweb.c) objectReader.C0(iLogger, new io.sentry.clientreport.e(6));
        io.sentry.util.a.p(cVar, "");
        dVar.f49474a = cVar;
        return true;
    }

    public static final float y(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f6 = BitmapDescriptorFactory.HUE_RED;
        for (int i10 = 0; i10 < length; i10++) {
            f6 += fArr[i10] * fArr2[i10];
        }
        return f6;
    }

    public static int z(float[] fArr, int[] iArr, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < 6; i11++) {
            int ceil = (int) Math.ceil(fArr[i11]);
            iArr[i11] = ceil;
            if (i10 > ceil) {
                Arrays.fill(bArr, (byte) 0);
                i10 = ceil;
            }
            if (i10 == ceil) {
                bArr[i11] = (byte) (bArr[i11] + 1);
            }
        }
        return i10;
    }

    public abstract void m0(int i10, int i11, byte[] bArr);
}
