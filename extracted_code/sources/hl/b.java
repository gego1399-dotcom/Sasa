package Hl;

import Gl.A;
import Gl.I;
import Gl.K;
import Gl.r;
import Gl.t;
import Nl.C0631c;
import Rh.C;
import Vb.c;
import Vl.AbstractC1011b;
import Vl.C1019j;
import Vl.C1022m;
import Vl.InterfaceC1021l;
import Vl.z;
import com.adjust.sdk.Constants;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.collections.C4073c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import xe.C5200d;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f6703a;

    /* renamed from: b, reason: collision with root package name */
    public static final r f6704b = c.M(new String[0]);

    /* renamed from: c, reason: collision with root package name */
    public static final K f6705c;

    /* renamed from: d, reason: collision with root package name */
    public static final z f6706d;

    /* renamed from: e, reason: collision with root package name */
    public static final TimeZone f6707e;

    /* renamed from: f, reason: collision with root package name */
    public static final Regex f6708f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f6709g;

    static {
        byte[] bArr = new byte[0];
        f6703a = bArr;
        C1019j c1019j = new C1019j();
        c1019j.m3write(bArr);
        long j10 = 0;
        f6705c = new K(null, j10, c1019j, 0);
        c(j10, j10, j10);
        C1022m c1022m = C1022m.f17163d;
        f6706d = AbstractC1011b.g(C5200d.d("efbbbf"), C5200d.d("feff"), C5200d.d("fffe"), C5200d.d("0000ffff"), C5200d.d("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        Intrinsics.checkNotNull(timeZone);
        f6707e = timeZone;
        f6708f = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f6709g = StringsKt.O1(StringsKt.N1(A.class.getName(), "okhttp3."), "Client");
    }

    public static final boolean a(t tVar, t other) {
        Intrinsics.d(tVar, "<this>");
        Intrinsics.d(other, "other");
        return Intrinsics.areEqual(tVar.f5984d, other.f5984d) && tVar.f5985e == other.f5985e && Intrinsics.areEqual(tVar.f5981a, other.f5981a);
    }

    public static final int b(long j10, TimeUnit timeUnit) {
        if (j10 < 0) {
            throw new IllegalStateException("timeout".concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j10);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("timeout".concat(" too large.").toString());
        }
        if (millis != 0 || j10 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException("timeout".concat(" too small.").toString());
    }

    public static final void c(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        Intrinsics.d(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        Intrinsics.d(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (!Intrinsics.areEqual(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(int i10, String str, int i11, String str2) {
        Intrinsics.d(str, "<this>");
        while (i10 < i11) {
            if (StringsKt.x1(str2, str.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int g(String str, char c2, int i10, int i11) {
        Intrinsics.d(str, "<this>");
        while (i10 < i11) {
            if (str.charAt(i10) == c2) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static /* synthetic */ int h(String str, char c2, int i10, int i11, int i12) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = str.length();
        }
        return g(str, c2, i10, i11);
    }

    public static final String i(String format, Object... objArr) {
        Intrinsics.d(format, "format");
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, format, Arrays.copyOf(copyOf, copyOf.length));
    }

    public static final boolean j(String[] strArr, String[] strArr2, Comparator comparator) {
        Intrinsics.d(strArr, "<this>");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                C4073c g8 = kotlin.jvm.internal.A.g(strArr2);
                while (g8.hasNext()) {
                    if (comparator.compare(str, (String) g8.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long k(I i10) {
        String f6 = i10.f5857f.f("Content-Length");
        if (f6 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(f6);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List l(Object... elements) {
        Intrinsics.d(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List unmodifiableList = Collections.unmodifiableList(CollectionsKt.listOf(Arrays.copyOf(objArr, objArr.length)));
        Intrinsics.c(unmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return unmodifiableList;
    }

    public static final int m(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (Intrinsics.e(charAt, 31) <= 0 || Intrinsics.e(charAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int n(int i10, int i11, String str) {
        Intrinsics.d(str, "<this>");
        while (i10 < i11) {
            char charAt = str.charAt(i10);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int o(int i10, int i11, String str) {
        Intrinsics.d(str, "<this>");
        int i12 = i11 - 1;
        if (i10 <= i12) {
            while (true) {
                char charAt = str.charAt(i12);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i12 + 1;
                }
                if (i12 == i10) {
                    break;
                }
                i12--;
            }
        }
        return i10;
    }

    public static final String[] p(String[] strArr, String[] other, Comparator comparator) {
        Intrinsics.d(other, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = other.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (comparator.compare(str, other[i10]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i10++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean q(String name) {
        Intrinsics.d(name, "name");
        return name.equalsIgnoreCase("Authorization") || name.equalsIgnoreCase("Cookie") || name.equalsIgnoreCase("Proxy-Authorization") || name.equalsIgnoreCase("Set-Cookie");
    }

    public static final int r(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset s(InterfaceC1021l interfaceC1021l, Charset charset) {
        Intrinsics.d(interfaceC1021l, "<this>");
        Intrinsics.d(charset, "default");
        int k22 = interfaceC1021l.k2(f6706d);
        if (k22 == -1) {
            return charset;
        }
        if (k22 == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.c(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (k22 == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            Intrinsics.c(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (k22 == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            Intrinsics.c(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (k22 == 3) {
            Charset charset2 = kotlin.text.a.f50919a;
            Charset charset3 = kotlin.text.a.f50923e;
            if (charset3 != null) {
                return charset3;
            }
            Charset forName = Charset.forName("UTF-32BE");
            Intrinsics.c(forName, "forName(...)");
            kotlin.text.a.f50923e = forName;
            return forName;
        }
        if (k22 != 4) {
            throw new AssertionError();
        }
        Charset charset4 = kotlin.text.a.f50919a;
        Charset charset5 = kotlin.text.a.f50922d;
        if (charset5 != null) {
            return charset5;
        }
        Charset forName2 = Charset.forName("UTF-32LE");
        Intrinsics.c(forName2, "forName(...)");
        kotlin.text.a.f50922d = forName2;
        return forName2;
    }

    public static final int t(InterfaceC1021l interfaceC1021l) {
        Intrinsics.d(interfaceC1021l, "<this>");
        return (interfaceC1021l.readByte() & 255) | ((interfaceC1021l.readByte() & 255) << 16) | ((interfaceC1021l.readByte() & 255) << 8);
    }

    public static final boolean u(Vl.K k10, int i10) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Intrinsics.d(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        long c2 = k10.B().e() ? k10.B().c() - nanoTime : Long.MAX_VALUE;
        k10.B().d(Math.min(c2, timeUnit.toNanos(i10)) + nanoTime);
        try {
            C1019j c1019j = new C1019j();
            while (k10.J1(c1019j, 8192L) != -1) {
                c1019j.a();
            }
            if (c2 == Long.MAX_VALUE) {
                k10.B().a();
                return true;
            }
            k10.B().d(nanoTime + c2);
            return true;
        } catch (InterruptedIOException unused) {
            if (c2 == Long.MAX_VALUE) {
                k10.B().a();
                return false;
            }
            k10.B().d(nanoTime + c2);
            return false;
        } catch (Throwable th2) {
            if (c2 == Long.MAX_VALUE) {
                k10.B().a();
            } else {
                k10.B().d(nanoTime + c2);
            }
            throw th2;
        }
    }

    public static final r v(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0631c c0631c = (C0631c) it.next();
            C1022m c1022m = c0631c.f10883a;
            C1022m c1022m2 = c0631c.f10884b;
            String s6 = c1022m.s();
            String s10 = c1022m2.s();
            arrayList.add(s6);
            arrayList.add(StringsKt.g2(s10).toString());
        }
        return new r((String[]) arrayList.toArray(new String[0]));
    }

    public static final String w(t tVar, boolean z5) {
        Intrinsics.d(tVar, "<this>");
        int i10 = tVar.f5985e;
        String str = tVar.f5984d;
        if (StringsKt.w1(str, ":", false)) {
            str = C.i(']', "[", str);
        }
        if (!z5) {
            String scheme = tVar.f5981a;
            Intrinsics.d(scheme, "scheme");
            if (i10 == (Intrinsics.areEqual(scheme, "http") ? 80 : Intrinsics.areEqual(scheme, Constants.SCHEME) ? 443 : -1)) {
                return str;
            }
        }
        return str + ':' + i10;
    }

    public static final List x(List list) {
        Intrinsics.d(list, "<this>");
        List unmodifiableList = Collections.unmodifiableList(CollectionsKt.I0(list));
        Intrinsics.c(unmodifiableList, "unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    public static final int y(int i10, String str) {
        if (str == null) {
            return i10;
        }
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    public static final String z(int i10, int i11, String str) {
        int n = n(i10, i11, str);
        String substring = str.substring(n, o(n, i11, str));
        Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
