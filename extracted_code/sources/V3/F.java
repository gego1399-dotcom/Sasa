package V3;

import Uj.o0;
import a.AbstractC1046a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.C2119a4;
import com.google.android.gms.internal.measurement.X3;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nc.H1;

/* loaded from: classes3.dex */
public abstract class F {

    /* renamed from: a, reason: collision with root package name */
    public final String f16582a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16583b;

    /* renamed from: c, reason: collision with root package name */
    public Object f16584c;

    /* renamed from: d, reason: collision with root package name */
    public Serializable f16585d;

    /* renamed from: e, reason: collision with root package name */
    public Serializable f16586e;

    /* renamed from: f, reason: collision with root package name */
    public Serializable f16587f;

    public F(String str, int i10) {
        this.f16582a = str;
        this.f16583b = i10;
    }

    public static Boolean g(Boolean bool, boolean z5) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Boolean h(String str, C2119a4 c2119a4, nc.S s6) {
        List x10;
        Preconditions.checkNotNull(c2119a4);
        if (str != null && c2119a4.s() && c2119a4.A() != 1 && (c2119a4.A() != 7 ? c2119a4.t() : c2119a4.y() != 0)) {
            int A9 = c2119a4.A();
            boolean w6 = c2119a4.w();
            String u = (w6 || A9 == 2 || A9 == 7) ? c2119a4.u() : c2119a4.u().toUpperCase(Locale.ENGLISH);
            if (c2119a4.y() == 0) {
                x10 = null;
            } else {
                x10 = c2119a4.x();
                if (!w6) {
                    ArrayList arrayList = new ArrayList(x10.size());
                    Iterator it = x10.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                    }
                    x10 = Collections.unmodifiableList(arrayList);
                }
            }
            String str2 = A9 == 2 ? u : null;
            if (A9 != 7 ? u != null : x10 != null && !x10.isEmpty()) {
                if (!w6 && A9 != 2) {
                    str = str.toUpperCase(Locale.ENGLISH);
                }
                switch (A9 - 1) {
                    case 1:
                        if (str2 != null) {
                            try {
                                return Boolean.valueOf(Pattern.compile(str2, true != w6 ? 66 : 0).matcher(str).matches());
                            } catch (PatternSyntaxException unused) {
                                if (s6 != null) {
                                    s6.f52431j.c(str2, "Invalid regular expression in REGEXP audience filter. expression");
                                    break;
                                }
                            }
                        }
                        break;
                    case 2:
                        return Boolean.valueOf(str.startsWith(u));
                    case 3:
                        return Boolean.valueOf(str.endsWith(u));
                    case 4:
                        return Boolean.valueOf(str.contains(u));
                    case 5:
                        return Boolean.valueOf(str.equals(u));
                    case 6:
                        if (x10 != null) {
                            return Boolean.valueOf(x10.contains(str));
                        }
                        break;
                }
            }
        }
        return null;
    }

    public static Boolean i(BigDecimal bigDecimal, X3 x32, double d7) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        Preconditions.checkNotNull(x32);
        if (x32.s()) {
            if (x32.C() != 1 && (x32.C() != 5 ? x32.v() : x32.x() && x32.z())) {
                int C9 = x32.C();
                try {
                    if (x32.C() == 5) {
                        if (H1.f0(x32.y()) && H1.f0(x32.A())) {
                            BigDecimal bigDecimal5 = new BigDecimal(x32.y());
                            bigDecimal4 = new BigDecimal(x32.A());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        }
                    } else if (H1.f0(x32.w())) {
                        bigDecimal2 = new BigDecimal(x32.w());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                    }
                    if (C9 != 5 ? bigDecimal2 != null : bigDecimal3 != null) {
                        int i10 = C9 - 1;
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    if (i10 == 4 && bigDecimal3 != null) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    if (d7 != 0.0d) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d7).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d7).multiply(new BigDecimal(2)))) < 0);
                                    }
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                            }
                        } else if (bigDecimal2 != null) {
                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    public E a() {
        E c2 = c();
        c2.getClass();
        LinkedHashMap linkedHashMap = c2.f16578e;
        for (Map.Entry entry : ((LinkedHashMap) this.f16585d).entrySet()) {
            String argumentName = (String) entry.getKey();
            C0978h argument = (C0978h) entry.getValue();
            Intrinsics.d(argumentName, "argumentName");
            Intrinsics.d(argument, "argument");
            linkedHashMap.put(argumentName, argument);
        }
        Iterator it = ((ArrayList) this.f16587f).iterator();
        while (it.hasNext()) {
            A navDeepLink = (A) it.next();
            Intrinsics.d(navDeepLink, "navDeepLink");
            ArrayList L10 = AbstractC1046a.L(linkedHashMap, new D(navDeepLink, 0));
            if (!L10.isEmpty()) {
                throw new IllegalArgumentException(("Deep link " + navDeepLink.f16554a + " can't be used to open destination " + c2 + ".\nFollowing required arguments are missing: " + L10).toString());
            }
            c2.f16576c.add(navDeepLink);
        }
        Iterator it2 = ((LinkedHashMap) this.f16586e).entrySet().iterator();
        if (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            ((Number) entry2.getKey()).intValue();
            if (entry2.getValue() != null) {
                throw new ClassCastException();
            }
            Intrinsics.d(null, "action");
            throw null;
        }
        String str = this.f16582a;
        if (str != null) {
            if (StringsKt.G1(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            String uriPattern = "android-app://androidx.navigation/".concat(str);
            Intrinsics.d(uriPattern, "uriPattern");
            ArrayList L11 = AbstractC1046a.L(linkedHashMap, new D(new A(uriPattern), 1));
            if (!L11.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + str + "\" for destination " + c2 + ". Following required arguments are missing: " + L11).toString());
            }
            c2.f16581h = LazyKt.lazy(new o0(2, uriPattern));
            c2.f16579f = uriPattern.hashCode();
            c2.f16580g = str;
        }
        int i10 = this.f16583b;
        if (i10 != -1) {
            c2.f16579f = i10;
        }
        return c2;
    }

    public void b(A navDeepLink) {
        Intrinsics.d(navDeepLink, "navDeepLink");
        ((ArrayList) this.f16587f).add(navDeepLink);
    }

    public E c() {
        return ((Y) this.f16584c).a();
    }

    public abstract int d();

    public abstract boolean e();

    public abstract boolean f();

    public F(Y y6, int i10, String str) {
        this.f16584c = y6;
        this.f16583b = i10;
        this.f16582a = str;
        this.f16585d = new LinkedHashMap();
        this.f16587f = new ArrayList();
        this.f16586e = new LinkedHashMap();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public F(V3.Y r12, Rj.InterfaceC0848d r13, java.util.Map r14) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V3.F.<init>(V3.Y, Rj.d, java.util.Map):void");
    }
}
