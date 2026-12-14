package B0;

import A0.M;
import A0.x;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class q extends c {

    /* renamed from: r, reason: collision with root package name */
    public static final x f1385r = new x(8);

    /* renamed from: d, reason: collision with root package name */
    public final s f1386d;

    /* renamed from: e, reason: collision with root package name */
    public final float f1387e;

    /* renamed from: f, reason: collision with root package name */
    public final float f1388f;

    /* renamed from: g, reason: collision with root package name */
    public final r f1389g;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f1390h;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f1391i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f1392j;

    /* renamed from: k, reason: collision with root package name */
    public final i f1393k;

    /* renamed from: l, reason: collision with root package name */
    public final p f1394l;
    public final m m;
    public final i n;

    /* renamed from: o, reason: collision with root package name */
    public final p f1395o;

    /* renamed from: p, reason: collision with root package name */
    public final m f1396p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f1397q;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q(java.lang.String r16, float[] r17, B0.s r18, final B0.r r19, int r20) {
        /*
            r15 = this;
            r9 = r19
            double r0 = r9.f1398a
            r2 = -4609434218613702656(0xc008000000000000, double:-3.0)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Lc
            r4 = 1
            goto Ld
        Lc:
            r4 = 0
        Ld:
            double r5 = r9.f1404g
            double r7 = r9.f1403f
            r10 = -4611686018427387904(0xc000000000000000, double:-2.0)
            r12 = 0
            if (r4 == 0) goto L1e
            B0.o r4 = new B0.o
            r14 = 4
            r4.<init>()
            goto L3e
        L1e:
            int r4 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r4 != 0) goto L29
            B0.o r4 = new B0.o
            r14 = 5
            r4.<init>()
            goto L3e
        L29:
            int r4 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r4 != 0) goto L38
            int r4 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r4 != 0) goto L38
            B0.o r4 = new B0.o
            r14 = 6
            r4.<init>()
            goto L3e
        L38:
            B0.o r4 = new B0.o
            r14 = 7
            r4.<init>()
        L3e:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L4a
            B0.o r0 = new B0.o
            r1 = 0
            r0.<init>()
        L48:
            r6 = r0
            goto L6b
        L4a:
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r0 != 0) goto L55
            B0.o r0 = new B0.o
            r1 = 1
            r0.<init>()
            goto L48
        L55:
            int r0 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r0 != 0) goto L64
            int r0 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r0 != 0) goto L64
            B0.o r0 = new B0.o
            r1 = 2
            r0.<init>()
            goto L48
        L64:
            B0.o r0 = new B0.o
            r1 = 3
            r0.<init>()
            goto L48
        L6b:
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r5 = r4
            r4 = 0
            r0 = r15
            r1 = r16
            r2 = r17
            r3 = r18
            r10 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B0.q.<init>(java.lang.String, float[], B0.s, B0.r, int):void");
    }

    @Override // B0.c
    public final float a(int i10) {
        return this.f1388f;
    }

    @Override // B0.c
    public final float b(int i10) {
        return this.f1387e;
    }

    @Override // B0.c
    public final boolean c() {
        return this.f1397q;
    }

    @Override // B0.c
    public final long d(float f6, float f10, float f11) {
        double d7 = f6;
        m mVar = this.f1396p;
        float b7 = (float) mVar.b(d7);
        float b8 = (float) mVar.b(f10);
        float b10 = (float) mVar.b(f11);
        float[] fArr = this.f1391i;
        if (fArr.length < 9) {
            return 0L;
        }
        float f12 = (fArr[6] * b10) + (fArr[3] * b8) + (fArr[0] * b7);
        float f13 = (fArr[7] * b10) + (fArr[4] * b8) + (fArr[1] * b7);
        return (Float.floatToRawIntBits(f13) & 4294967295L) | (Float.floatToRawIntBits(f12) << 32);
    }

    @Override // B0.c
    public final float e(float f6, float f10, float f11) {
        double d7 = f6;
        m mVar = this.f1396p;
        float b7 = (float) mVar.b(d7);
        float b8 = (float) mVar.b(f10);
        float b10 = (float) mVar.b(f11);
        float[] fArr = this.f1391i;
        return (fArr[8] * b10) + (fArr[5] * b8) + (fArr[2] * b7);
    }

    @Override // B0.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        q qVar = (q) obj;
        r rVar = qVar.f1389g;
        if (Float.compare(qVar.f1387e, this.f1387e) != 0 || Float.compare(qVar.f1388f, this.f1388f) != 0 || !Intrinsics.areEqual(this.f1386d, qVar.f1386d) || !Arrays.equals(this.f1390h, qVar.f1390h)) {
            return false;
        }
        r rVar2 = this.f1389g;
        if (rVar2 != null) {
            return Intrinsics.areEqual(rVar2, rVar);
        }
        if (rVar == null) {
            return true;
        }
        if (Intrinsics.areEqual(this.f1393k, qVar.f1393k)) {
            return Intrinsics.areEqual(this.n, qVar.n);
        }
        return false;
    }

    @Override // B0.c
    public final long f(float f6, float f10, float f11, float f12, c cVar) {
        float[] fArr = this.f1392j;
        float f13 = (fArr[6] * f11) + (fArr[3] * f10) + (fArr[0] * f6);
        float f14 = (fArr[7] * f11) + (fArr[4] * f10) + (fArr[1] * f6);
        float f15 = (fArr[8] * f11) + (fArr[5] * f10) + (fArr[2] * f6);
        m mVar = this.m;
        return M.b((float) mVar.b(f13), (float) mVar.b(f14), (float) mVar.b(f15), f12, cVar);
    }

    @Override // B0.c
    public final int hashCode() {
        int hashCode = (Arrays.hashCode(this.f1390h) + ((this.f1386d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f6 = this.f1387e;
        int floatToIntBits = (hashCode + (f6 == BitmapDescriptorFactory.HUE_RED ? 0 : Float.floatToIntBits(f6))) * 31;
        float f10 = this.f1388f;
        int floatToIntBits2 = (floatToIntBits + (f10 == BitmapDescriptorFactory.HUE_RED ? 0 : Float.floatToIntBits(f10))) * 31;
        r rVar = this.f1389g;
        int hashCode2 = floatToIntBits2 + (rVar != null ? rVar.hashCode() : 0);
        if (rVar == null) {
            return this.n.hashCode() + ((this.f1393k.hashCode() + (hashCode2 * 31)) * 31);
        }
        return hashCode2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x01e2, code lost:
    
        if ((((r25 - r12) * r3) - ((r1 - r15) * r11)) >= com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r41v1 */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q(java.lang.String r33, float[] r34, B0.s r35, float[] r36, B0.i r37, B0.i r38, float r39, float r40, B0.r r41, int r42) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B0.q.<init>(java.lang.String, float[], B0.s, float[], B0.i, B0.i, float, float, B0.r, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q(java.lang.String r18, float[] r19, B0.s r20, final double r21, float r23, float r24, int r25) {
        /*
            r17 = this;
            r1 = r21
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            A0.x r3 = B0.q.f1385r
            if (r0 != 0) goto Lc
            r11 = r3
            goto L13
        Lc:
            B0.n r4 = new B0.n
            r5 = 0
            r4.<init>()
            r11 = r4
        L13:
            if (r0 != 0) goto L17
        L15:
            r12 = r3
            goto L1e
        L17:
            B0.n r3 = new B0.n
            r0 = 1
            r3.<init>()
            goto L15
        L1e:
            B0.r r15 = new B0.r
            r7 = 0
            r9 = 0
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r5 = 0
            r0 = r15
            r0.<init>(r1, r3, r5, r7, r9)
            r10 = 0
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r13 = r23
            r14 = r24
            r16 = r25
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B0.q.<init>(java.lang.String, float[], B0.s, double, float, float, int):void");
    }
}
