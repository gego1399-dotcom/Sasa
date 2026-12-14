package dc;

import java.io.Serializable;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: dc.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2936u {

    /* renamed from: a, reason: collision with root package name */
    public int f42263a;

    /* renamed from: b, reason: collision with root package name */
    public int f42264b;

    /* renamed from: c, reason: collision with root package name */
    public Serializable f42265c;

    /* renamed from: d, reason: collision with root package name */
    public Serializable f42266d;

    /* renamed from: e, reason: collision with root package name */
    public Serializable f42267e;

    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int[], java.io.Serializable] */
    public int a(long j10) {
        int i10 = this.f42263a + 1;
        long[] jArr = (long[]) this.f42265c;
        int length = jArr.length;
        if (i10 > length) {
            int i11 = length * 2;
            ?? r02 = new long[i11];
            ?? r22 = new int[i11];
            ArraysKt.x(jArr, r02, 0, 0, jArr.length);
            ArraysKt.z(0, 0, (int[]) this.f42266d, r22, 14);
            this.f42265c = r02;
            this.f42266d = r22;
        }
        int i12 = this.f42263a;
        this.f42263a = i12 + 1;
        int length2 = ((int[]) this.f42267e).length;
        if (this.f42264b >= length2) {
            int i13 = length2 * 2;
            ?? r23 = new int[i13];
            int i14 = 0;
            while (i14 < i13) {
                int i15 = i14 + 1;
                r23[i14] = i15;
                i14 = i15;
            }
            ArraysKt.z(0, 0, (int[]) this.f42267e, r23, 14);
            this.f42267e = r23;
        }
        int i16 = this.f42264b;
        int[] iArr = (int[]) this.f42267e;
        this.f42264b = iArr[i16];
        long[] jArr2 = (long[]) this.f42265c;
        jArr2[i12] = j10;
        ((int[]) this.f42266d)[i12] = i16;
        iArr[i16] = i12;
        while (i12 > 0) {
            int i17 = ((i12 + 1) >> 1) - 1;
            if (Intrinsics.f(jArr2[i17], j10) <= 0) {
                break;
            }
            b(i17, i12);
            i12 = i17;
        }
        return i16;
    }

    public void b(int i10, int i11) {
        long[] jArr = (long[]) this.f42265c;
        int[] iArr = (int[]) this.f42266d;
        int[] iArr2 = (int[]) this.f42267e;
        long j10 = jArr[i10];
        jArr[i10] = jArr[i11];
        jArr[i11] = j10;
        int i12 = iArr[i10];
        int i13 = iArr[i11];
        iArr[i10] = i13;
        iArr[i11] = i12;
        iArr2[i13] = i10;
        iArr2[i12] = i11;
    }
}
