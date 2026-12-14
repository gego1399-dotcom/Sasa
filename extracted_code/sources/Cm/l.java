package Cm;

import B.V0;
import F.EnumC0338i0;
import F.Z;
import I.c0;
import Jk.n;
import R1.InterfaceC0750c0;
import Rd.A0;
import a.AbstractC1046a;
import a1.AbstractC1115o;
import aa.C1137c;
import android.content.Context;
import android.graphics.Paint;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.os.Bundle;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.ActionMode;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.n0;
import b9.EnumC1484D;
import bk.InterfaceC1530b;
import bk.InterfaceC1536h;
import ci.C1631j0;
import ci.C1648s0;
import ci.E0;
import ci.Y;
import com.checkout.components.interfaces.model.CardTypeName;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.checkout.components.rememberme.model.CustomerInfo;
import com.google.android.gms.internal.measurement.C2284r0;
import com.google.android.gms.internal.measurement.C2305t1;
import com.google.android.gms.internal.measurement.F2;
import com.google.android.gms.internal.measurement.G2;
import com.google.android.gms.internal.measurement.M2;
import com.google.android.gms.internal.measurement.U1;
import com.google.android.gms.internal.measurement.Y0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import d1.x;
import d1.y;
import d9.C2876h;
import dl.InterfaceC3028E;
import e0.AbstractC3106f1;
import e0.AbstractC3144w;
import e0.C3142v;
import e0.I0;
import e0.t1;
import e9.C3189a;
import em.C3224a;
import gl.C3434V;
import gl.C3451m;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.W;
import io.sentry.C3889v;
import io.sentry.SentryEvent;
import io.sentry.protocol.Message;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ji.p;
import ji.u;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import ll.C4172a;
import ll.C4173b;
import ll.C4174c;
import ll.C4176e;
import ll.C4178g;
import n7.InterfaceC4344b;
import nc.C4415t;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.jetbrains.compose.resources.AndroidContextProvider;
import org.json.JSONException;
import org.json.JSONObject;
import q1.AbstractC4629a;
import q1.C4631c;
import t0.InterfaceC4837r;
import t2.C4843a;
import u2.AbstractC4902a;
import ya.o;
import ya.v;
import zk.C5432c;

/* loaded from: classes4.dex */
public abstract class l implements InterfaceC0750c0 {

    /* renamed from: a, reason: collision with root package name */
    public static k f2802a = null;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f2803b = false;

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e A[Catch: Exception -> 0x0081, CancellationException -> 0x008d, TryCatch #4 {CancellationException -> 0x008d, Exception -> 0x0081, blocks: (B:10:0x0025, B:11:0x003d, B:15:0x004e, B:18:0x005c, B:24:0x0068, B:20:0x0073, B:31:0x006f, B:32:0x0072, B:37:0x0034), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[Catch: Exception -> 0x0081, CancellationException -> 0x008d, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x008d, Exception -> 0x0081, blocks: (B:10:0x0025, B:11:0x003d, B:15:0x004e, B:18:0x005c, B:24:0x0068, B:20:0x0073, B:31:0x006f, B:32:0x0072, B:37:0x0034), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object A(kotlin.jvm.functions.Function1 r4, Cj.c r5) {
        /*
            boolean r0 = r5 instanceof v9.l
            if (r0 == 0) goto L13
            r0 = r5
            v9.l r0 = (v9.l) r0
            int r1 = r0.f56747k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56747k = r1
            goto L18
        L13:
            v9.l r0 = new v9.l
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f56746j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56747k
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            goto L3d
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.a(r5)
            r0.f56747k = r3     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            java.lang.Object r5 = r4.invoke(r0)     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            if (r5 != r1) goto L3d
            return r1
        L3d:
            Em.V r5 = (Em.V) r5     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            java.lang.Object r4 = r5.f4412b     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            Gl.I r0 = r5.f4411a     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            boolean r1 = r0.b()     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            r2 = 0
            if (r1 == 0) goto L4b
            goto L4c
        L4b:
            r4 = r2
        L4c:
            if (r4 == 0) goto L5c
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            Gl.r r5 = r0.f5857f     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            kotlin.Pair r0 = new kotlin.Pair     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            r0.<init>(r5, r4)     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            java.lang.Object r4 = kotlin.Result.m66constructorimpl(r0)     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            return r4
        L5c:
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            int r4 = r0.f5855d     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            Gl.L r5 = r5.f4413c     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            if (r5 == 0) goto L73
            java.lang.String r2 = r5.d()     // Catch: java.lang.Throwable -> L6c
            r5.close()     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            goto L73
        L6c:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L6e
        L6e:
            r0 = move-exception
            P4.y.A(r5, r4)     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            throw r0     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
        L73:
            F9.a r5 = new F9.a     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            r5.<init>(r4, r2)     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r5)     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            java.lang.Object r4 = kotlin.Result.m66constructorimpl(r4)     // Catch: java.lang.Exception -> L81 java.util.concurrent.CancellationException -> L8d
            return r4
        L81:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m66constructorimpl(r4)
            return r4
        L8d:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Cm.l.A(kotlin.jvm.functions.Function1, Cj.c):java.lang.Object");
    }

    public static final void B(Aj.k kVar, Throwable th2) {
        Throwable runtimeException;
        Iterator it = il.e.f47217a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC3028E) it.next()).handleException(kVar, th2);
            } catch (Throwable th3) {
                if (th2 == th3) {
                    runtimeException = th2;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    kotlin.jvm.internal.k.i(runtimeException, th2);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            kotlin.jvm.internal.k.i(th2, new il.f(kVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th2);
    }

    public static boolean C(InterfaceC1536h interfaceC1536h, C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        return interfaceC1536h.E0(fqName) != null;
    }

    public static boolean D(SentryEvent sentryEvent, List list) {
        if (sentryEvent != null && list != null && !list.isEmpty()) {
            HashSet hashSet = new HashSet();
            Message message = sentryEvent.getMessage();
            if (message != null) {
                String str = message.f49256b;
                if (str != null) {
                    hashSet.add(str);
                }
                String str2 = message.f49255a;
                if (str2 != null) {
                    hashSet.add(str2);
                }
            }
            Throwable throwable = sentryEvent.getThrowable();
            if (throwable != null) {
                hashSet.add(throwable.toString());
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (hashSet.contains(((C3889v) it.next()).f49629a)) {
                    return true;
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C3889v c3889v = (C3889v) it2.next();
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    if (c3889v.b((String) it3.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean E(int i10, String str) {
        char charAt = str.charAt(i10);
        return 'A' <= charAt && charAt < '[';
    }

    public static final void F(C4176e c4176e, long j10, C3451m c3451m) {
        C4173b c4173b = new C4173b(j10);
        C4172a c4172a = C4172a.f51534a;
        A.e(3, c4172a);
        C4174c c4174c = new C4174c(c4176e, c4173b, c4172a, C4178g.f51554a, ll.h.f51559e, c3451m, null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4176e.f51548f;
        c4176e.f(c4174c, false);
    }

    public static void G(String str, String str2, float[] fArr) {
        if (La.c.f9806b.contains(str)) {
            za.j jVar = new za.j(o.a(), (String) null);
            Bundle bundle = new Bundle();
            bundle.putString("_is_suggested_event", "1");
            bundle.putString("_button_text", str2);
            jVar.a(str, null, bundle, false, Ha.d.b());
            return;
        }
        if (La.c.f9807c.contains(str)) {
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putString("event_name", str);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb2 = new StringBuilder();
                int length = fArr.length;
                int i10 = 0;
                while (i10 < length) {
                    float f6 = fArr[i10];
                    i10++;
                    sb2.append(f6);
                    sb2.append(",");
                }
                jSONObject.put("dense", sb2.toString());
                jSONObject.put("button_text", str2);
                bundle2.putString("metadata", jSONObject.toString());
                String str3 = v.f58450j;
                v l10 = C4415t.l(null, String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{o.b()}, 1)), null, null);
                l10.f58456d = bundle2;
                l10.c();
            } catch (JSONException unused) {
            }
        }
    }

    public static void H(TextView textView, int i10) {
        A0.j(i10);
        if (Build.VERSION.SDK_INT >= 28) {
            D0.o.B(textView, i10);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i11 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i10 > Math.abs(i11)) {
            textView.setPadding(textView.getPaddingLeft(), i10 + i11, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void I(TextView textView, int i10) {
        A0.j(i10);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i11 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i10 > Math.abs(i11)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i10 - i11);
        }
    }

    public static void J(TextView textView, int i10) {
        A0.j(i10);
        if (i10 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i10 - r0, 1.0f);
        }
    }

    public static final String K(String str) {
        Intrinsics.d(str, "<this>");
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if ('A' <= charAt && charAt < '[') {
                charAt = Character.toLowerCase(charAt);
            }
            sb2.append(charAt);
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "builder.toString()");
        return sb3;
    }

    public static ActionMode.Callback L(ActionMode.Callback callback) {
        return callback instanceof W1.f ? ((W1.f) callback).f17241a : callback;
    }

    public static ActionMode.Callback M(ActionMode.Callback callback, TextView textView) {
        return (Build.VERSION.SDK_INT > 27 || (callback instanceof W1.f) || callback == null) ? callback : new W1.f(callback, textView);
    }

    public static ArrayList N(Throwable th2) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th2.toString());
        arrayList.add(th2.getClass().getSimpleName());
        arrayList.add("Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
        return arrayList;
    }

    public static G2 O(C2284r0 c2284r0, V0 v02, ArrayList arrayList, boolean z5) {
        G2 g22;
        K0.c.T("reduce", 1, arrayList);
        K0.c.U(2, "reduce", arrayList);
        G2 d7 = ((M2) v02.f1077b).d(v02, (G2) arrayList.get(0));
        if (!(d7 instanceof U1)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (arrayList.size() == 2) {
            g22 = ((M2) v02.f1077b).d(v02, (G2) arrayList.get(1));
            if (g22 instanceof Y0) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c2284r0.B() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            g22 = null;
        }
        U1 u12 = (U1) d7;
        int B10 = c2284r0.B();
        int i10 = z5 ? 0 : B10 - 1;
        int i11 = z5 ? B10 - 1 : 0;
        int i12 = true == z5 ? 1 : -1;
        if (g22 == null) {
            g22 = c2284r0.D(i10);
            i10 += i12;
        }
        while ((i11 - i10) * i12 >= 0) {
            if (c2284r0.F(i10)) {
                g22 = u12.b(v02, Arrays.asList(g22, c2284r0.D(i10), new C2305t1(Double.valueOf(i10)), c2284r0));
                if (g22 instanceof Y0) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i10 += i12;
            } else {
                i10 += i12;
            }
        }
        return g22;
    }

    public static C2284r0 P(C2284r0 c2284r0, V0 v02, F2 f22, Boolean bool, Boolean bool2) {
        C2284r0 c2284r02 = new C2284r0();
        Iterator A9 = c2284r0.A();
        while (A9.hasNext()) {
            int intValue = ((Integer) A9.next()).intValue();
            if (c2284r0.F(intValue)) {
                G2 b7 = f22.b(v02, Arrays.asList(c2284r0.D(intValue), new C2305t1(Double.valueOf(intValue)), c2284r0));
                if (b7.a().equals(bool)) {
                    break;
                }
                if (bool2 == null || b7.a().equals(bool2)) {
                    c2284r02.E(intValue, b7);
                }
            }
        }
        return c2284r02;
    }

    public static final void b(C2876h c2876h, c9.c cVar, String str, Z8.b bVar, EnumC1484D enumC1484D, Function0 function0, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(134036693);
        int i11 = i10 | (c3507s.h(c2876h) ? 4 : 2) | (c3507s.f(str) ? 256 : 128) | (c3507s.d(bVar.ordinal()) ? 2048 : 1024) | (c3507s.d(enumC1484D == null ? -1 : enumC1484D.ordinal()) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | (c3507s.h(function0) ? 131072 : 65536);
        if (c3507s.N(i11 & 1, (74899 & i11) != 74898)) {
            io.sentry.config.a.a(str, p0.h.d(1978674715, new J9.f(cVar, c2876h, enumC1484D, bVar, function0, 3), c3507s), c3507s, ((i11 >> 6) & 14) | 48);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3189a(c2876h, cVar, str, bVar, enumC1484D, function0, i10);
        }
    }

    public static final void c(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1546573027);
        if (c3507s.N(i10 & 1, i10 != 0)) {
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                C3224a c3224a = V8.a.f16904e;
                A8.a aVar = c3224a != null ? c3224a.f44247a : null;
                if (aVar == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K5 = (C2876h) ((nm.a) aVar.f693e).f53315d.a(w.f50902a.b(C2876h.class), null);
                    c3507s.g0(K5);
                } catch (Exception e10) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(C2876h.class).v(), ": ", e10.getMessage()));
                }
            }
            C2876h c2876h = (C2876h) K5;
            Object K9 = c3507s.K();
            if (K9 == w6) {
                C3224a c3224a2 = V8.a.f16904e;
                A8.a aVar2 = c3224a2 != null ? c3224a2.f44247a : null;
                if (aVar2 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K9 = (c9.c) ((nm.a) aVar2.f693e).f53315d.a(w.f50902a.b(c9.c.class), null);
                    c3507s.g0(K9);
                } catch (Exception e11) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(c9.c.class).v(), ": ", e11.getMessage()));
                }
            }
            c9.c cVar = (c9.c) K9;
            Object K10 = c3507s.K();
            if (K10 == w6) {
                C3224a c3224a3 = V8.a.f16904e;
                A8.a aVar3 = c3224a3 != null ? c3224a3.f44247a : null;
                if (aVar3 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K10 = (T8.a) ((nm.a) aVar3.f693e).f53315d.a(w.f50902a.b(T8.a.class), null);
                    c3507s.g0(K10);
                } catch (Exception e12) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(T8.a.class).v(), ": ", e12.getMessage()));
                }
            }
            T8.a aVar4 = (T8.a) K10;
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(aVar4.f15670b, c3507s, 0);
            InterfaceC3475b0 b8 = androidx.compose.runtime.d.b(aVar4.f15672d, c3507s, 0);
            String str = (String) b7.getValue();
            boolean f6 = c3507s.f((String) b8.getValue()) | c3507s.f(str);
            Object K11 = c3507s.K();
            if (f6 || K11 == w6) {
                C3224a c3224a4 = V8.a.f16904e;
                A8.a aVar5 = c3224a4 != null ? c3224a4.f44247a : null;
                if (aVar5 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K11 = (e9.b) ((nm.a) aVar5.f693e).f53315d.a(w.f50902a.b(e9.b.class), null);
                    c3507s.g0(K11);
                } catch (Exception e13) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(e9.b.class).v(), ": ", e13.getMessage()));
                }
            }
            e9.b bVar = (e9.b) K11;
            Object K12 = c3507s.K();
            if (K12 == w6) {
                C3224a c3224a5 = V8.a.f16904e;
                A8.a aVar6 = c3224a5 != null ? c3224a5.f44247a : null;
                if (aVar6 == null) {
                    throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
                }
                try {
                    K12 = (T8.b) ((nm.a) aVar6.f693e).f53315d.a(w.f50902a.b(T8.b.class), null);
                    c3507s.g0(K12);
                } catch (Exception e14) {
                    throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(T8.b.class).v(), ": ", e14.getMessage()));
                }
            }
            Zl.b.b(p0.h.d(-1888248731, new C3189a(c2876h, cVar, b7, androidx.compose.runtime.d.b(new C3434V(bVar.f44008z), c3507s, 0), androidx.compose.runtime.d.b(((T8.b) K12).f15678d, c3507s, 0), bVar), c3507s), c3507s, 6);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new x(i10, 15);
        }
    }

    public static final void d(Function0 onDismissRequest, t1 sheetState, s7.g gVar, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s;
        Intrinsics.d(onDismissRequest, "onDismissRequest");
        Intrinsics.d(sheetState, "sheetState");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-127485433);
        int i11 = i10 | (c3507s2.h(onDismissRequest) ? 4 : 2) | (c3507s2.f(sheetState) ? 32 : 16) | (c3507s2.f(gVar) ? 256 : 128) | (c3507s2.f(interfaceC4837r) ? 2048 : 1024);
        if (c3507s2.N(i11 & 1, (i11 & 1171) != 1170)) {
            float f6 = 24;
            O.f c2 = O.g.c(f6, f6);
            long j10 = gVar.f54840f;
            Object K5 = c3507s2.K();
            if (K5 == C3498n.f45850a) {
                K5 = new Z(18);
                c3507s2.g0(K5);
            }
            c3507s = c3507s2;
            I0.a(onDismissRequest, androidx.compose.ui.platform.a.a(AbstractC1115o.a(interfaceC4837r, false, (Function1) K5), "info_bottom_sheet"), sheetState, BitmapDescriptorFactory.HUE_RED, c2, j10, 0L, BitmapDescriptorFactory.HUE_RED, 0L, null, null, null, p0.h.d(-1575712284, new F.A(2, onDismissRequest, gVar), c3507s2), c3507s, (i11 & 14) | ((i11 << 3) & 896));
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new G7.a(onDismissRequest, sheetState, gVar, interfaceC4837r, i10, 1);
        }
    }

    public static final void e(C1137c style, Y9.c state, PaymentState paymentState, Function0 onClick, String str, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        C3507s c3507s;
        boolean z5;
        PaymentState paymentState2 = paymentState;
        Intrinsics.d(style, "style");
        Intrinsics.d(state, "state");
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(1915369001);
        if ((i10 & 6) == 0) {
            i12 = (c3507s2.f(style) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s2.f(state) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= (i10 & 512) == 0 ? c3507s2.f(paymentState2) : c3507s2.h(paymentState2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c3507s2.h(onClick) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c3507s2.f(str) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if (c3507s2.N(i12 & 1, (i12 & 9363) != 9362)) {
            InterfaceC4837r interfaceC4837r = null;
            if (i13 != 0) {
                paymentState2 = null;
            }
            boolean booleanValue = ((Boolean) ((H0) state.f18694a).getValue()).booleanValue();
            boolean areEqual = Intrinsics.areEqual(paymentState2, PaymentState.Completed.INSTANCE);
            c0 c0Var = AbstractC3144w.f43781a;
            C3142v a2 = AbstractC3144w.a(areEqual ? style.f19878c : style.f19876a, style.f19879d, style.f19877b, style.f19880e, c3507s2);
            c3507s2.W(-1871340727);
            InterfaceC4837r d7 = androidx.compose.foundation.layout.c.d(style.f19883h, 44, BitmapDescriptorFactory.HUE_RED, 2);
            if (str == null) {
                c3507s2.W(143425127);
                z5 = false;
                c3507s2.p(false);
            } else {
                z5 = false;
                c3507s2.W(143425128);
                Object K5 = c3507s2.K();
                if (K5 == C3498n.f45850a) {
                    K5 = new y(17);
                    c3507s2.g0(K5);
                }
                interfaceC4837r = androidx.compose.ui.platform.a.a(AbstractC1115o.a(d7, false, (Function1) K5), str);
                c3507s2.p(false);
            }
            if (interfaceC4837r != null) {
                d7 = interfaceC4837r;
            }
            c3507s2.p(z5);
            AbstractC3106f1.a(onClick, d7, booleanValue, style.f19882g, a2, null, null, p0.h.d(1745213497, new J9.o(style, state, paymentState2, 5), c3507s2), c3507s2, ((i12 >> 9) & 14) | 805306368, 480);
            c3507s = c3507s2;
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        PaymentState paymentState3 = paymentState2;
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.e(style, state, paymentState3, onClick, str, i10, i11);
        }
    }

    public static final void f(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1587247798);
        if (i10 == 0 && c3507s.z()) {
            c3507s.Q();
        } else if (((Boolean) c3507s.j(T0.H0.f15254a)).booleanValue()) {
            Context context = AndroidContextProvider.f53661a;
            AndroidContextProvider.f53661a = (Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Aj.c(i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x01fc, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r14.K(), java.lang.Integer.valueOf(r2)) == false) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(I7.a r32, h0.InterfaceC3500o r33, int r34) {
        /*
            Method dump skipped, instructions count: 1092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Cm.l.g(I7.a, h0.o, int):void");
    }

    public static final void h(InterfaceC4344b injector, String key, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(injector, "injector");
        Intrinsics.d(key, "key");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-104657434);
        int i11 = (c3507s.f(injector) ? 4 : 2) | i10 | (c3507s.f(key) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            N7.d dVar = new N7.d(injector);
            String concat = "SaveCardContainerViewModel-".concat(key);
            n0 a2 = AbstractC4902a.a(c3507s);
            if (a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            N7.c cVar = (N7.c) AbstractC4629a.i(w.f50902a.b(N7.c.class), a2, concat, dVar, a2 instanceof InterfaceC1337k ? ((InterfaceC1337k) a2).getDefaultViewModelCreationExtras() : C4843a.f55088b, c3507s);
            CheckoutRememberMe checkoutRememberMe = cVar.f10577y;
            if (checkoutRememberMe == null) {
                c3507s.W(296973078);
            } else {
                c3507s.W(-1791535541);
                checkoutRememberMe.SaveCardView(cVar.f10576A, c3507s, CustomerInfo.$stable | (CheckoutRememberMe.$stable << 3), 0);
            }
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H7.a(injector, key, i10, 6);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0040 -> B:10:0x0043). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(M0.N r8, Cj.a r9) {
        /*
            boolean r0 = r9 instanceof T.a
            if (r0 == 0) goto L13
            r0 = r9
            T.a r0 = (T.a) r0
            int r1 = r0.f15164l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15164l = r1
            goto L18
        L13:
            T.a r0 = new T.a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f15163k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f15164l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            M0.N r8 = r0.f15162j
            kotlin.ResultKt.a(r9)
            goto L43
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.a(r9)
        L36:
            r0.f15162j = r8
            r0.f15164l = r3
            M0.p r9 = M0.p.f10017b
            java.lang.Object r9 = r8.b(r9, r0)
            if (r9 != r1) goto L43
            return r1
        L43:
            M0.o r9 = (M0.C0596o) r9
            int r2 = r9.f10014d
            java.util.List r9 = r9.f10011a
            r2 = r2 & 66
            if (r2 == 0) goto L36
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r4 = 0
            r5 = r4
        L56:
            if (r5 >= r2) goto L6f
            java.lang.Object r6 = r9.get(r5)
            M0.w r6 = (M0.w) r6
            boolean r7 = r6.b()
            if (r7 != 0) goto L36
            boolean r7 = r6.f10033h
            if (r7 != 0) goto L36
            boolean r6 = r6.f10029d
            if (r6 == 0) goto L36
            int r5 = r5 + 1
            goto L56
        L6f:
            java.lang.Object r8 = r9.get(r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Cm.l.i(M0.N, Cj.a):java.lang.Object");
    }

    public static final String j(File file, File file2, String str) {
        StringBuilder sb2 = new StringBuilder(file.toString());
        if (file2 != null) {
            sb2.append(" -> " + file2);
        }
        sb2.append(": ".concat(str));
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }

    public static void l(View view, View view2, String str) {
        Field field;
        Field field2;
        int hashCode = view.hashCode();
        if (La.f.f9817e.contains(Integer.valueOf(hashCode))) {
            return;
        }
        WeakReference weakReference = Da.g.f3486a;
        La.f fVar = new La.f(view, view2, str);
        Object obj = null;
        try {
            try {
                field = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            } catch (ClassNotFoundException | NoSuchFieldException unused) {
                field = null;
            }
            try {
                field2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
            } catch (ClassNotFoundException | NoSuchFieldException unused2) {
                field2 = null;
                if (field != null) {
                }
                view.setOnClickListener(fVar);
                La.f.f9817e.add(Integer.valueOf(hashCode));
            }
            if (field != null || field2 == null) {
                view.setOnClickListener(fVar);
            } else {
                field.setAccessible(true);
                field2.setAccessible(true);
                try {
                    field.setAccessible(true);
                    obj = field.get(view);
                } catch (IllegalAccessException unused3) {
                }
                if (obj == null) {
                    view.setOnClickListener(fVar);
                } else {
                    field2.set(obj, fVar);
                }
            }
        } catch (Exception unused4) {
        }
        La.f.f9817e.add(Integer.valueOf(hashCode));
    }

    public static final String m(CardTypeName cardTypeName, O8.a resourceProvider) {
        String a2;
        Intrinsics.d(cardTypeName, "<this>");
        Intrinsics.d(resourceProvider, "resourceProvider");
        if (Intrinsics.areEqual(cardTypeName, CardTypeName.Charge.INSTANCE)) {
            a2 = resourceProvider.a(R.string.cko_card_type_charge);
        } else if (Intrinsics.areEqual(cardTypeName, CardTypeName.Credit.INSTANCE)) {
            a2 = resourceProvider.a(R.string.cko_card_type_credit);
        } else if (Intrinsics.areEqual(cardTypeName, CardTypeName.Debit.INSTANCE)) {
            a2 = resourceProvider.a(R.string.cko_card_type_debit);
        } else if (Intrinsics.areEqual(cardTypeName, CardTypeName.DeferredDebit.INSTANCE)) {
            a2 = resourceProvider.a(R.string.cko_card_type_deferred_debit);
        } else {
            if (!Intrinsics.areEqual(cardTypeName, CardTypeName.Prepaid.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            a2 = resourceProvider.a(R.string.cko_card_type_prepaid);
        }
        return resourceProvider.b(R.string.cko_card_type_not_supported, a2);
    }

    public static final String n(String str) {
        char charAt;
        Intrinsics.d(str, "<this>");
        if (str.length() == 0 || 'a' > (charAt = str.charAt(0)) || charAt >= '{') {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        String substring = str.substring(1);
        Intrinsics.c(substring, "this as java.lang.String).substring(startIndex)");
        return upperCase + substring;
    }

    public static final void o(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
    }

    public static final void p(int i10, int i11) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", i11, ", size: "));
        }
    }

    public static final void q(int i10, int i11, int i12) {
        if (i10 < 0 || i11 > i12) {
            StringBuilder k10 = j0.f.k(i10, i11, "fromIndex: ", ", toIndex: ", ", size: ");
            k10.append(i12);
            throw new IndexOutOfBoundsException(k10.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(j0.f.g(i10, "fromIndex: ", i11, " > toIndex: "));
        }
    }

    public static final void r(long j10, EnumC0338i0 enumC0338i0) {
        if (enumC0338i0 == EnumC0338i0.f4684a) {
            if (C4631c.g(j10) != Integer.MAX_VALUE) {
                return;
            }
            H.b.c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (C4631c.h(j10) != Integer.MAX_VALUE) {
                return;
            }
            H.b.c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static StackTraceElement s() {
        Exception exc = new Exception();
        String simpleName = AbstractC1046a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        return new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    public static Jk.o t(String debugName, Iterable scopes) {
        n nVar;
        Intrinsics.d(debugName, "debugName");
        Intrinsics.d(scopes, "scopes");
        Zk.l lVar = new Zk.l();
        Iterator it = scopes.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            nVar = n.f8587b;
            if (!hasNext) {
                break;
            }
            Jk.o oVar = (Jk.o) it.next();
            if (oVar != nVar) {
                if (oVar instanceof Jk.a) {
                    CollectionsKt.x(lVar, ((Jk.a) oVar).f8551c);
                } else {
                    lVar.add(oVar);
                }
            }
        }
        int i10 = lVar.f19406a;
        return i10 != 0 ? i10 != 1 ? new Jk.a(debugName, (Jk.o[]) lVar.toArray(new Jk.o[0])) : (Jk.o) lVar.get(0) : nVar;
    }

    public static void u(String str) {
        if (str == null) {
            return;
        }
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        } catch (SecurityException unused) {
        }
    }

    public static InterfaceC1530b v(InterfaceC1536h interfaceC1536h, C5432c fqName) {
        Object obj;
        Intrinsics.d(fqName, "fqName");
        Iterator it = interfaceC1536h.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((InterfaceC1530b) obj).c(), fqName)) {
                break;
            }
        }
        return (InterfaceC1530b) obj;
    }

    public static Y w(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLngBounds");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Double");
        return new Y((C1648s0) obj, ((Double) obj2).doubleValue());
    }

    public static E0 x(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
        C1631j0 c1631j0 = (C1631j0) obj3;
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue2 = ((Boolean) obj4).booleanValue();
        Object obj5 = list.get(4);
        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformLatLng>");
        List list2 = (List) obj5;
        Object obj6 = list.get(5);
        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformLatLng>>");
        List list3 = (List) obj6;
        Object obj7 = list.get(6);
        Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue3 = ((Boolean) obj7).booleanValue();
        Object obj8 = list.get(7);
        Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformColor");
        C1631j0 c1631j02 = (C1631j0) obj8;
        Object obj9 = list.get(8);
        Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj9).longValue();
        Object obj10 = list.get(9);
        Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.Long");
        return new E0(str, booleanValue, c1631j0, booleanValue2, list2, list3, booleanValue3, c1631j02, longValue, ((Long) obj10).longValue());
    }

    public static u y(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.PlatformPlaybackState");
        return new u((p) obj);
    }

    public static P1.c z(AppCompatTextView appCompatTextView) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            return new P1.c(D0.o.m(appCompatTextView));
        }
        TextPaint textPaint = new TextPaint(appCompatTextView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = appCompatTextView.getBreakStrategy();
        int hyphenationFrequency = appCompatTextView.getHyphenationFrequency();
        if (appCompatTextView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i10 < 28 || (appCompatTextView.getInputType() & 15) != 3) {
                boolean z5 = appCompatTextView.getLayoutDirection() == 1;
                switch (appCompatTextView.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (z5) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(D0.o.f(DecimalFormatSymbols.getInstance(appCompatTextView.getTextLocale()))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new P1.c(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    @Override // R1.InterfaceC0750c0
    public void a() {
    }

    public abstract String k();

    @Override // R1.InterfaceC0750c0
    public void onAnimationStart() {
    }
}
