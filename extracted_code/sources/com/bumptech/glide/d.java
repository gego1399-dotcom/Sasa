package com.bumptech.glide;

import A0.C0070n;
import A0.M;
import B.C0174z0;
import D.C0230c;
import D.I;
import G0.C0398g;
import I.E;
import Rj.InterfaceC0851g;
import Rj.y;
import Uj.A0;
import Uj.AbstractC0961s;
import Uj.t0;
import V3.AbstractC0990u;
import V3.X;
import V3.Z;
import aa.C1135a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.n0;
import ci.C1635l0;
import com.checkout.address.model.State;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.C2836g;
import d1.L;
import ei.u;
import ei.v;
import gk.C3406a;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.W;
import h7.C3553a;
import hd.J;
import hd.l0;
import i1.w;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.t;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n7.InterfaceC4344b;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import pl.AbstractC4610j;
import pl.AbstractC4611k;
import pl.InterfaceC4609i;
import q1.AbstractC4629a;
import t0.C4834o;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;

/* loaded from: classes3.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static Class f25487a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Context f25488b = null;

    /* renamed from: c, reason: collision with root package name */
    public static int f25489c = 2;

    /* renamed from: d, reason: collision with root package name */
    public static C3406a f25490d;

    public static String A(Class cls) {
        LinkedHashMap linkedHashMap = Z.f16641b;
        String str = (String) linkedHashMap.get(cls);
        if (str == null) {
            X x10 = (X) cls.getAnnotation(X.class);
            str = x10 != null ? x10.value() : null;
            if (str == null || str.length() <= 0) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
            }
            linkedHashMap.put(cls, str);
        }
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static final C2836g B(w wVar) {
        C2836g c2836g = wVar.f46637a;
        long j10 = wVar.f46638b;
        c2836g.getClass();
        return c2836g.subSequence(L.f(j10), L.e(j10));
    }

    public static final C2836g C(w wVar, int i10) {
        C2836g c2836g = wVar.f46637a;
        long j10 = wVar.f46638b;
        return c2836g.subSequence(L.e(j10), Math.min(L.e(j10) + i10, wVar.f46637a.f41673b.length()));
    }

    public static final C2836g D(w wVar, int i10) {
        C2836g c2836g = wVar.f46637a;
        long j10 = wVar.f46638b;
        return c2836g.subSequence(Math.max(0, L.f(j10) - i10), L.f(j10));
    }

    public static SimpleDateFormat E(int i10, int i11) {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (i10 == 0) {
            str = "EEEE, MMMM d, yyyy";
        } else if (i10 == 1) {
            str = "MMMM d, yyyy";
        } else if (i10 == 2) {
            str = "MMM d, yyyy";
        } else {
            if (i10 != 3) {
                throw new IllegalArgumentException(j0.f.f(i10, "Unknown DateFormat style: "));
            }
            str = "M/d/yy";
        }
        sb2.append(str);
        sb2.append(" ");
        if (i11 == 0 || i11 == 1) {
            str2 = "h:mm:ss a z";
        } else if (i11 == 2) {
            str2 = "h:mm:ss a";
        } else {
            if (i11 != 3) {
                throw new IllegalArgumentException(j0.f.f(i11, "Unknown DateFormat style: "));
            }
            str2 = "h:mm a";
        }
        sb2.append(str2);
        return new SimpleDateFormat(sb2.toString(), Locale.US);
    }

    public static void F(String str, String str2, C3507s c3507s, Object... objArr) {
        try {
            Class<?> cls = Class.forName(str);
            Method s6 = s(cls, str2, Arrays.copyOf(objArr, objArr.length));
            if (s6 != null) {
                s6.setAccessible(true);
                if (Modifier.isStatic(s6.getModifiers())) {
                    G(s6, null, c3507s, Arrays.copyOf(objArr, objArr.length));
                    return;
                } else {
                    G(s6, cls.getConstructor(null).newInstance(null), c3507s, Arrays.copyOf(objArr, objArr.length));
                    return;
                }
            }
            throw new NoSuchMethodException("Composable " + str + '.' + str2 + " not found");
        } catch (Exception e10) {
            Log.w("PreviewLogger", "Failed to invoke Composable Method '" + str + '.' + str2 + '\'', null);
            throw e10;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00cf, code lost:
    
        if (r8.equals("int") == false) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void G(java.lang.reflect.Method r10, java.lang.Object r11, h0.InterfaceC3500o r12, java.lang.Object... r13) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.G(java.lang.reflect.Method, java.lang.Object, h0.o, java.lang.Object[]):void");
    }

    public static final ComponentName H(com.checkout.components.rememberme.model.f fVar, ComponentName componentName) {
        Intrinsics.d(componentName, "default");
        return (Intrinsics.areEqual(fVar, com.checkout.components.rememberme.model.a.INSTANCE) || fVar == null) ? componentName : PaymentMethodName.INSTANCE.getRememberMe();
    }

    public static String I(Context context, Integer num) {
        Intrinsics.d(context, "context");
        if (num == null) {
            return null;
        }
        try {
            return context.getResources().getResourceEntryName(num.intValue());
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void J(String str) {
        K("OnReceiveMapping", str);
    }

    public static final void K(String str, String str2) {
        try {
            if (f25487a == null) {
                f25487a = Class.forName("com.unity3d.player.UnityPlayer");
            }
            Class cls = f25487a;
            if (cls == null) {
                Intrinsics.k("unityPlayer");
                throw null;
            }
            Method method = cls.getMethod("UnitySendMessage", String.class, String.class, String.class);
            Class cls2 = f25487a;
            if (cls2 != null) {
                method.invoke(cls2, "UnityFacebookSDKPlugin", str, str2);
            } else {
                Intrinsics.k("unityPlayer");
                throw null;
            }
        } catch (Exception e10) {
            Log.e("com.bumptech.glide.d", "Failed to send message to Unity", e10);
        }
    }

    public static Integer L(String str) {
        if (str == null) {
            return null;
        }
        return Integer.valueOf(Color.parseColor(str));
    }

    public static int M(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            Log.w("Shake", "Notification id is not a valid integer.");
            return 0;
        }
    }

    public static Integer N(Context context, String str, String str2) {
        Intrinsics.d(context, "context");
        if (str == null) {
            return null;
        }
        try {
            return Integer.valueOf(context.getResources().getIdentifier(str, str2, context.getPackageName()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static final List O(ArrayList arrayList) {
        int size = arrayList.size();
        return size != 0 ? size != 1 ? Collections.unmodifiableList(new ArrayList(arrayList)) : Collections.singletonList(CollectionsKt.J(arrayList)) : CollectionsKt.emptyList();
    }

    public static final Map P(Map map) {
        int size = map.size();
        if (size == 0) {
            return t.f50853a;
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) CollectionsKt.I(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    public static int R(int i10) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i11 = 0; i11 < 6; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 == 0) {
                throw null;
            }
            if (i13 == i10) {
                return i12;
            }
        }
        return 1;
    }

    public static final void a(InterfaceC4344b injector, String key, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(injector, "injector");
        Intrinsics.d(key, "key");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1699009982);
        int i11 = (c3507s.f(injector) ? 4 : 2) | i10 | (c3507s.f(key) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            G7.e eVar = new G7.e(injector);
            String concat = "CVVViewModel-".concat(key);
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            G7.d dVar = (G7.d) AbstractC4629a.i(kotlin.jvm.internal.w.f50902a.b(J7.a.class), a2, concat, eVar, a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            boolean z5 = dVar instanceof I7.a;
            String str = z5 ? "card_number_input" : dVar instanceof H7.b ? "card_holder_name_input" : dVar instanceof L7.a ? "expiry_date_input" : dVar instanceof J7.a ? "cvv_input" : null;
            if (z5) {
                c3507s.W(-1386530849);
                Cm.l.g((I7.a) dVar, c3507s, 0);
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
                kotlin.jvm.internal.k.e(y6, x10, (Function1) ((InterfaceC0851g) K9), (Function1) interfaceC0851g, str, c3507s, 0, 0);
                c3507s.p(false);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H7.a(injector, key, i10, 2);
        }
    }

    public static final void b(DesignTokens designTokens, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-700156893);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | 48;
        if (c3507s.N(i12 & 1, (i12 & 19) != 18)) {
            C4834o c4834o = C4834o.f54997a;
            K0.c.c(Ol.d.G(2131230909, c3507s, 0), "Secured by Checkout.com", c4834o, null, null, BitmapDescriptorFactory.HUE_RED, new C0070n(M.d(Utils.INSTANCE.secondaryColor(designTokens)), 5), c3507s, ((i12 << 3) & 896) | 48, 56);
            interfaceC4837r = c4834o;
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(designTokens, interfaceC4837r, i10, 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(t0.InterfaceC4837r r34, long r35, c9.d r37, d1.C2836g r38, int r39, o1.C4475l r40, h0.InterfaceC3500o r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.c(t0.r, long, c9.d, d1.g, int, o1.l, h0.o, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(t0.InterfaceC4837r r13, long r14, c9.d r16, java.lang.String r17, int r18, o1.C4475l r19, h0.InterfaceC3500o r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.d(t0.r, long, c9.d, java.lang.String, int, o1.l, h0.o, int, int):void");
    }

    public static final void e(C3553a viewModel, AbstractC0990u navController, State state, Function1 onStateSelected, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3553a c3553a;
        C3507s c3507s;
        Intrinsics.d(viewModel, "viewModel");
        Intrinsics.d(navController, "navController");
        Intrinsics.d(onStateSelected, "onStateSelected");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(456146830);
        if ((i10 & 6) == 0) {
            i11 = (c3507s2.h(viewModel) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.h(navController) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s2.f(state) : c3507s2.h(state) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.h(onStateSelected) ? 2048 : 1024;
        }
        int i12 = i11;
        if (c3507s2.N(i12 & 1, (i12 & 1171) != 1170)) {
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(viewModel.f46163B, c3507s2, 0);
            boolean h6 = c3507s2.h(viewModel);
            Object K5 = c3507s2.K();
            if (h6 || K5 == C3498n.f45850a) {
                I i13 = new I(0, viewModel, C3553a.class, "onBottomSheetDismissed", "onBottomSheetDismissed()V", 0, 20);
                c3553a = viewModel;
                c3507s2.g0(i13);
                K5 = i13;
            } else {
                c3553a = viewModel;
            }
            c3507s = c3507s2;
            AbstractC2205j0.b((Function0) ((InterfaceC0851g) K5), navController, c3553a.f46164C, "address_state_picker", p0.h.d(1894767059, new J9.m(c3553a, state, onStateSelected, b7), c3507s2), c3507s, (i12 & 112) | 27648);
        } else {
            c3553a = viewModel;
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new E(c3553a, navController, state, onStateSelected, i10, 5);
        }
    }

    public static final void f(final boolean z5, final DesignTokens designTokens, final SavedCardRowItem item, final Function2 function2, final Function2 function22, final m9.l lVar, final PaymentState paymentState, final Function0 onChangeTapped, final Function0 onPayTapped, InterfaceC3500o interfaceC3500o, final int i10) {
        int i11;
        Intrinsics.d(item, "item");
        Intrinsics.d(paymentState, "paymentState");
        Intrinsics.d(onChangeTapped, "onChangeTapped");
        Intrinsics.d(onPayTapped, "onPayTapped");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(875893859);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(item) : c3507s.h(item) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(lVar) : c3507s.h(lVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s.f(paymentState) : c3507s.h(paymentState) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.g(z5) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.h(function2) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c3507s.h(function22) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c3507s.h(onChangeTapped) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c3507s.h(onPayTapped) ? 67108864 : 33554432;
        }
        int i12 = i11;
        if (c3507s.N(i12 & 1, (38347923 & i12) != 38347922)) {
            AbstractC2205j0.e(designTokens, null, p0.h.d(1140948547, new K.c(z5, designTokens, item, function2, function22, lVar, paymentState, onPayTapped, onChangeTapped), c3507s), c3507s, DesignTokens.$stable | 384 | ((i12 >> 6) & 14));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: k9.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    com.bumptech.glide.d.f(z5, designTokens, SavedCardRowItem.this, function2, function22, lVar, paymentState, onChangeTapped, onPayTapped, (InterfaceC3500o) obj, C3474b.t(i10 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final int g(float[] fArr) {
        int i10 = 0;
        if (fArr.length < 16) {
            return 0;
        }
        int i11 = (fArr[0] == 1.0f && fArr[1] == BitmapDescriptorFactory.HUE_RED && fArr[2] == BitmapDescriptorFactory.HUE_RED && fArr[4] == BitmapDescriptorFactory.HUE_RED && fArr[5] == 1.0f && fArr[6] == BitmapDescriptorFactory.HUE_RED && fArr[8] == BitmapDescriptorFactory.HUE_RED && fArr[9] == BitmapDescriptorFactory.HUE_RED && fArr[10] == 1.0f) ? 1 : 0;
        if (fArr[12] == BitmapDescriptorFactory.HUE_RED && fArr[13] == BitmapDescriptorFactory.HUE_RED && fArr[14] == BitmapDescriptorFactory.HUE_RED && fArr[15] == 1.0f) {
            i10 = 1;
        }
        return (i11 << 1) | i10;
    }

    public static final boolean h(long j10) {
        return !q1.n.a(j10, 9223372034707292159L);
    }

    public static final String j(Environment environment) {
        int i10 = P9.b.f12402a[environment.ordinal()];
        if (i10 == 1) {
            return "https://devices.api.sandbox.checkout.com";
        }
        if (i10 == 2) {
            return "https://devices.api.checkout.com";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object k(java.lang.String r4, kotlin.jvm.functions.Function2 r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof v9.j
            if (r0 == 0) goto L13
            r0 = r6
            v9.j r0 = (v9.j) r0
            int r1 = r0.f56743k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56743k = r1
            goto L18
        L13:
            v9.j r0 = new v9.j
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f56742j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56743k
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)
            goto L48
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.a(r6)
            if (r4 == 0) goto L3c
            boolean r6 = kotlin.text.StringsKt.G1(r4)
            if (r6 == 0) goto L3d
        L3c:
            r4 = 0
        L3d:
            if (r4 == 0) goto L4f
            r0.f56743k = r3
            java.lang.Object r6 = r5.invoke(r4, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r4 = r6.booleanValue()
            goto L50
        L4f:
            r4 = 0
        L50:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.k(java.lang.String, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void l(Canvas destCanvas, Paint destPaint, Rect tmpSrc, RectF tmpDst, Bitmap sourceBitmap, int i10, int i11, int i12, int i13, float f6, float f10) {
        Intrinsics.d(destCanvas, "destCanvas");
        Intrinsics.d(destPaint, "destPaint");
        Intrinsics.d(tmpSrc, "tmpSrc");
        Intrinsics.d(tmpDst, "tmpDst");
        Intrinsics.d(sourceBitmap, "sourceBitmap");
        float f11 = (i10 - i12) * f6;
        float f12 = (i11 - i13) * f10;
        tmpSrc.set(0, 0, sourceBitmap.getWidth(), sourceBitmap.getHeight());
        tmpDst.set(f11, f12, (sourceBitmap.getWidth() * f6) + f11, (sourceBitmap.getHeight() * f10) + f12);
        destCanvas.drawBitmap(sourceBitmap, tmpSrc, tmpDst, destPaint);
    }

    public static BitmapDrawable m(Context context, String str) {
        Intrinsics.d(context, "context");
        try {
            byte[] decode = Base64.decode(str, 0);
            Intrinsics.c(decode, "decode(...)");
            return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray(decode, 0, decode.length));
        } catch (Exception unused) {
            return null;
        }
    }

    public static Float n(Context context, Float f6) {
        Intrinsics.d(context, "context");
        if (f6 == null) {
            return null;
        }
        return Float.valueOf((context.getResources().getDisplayMetrics().densityDpi / 160) * f6.floatValue());
    }

    public static String o(Drawable drawable) {
        try {
            if (!(drawable instanceof BitmapDrawable)) {
                return null;
            }
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b8, code lost:
    
        if (r2 != tk.EnumC4889a.MULTIFILE_CLASS_PART) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bc, code lost:
    
        if (r0.f55267d != null) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static fk.c p(java.lang.Class r14) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.d.p(java.lang.Class):fk.c");
    }

    public static final String q(CharsetDecoder charsetDecoder, InterfaceC4609i input) {
        Intrinsics.d(charsetDecoder, "<this>");
        Intrinsics.d(input, "input");
        StringBuilder sb2 = new StringBuilder((int) Math.min(Integer.MAX_VALUE, input.y().f54034c));
        Charset charset = charsetDecoder.charset();
        Intrinsics.checkNotNull(charset);
        if (Intrinsics.areEqual(charset, kotlin.text.a.f50919a)) {
            sb2.append((CharSequence) AbstractC4610j.b(input));
        } else {
            kotlin.jvm.internal.k.G(input);
            byte[] e10 = AbstractC4611k.e(input, -1);
            Charset charset2 = charsetDecoder.charset();
            Intrinsics.checkNotNull(charset2);
            Intrinsics.d(charset2, "charset");
            sb2.append((CharSequence) new String(e10, charset2));
        }
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    public static Method r(Method[] methodArr, String str, Class... clsArr) {
        Method method;
        int length = methodArr.length;
        boolean z5 = false;
        int i10 = 0;
        loop0: while (true) {
            if (i10 >= length) {
                method = null;
                break;
            }
            method = methodArr[i10];
            if (Intrinsics.areEqual(str, method.getName()) || kotlin.text.p.m1(method.getName(), str.concat("-"), z5)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?>[] clsArr2 = (Class[]) Arrays.copyOf(clsArr, clsArr.length);
                if (parameterTypes.length == clsArr2.length) {
                    ArrayList arrayList = new ArrayList(parameterTypes.length);
                    int length2 = parameterTypes.length;
                    boolean z6 = z5;
                    ?? r12 = z6;
                    for (?? r11 = z6; r11 < length2; r11++) {
                        Class<?> cls = parameterTypes[r11];
                        int i11 = r12 + 1;
                        Class<?> cls2 = clsArr2[r12];
                        arrayList.add(Boolean.valueOf(Intrinsics.areEqual(A2.k.D(cls), A2.k.D(cls2)) || cls.isAssignableFrom(cls2)));
                        r12 = i11;
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (!((Boolean) it.next()).booleanValue()) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                continue;
            }
            i10++;
            z5 = false;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodException(str.concat(" not found"));
    }

    public static Method s(Class cls, String str, Object... objArr) {
        int collectionSizeOrDefault;
        ArrayList arrayList = new ArrayList();
        int length = objArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Object obj = objArr[i10];
            Class<?> cls2 = obj != null ? obj.getClass() : null;
            if (cls2 != null) {
                arrayList.add(cls2);
            }
            i10++;
        }
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        try {
            try {
                int length2 = clsArr.length;
                int ceil = length2 == 0 ? 1 : (int) Math.ceil(length2 / 10.0d);
                Class cls3 = Integer.TYPE;
                Qj.g U12 = androidx.room.I.U1(0, ceil);
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(U12, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
                Iterator it = U12.iterator();
                while (((Qj.f) it).f12962c) {
                    ((x) it).nextInt();
                    arrayList2.add(cls3);
                }
                Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
                Method[] declaredMethods = cls.getDeclaredMethods();
                C0398g c0398g = new C0398g(3);
                ArrayList arrayList3 = c0398g.f5385b;
                c0398g.j(clsArr);
                c0398g.i(InterfaceC3500o.class);
                c0398g.j(clsArr2);
                return r(declaredMethods, str, (Class[]) arrayList3.toArray(new Class[arrayList3.size()]));
            } catch (ReflectiveOperationException unused) {
                return null;
            }
        } catch (ReflectiveOperationException unused2) {
            for (Method method : cls.getDeclaredMethods()) {
                if (!Intrinsics.areEqual(method.getName(), str)) {
                    if (!kotlin.text.p.m1(method.getName(), str + '-', false)) {
                    }
                }
                return method;
            }
            return null;
        }
    }

    public static l0 t(H3.a aVar, ArrayList arrayList) {
        hd.E z5 = J.z();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Bundle bundle = (Bundle) arrayList.get(i10);
            bundle.getClass();
            z5.b(aVar.apply(bundle));
        }
        return z5.g();
    }

    public static ci.L u(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        return new ci.L((String) obj, (String) list.get(1));
    }

    public static C1635l0 v(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue = ((Double) obj).doubleValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue2 = ((Double) obj2).doubleValue();
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Double");
        double doubleValue3 = ((Double) obj3).doubleValue();
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Double");
        return new C1635l0(doubleValue, doubleValue2, doubleValue3, ((Double) obj4).doubleValue());
    }

    public static u w(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceType");
        return new u((v) obj, (ei.t) list.get(1));
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.Lazy] */
    public static final Field x(Rj.x xVar) {
        Intrinsics.d(xVar, "<this>");
        Uj.l0 c2 = A0.c(xVar);
        if (c2 != null) {
            return (Field) c2.f16342j.getValue();
        }
        return null;
    }

    public static final Method y(InterfaceC0851g interfaceC0851g) {
        Vj.e j10;
        Intrinsics.d(interfaceC0851g, "<this>");
        AbstractC0961s a2 = A0.a(interfaceC0851g);
        Member b7 = (a2 == null || (j10 = a2.j()) == null) ? null : j10.b();
        if (b7 instanceof Method) {
            return (Method) b7;
        }
        return null;
    }

    public static final Type z(y yVar) {
        Intrinsics.d(yVar, "<this>");
        t0 t0Var = ((Uj.n0) yVar).f16356b;
        Type type = t0Var != null ? (Type) t0Var.invoke() : null;
        if (type != null) {
            return type;
        }
        if (yVar instanceof kotlin.jvm.internal.l) {
            t0 t0Var2 = ((Uj.n0) ((kotlin.jvm.internal.l) yVar)).f16356b;
            Type type2 = t0Var2 != null ? (Type) t0Var2.invoke() : null;
            if (type2 != null) {
                return type2;
            }
        }
        return Rj.J.k(yVar, false);
    }

    public abstract void Q(Object obj, Object obj2);

    public abstract d i(Serializable serializable);
}
