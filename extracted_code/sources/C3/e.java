package C3;

import C2.AbstractC0209b;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;
import k3.j;
import k3.x;
import k3.y;
import k3.z;

/* loaded from: classes3.dex */
public final class e implements y {

    /* renamed from: a, reason: collision with root package name */
    public final j f2422a;

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f2423b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2424c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2425d;

    public e(SparseArray sparseArray, long j10, int i10, long j11, long j12) {
        j jVar;
        int i11;
        this.f2423b = sparseArray;
        this.f2424c = j10;
        this.f2425d = i10;
        List list = (List) sparseArray.get(i10);
        if (list == null || list.isEmpty()) {
            jVar = null;
        } else {
            int size = list.size();
            int[] iArr = new int[size];
            long[] jArr = new long[size];
            long[] jArr2 = new long[size];
            long[] jArr3 = new long[size];
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                d dVar = (d) list.get(i13);
                jArr3[i13] = dVar.f2419a;
                jArr[i13] = dVar.f2420b;
            }
            while (true) {
                i11 = size - 1;
                if (i12 >= i11) {
                    break;
                }
                int i14 = i12 + 1;
                iArr[i12] = (int) (jArr[i14] - jArr[i12]);
                jArr2[i12] = jArr3[i14] - jArr3[i12];
                i12 = i14;
            }
            int i15 = i11;
            while (i15 > 0 && jArr3[i15] >= j10) {
                i15--;
            }
            iArr[i15] = (int) ((j11 + j12) - jArr[i15]);
            jArr2[i15] = j10 - jArr3[i15];
            if (i15 < i11) {
                AbstractC0209b.g("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i16 = i15 + 1;
                iArr = Arrays.copyOf(iArr, i16);
                jArr = Arrays.copyOf(jArr, i16);
                jArr2 = Arrays.copyOf(jArr2, i16);
                jArr3 = Arrays.copyOf(jArr3, i16);
            }
            jVar = new j(iArr, jArr, jArr2, jArr3);
        }
        this.f2422a = jVar;
    }

    @Override // k3.y
    public final x c(long j10) {
        j jVar = this.f2422a;
        if (jVar != null) {
            return jVar.c(j10);
        }
        z zVar = z.f50524c;
        return new x(zVar, zVar);
    }

    @Override // k3.y
    public final boolean e() {
        List list = (List) this.f2423b.get(this.f2425d);
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // k3.y
    public final long g() {
        return this.f2424c;
    }
}
