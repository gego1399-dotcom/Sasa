package c5;

import A.P;
import Rd.A0;
import Vl.A;
import Vl.AbstractC1011b;
import Vl.C;
import Vl.p;
import com.google.android.gms.internal.auth.AbstractC2083t;
import dl.AbstractC3026C;
import dl.J;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* renamed from: c5.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1585d implements Closeable, Flushable {

    /* renamed from: q, reason: collision with root package name */
    public static final Regex f23551q = new Regex("[a-z0-9_-]{1,120}");

    /* renamed from: a, reason: collision with root package name */
    public final A f23552a;

    /* renamed from: b, reason: collision with root package name */
    public final long f23553b;

    /* renamed from: c, reason: collision with root package name */
    public final A f23554c;

    /* renamed from: d, reason: collision with root package name */
    public final A f23555d;

    /* renamed from: e, reason: collision with root package name */
    public final A f23556e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f23557f;

    /* renamed from: g, reason: collision with root package name */
    public final il.d f23558g;

    /* renamed from: h, reason: collision with root package name */
    public long f23559h;

    /* renamed from: i, reason: collision with root package name */
    public int f23560i;

    /* renamed from: j, reason: collision with root package name */
    public C f23561j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f23562k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f23563l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f23564o;

    /* renamed from: p, reason: collision with root package name */
    public final C1584c f23565p;

    public C1585d(long j10, p pVar, A a2, AbstractC3026C abstractC3026C) {
        this.f23552a = a2;
        this.f23553b = j10;
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f23554c = a2.d("journal");
        this.f23555d = a2.d("journal.tmp");
        this.f23556e = a2.d("journal.bkp");
        this.f23557f = new LinkedHashMap(0, 0.75f, true);
        this.f23558g = J.b(A0.L(J.d(), abstractC3026C.R(1)));
        this.f23565p = new C1584c(pVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x011c, code lost:
    
        if ((r10.f23560i >= 2000) != false) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0115 A[Catch: all -> 0x0037, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:11:0x0018, B:13:0x0022, B:16:0x0032, B:27:0x0041, B:29:0x0059, B:30:0x0076, B:34:0x008d, B:35:0x0089, B:37:0x005f, B:39:0x006f, B:41:0x00ad, B:43:0x00b4, B:46:0x00b9, B:48:0x00ca, B:51:0x00cf, B:52:0x010a, B:54:0x0115, B:60:0x011e, B:61:0x00e7, B:63:0x00fc, B:65:0x0107, B:68:0x009c, B:70:0x0123, B:71:0x012a), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(c5.C1585d r10, A6.c r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c5.C1585d.a(c5.d, A6.c, boolean):void");
    }

    public static void l(String str) {
        if (!f23551q.c(str)) {
            throw new IllegalArgumentException(Rh.C.i('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    public final synchronized A6.c b(String str) {
        if (this.m) {
            throw new IllegalStateException("cache is closed");
        }
        l(str);
        d();
        C1582a c1582a = (C1582a) this.f23557f.get(str);
        if ((c1582a == null ? null : c1582a.f23544g) != null) {
            return null;
        }
        if (c1582a != null && c1582a.f23545h != 0) {
            return null;
        }
        if (!this.n && !this.f23564o) {
            C c2 = this.f23561j;
            Intrinsics.checkNotNull(c2);
            c2.m0("DIRTY");
            c2.writeByte(32);
            c2.m0(str);
            c2.writeByte(10);
            c2.flush();
            if (this.f23562k) {
                return null;
            }
            if (c1582a == null) {
                c1582a = new C1582a(this, str);
                this.f23557f.put(str, c1582a);
            }
            A6.c cVar = new A6.c(this, c1582a);
            c1582a.f23544g = cVar;
            return cVar;
        }
        e();
        return null;
    }

    public final synchronized C1583b c(String str) {
        if (this.m) {
            throw new IllegalStateException("cache is closed");
        }
        l(str);
        d();
        C1582a c1582a = (C1582a) this.f23557f.get(str);
        C1583b a2 = c1582a == null ? null : c1582a.a();
        if (a2 == null) {
            return null;
        }
        boolean z5 = true;
        this.f23560i++;
        C c2 = this.f23561j;
        Intrinsics.checkNotNull(c2);
        c2.m0("READ");
        c2.writeByte(32);
        c2.m0(str);
        c2.writeByte(10);
        if (this.f23560i < 2000) {
            z5 = false;
        }
        if (z5) {
            e();
        }
        return a2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f23563l && !this.m) {
                int i10 = 0;
                Object[] array = this.f23557f.values().toArray(new C1582a[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                C1582a[] c1582aArr = (C1582a[]) array;
                int length = c1582aArr.length;
                while (i10 < length) {
                    C1582a c1582a = c1582aArr[i10];
                    i10++;
                    A6.c cVar = c1582a.f23544g;
                    if (cVar != null) {
                        C1582a c1582a2 = (C1582a) cVar.f655b;
                        if (Intrinsics.areEqual(c1582a2.f23544g, cVar)) {
                            c1582a2.f23543f = true;
                        }
                    }
                }
                k();
                J.h(this.f23558g, null);
                C c2 = this.f23561j;
                Intrinsics.checkNotNull(c2);
                c2.close();
                this.f23561j = null;
                this.m = true;
                return;
            }
            this.m = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void d() {
        try {
            if (this.f23563l) {
                return;
            }
            this.f23565p.e(this.f23555d);
            if (this.f23565p.f(this.f23556e)) {
                if (this.f23565p.f(this.f23554c)) {
                    this.f23565p.e(this.f23556e);
                } else {
                    this.f23565p.b(this.f23556e, this.f23554c);
                }
            }
            if (this.f23565p.f(this.f23554c)) {
                try {
                    h();
                    g();
                    this.f23563l = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        AbstractC2083t.q(this.f23565p, this.f23552a);
                        this.m = false;
                    } catch (Throwable th2) {
                        this.m = false;
                        throw th2;
                    }
                }
            }
            m();
            this.f23563l = true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void e() {
        J.x(this.f23558g, null, null, new S7.f(this, null, 4), 3);
    }

    public final C f() {
        C1584c c1584c = this.f23565p;
        c1584c.getClass();
        A file = this.f23554c;
        Intrinsics.d(file, "file");
        return AbstractC1011b.b(new C1586e(c1584c.a(file), new P(29, this)));
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f23563l) {
            if (this.m) {
                throw new IllegalStateException("cache is closed");
            }
            k();
            C c2 = this.f23561j;
            Intrinsics.checkNotNull(c2);
            c2.flush();
        }
    }

    public final void g() {
        Iterator it = this.f23557f.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            C1582a c1582a = (C1582a) it.next();
            int i10 = 0;
            if (c1582a.f23544g == null) {
                while (i10 < 2) {
                    j10 += c1582a.f23539b[i10];
                    i10++;
                }
            } else {
                c1582a.f23544g = null;
                while (i10 < 2) {
                    A a2 = (A) c1582a.f23540c.get(i10);
                    C1584c c1584c = this.f23565p;
                    c1584c.e(a2);
                    c1584c.e((A) c1582a.f23541d.get(i10));
                    i10++;
                }
                it.remove();
            }
        }
        this.f23559h = j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            r13 = this;
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            c5.c r2 = r13.f23565p
            Vl.A r3 = r13.f23554c
            Vl.K r2 = r2.l(r3)
            Vl.E r2 = Vl.AbstractC1011b.c(r2)
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r5 = 0
            java.lang.String r6 = r2.a0(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r7 = r2.a0(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r8 = r2.a0(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r9 = r2.a0(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r10 = r2.a0(r3)     // Catch: java.lang.Throwable -> L61
            java.lang.String r11 = "libcore.io.DiskLruCache"
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r6)     // Catch: java.lang.Throwable -> L61
            if (r11 == 0) goto L7f
            java.lang.String r11 = "1"
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r7)     // Catch: java.lang.Throwable -> L61
            if (r11 == 0) goto L7f
            r11 = 1
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L61
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r8)     // Catch: java.lang.Throwable -> L61
            if (r11 == 0) goto L7f
            r11 = 2
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L61
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r9)     // Catch: java.lang.Throwable -> L61
            if (r11 == 0) goto L7f
            int r11 = r10.length()     // Catch: java.lang.Throwable -> L61
            if (r11 > 0) goto L7f
            r0 = 0
        L57:
            java.lang.String r1 = r2.a0(r3)     // Catch: java.lang.Throwable -> L61 java.io.EOFException -> L63
            r13.i(r1)     // Catch: java.lang.Throwable -> L61 java.io.EOFException -> L63
            int r0 = r0 + 1
            goto L57
        L61:
            r0 = move-exception
            goto Lae
        L63:
            java.util.LinkedHashMap r1 = r13.f23557f     // Catch: java.lang.Throwable -> L61
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L61
            int r0 = r0 - r1
            r13.f23560i = r0     // Catch: java.lang.Throwable -> L61
            boolean r0 = r2.n1()     // Catch: java.lang.Throwable -> L61
            if (r0 != 0) goto L76
            r13.m()     // Catch: java.lang.Throwable -> L61
            goto L7c
        L76:
            Vl.C r0 = r13.f()     // Catch: java.lang.Throwable -> L61
            r13.f23561j = r0     // Catch: java.lang.Throwable -> L61
        L7c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L61
            goto Lb1
        L7f:
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Throwable -> L61
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L61
            r4.append(r6)     // Catch: java.lang.Throwable -> L61
            r4.append(r0)     // Catch: java.lang.Throwable -> L61
            r4.append(r7)     // Catch: java.lang.Throwable -> L61
            r4.append(r0)     // Catch: java.lang.Throwable -> L61
            r4.append(r8)     // Catch: java.lang.Throwable -> L61
            r4.append(r0)     // Catch: java.lang.Throwable -> L61
            r4.append(r9)     // Catch: java.lang.Throwable -> L61
            r4.append(r0)     // Catch: java.lang.Throwable -> L61
            r4.append(r10)     // Catch: java.lang.Throwable -> L61
            r0 = 93
            r4.append(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L61
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L61
            throw r3     // Catch: java.lang.Throwable -> L61
        Lae:
            r12 = r5
            r5 = r0
            r0 = r12
        Lb1:
            r2.close()     // Catch: java.lang.Throwable -> Lb5
            goto Lbd
        Lb5:
            r1 = move-exception
            if (r5 != 0) goto Lba
            r5 = r1
            goto Lbd
        Lba:
            kotlin.jvm.internal.k.i(r5, r1)
        Lbd:
            if (r5 != 0) goto Lc3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return
        Lc3:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c5.C1585d.h():void");
    }

    public final void i(String str) {
        String substring;
        int i10 = 0;
        int D12 = StringsKt.D1(str, ' ', 0, 6);
        if (D12 == -1) {
            throw new IOException(Intrinsics.j(str, "unexpected journal line: "));
        }
        int i11 = D12 + 1;
        int D13 = StringsKt.D1(str, ' ', i11, 4);
        LinkedHashMap linkedHashMap = this.f23557f;
        if (D13 == -1) {
            substring = str.substring(i11);
            Intrinsics.c(substring, "this as java.lang.String).substring(startIndex)");
            if (D12 == 6 && kotlin.text.p.m1(str, "REMOVE", false)) {
                linkedHashMap.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i11, D13);
            Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        Object obj = linkedHashMap.get(substring);
        if (obj == null) {
            obj = new C1582a(this, substring);
            linkedHashMap.put(substring, obj);
        }
        C1582a c1582a = (C1582a) obj;
        if (D13 == -1 || D12 != 5 || !kotlin.text.p.m1(str, "CLEAN", false)) {
            if (D13 == -1 && D12 == 5 && kotlin.text.p.m1(str, "DIRTY", false)) {
                c1582a.f23544g = new A6.c(this, c1582a);
                return;
            } else {
                if (D13 != -1 || D12 != 4 || !kotlin.text.p.m1(str, "READ", false)) {
                    throw new IOException(Intrinsics.j(str, "unexpected journal line: "));
                }
                return;
            }
        }
        String substring2 = str.substring(D13 + 1);
        Intrinsics.c(substring2, "this as java.lang.String).substring(startIndex)");
        List R12 = StringsKt.R1(substring2, new char[]{' '});
        c1582a.f23542e = true;
        c1582a.f23544g = null;
        if (R12.size() != 2) {
            throw new IOException(Intrinsics.j(R12, "unexpected journal line: "));
        }
        try {
            int size = R12.size();
            while (i10 < size) {
                int i12 = i10 + 1;
                c1582a.f23539b[i10] = Long.parseLong((String) R12.get(i10));
                i10 = i12;
            }
        } catch (NumberFormatException unused) {
            throw new IOException(Intrinsics.j(R12, "unexpected journal line: "));
        }
    }

    public final void j(C1582a c1582a) {
        A6.c cVar;
        C c2;
        int i10 = c1582a.f23545h;
        String str = c1582a.f23538a;
        if (i10 > 0 && (c2 = this.f23561j) != null) {
            c2.m0("DIRTY");
            c2.writeByte(32);
            c2.m0(str);
            c2.writeByte(10);
            c2.flush();
        }
        if (c1582a.f23545h > 0 || (cVar = c1582a.f23544g) != null) {
            c1582a.f23543f = true;
            return;
        }
        if (cVar != null) {
            C1582a c1582a2 = (C1582a) cVar.f655b;
            if (Intrinsics.areEqual(c1582a2.f23544g, cVar)) {
                c1582a2.f23543f = true;
            }
        }
        for (int i11 = 0; i11 < 2; i11++) {
            this.f23565p.e((A) c1582a.f23540c.get(i11));
            long j10 = this.f23559h;
            long[] jArr = c1582a.f23539b;
            this.f23559h = j10 - jArr[i11];
            jArr[i11] = 0;
        }
        this.f23560i++;
        C c4 = this.f23561j;
        if (c4 != null) {
            c4.m0("REMOVE");
            c4.writeByte(32);
            c4.m0(str);
            c4.writeByte(10);
        }
        this.f23557f.remove(str);
        if (this.f23560i >= 2000) {
            e();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        j(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k() {
        /*
            r4 = this;
        L0:
            long r0 = r4.f23559h
            long r2 = r4.f23553b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L27
            java.util.LinkedHashMap r0 = r4.f23557f
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            c5.a r1 = (c5.C1582a) r1
            boolean r2 = r1.f23543f
            if (r2 != 0) goto L12
            r4.j(r1)
            goto L0
        L26:
            return
        L27:
            r0 = 0
            r4.n = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c5.C1585d.k():void");
    }

    public final synchronized void m() {
        Unit unit;
        try {
            C c2 = this.f23561j;
            if (c2 != null) {
                c2.close();
            }
            C b7 = AbstractC1011b.b(this.f23565p.k(this.f23555d));
            Throwable th2 = null;
            try {
                b7.m0("libcore.io.DiskLruCache");
                b7.writeByte(10);
                b7.m0("1");
                b7.writeByte(10);
                b7.Q0(1);
                b7.writeByte(10);
                b7.Q0(2);
                b7.writeByte(10);
                b7.writeByte(10);
                for (C1582a c1582a : this.f23557f.values()) {
                    if (c1582a.f23544g != null) {
                        b7.m0("DIRTY");
                        b7.writeByte(32);
                        b7.m0(c1582a.f23538a);
                        b7.writeByte(10);
                    } else {
                        b7.m0("CLEAN");
                        b7.writeByte(32);
                        b7.m0(c1582a.f23538a);
                        long[] jArr = c1582a.f23539b;
                        int length = jArr.length;
                        int i10 = 0;
                        while (i10 < length) {
                            long j10 = jArr[i10];
                            i10++;
                            b7.writeByte(32);
                            b7.Q0(j10);
                        }
                        b7.writeByte(10);
                    }
                }
                unit = Unit.INSTANCE;
            } catch (Throwable th3) {
                unit = null;
                th2 = th3;
            }
            try {
                b7.close();
            } catch (Throwable th4) {
                if (th2 == null) {
                    th2 = th4;
                } else {
                    k.i(th2, th4);
                }
            }
            if (th2 != null) {
                throw th2;
            }
            Intrinsics.checkNotNull(unit);
            if (this.f23565p.f(this.f23554c)) {
                this.f23565p.b(this.f23554c, this.f23556e);
                this.f23565p.b(this.f23555d, this.f23554c);
                this.f23565p.e(this.f23556e);
            } else {
                this.f23565p.b(this.f23555d, this.f23554c);
            }
            this.f23561j = f();
            this.f23560i = 0;
            this.f23562k = false;
            this.f23564o = false;
        } finally {
        }
    }
}
