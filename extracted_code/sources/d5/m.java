package d5;

import Gl.C;
import Gl.C0406c;
import Gl.D;
import Gl.r;
import Gl.w;
import Vl.A;
import Vl.AbstractC1011b;
import Vl.E;
import android.webkit.MimeTypeMap;
import b5.C1473i;
import c5.C1583b;
import c5.C1587f;
import h1.AbstractC3533l;
import java.io.IOException;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;

/* loaded from: classes3.dex */
public final class m implements h {

    /* renamed from: e, reason: collision with root package name */
    public static final C0406c f41838e = new C0406c(true, true, -1, -1, false, false, false, -1, -1, false, false, false, null);

    /* renamed from: f, reason: collision with root package name */
    public static final C0406c f41839f = new C0406c(true, false, -1, -1, false, false, false, -1, -1, true, false, false, null);

    /* renamed from: a, reason: collision with root package name */
    public final String f41840a;

    /* renamed from: b, reason: collision with root package name */
    public final j5.n f41841b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f41842c;

    /* renamed from: d, reason: collision with root package name */
    public final Lazy f41843d;

    public m(String str, j5.n nVar, Lazy lazy, Lazy lazy2) {
        this.f41840a = str;
        this.f41841b = nVar;
        this.f41842c = lazy;
        this.f41843d = lazy2;
    }

    public static String d(String str, w wVar) {
        String b7;
        String str2 = wVar == null ? null : wVar.f5993a;
        if ((str2 == null || p.m1(str2, "text/plain", false)) && (b7 = n5.f.b(MimeTypeMap.getSingleton(), str)) != null) {
            return b7;
        }
        if (str2 == null) {
            return null;
        }
        return StringsKt.Z1(str2, ';');
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x01c7 A[Catch: Exception -> 0x01f3, TryCatch #3 {Exception -> 0x01f3, blocks: (B:16:0x01c0, B:18:0x01c7, B:21:0x01ef, B:25:0x01f6, B:26:0x01fb), top: B:15:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01f6 A[Catch: Exception -> 0x01f3, TryCatch #3 {Exception -> 0x01f3, blocks: (B:16:0x01c0, B:18:0x01c7, B:21:0x01ef, B:25:0x01f6, B:26:0x01fb), top: B:15:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0200 A[Catch: Exception -> 0x00d8, TryCatch #2 {Exception -> 0x00d8, blocks: (B:29:0x01fc, B:30:0x01ff, B:39:0x0139, B:41:0x0200, B:42:0x0205, B:79:0x00a0, B:81:0x00ac, B:84:0x00dc, B:87:0x00f5, B:89:0x0120, B:93:0x00c2, B:95:0x00ca, B:97:0x010b, B:98:0x0112, B:99:0x0113), top: B:7:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a0 A[Catch: Exception -> 0x00d8, TRY_ENTER, TryCatch #2 {Exception -> 0x00d8, blocks: (B:29:0x01fc, B:30:0x01ff, B:39:0x0139, B:41:0x0200, B:42:0x0205, B:79:0x00a0, B:81:0x00ac, B:84:0x00dc, B:87:0x00f5, B:89:0x0120, B:93:0x00c2, B:95:0x00ca, B:97:0x010b, B:98:0x0112, B:99:0x0113), top: B:7:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0113 A[Catch: Exception -> 0x00d8, TryCatch #2 {Exception -> 0x00d8, blocks: (B:29:0x01fc, B:30:0x01ff, B:39:0x0139, B:41:0x0200, B:42:0x0205, B:79:0x00a0, B:81:0x00ac, B:84:0x00dc, B:87:0x00f5, B:89:0x0120, B:93:0x00c2, B:95:0x00ca, B:97:0x010b, B:98:0x0112, B:99:0x0113), top: B:7:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    @Override // d5.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d5.m.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(Gl.D r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof d5.k
            if (r0 == 0) goto L13
            r0 = r6
            d5.k r0 = (d5.k) r0
            int r1 = r0.f41833l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f41833l = r1
            goto L18
        L13:
            d5.k r0 = new d5.k
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f41831j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f41833l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)
            goto L97
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.a(r6)
            android.graphics.Bitmap$Config[] r6 = n5.f.f52153a
            android.os.Looper r6 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            kotlin.Lazy r2 = r4.f41842c
            if (r6 == 0) goto L67
            j5.n r6 = r4.f41841b
            int r6 = r6.m
            boolean r6 = h1.AbstractC3533l.g(r6)
            if (r6 != 0) goto L61
            java.lang.Object r6 = r2.getValue()
            Gl.d r6 = (Gl.InterfaceC0407d) r6
            Gl.A r6 = (Gl.A) r6
            Kl.j r5 = r6.b(r5)
            Gl.I r5 = r5.e()
            goto L9a
        L61:
            android.os.NetworkOnMainThreadException r5 = new android.os.NetworkOnMainThreadException
            r5.<init>()
            throw r5
        L67:
            java.lang.Object r6 = r2.getValue()
            Gl.d r6 = (Gl.InterfaceC0407d) r6
            Gl.A r6 = (Gl.A) r6
            Kl.j r5 = r6.b(r5)
            r0.f41833l = r3
            dl.n r6 = new dl.n
            kotlin.coroutines.Continuation r0 = Bj.g.intercepted(r0)
            r6.<init>(r3, r0)
            r6.s()
            Ck.k r0 = new Ck.k
            r2 = 7
            r0.<init>(r2, r5, r6)
            r5.d(r0)
            r6.u(r0)
            java.lang.Object r6 = r6.r()
            Bj.h.getCOROUTINE_SUSPENDED()
            if (r6 != r1) goto L97
            return r1
        L97:
            r5 = r6
            Gl.I r5 = (Gl.I) r5
        L9a:
            boolean r6 = r5.b()
            int r0 = r5.f5855d
            if (r6 != 0) goto Lc5
            r6 = 304(0x130, float:4.26E-43)
            if (r0 == r6) goto Lc5
            Gl.L r6 = r5.f5858g
            if (r6 != 0) goto Lab
            goto Lae
        Lab:
            n5.f.a(r6)
        Lae:
            i5.e r6 = new i5.e
            java.lang.String r1 = "HTTP "
            java.lang.String r2 = ": "
            java.lang.StringBuilder r0 = j0.f.l(r0, r1, r2)
            java.lang.String r5 = r5.f5854c
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
        Lc5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: d5.m.b(Gl.D, Cj.c):java.lang.Object");
    }

    public final Vl.p c() {
        Object value = this.f41843d.getValue();
        Intrinsics.checkNotNull(value);
        return ((C1587f) value).f23568a;
    }

    public final D e() {
        C c2 = new C(0);
        c2.o(this.f41840a);
        j5.n nVar = this.f41841b;
        r headers = nVar.f49909h;
        Intrinsics.d(headers, "headers");
        c2.f5826d = headers.r();
        for (Map.Entry entry : nVar.f49910i.f49924a.entrySet()) {
            c2.n((Class) entry.getKey(), entry.getValue());
        }
        int i10 = nVar.f49913l;
        boolean g8 = AbstractC3533l.g(i10);
        boolean g9 = AbstractC3533l.g(nVar.m);
        if (!g9 && g8) {
            c2.c(C0406c.f5896o);
        } else if (!g9 || g8) {
            if (!g9 && !g8) {
                c2.c(f41839f);
            }
        } else if (AbstractC3533l.i(i10)) {
            c2.c(C0406c.n);
        } else {
            c2.c(f41838e);
        }
        return c2.b();
    }

    public final i5.b f(Rf.a aVar) {
        i5.b bVar;
        try {
            Vl.p c2 = c();
            C1583b c1583b = (C1583b) aVar.f14437b;
            if (c1583b.f23548b) {
                throw new IllegalStateException("snapshot is closed");
            }
            E c4 = AbstractC1011b.c(c2.l((A) c1583b.f23547a.f23540c.get(0)));
            try {
                bVar = new i5.b(c4);
                th = null;
            } catch (Throwable th2) {
                th = th2;
                bVar = null;
            }
            try {
                c4.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                } else {
                    kotlin.jvm.internal.k.i(th, th3);
                }
            }
            if (th != null) {
                throw th;
            }
            Intrinsics.checkNotNull(bVar);
            return bVar;
        } catch (IOException unused) {
            return null;
        }
    }

    public final C1473i g(Rf.a aVar) {
        C1583b c1583b = (C1583b) aVar.f14437b;
        if (c1583b.f23548b) {
            throw new IllegalStateException("snapshot is closed");
        }
        A a2 = (A) c1583b.f23547a.f23540c.get(1);
        Vl.p c2 = c();
        this.f41841b.getClass();
        return new C1473i(a2, c2, this.f41840a, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Rf.a h(Rf.a r6, Gl.D r7, Gl.I r8, i5.b r9) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d5.m.h(Rf.a, Gl.D, Gl.I, i5.b):Rf.a");
    }
}
