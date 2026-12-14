package C2;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: C2.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0224q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2368a = 1;

    /* renamed from: b, reason: collision with root package name */
    public int f2369b;

    /* renamed from: c, reason: collision with root package name */
    public long[] f2370c;

    public /* synthetic */ C0224q() {
    }

    public final void a(long j10) {
        switch (this.f2368a) {
            case 0:
                int i10 = this.f2369b;
                long[] jArr = this.f2370c;
                if (i10 == jArr.length) {
                    this.f2370c = Arrays.copyOf(jArr, i10 * 2);
                }
                long[] jArr2 = this.f2370c;
                int i11 = this.f2369b;
                this.f2369b = i11 + 1;
                jArr2[i11] = j10;
                break;
            default:
                if (!c(j10)) {
                    int i12 = this.f2369b;
                    long[] jArr3 = this.f2370c;
                    if (i12 >= jArr3.length) {
                        jArr3 = Arrays.copyOf(jArr3, Math.max(i12 + 1, jArr3.length * 2));
                        Intrinsics.c(jArr3, "copyOf(...)");
                        this.f2370c = jArr3;
                    }
                    jArr3[i12] = j10;
                    if (i12 >= this.f2369b) {
                        this.f2369b = i12 + 1;
                        break;
                    }
                }
                break;
        }
    }

    public void b(long[] jArr) {
        int length = this.f2369b + jArr.length;
        long[] jArr2 = this.f2370c;
        if (length > jArr2.length) {
            this.f2370c = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.f2370c, this.f2369b, jArr.length);
        this.f2369b = length;
    }

    public boolean c(long j10) {
        int i10 = this.f2369b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f2370c[i11] == j10) {
                return true;
            }
        }
        return false;
    }

    public long d(int i10) {
        if (i10 >= 0 && i10 < this.f2369b) {
            return this.f2370c[i10];
        }
        StringBuilder l10 = j0.f.l(i10, "Invalid index ", ", size is ");
        l10.append(this.f2369b);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    public void e(long j10) {
        int i10 = this.f2369b;
        int i11 = 0;
        while (i11 < i10) {
            if (j10 == this.f2370c[i11]) {
                int i12 = this.f2369b - 1;
                while (i11 < i12) {
                    long[] jArr = this.f2370c;
                    int i13 = i11 + 1;
                    jArr[i11] = jArr[i13];
                    i11 = i13;
                }
                this.f2369b--;
                return;
            }
            i11++;
        }
    }

    public int f() {
        return this.f2369b;
    }

    public C0224q(int i10) {
        this.f2370c = new long[i10];
    }
}
