package ci;

import android.util.SparseArray;
import com.google.android.gms.internal.measurement.C2292r8;
import i2.C3654a;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes4.dex */
public final class U0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23865a;

    /* renamed from: b, reason: collision with root package name */
    public int f23866b;

    /* renamed from: c, reason: collision with root package name */
    public int f23867c;

    /* renamed from: d, reason: collision with root package name */
    public int f23868d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f23869e;

    /* renamed from: f, reason: collision with root package name */
    public Object f23870f;

    /* renamed from: g, reason: collision with root package name */
    public Object f23871g;

    public U0(int[] iArr) {
        this.f23865a = 1;
        this.f23869e = iArr;
        C2292r8 c2292r8 = new C2292r8(-1, -1);
        this.f23870f = c2292r8;
        this.f23871g = c2292r8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0021, code lost:
    
        r6 = ((com.google.android.gms.internal.measurement.C2292r8) r0.f23871g).f30410d;
        r8 = java.lang.Integer.valueOf(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002f, code lost:
    
        if (r6.containsKey(r8) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0031, code lost:
    
        ((com.google.android.gms.internal.measurement.C2292r8) r0.f23871g).f30410d.put(r8, new com.google.android.gms.internal.measurement.C2292r8(r1, 1073741824));
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003f, code lost:
    
        if (r5 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0041, code lost:
    
        r5.f30409c = (com.google.android.gms.internal.measurement.C2292r8) r0.f23871g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0051, code lost:
    
        if (r5 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        r5.f30409c = (com.google.android.gms.internal.measurement.C2292r8) r0.f23871g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0059, code lost:
    
        r0.f23866b = r1;
        r0.f23867c++;
        r0.h();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ci.U0 g(int[] r12) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ci.U0.g(int[]):ci.U0");
    }

    public int a(int i10) {
        SparseArray sparseArray = ((h2.s) this.f23870f).f46114a;
        h2.s sVar = sparseArray == null ? null : (h2.s) sparseArray.get(i10);
        int i11 = 1;
        int i12 = 2;
        if (this.f23866b == 2) {
            if (sVar != null) {
                this.f23870f = sVar;
                this.f23868d++;
            } else if (i10 == 65038) {
                e();
            } else if (i10 != 65039) {
                h2.s sVar2 = (h2.s) this.f23870f;
                if (sVar2.f46115b != null) {
                    i12 = 3;
                    if (this.f23868d != 1) {
                        this.f23871g = sVar2;
                        e();
                    } else if (f()) {
                        this.f23871g = (h2.s) this.f23870f;
                        e();
                    } else {
                        e();
                    }
                } else {
                    e();
                }
            }
            i11 = i12;
        } else if (sVar == null) {
            e();
        } else {
            this.f23866b = 2;
            this.f23870f = sVar;
            this.f23868d = 1;
            i11 = i12;
        }
        this.f23867c = i10;
        return i11;
    }

    public h2.v b() {
        return ((h2.s) this.f23870f).f46115b;
    }

    public h2.v c() {
        return ((h2.s) this.f23871g).f46115b;
    }

    public boolean d() {
        if (this.f23866b != 2 || ((h2.s) this.f23870f).f46115b == null) {
            return false;
        }
        return this.f23868d > 1 || f();
    }

    public void e() {
        this.f23866b = 1;
        this.f23870f = (h2.s) this.f23869e;
        this.f23868d = 0;
    }

    public boolean f() {
        C3654a b7 = ((h2.s) this.f23870f).f46115b.b();
        int a2 = b7.a(6);
        return !(a2 == 0 || ((ByteBuffer) b7.f46662d).get(a2 + b7.f46659a) == 0) || this.f23867c == 65039;
    }

    public void h() {
        if (this.f23867c == 0) {
            return;
        }
        HashMap hashMap = ((C2292r8) this.f23871g).f30410d;
        int[] iArr = (int[]) this.f23869e;
        C2292r8 c2292r8 = (C2292r8) hashMap.get(Integer.valueOf(iArr[this.f23866b]));
        while (true) {
            int i10 = (c2292r8.f30408b - c2292r8.f30407a) + 1;
            int i11 = this.f23867c;
            if (i10 > i11) {
                return;
            }
            int i12 = this.f23866b + i10;
            this.f23866b = i12;
            this.f23871g = c2292r8;
            int i13 = i11 - i10;
            this.f23867c = i13;
            if (i13 > 0) {
                c2292r8 = (C2292r8) c2292r8.f30410d.get(Integer.valueOf(iArr[i12]));
            }
        }
    }

    public void i() {
        C2292r8 c2292r8 = ((C2292r8) this.f23871g).f30409c;
        if (c2292r8 != null) {
            this.f23871g = c2292r8;
        } else {
            this.f23871g = (C2292r8) this.f23870f;
            int i10 = this.f23867c;
            if (i10 > 0) {
                this.f23867c = i10 - 1;
            }
            if (this.f23868d > 0) {
                this.f23866b++;
            }
        }
        h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0057, code lost:
    
        if (l(r8, r9, r10, (r10 + r9) - r8) != false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public D2.j j() {
        /*
            r13 = this;
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            com.google.android.gms.internal.measurement.q8 r1 = new com.google.android.gms.internal.measurement.q8
            java.lang.Object r2 = r13.f23870f
            com.google.android.gms.internal.measurement.r8 r2 = (com.google.android.gms.internal.measurement.C2292r8) r2
            r3 = -1
            r4 = 0
            r1.<init>(r2, r4, r3, r3)
            r0.push(r1)
        L13:
            boolean r3 = r0.isEmpty()
            r5 = 1
            if (r3 != 0) goto L76
            java.lang.Object r3 = r0.pop()
            com.google.android.gms.internal.measurement.q8 r3 = (com.google.android.gms.internal.measurement.C2283q8) r3
            com.google.android.gms.internal.measurement.r8 r6 = r3.f30392d
            java.util.HashMap r6 = r6.f30410d
            java.util.Collection r6 = r6.values()
            java.util.Iterator r6 = r6.iterator()
        L2c:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L13
            java.lang.Object r7 = r6.next()
            com.google.android.gms.internal.measurement.r8 r7 = (com.google.android.gms.internal.measurement.C2292r8) r7
            int r8 = r3.f30390b
            int r9 = r3.f30391c
            int r10 = r7.f30407a
            int r11 = r7.f30408b
            boolean r10 = r13.l(r8, r9, r10, r11)
            if (r10 != 0) goto L62
            java.util.HashMap r10 = r7.f30410d
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L5a
            int r10 = r7.f30407a
            int r12 = r10 + r9
            int r12 = r12 - r8
            boolean r10 = r13.l(r8, r9, r10, r12)
            if (r10 == 0) goto L5a
            goto L62
        L5a:
            com.google.android.gms.internal.measurement.q8 r8 = new com.google.android.gms.internal.measurement.q8
            int r9 = r7.f30407a
            r8.<init>(r7, r5, r9, r11)
            goto L6b
        L62:
            com.google.android.gms.internal.measurement.q8 r10 = new com.google.android.gms.internal.measurement.q8
            int r11 = r3.f30389a
            int r11 = r11 + r5
            r10.<init>(r7, r11, r8, r9)
            r8 = r10
        L6b:
            int r7 = r1.f30389a
            int r9 = r8.f30389a
            if (r7 >= r9) goto L72
            r1 = r8
        L72:
            r0.push(r8)
            goto L2c
        L76:
            java.lang.Object r0 = r13.f23869e
            int[] r0 = (int[]) r0
            int r3 = r1.f30391c
            int r3 = r3 + r5
            int r6 = r0.length
            int r3 = java.lang.Math.min(r6, r3)
        L82:
            int r6 = r1.f30390b
            int r7 = r3 - r6
            int r8 = r4 % r7
            int r8 = r8 + r6
            r8 = r0[r8]
            java.util.HashMap r2 = r2.f30410d
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r2 = r2.get(r8)
            com.google.android.gms.internal.measurement.r8 r2 = (com.google.android.gms.internal.measurement.C2292r8) r2
            if (r2 != 0) goto L9a
            goto Lb2
        L9a:
            int r8 = r2.f30407a
        L9c:
            int r9 = r2.f30408b
            int r9 = r9 + r5
            if (r8 >= r9) goto L82
            int r9 = r0.length
            if (r8 >= r9) goto L82
            int r9 = r4 % r7
            int r9 = r9 + r6
            r9 = r0[r9]
            r10 = r0[r8]
            if (r9 != r10) goto Lb2
            int r4 = r4 + 1
            int r8 = r8 + 1
            goto L9c
        Lb2:
            D2.j r0 = new D2.j
            int r4 = r4 / r7
            r0.<init>(r6, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ci.U0.j():D2.j");
    }

    public void k(C2292r8 c2292r8, StringBuilder sb2) {
        for (C2292r8 c2292r82 : c2292r8.f30410d.values()) {
            sb2.append("  ");
            sb2.append(c2292r8);
            sb2.append(" -> ");
            sb2.append(c2292r82);
            sb2.append(" [label=\"");
            int[] iArr = (int[]) this.f23869e;
            sb2.append(Arrays.toString(Arrays.copyOfRange(iArr, c2292r82.f30407a, Math.min(iArr.length, c2292r82.f30408b + 1))));
            sb2.append("\"]\n");
            k(c2292r82, sb2);
        }
    }

    public boolean l(int i10, int i11, int i12, int i13) {
        if (i10 >= 0 && i12 >= 0) {
            int[] iArr = (int[]) this.f23869e;
            int length = iArr.length;
            int min = Math.min(length, i11);
            if (min - i10 == Math.min(length, i13) - i12) {
                for (int i14 = i10; i14 <= min; i14++) {
                    if (iArr[i14] != iArr[(i12 + i14) - i10]) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public String toString() {
        switch (this.f23865a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("digraph {\n");
                k((C2292r8) this.f23870f, sb2);
                sb2.append("}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public U0(V0 v02, int i10, int i11, int i12) {
        this.f23865a = 0;
        this.f23871g = v02;
        this.f23869e = new CountDownLatch(1);
        this.f23866b = i10;
        this.f23867c = i11;
        this.f23868d = i12;
    }

    public U0(h2.s sVar) {
        this.f23865a = 2;
        this.f23866b = 1;
        this.f23869e = sVar;
        this.f23870f = sVar;
    }
}
