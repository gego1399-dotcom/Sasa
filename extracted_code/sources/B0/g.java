package B0;

import A0.C0076u;

/* loaded from: classes3.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final c f1362a;

    /* renamed from: b, reason: collision with root package name */
    public final c f1363b;

    /* renamed from: c, reason: collision with root package name */
    public final c f1364c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f1365d;

    public g(c cVar, c cVar2, c cVar3, float[] fArr) {
        this.f1362a = cVar;
        this.f1363b = cVar2;
        this.f1364c = cVar3;
        this.f1365d = fArr;
    }

    public long a(long j10) {
        float h6 = C0076u.h(j10);
        float g8 = C0076u.g(j10);
        float e10 = C0076u.e(j10);
        float d7 = C0076u.d(j10);
        c cVar = this.f1363b;
        long d8 = cVar.d(h6, g8, e10);
        float intBitsToFloat = Float.intBitsToFloat((int) (d8 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (d8 & 4294967295L));
        float e11 = cVar.e(h6, g8, e10);
        float[] fArr = this.f1365d;
        if (fArr != null) {
            intBitsToFloat *= fArr[0];
            intBitsToFloat2 *= fArr[1];
            e11 *= fArr[2];
        }
        float f6 = intBitsToFloat;
        float f10 = intBitsToFloat2;
        return this.f1364c.f(f6, f10, e11, d7, this.f1362a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g(B0.c r9, B0.c r10, int r11) {
        /*
            r8 = this;
            long r0 = r9.f1335b
            long r2 = B0.b.f1329a
            boolean r0 = B0.b.a(r0, r2)
            if (r0 == 0) goto Lf
            B0.c r0 = B0.j.a(r9)
            goto L10
        Lf:
            r0 = r9
        L10:
            long r4 = r10.f1335b
            boolean r1 = B0.b.a(r4, r2)
            if (r1 == 0) goto L1d
            B0.c r1 = B0.j.a(r10)
            goto L1e
        L1d:
            r1 = r10
        L1e:
            r4 = 3
            if (r11 != r4) goto L69
            long r5 = r9.f1335b
            boolean r11 = B0.b.a(r5, r2)
            long r5 = r10.f1335b
            boolean r2 = B0.b.a(r5, r2)
            if (r11 == 0) goto L32
            if (r2 == 0) goto L32
            goto L69
        L32:
            if (r11 != 0) goto L36
            if (r2 == 0) goto L69
        L36:
            if (r11 == 0) goto L39
            goto L3a
        L39:
            r9 = r10
        L3a:
            B0.q r9 = (B0.q) r9
            B0.s r9 = r9.f1386d
            float[] r3 = B0.j.f1371e
            if (r11 == 0) goto L47
            float[] r11 = r9.a()
            goto L48
        L47:
            r11 = r3
        L48:
            if (r2 == 0) goto L4e
            float[] r3 = r9.a()
        L4e:
            r9 = 0
            r2 = r11[r9]
            r5 = r3[r9]
            float r2 = r2 / r5
            r5 = 1
            r6 = r11[r5]
            r7 = r3[r5]
            float r6 = r6 / r7
            r7 = 2
            r11 = r11[r7]
            r3 = r3[r7]
            float r11 = r11 / r3
            float[] r3 = new float[r4]
            r3[r9] = r2
            r3[r5] = r6
            r3[r7] = r11
            goto L6a
        L69:
            r3 = 0
        L6a:
            r8.<init>(r10, r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B0.g.<init>(B0.c, B0.c, int):void");
    }
}
