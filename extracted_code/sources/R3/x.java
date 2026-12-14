package R3;

import C2.M;
import fe.C3304a;
import k3.C4014e;
import k3.C4015f;
import k3.InterfaceC4016g;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final C4014e f13725a;

    /* renamed from: b, reason: collision with root package name */
    public final k3.i f13726b;

    /* renamed from: c, reason: collision with root package name */
    public C4015f f13727c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13728d;

    public x(M m, long j10, long j11) {
        this(new ie.i(11), new io.sentry.internal.debugmeta.b(m), j10, j10 + 1, 0L, j11, 188L, 1000);
    }

    public static int a(int i10, byte[] bArr) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public static int e(k3.o oVar, long j10, C3304a c3304a) {
        if (j10 == oVar.getPosition()) {
            return 0;
        }
        c3304a.f44676a = j10;
        return 1;
    }

    public final C4014e b() {
        return this.f13725a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cc, code lost:
    
        return e(r28, r8, r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int c(k3.o r28, fe.C3304a r29) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
        L6:
            k3.f r3 = r0.f13727c
            r3.getClass()
            long r4 = r3.f50456f
            long r6 = r3.f50457g
            long r8 = r3.f50458h
            long r6 = r6 - r4
            int r10 = r0.f13728d
            long r10 = (long) r10
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            r7 = 0
            k3.i r10 = r0.f13726b
            if (r6 > 0) goto L26
            r0.f13727c = r7
            r10.z()
            int r1 = e(r1, r4, r2)
            return r1
        L26:
            long r4 = r1.getPosition()
            long r4 = r8 - r4
            r11 = 0
            int r6 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r6 < 0) goto Lc8
            r13 = 262144(0x40000, double:1.295163E-318)
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 > 0) goto Lc8
            int r4 = (int) r4
            r1.z(r4)
            r1.p()
            long r4 = r3.f50452b
            k3.h r4 = r10.y(r1, r4)
            int r5 = r4.f50460a
            r15 = r11
            long r11 = r4.f50461b
            r17 = r13
            long r13 = r4.f50462c
            r4 = -3
            if (r5 == r4) goto Lbe
            r4 = -2
            if (r5 == r4) goto L9d
            r4 = -1
            if (r5 == r4) goto L7e
            if (r5 != 0) goto L76
            long r3 = r1.getPosition()
            long r3 = r13 - r3
            int r5 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r5 < 0) goto L6c
            int r5 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r5 > 0) goto L6c
            int r3 = (int) r3
            r1.z(r3)
        L6c:
            r0.f13727c = r7
            r10.z()
            int r1 = e(r1, r13, r2)
            return r1
        L76:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Invalid case"
            r1.<init>(r2)
            throw r1
        L7e:
            r3.f50455e = r11
            r3.f50457g = r13
            long r4 = r3.f50452b
            long r6 = r3.f50454d
            long r8 = r3.f50456f
            r15 = r4
            long r4 = r3.f50453c
            r25 = r4
            r17 = r6
            r21 = r8
            r19 = r11
            r23 = r13
            long r4 = k3.C4015f.a(r15, r17, r19, r21, r23, r25)
            r3.f50458h = r4
            goto L6
        L9d:
            r4 = r11
            r6 = r13
            r3.f50454d = r4
            r3.f50456f = r6
            long r8 = r3.f50452b
            long r10 = r3.f50455e
            long r12 = r3.f50457g
            long r14 = r3.f50453c
            r17 = r4
            r21 = r6
            r19 = r10
            r23 = r12
            r25 = r14
            r15 = r8
            long r4 = k3.C4015f.a(r15, r17, r19, r21, r23, r25)
            r3.f50458h = r4
            goto L6
        Lbe:
            r0.f13727c = r7
            r10.z()
            int r1 = e(r1, r8, r2)
            return r1
        Lc8:
            int r1 = e(r1, r8, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.x.c(k3.o, fe.a):int");
    }

    public final boolean d() {
        return this.f13727c != null;
    }

    public final void f(long j10) {
        C4015f c4015f = this.f13727c;
        if (c4015f == null || c4015f.f50451a != j10) {
            C4014e c4014e = this.f13725a;
            this.f13727c = new C4015f(j10, c4014e.f50445a.b(j10), c4014e.f50447c, c4014e.f50448d, c4014e.f50449e, c4014e.f50450f);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public x(C2.M r15, long r16, long r18, int r20) {
        /*
            r14 = this;
            ie.i r1 = new ie.i
            r0 = 11
            r1.<init>(r0)
            E6.m r2 = new E6.m
            r2.<init>()
            r0 = r20
            r2.f4070a = r0
            r2.f4071b = r15
            C2.y r15 = new C2.y
            r15.<init>()
            r2.f4072c = r15
            r3 = 1
            long r5 = r16 + r3
            r11 = 188(0xbc, double:9.3E-322)
            r13 = 940(0x3ac, float:1.317E-42)
            r7 = 0
            r0 = r14
            r3 = r16
            r9 = r18
            r0.<init>(r1, r2, r3, r5, r7, r9, r11, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.x.<init>(C2.M, long, long, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public x(k3.s r17, int r18, long r19, long r21) {
        /*
            r16 = this;
            r0 = r17
            java.util.Objects.requireNonNull(r0)
            int r1 = r0.f50492c
            mi.x0 r3 = new mi.x0
            r2 = 4
            r3.<init>(r2, r0)
            p3.a r4 = new p3.a
            r2 = r18
            r4.<init>(r0, r2)
            long r5 = r0.b()
            long r7 = r0.f50499j
            int r2 = r0.f50493d
            if (r2 <= 0) goto L29
            long r9 = (long) r2
            long r11 = (long) r1
            long r9 = r9 + r11
            r11 = 2
            long r9 = r9 / r11
            r11 = 1
        L26:
            long r9 = r9 + r11
            r13 = r9
            goto L43
        L29:
            int r2 = r0.f50490a
            int r9 = r0.f50491b
            if (r2 != r9) goto L33
            if (r2 <= 0) goto L33
            long r9 = (long) r2
            goto L35
        L33:
            r9 = 4096(0x1000, double:2.0237E-320)
        L35:
            int r2 = r0.f50496g
            long r11 = (long) r2
            long r9 = r9 * r11
            int r0 = r0.f50497h
            long r11 = (long) r0
            long r9 = r9 * r11
            r11 = 8
            long r9 = r9 / r11
            r11 = 64
            goto L26
        L43:
            r0 = 6
            int r15 = java.lang.Math.max(r0, r1)
            r2 = r16
            r9 = r19
            r11 = r21
            r2.<init>(r3, r4, r5, r7, r9, r11, r13, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.x.<init>(k3.s, int, long, long):void");
    }

    public x(InterfaceC4016g interfaceC4016g, k3.i iVar, long j10, long j11, long j12, long j13, long j14, int i10) {
        this.f13726b = iVar;
        this.f13728d = i10;
        this.f13725a = new C4014e(interfaceC4016g, j10, j11, j12, j13, j14);
    }
}
