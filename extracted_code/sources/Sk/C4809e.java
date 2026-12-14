package sk;

import gk.AbstractC3410e;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import tk.EnumC4889a;

/* renamed from: sk.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4809e {

    /* renamed from: b, reason: collision with root package name */
    public static final Set f54914b = kotlin.collections.o.i(EnumC4889a.CLASS);

    /* renamed from: c, reason: collision with root package name */
    public static final Set f54915c = ArraysKt.o0(new EnumC4889a[]{EnumC4889a.FILE_FACADE, EnumC4889a.MULTIFILE_CLASS_PART});

    /* renamed from: d, reason: collision with root package name */
    public static final yk.f f54916d;

    /* renamed from: e, reason: collision with root package name */
    public static final yk.f f54917e;

    /* renamed from: a, reason: collision with root package name */
    public Mk.i f54918a;

    static {
        new yk.f(new int[]{1, 1, 2}, false);
        f54916d = new yk.f(new int[]{1, 1, 11}, false);
        f54917e = new yk.f(new int[]{1, 1, 13}, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0024, code lost:
    
        if (sk.C4809e.f54915c.contains((tk.EnumC4889a) r0.f10458c) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Ok.q a(ak.InterfaceC1160D r17, fk.c r18) {
        /*
            r16 = this;
            r1 = r16
            r2 = r18
            java.lang.String r3 = "Could not read data from "
            java.lang.String r0 = "kotlinClass"
            kotlin.jvm.internal.Intrinsics.d(r2, r0)
            Ml.g r0 = r2.f44781b
            java.lang.Object r4 = r0.f10460e
            java.lang.String[] r4 = (java.lang.String[]) r4
            if (r4 != 0) goto L17
            java.lang.Object r4 = r0.f10461f
            java.lang.String[] r4 = (java.lang.String[]) r4
        L17:
            r5 = 0
            if (r4 == 0) goto L27
            java.lang.Object r6 = r0.f10458c
            tk.a r6 = (tk.EnumC4889a) r6
            java.util.Set r7 = sk.C4809e.f54915c
            boolean r6 = r7.contains(r6)
            if (r6 == 0) goto L27
            goto L28
        L27:
            r4 = r5
        L28:
            if (r4 != 0) goto L2b
            goto L74
        L2b:
            java.lang.Object r6 = r0.f10459d
            r11 = r6
            yk.f r11 = (yk.f) r11
            java.lang.Object r0 = r0.f10462g
            java.lang.String[] r0 = (java.lang.String[]) r0
            if (r0 != 0) goto L37
            goto L74
        L37:
            kotlin.Pair r0 = yk.h.i(r4, r0)     // Catch: java.lang.Throwable -> L3c Ak.C0122t -> L3e
            goto L72
        L3c:
            r0 = move-exception
            goto L55
        L3e:
            r0 = move-exception
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r3 = r2.b()     // Catch: java.lang.Throwable -> L3c
            r6.append(r3)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r3 = r6.toString()     // Catch: java.lang.Throwable -> L3c
            r4.<init>(r3, r0)     // Catch: java.lang.Throwable -> L3c
            throw r4     // Catch: java.lang.Throwable -> L3c
        L55:
            Mk.i r3 = r1.c()
            Mk.j r3 = r3.f10374c
            r3.getClass()
            Mk.i r3 = r1.c()
            Mk.j r3 = r3.f10374c
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r3, r4)
            yk.f r3 = yk.f.f58555g
            boolean r3 = r11.b(r3)
            if (r3 != 0) goto Lb2
            r0 = r5
        L72:
            if (r0 != 0) goto L75
        L74:
            return r5
        L75:
            java.lang.Object r3 = r0.f50799a
            r10 = r3
            yk.g r10 = (yk.g) r10
            java.lang.Object r0 = r0.f50800b
            r9 = r0
            uk.C r9 = (uk.C) r9
            sk.g r12 = new sk.g
            r1.d(r2)
            r1.e(r2)
            int r0 = r1.b(r2)
            r12.<init>(r2, r9, r10, r0)
            Ok.q r7 = new Ok.q
            Mk.i r13 = r1.c()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "scope for "
            r0.<init>(r2)
            r0.append(r12)
            java.lang.String r2 = " in "
            r0.append(r2)
            r8 = r17
            r0.append(r8)
            java.lang.String r14 = r0.toString()
            sk.d r15 = sk.C4808d.f54913c
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            return r7
        Lb2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sk.C4809e.a(ak.D, fk.c):Ok.q");
    }

    public final int b(fk.c cVar) {
        c().f10374c.getClass();
        int i10 = cVar.f44781b.f10457b;
        if ((i10 & 64) == 0 || (i10 & 32) != 0) {
            return ((i10 & 16) == 0 || (i10 & 32) != 0) ? 1 : 3;
        }
        return 2;
    }

    public final Mk.i c() {
        Mk.i iVar = this.f54918a;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.k("components");
        throw null;
    }

    public final Mk.n d(fk.c cVar) {
        c().f10374c.getClass();
        yk.f fVar = (yk.f) cVar.f44781b.f10459d;
        Intrinsics.d(c().f10374c, "<this>");
        yk.f fVar2 = yk.f.f58555g;
        if (fVar.b(fVar2)) {
            return null;
        }
        yk.f fVar3 = (yk.f) cVar.f44781b.f10459d;
        Intrinsics.d(c().f10374c, "<this>");
        Intrinsics.d(c().f10374c, "<this>");
        boolean z5 = fVar3.f58557f;
        fVar2.getClass();
        yk.f fVar4 = z5 ? fVar2 : yk.f.f58556h;
        int i10 = fVar4.f57085b;
        int i11 = fVar2.f57085b;
        return new Mk.n(fVar3, fVar2, fVar2, (i10 <= i11 && (i10 < i11 || fVar4.f57086c <= fVar2.f57086c)) ? fVar2 : fVar4, cVar.b(), AbstractC3410e.a(cVar.f44780a));
    }

    public final boolean e(fk.c cVar) {
        c().f10374c.getClass();
        c().f10374c.getClass();
        Ml.g gVar = cVar.f44781b;
        return (gVar.f10457b & 2) != 0 && Intrinsics.areEqual((yk.f) gVar.f10459d, f54916d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (sk.C4809e.f54914b.contains((tk.EnumC4889a) r1.f10458c) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Mk.C0604d f(fk.c r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Could not read data from "
            Ml.g r1 = r7.f44781b
            java.lang.Object r2 = r1.f10460e
            java.lang.String[] r2 = (java.lang.String[]) r2
            if (r2 != 0) goto Le
            java.lang.Object r2 = r1.f10461f
            java.lang.String[] r2 = (java.lang.String[]) r2
        Le:
            r3 = 0
            if (r2 == 0) goto L1e
            java.lang.Object r4 = r1.f10458c
            tk.a r4 = (tk.EnumC4889a) r4
            java.util.Set r5 = sk.C4809e.f54914b
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto L1e
            goto L1f
        L1e:
            r2 = r3
        L1f:
            if (r2 != 0) goto L22
            goto L6a
        L22:
            java.lang.Object r4 = r1.f10459d
            yk.f r4 = (yk.f) r4
            java.lang.Object r1 = r1.f10462g
            java.lang.String[] r1 = (java.lang.String[]) r1
            if (r1 != 0) goto L2d
            goto L6a
        L2d:
            kotlin.Pair r0 = yk.h.g(r2, r1)     // Catch: java.lang.Throwable -> L32 Ak.C0122t -> L34
            goto L68
        L32:
            r0 = move-exception
            goto L4b
        L34:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L32
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L32
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = r7.b()     // Catch: java.lang.Throwable -> L32
            r5.append(r0)     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L32
            r2.<init>(r0, r1)     // Catch: java.lang.Throwable -> L32
            throw r2     // Catch: java.lang.Throwable -> L32
        L4b:
            Mk.i r1 = r6.c()
            Mk.j r1 = r1.f10374c
            r1.getClass()
            Mk.i r1 = r6.c()
            Mk.j r1 = r1.f10374c
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r1, r2)
            yk.f r1 = yk.f.f58555g
            boolean r1 = r4.b(r1)
            if (r1 != 0) goto L88
            r0 = r3
        L68:
            if (r0 != 0) goto L6b
        L6a:
            return r3
        L6b:
            java.lang.Object r1 = r0.f50799a
            yk.g r1 = (yk.g) r1
            java.lang.Object r0 = r0.f50800b
            uk.j r0 = (uk.C4991j) r0
            sk.o r2 = new sk.o
            r6.d(r7)
            r6.e(r7)
            int r3 = r6.b(r7)
            r2.<init>(r7, r3)
            Mk.d r7 = new Mk.d
            r7.<init>(r1, r0, r4, r2)
            return r7
        L88:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sk.C4809e.f(fk.c):Mk.d");
    }
}
