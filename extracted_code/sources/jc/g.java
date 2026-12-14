package jc;

import A.AbstractC0032a;
import D.C0238k;
import F.C0358t;
import Fi.C0382g;
import Fi.InterfaceC0391p;
import Fi.q;
import I.AbstractC0471n;
import J9.o;
import L4.m;
import P4.y;
import Qk.AbstractC0744z;
import Rh.C;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import T0.InterfaceC0922p0;
import T0.U0;
import T0.W0;
import V3.A;
import V3.AbstractC0990u;
import V3.I;
import V3.L;
import V3.Z;
import W3.p;
import Xj.n;
import aa.C1136b;
import aa.C1138d;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import ci.C1631j0;
import ci.C1636m;
import ci.C1646r0;
import ci.C1648s0;
import ci.K;
import ci.S;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.rememberme.model.SaveCardScreen$WebViewDialog;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.huawei.hms.adapter.internal.BaseCode;
import com.huawei.hms.android.SystemUtils;
import com.talabat.R;
import d1.AbstractC2837h;
import d1.AbstractC2842m;
import d1.C2834e;
import d1.C2836g;
import d1.M;
import dl.G;
import e0.E1;
import e0.y1;
import ec.r;
import ec.u;
import g0.AbstractC3328c;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.P0;
import h0.W;
import h1.AbstractC3533l;
import io.sentry.D1;
import io.sentry.SentryLevel;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import jc.g;
import kc.C4032a;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlin.text.StringsKt;
import ld.AbstractC4154c;
import nd.AbstractC4429a;
import oi.C4529e;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q1.t;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import u1.v;
import wk.InterfaceC5126e;
import x8.AbstractC5192a;
import z2.D;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f50019a = false;

    /* renamed from: b, reason: collision with root package name */
    public static int f50020b = 1;

    public static final Ca.b A(Da.c cVar, View view, AdapterView adapterView) {
        Ca.b bVar = new Ca.b();
        bVar.f2642a = cVar;
        bVar.f2643b = new WeakReference(adapterView);
        bVar.f2644c = new WeakReference(view);
        bVar.f2645d = adapterView.getOnItemClickListener();
        bVar.f2646e = true;
        return bVar;
    }

    public static final X1.a B(View view) {
        X1.a aVar = (X1.a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (aVar != null) {
            return aVar;
        }
        X1.a aVar2 = new X1.a();
        view.setTag(R.id.pooling_container_listener_holder_tag, aVar2);
        return aVar2;
    }

    public static final void C(I i10, L navController, DiComponent di2, t layoutDirection) {
        Intrinsics.d(i10, "<this>");
        Intrinsics.d(navController, "navController");
        Intrinsics.d(di2, "di");
        Intrinsics.d(layoutDirection, "layoutDirection");
        C4557b c4557b = new C4557b(true, -1298649883, new o(navController, di2, layoutDirection, 0));
        List emptyList = CollectionsKt.emptyList();
        u1.o oVar = new u1.o();
        Z z5 = i10.f16594g;
        z5.getClass();
        p pVar = new p((W3.o) z5.b(com.bumptech.glide.d.A(W3.o.class)), w.f50902a.b(com.checkout.components.rememberme.model.h.class), oVar, c4557b);
        Iterator it = emptyList.iterator();
        while (it.hasNext()) {
            pVar.b((A) it.next());
        }
        i10.f16597j.add(pVar.a());
    }

    public static final boolean D(C2836g c2836g) {
        int length = c2836g.f41673b.length();
        List list = c2836g.f41672a;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                C2834e c2834e = (C2834e) list.get(i10);
                if ((c2834e.f41667a instanceof AbstractC2842m) && AbstractC2837h.b(0, length, c2834e.f41668b, c2834e.f41669c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int E(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static synchronized int F(Context context, int i10, C1636m c1636m) {
        synchronized (g.class) {
            Preconditions.checkNotNull(context, "Context is null");
            "preferredRenderer: ".concat(AbstractC3533l.C(i10));
            if (!f50019a) {
                try {
                    kc.f a2 = kc.e.a(context, i10);
                    try {
                        AbstractC2083t.f29452d = (C4032a) Preconditions.checkNotNull(a2.K0());
                        u M02 = a2.M0();
                        if (im.c.f47273g == null) {
                            im.c.f47273g = (u) Preconditions.checkNotNull(M02, "delegate must not be null");
                        }
                        int i11 = 1;
                        f50019a = true;
                        if (i10 != 0) {
                            int d7 = AbstractC3328c.d(i10);
                            if (d7 != 0) {
                                if (d7 != 1) {
                                    throw new RuntimeException(null, null);
                                }
                                i11 = 2;
                            }
                        } else {
                            i11 = 0;
                        }
                        try {
                            if (a2.f() == 2) {
                                f50020b = 2;
                            }
                            Ub.c wrap = ObjectWrapper.wrap(context);
                            Parcel H02 = a2.H0();
                            r.d(H02, wrap);
                            H02.writeInt(i11);
                            a2.J0(10, H02);
                        } catch (RemoteException e10) {
                            Log.e("g", "Failed to retrieve renderer type or log initialization.", e10);
                        }
                        "loadedRenderer: ".concat(AbstractC3533l.C(f50020b));
                        if (c1636m != null) {
                            c1636m.d(f50020b);
                        }
                    } catch (RemoteException e11) {
                        throw new lc.i((Throwable) e11);
                    }
                } catch (com.google.android.gms.common.b e12) {
                    return e12.f28931a;
                }
            } else if (c1636m != null) {
                c1636m.d(f50020b);
            }
        }
        return 0;
    }

    public static boolean G(int i10) {
        int type = Character.getType(i10);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final void H(Da.c cVar, View view, View view2) {
        Locale locale;
        String str = cVar.f3463a;
        Bundle bundle = new Bundle();
        List<Da.d> unmodifiableList = Collections.unmodifiableList(cVar.f3465c);
        Intrinsics.c(unmodifiableList, "unmodifiableList(parameters)");
        for (Da.d dVar : unmodifiableList) {
            String str2 = dVar.f3468b;
            String str3 = dVar.f3467a;
            ArrayList arrayList = dVar.f3469c;
            if (str2 != null && str2.length() > 0) {
                bundle.putString(str3, dVar.f3468b);
            } else if (arrayList.size() > 0) {
                Iterator it = (Intrinsics.areEqual(dVar.f3470d, "relative") ? za.f.P(view2, arrayList, 0, -1, view2.getClass().getSimpleName()) : za.f.P(view, arrayList, 0, -1, view.getClass().getSimpleName())).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Ca.f fVar = (Ca.f) it.next();
                        if (fVar.a() != null) {
                            WeakReference weakReference = Da.g.f3486a;
                            String i10 = Da.g.i(fVar.a());
                            if (i10.length() > 0) {
                                bundle.putString(str3, i10);
                                break;
                            }
                        }
                    }
                }
            }
        }
        String string = bundle.getString("_valueToSum");
        if (string != null) {
            double d7 = 0.0d;
            try {
                Matcher matcher = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(string);
                if (matcher.find()) {
                    String group = matcher.group(0);
                    try {
                        locale = ya.o.a().getResources().getConfiguration().locale;
                    } catch (Exception unused) {
                        locale = null;
                    }
                    if (locale == null) {
                        locale = Locale.getDefault();
                        Intrinsics.c(locale, "getDefault()");
                    }
                    d7 = NumberFormat.getNumberInstance(locale).parse(group).doubleValue();
                }
            } catch (ParseException unused2) {
            }
            bundle.putDouble("_valueToSum", d7);
        }
        bundle.putString("_is_fb_codeless", "1");
        ya.o.c().execute(new Aa.c(5, str, bundle));
    }

    public static long I(long... jArr) {
        y.k(jArr.length > 0);
        long j10 = jArr[0];
        for (int i10 = 1; i10 < jArr.length; i10++) {
            long j11 = jArr[i10];
            if (j11 > j10) {
                j10 = j11;
            }
        }
        return j10;
    }

    public static void J(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException(C.m(cls.getDeclaredConstructor(null).newInstance(null), "Expected instanceof GlideModule, but found: "));
            } catch (IllegalAccessException e10) {
                N(cls, e10);
                throw null;
            } catch (InstantiationException e11) {
                N(cls, e11);
                throw null;
            } catch (NoSuchMethodException e12) {
                N(cls, e12);
                throw null;
            } catch (InvocationTargetException e13) {
                N(cls, e13);
                throw null;
            }
        } catch (ClassNotFoundException e14) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e14);
        }
    }

    public static D K(int i10, C2.y yVar) {
        int A9;
        yVar.N(12);
        while (true) {
            int i11 = yVar.f2400b;
            if (i11 >= i10) {
                return null;
            }
            int m = yVar.m();
            if (yVar.m() == 1935766900) {
                if (m < 16) {
                    return null;
                }
                yVar.N(4);
                int i12 = -1;
                int i13 = 0;
                for (int i14 = 0; i14 < 2; i14++) {
                    int z5 = yVar.z();
                    int z6 = yVar.z();
                    if (z5 == 0) {
                        i12 = z6;
                    } else if (z5 == 1) {
                        i13 = z6;
                    }
                }
                if (i12 == 12) {
                    A9 = 240;
                } else if (i12 == 13) {
                    A9 = 120;
                } else {
                    if (i12 == 21 && yVar.a() >= 8 && yVar.f2400b + 8 <= i10) {
                        int m6 = yVar.m();
                        int m8 = yVar.m();
                        if (m6 >= 12 && m8 == 1936877170) {
                            A9 = yVar.A();
                        }
                    }
                    A9 = -2147483647;
                }
                if (A9 == -2147483647) {
                    return null;
                }
                return new D(new z3.c(A9, i13));
            }
            yVar.M(i11 + m);
        }
    }

    public static final boolean L(AbstractC0744z abstractC0744z) {
        InterfaceC1188g j10 = abstractC0744z.x().j();
        if (j10 != null && Ck.h.b(j10) && !Intrinsics.areEqual(Gk.e.g((InterfaceC1186e) j10), n.f18481g)) {
            return true;
        }
        InterfaceC1188g j11 = abstractC0744z.x().j();
        InterfaceC1173Q interfaceC1173Q = j11 instanceof InterfaceC1173Q ? (InterfaceC1173Q) j11 : null;
        return interfaceC1173Q == null ? false : L(Ol.l.I(interfaceC1173Q));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object M(int r6, java.lang.Object r7, h1.C3515A r8, h1.s r9, int r10) {
        /*
            boolean r0 = r7 instanceof android.graphics.Typeface
            if (r0 != 0) goto L5
            return r7
        L5:
            r0 = r6 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L29
            h1.s r0 = r8.f46017b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 != 0) goto L29
            h1.s r0 = h1.s.f46064d
            int r3 = r9.compareTo(r0)
            if (r3 < 0) goto L29
            h1.s r3 = r8.f46017b
            int r3 = r3.f46071a
            int r0 = r0.f46071a
            int r0 = kotlin.jvm.internal.Intrinsics.e(r3, r0)
            if (r0 >= 0) goto L29
            r0 = r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            r3 = 2
            r6 = r6 & r3
            if (r6 == 0) goto L35
            int r6 = r8.f46018c
            if (r10 != r6) goto L33
            goto L35
        L33:
            r6 = r2
            goto L36
        L35:
            r6 = r1
        L36:
            if (r6 != 0) goto L3b
            if (r0 != 0) goto L3b
            return r7
        L3b:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 28
            if (r4 >= r5) goto L5c
            if (r6 == 0) goto L47
            if (r10 != r2) goto L47
            r6 = r2
            goto L48
        L47:
            r6 = r1
        L48:
            if (r6 == 0) goto L4e
            if (r0 == 0) goto L4e
            r1 = 3
            goto L55
        L4e:
            if (r0 == 0) goto L52
            r1 = r2
            goto L55
        L52:
            if (r6 == 0) goto L55
            r1 = r3
        L55:
            android.graphics.Typeface r7 = (android.graphics.Typeface) r7
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r7, r1)
            return r6
        L5c:
            if (r0 == 0) goto L61
            int r9 = r9.f46071a
            goto L65
        L61:
            h1.s r9 = r8.f46017b
            int r9 = r9.f46071a
        L65:
            if (r6 == 0) goto L6b
            if (r10 != r2) goto L70
        L69:
            r1 = r2
            goto L70
        L6b:
            int r6 = r8.f46018c
            if (r6 != r2) goto L70
            goto L69
        L70:
            android.graphics.Typeface r7 = (android.graphics.Typeface) r7
            android.graphics.Typeface r6 = D0.o.b(r7, r9, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: jc.g.M(int, java.lang.Object, h1.A, h1.s, int):java.lang.Object");
    }

    public static void N(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(C.o("Unable to instantiate GlideModule implementation for ", cls), reflectiveOperationException);
    }

    public static Throwable O(AbstractC4429a abstractC4429a) {
        return abstractC4429a.a();
    }

    public static Long P(String str) {
        byte b7;
        byte b8;
        str.getClass();
        if (str.isEmpty()) {
            return null;
        }
        int i10 = str.charAt(0) == '-' ? 1 : 0;
        if (i10 == str.length()) {
            return null;
        }
        int i11 = i10 + 1;
        char charAt = str.charAt(i10);
        char c2 = 128;
        if (charAt < 128) {
            b7 = AbstractC4154c.f51386a[charAt];
        } else {
            byte[] bArr = AbstractC4154c.f51386a;
            b7 = -1;
        }
        if (b7 < 0 || b7 >= 10) {
            return null;
        }
        long j10 = -b7;
        long j11 = 10;
        long j12 = Long.MIN_VALUE / j11;
        while (i11 < str.length()) {
            int i12 = i11 + 1;
            char charAt2 = str.charAt(i11);
            if (charAt2 < c2) {
                b8 = AbstractC4154c.f51386a[charAt2];
            } else {
                byte[] bArr2 = AbstractC4154c.f51386a;
                b8 = -1;
            }
            if (b8 < 0 || b8 >= 10 || j10 < j12) {
                return null;
            }
            long j13 = j10 * j11;
            long j14 = b8;
            if (j13 < j14 - Long.MIN_VALUE) {
                return null;
            }
            j10 = j13 - j14;
            i11 = i12;
            c2 = 128;
        }
        if (i10 != 0) {
            return Long.valueOf(j10);
        }
        if (j10 == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(-j10);
    }

    public static ai.p Q(String str) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (StringsKt.w1(str, "Index not defined, add \".indexOn\"", false)) {
            int E12 = StringsKt.E1(str, "java.lang.Exception: ", 0, false, 2);
            if (E12 >= 0) {
                str = StringsKt.P1(str, E12, "java.lang.Exception: ".length() + E12, "").toString();
            }
            if (str == null) {
                str = "An unknown error occurred";
            }
            str2 = "index-not-defined";
        } else if (StringsKt.w1(str, "Permission denied", false) || StringsKt.w1(str, "Client doesn't have permission", false)) {
            str2 = "permission-denied";
            str = "Client doesn't have permission to access the desired data.";
        } else {
            str2 = SystemUtils.UNKNOWN;
        }
        return new ai.p(str2, str, linkedHashMap);
    }

    public static final void R(I i10, AbstractC0990u navController) {
        Intrinsics.d(i10, "<this>");
        Intrinsics.d(navController, "navController");
        C4557b c4557b = new C4557b(true, -1024817017, new C0358t(4, navController));
        List emptyList = CollectionsKt.emptyList();
        u1.o oVar = new u1.o();
        Z z5 = i10.f16594g;
        z5.getClass();
        p pVar = new p((W3.o) z5.b(com.bumptech.glide.d.A(W3.o.class)), w.f50902a.b(SaveCardScreen$WebViewDialog.class), oVar, c4557b);
        Iterator it = emptyList.iterator();
        while (it.hasNext()) {
            pVar.b((A) it.next());
        }
        i10.f16597j.add(pVar.a());
    }

    public static ArrayList S(Throwable th2) {
        ArrayList arrayList = new ArrayList(3);
        if (th2 instanceof di.d) {
            di.d dVar = (di.d) th2;
            arrayList.add(dVar.f42670a);
            arrayList.add(dVar.getMessage());
            arrayList.add(null);
            return arrayList;
        }
        arrayList.add(th2.toString());
        arrayList.add(th2.getClass().getSimpleName());
        arrayList.add("Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
        return arrayList;
    }

    public static String T(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String sb2;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            length = objArr.length;
            if (i11 >= length) {
                break;
            }
            Object obj = objArr[i11];
            if (obj == null) {
                sb2 = "null";
            } else {
                try {
                    sb2 = obj.toString();
                } catch (Exception e10) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    String u = C.u(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(u), (Throwable) e10);
                    String name2 = e10.getClass().getName();
                    StringBuilder sb3 = new StringBuilder(name2.length() + u.length() + 8 + 1);
                    sb3.append("<");
                    sb3.append(u);
                    sb3.append(" threw ");
                    sb3.append(name2);
                    sb3.append(">");
                    sb2 = sb3.toString();
                }
            }
            objArr[i11] = sb2;
            i11++;
        }
        StringBuilder sb4 = new StringBuilder(str.length() + (length * 16));
        int i12 = 0;
        while (true) {
            length2 = objArr.length;
            if (i10 >= length2 || (indexOf = str.indexOf("%s", i12)) == -1) {
                break;
            }
            sb4.append((CharSequence) str, i12, indexOf);
            sb4.append(objArr[i10]);
            i10++;
            i12 = indexOf + 2;
        }
        sb4.append((CharSequence) str, i12, str.length());
        if (i10 < length2) {
            sb4.append(" [");
            sb4.append(objArr[i10]);
            for (int i13 = i10 + 1; i13 < objArr.length; i13++) {
                sb4.append(", ");
                sb4.append(objArr[i13]);
            }
            sb4.append(']');
        }
        return sb4.toString();
    }

    public static final void a(W9.p pVar, C2836g text, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s;
        InterfaceC4837r interfaceC4837r2;
        C1138d c1138d = pVar.f17848a;
        Intrinsics.d(text, "text");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(367964463);
        int i11 = i10 | (c3507s2.f(pVar) ? 4 : 2) | (c3507s2.f(text) ? 32 : 16) | 384;
        if (c3507s2.N(i11 & 1, (i11 & 147) != 146)) {
            InterfaceC4837r interfaceC4837r3 = c1138d.f19884a;
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r d7 = interfaceC4837r3.d(c4834o);
            int i12 = c1138d.f19885b;
            boolean z5 = c1138d.f19886c;
            int i13 = c1138d.f19887d;
            Function1 function1 = c1138d.f19888e;
            M m = c1138d.f19889f;
            if (m == null) {
                c3507s2.W(1426545718);
                m = (M) c3507s2.j(E1.f43192a);
            } else {
                c3507s2.W(1426544633);
            }
            c3507s2.p(false);
            c3507s = c3507s2;
            E1.c(text, d7, 0L, 0L, null, null, null, 0L, null, null, 0L, i12, z5, i13, 0, null, function1, m, c3507s, (i11 >> 3) & 14, 51196);
            interfaceC4837r2 = c4834o;
        } else {
            c3507s = c3507s2;
            c3507s.Q();
            interfaceC4837r2 = interfaceC4837r;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.i(pVar, text, interfaceC4837r2, i10, 10);
        }
    }

    public static final void b(final String value, final Function2 updateOTPCode, final Function1 pasteOTPCode, final int i10, final boolean z5, final List otpCodes, final boolean z6, final y1 y1Var, final M m, final List focusRequesters, final InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, final int i11) {
        Intrinsics.d(value, "value");
        Intrinsics.d(updateOTPCode, "updateOTPCode");
        Intrinsics.d(pasteOTPCode, "pasteOTPCode");
        Intrinsics.d(otpCodes, "otpCodes");
        Intrinsics.d(focusRequesters, "focusRequesters");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-793138747);
        int i12 = (c3507s.f(value) ? 32 : 16) | i11;
        if ((i11 & 384) == 0) {
            i12 |= c3507s.h(updateOTPCode) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c3507s.h(pasteOTPCode) ? 2048 : 1024;
        }
        int i13 = i12 | (c3507s.d(i10) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | (c3507s.g(z5) ? 131072 : 65536);
        if ((1572864 & i11) == 0) {
            i13 |= c3507s.h(otpCodes) ? 1048576 : 524288;
        }
        int i14 = i13 | (c3507s.g(z6) ? 8388608 : 4194304) | (c3507s.f(y1Var) ? 67108864 : 33554432) | (c3507s.f(m) ? 536870912 : 268435456);
        char c2 = c3507s.h(focusRequesters) ? (char) 4 : (char) 2;
        char c4 = 16;
        if (c3507s.f(interfaceC4837r)) {
            c4 = ' ';
        }
        if (c3507s.N(i14 & 1, ((i14 & 306783379) == 306783378 && ((c2 | c4) & 19) == 18) ? false : true)) {
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = new G.j();
                c3507s.g0(K5);
            }
            G.j jVar = (G.j) K5;
            InterfaceC0922p0 interfaceC0922p0 = (InterfaceC0922p0) c3507s.j(AbstractC0931u0.f15467f);
            P0 p02 = AbstractC0931u0.f15476q;
            U0 u02 = (U0) c3507s.j(p02);
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = C3474b.k(c3507s);
                c3507s.g0(K9);
            }
            G g8 = (G) K9;
            boolean f6 = c3507s.f(g8) | c3507s.f(interfaceC0922p0) | c3507s.f(u02) | ((i14 & 7168) == 2048) | c3507s.f(focusRequesters);
            Object K10 = c3507s.K();
            if (f6 || K10 == w6) {
                H9.g gVar = new H9.g(u02, g8, interfaceC0922p0, pasteOTPCode, focusRequesters);
                c3507s.g0(gVar);
                K10 = gVar;
            }
            C3474b.a(p02.a((U0) K10), p0.h.d(710471301, new H9.c(interfaceC4837r, focusRequesters, i10, y1Var, value, pasteOTPCode, updateOTPCode, otpCodes, z5, m, z6, jVar), c3507s), c3507s, 56);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: i9.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    g.b(value, updateOTPCode, pasteOTPCode, i10, z5, otpCodes, z6, y1Var, m, focusRequesters, interfaceC4837r, (InterfaceC3500o) obj, C3474b.t(i11 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void c(Function1 onValueChange, C1136b style, Y9.b state, String str, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(onValueChange, "onValueChange");
        Intrinsics.d(style, "style");
        Intrinsics.d(state, "state");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-2062441264);
        int i11 = (c3507s.h(onValueChange) ? 4 : 2) | i10 | (c3507s.f(style) ? 32 : 16) | (c3507s.f(state) ? 256 : 128);
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            za.i.c(style, state, onValueChange, null, str, c3507s, ((i11 << 6) & 896) | ((i11 >> 3) & 126) | 24576, 8);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new G7.a(onValueChange, style, state, str, i10, 5);
        }
    }

    public static final void d(InterfaceC4837r interfaceC4837r, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        InterfaceC4837r interfaceC4837r2;
        C4557b c4557b2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(790527681);
        int i12 = 4;
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(c4557b) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = androidx.compose.runtime.d.i(null, W.f45773c);
                c3507s.g0(K5);
            }
            InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = new G7.b(interfaceC3475b0, 8);
                c3507s.g0(K9);
            }
            Function0 function0 = (Function0) K9;
            v vVar = U.o.f15949a;
            W.c j10 = AbstractC5192a.j(U.k.f15939b, c3507s, 6);
            interfaceC4837r2 = interfaceC4837r;
            c4557b2 = c4557b;
            C3474b.b(new C4529e[]{W.g.f17212b.a(io.sentry.config.a.U(function0, c3507s, 2)), W.g.f17211a.a(j10)}, p0.h.d(1070596993, new U.r(interfaceC4837r2, interfaceC3475b0, c4557b2, j10, function0), c3507s), c3507s, 56);
        } else {
            interfaceC4837r2 = interfaceC4837r;
            c4557b2 = c4557b;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new U.h(interfaceC4837r2, c4557b2, i10, i12);
        }
    }

    public static final void e(InterfaceC4837r interfaceC4837r, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(155925518);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(c4557b) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            boolean z5 = c3507s.j(W.g.f17211a) != null;
            boolean z6 = c3507s.j(W.g.f17212b) != null;
            if (z5 && z6) {
                c3507s.W(-1977156178);
                Q0.M d7 = AbstractC0471n.d(C4822c.f54971a, true);
                int hashCode = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l10 = c3507s.l();
                InterfaceC4837r c2 = AbstractC4820a.c(c3507s, interfaceC4837r);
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
                c4557b.invoke(c3507s, Integer.valueOf((i11 >> 3) & 14));
                c3507s.p(true);
                c3507s.p(false);
            } else if (z5) {
                c3507s.W(-1976965962);
                io.sentry.config.a.j(interfaceC4837r, c4557b, c3507s, i11 & 126);
                c3507s.p(false);
            } else if (z6) {
                c3507s.W(-1976815178);
                U.o.d(interfaceC4837r, c4557b, c3507s, i11 & 126);
                c3507s.p(false);
            } else {
                c3507s.W(-1976684761);
                d(interfaceC4837r, c4557b, c3507s, i11 & 126);
                c3507s.p(false);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new U.h(interfaceC4837r, c4557b, i10, 3);
        }
    }

    public static final void f(final long j10, final W9.p viewItem, InterfaceC3500o interfaceC3500o, final int i10) {
        Intrinsics.d(viewItem, "viewItem");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-368540297);
        int i11 = (c3507s.e(j10) ? 4 : 2) | i10 | (c3507s.f(viewItem) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            float f6 = 4;
            InterfaceC4837r f10 = androidx.compose.foundation.layout.b.f(androidx.compose.foundation.a.a(C4834o.f54997a, j10, O.g.a(f6)), 8, f6);
            Q0.M d7 = AbstractC0471n.d(C4822c.f54971a, false);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, f10);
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
            Ol.d.c(viewItem.f17848a, viewItem.f17849b, c3507s, 0);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2(j10, viewItem, i10) { // from class: p9.d

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ long f53915a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ W9.p f53916b;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int t9 = C3474b.t(1);
                    jc.g.f(this.f53915a, this.f53916b, (InterfaceC3500o) obj, t9);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final int g(LogRecord logRecord) {
        int intValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (intValue > level.intValue()) {
            return 5;
        }
        return logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
    }

    public static final void h(View view) {
        Intrinsics.d(view, "<this>");
        al.l p1 = androidx.room.I.p1(new C0238k(view, null, 1));
        while (p1.hasNext()) {
            ArrayList arrayList = B((View) p1.next()).f18151a;
            for (int O6 = CollectionsKt.O(arrayList); -1 < O6; O6--) {
                ((W0) arrayList.get(O6)).f15325a.d();
            }
        }
    }

    public static void i(Vj.e eVar, Object[] args) {
        Intrinsics.d(args, "args");
        if (kc.d.z(eVar) == args.length) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Callable expects ");
        sb2.append(kc.d.z(eVar));
        sb2.append(" arguments, but ");
        throw new IllegalArgumentException(C.k(args.length, " were provided.", sb2));
    }

    public static void j(long j10, long j11, boolean z5) {
        if (!z5) {
            throw new ArithmeticException(C.l(j11, ")", j0.f.n("overflow: checkedAdd(", j10, ", ")));
        }
    }

    public static void k(long j10, String str) {
        if (j10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j10 + ") must be >= 0");
    }

    public static void l(boolean z5) {
        if (!z5) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static long[] m(long[]... jArr) {
        long j10 = 0;
        for (long[] jArr2 : jArr) {
            j10 += jArr2.length;
        }
        int i10 = (int) j10;
        y.h("the total number of elements (%s) in the arrays must fit in an int", j10, j10 == ((long) i10));
        long[] jArr3 = new long[i10];
        int i11 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, i11, jArr4.length);
            i11 += jArr4.length;
        }
        return jArr3;
    }

    public static final Long n(Ci.c cVar) {
        Intrinsics.d(cVar, "<this>");
        InterfaceC0391p a2 = cVar.a();
        List list = Fi.t.f5242a;
        String str = a2.get("Content-Length");
        if (str != null) {
            return Long.valueOf(Long.parseLong(str));
        }
        return null;
    }

    public static final C0382g o(Bi.c cVar) {
        Intrinsics.d(cVar, "<this>");
        q qVar = cVar.f2039c;
        List list = Fi.t.f5242a;
        String A22 = qVar.A2("Content-Type");
        if (A22 == null) {
            return null;
        }
        C0382g c0382g = C0382g.f5224f;
        return AbstractC2205j0.C(A22);
    }

    public static final C0382g p(Fi.u uVar) {
        Intrinsics.d(uVar, "<this>");
        InterfaceC0391p a2 = uVar.a();
        List list = Fi.t.f5242a;
        String str = a2.get("Content-Type");
        if (str == null) {
            return null;
        }
        C0382g c0382g = C0382g.f5224f;
        return AbstractC2205j0.C(str);
    }

    public static final void q(Bi.c cVar, C0382g type) {
        Intrinsics.d(type, "type");
        q qVar = cVar.f2039c;
        List list = Fi.t.f5242a;
        String value = type.toString();
        qVar.getClass();
        Intrinsics.d(value, "value");
        qVar.L2(value);
        List z22 = qVar.z2("Content-Type");
        z22.clear();
        z22.add(value);
    }

    public static io.sentry.config.b r() {
        Properties v10;
        Properties v11;
        String str = "sentry.properties";
        D1 d12 = new D1();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new io.sentry.config.e("sentry.", System.getProperties()));
        arrayList.add(new io.sentry.config.c());
        String property = System.getProperty("sentry.properties.file");
        boolean z5 = true;
        if (property != null && (v11 = new R6.p(15, (Object) d12, property, z5).v()) != null) {
            arrayList.add(new io.sentry.config.e(v11));
        }
        String str2 = System.getenv("SENTRY_PROPERTIES_FILE");
        if (str2 != null && (v10 = new R6.p(15, (Object) d12, str2, z5).v()) != null) {
            arrayList.add(new io.sentry.config.e(v10));
        }
        Properties properties = null;
        try {
            InputStream resourceAsStream = za.i.j(io.sentry.config.a.class.getClassLoader()).getResourceAsStream("sentry.properties");
            if (resourceAsStream != null) {
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(resourceAsStream);
                    try {
                        Properties properties2 = new Properties();
                        properties2.load(bufferedInputStream);
                        bufferedInputStream.close();
                        resourceAsStream.close();
                        properties = properties2;
                    } finally {
                    }
                } finally {
                }
            } else if (resourceAsStream != null) {
                resourceAsStream.close();
            }
        } catch (IOException e10) {
            d12.h(SentryLevel.ERROR, e10, "Failed to load Sentry configuration from classpath resource: %s", "sentry.properties");
        }
        if (properties != null) {
            arrayList.add(new io.sentry.config.e(properties));
        }
        Properties v12 = new R6.p(15, (Object) d12, str, false).v();
        if (v12 != null) {
            arrayList.add(new io.sentry.config.e(v12));
        }
        return new io.sentry.config.b(arrayList);
    }

    public static ai.p s(Yd.c e10) {
        Pair pair;
        Intrinsics.d(e10, "e");
        int i10 = e10.f18720a;
        if (i10 == -25) {
            pair = new Pair("write-cancelled", "The write was canceled by the user.");
        } else if (i10 == -24) {
            pair = new Pair("network-error", "The operation could not be performed due to a network error.");
        } else if (i10 == -4) {
            pair = new Pair("disconnected", "The operation had to be aborted due to a network disconnect.");
        } else if (i10 == -3) {
            pair = new Pair("permission-denied", "Client doesn't have permission to access the desired data.");
        } else if (i10 == -2) {
            pair = new Pair("failure", "The server indicated that this operation failed.");
        } else if (i10 != -1) {
            switch (i10) {
                case BaseCode.KPMS_UPDATE_FAILED /* -10 */:
                    pair = new Pair("unavailable", "The service is unavailable.");
                    break;
                case BaseCode.NO_AVAILABLE_LIB_ERROR /* -9 */:
                    pair = new Pair("overridden-by-set", "The transaction was overridden by a subsequent set.");
                    break;
                case BaseCode.SOLUTION_GET_RESPONSE_CODE_ERROR /* -8 */:
                    pair = new Pair("max-retries", "The transaction had too many retries.");
                    break;
                case BaseCode.DATA_NULL_IN_INTENT /* -7 */:
                    pair = new Pair("invalid-token", "The supplied auth token was invalid.");
                    break;
                case BaseCode.TRANSACTION_IS_NULL /* -6 */:
                    pair = new Pair("expired-token", "The supplied auth token has expired.");
                    break;
                default:
                    pair = new Pair(SystemUtils.UNKNOWN, "An unknown error occurred");
                    break;
            }
        } else {
            pair = new Pair("data-stale", "The transaction needs to be run again with current data.");
        }
        String str = (String) pair.f50799a;
        String str2 = (String) pair.f50800b;
        if (Intrinsics.areEqual(str, SystemUtils.UNKNOWN)) {
            String str3 = e10.f18721b;
            return Q(str3 != null ? str3 : "An unknown error occurred");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("details", e10.f18722c);
        return new ai.p(str, str2, linkedHashMap);
    }

    public static S t(List list) {
        return new S((C1631j0) list.get(0), (C1631j0) list.get(1), (C1631j0) list.get(2), (K) list.get(3), (String) list.get(4), (C1631j0) list.get(5));
    }

    public static C1648s0 u(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
        return new C1648s0((C1646r0) obj, (C1646r0) obj2);
    }

    public static ji.j v(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) obj).longValue();
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
        long longValue2 = ((Long) obj2).longValue();
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
        long longValue3 = ((Long) obj3).longValue();
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
        return new ji.j(longValue, longValue2, longValue3, ((Long) obj4).longValue());
    }

    public static final C5431b w(InterfaceC5126e interfaceC5126e, int i10) {
        Intrinsics.d(interfaceC5126e, "<this>");
        return C5431b.e(interfaceC5126e.j(i10), interfaceC5126e.g(i10));
    }

    public static m x(Context context) {
        if (m.f9716c == null) {
            ReentrantLock reentrantLock = m.f9717d;
            reentrantLock.lock();
            try {
                if (m.f9716c == null) {
                    L4.k kVar = null;
                    try {
                        F4.h b7 = L4.i.b();
                        if (b7 != null) {
                            F4.h other = F4.h.f4959f;
                            Intrinsics.d(other, "other");
                            Object value = b7.f4964e.getValue();
                            Intrinsics.c(value, "<get-bigInteger>(...)");
                            Object value2 = other.f4964e.getValue();
                            Intrinsics.c(value2, "<get-bigInteger>(...)");
                            if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                L4.k kVar2 = new L4.k(context);
                                if (kVar2.e()) {
                                    kVar = kVar2;
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    m.f9716c = new m(kVar);
                }
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        m mVar = m.f9716c;
        Intrinsics.checkNotNull(mVar);
        return mVar;
    }

    public static final C5435f y(InterfaceC5126e interfaceC5126e, int i10) {
        Intrinsics.d(interfaceC5126e, "<this>");
        return C5435f.d(interfaceC5126e.getString(i10));
    }

    public static final Ca.a z(Da.c cVar, View view, View view2) {
        Ca.a aVar = new Ca.a();
        aVar.f2637a = cVar;
        aVar.f2638b = new WeakReference(view2);
        aVar.f2639c = new WeakReference(view);
        aVar.f2640d = Da.g.f(view2);
        aVar.f2641e = true;
        return aVar;
    }
}
