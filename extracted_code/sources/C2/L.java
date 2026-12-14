package C2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public int f2282a;

    /* renamed from: b, reason: collision with root package name */
    public int f2283b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2284c = new long[10];

    /* renamed from: d, reason: collision with root package name */
    public Object f2285d = new Object[10];

    public synchronized void a(long j10, Object obj) {
        if (this.f2283b > 0) {
            if (j10 <= ((long[]) this.f2284c)[((this.f2282a + r0) - 1) % ((Object[]) this.f2285d).length]) {
                b();
            }
        }
        c();
        int i10 = this.f2282a;
        int i11 = this.f2283b;
        Object[] objArr = (Object[]) this.f2285d;
        int length = (i10 + i11) % objArr.length;
        ((long[]) this.f2284c)[length] = j10;
        objArr[length] = obj;
        this.f2283b = i11 + 1;
    }

    public synchronized void b() {
        this.f2282a = 0;
        this.f2283b = 0;
        Arrays.fill((Object[]) this.f2285d, (Object) null);
    }

    public void c() {
        int length = ((Object[]) this.f2285d).length;
        if (this.f2283b < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        Object[] objArr = new Object[i10];
        int i11 = this.f2282a;
        int i12 = length - i11;
        System.arraycopy((long[]) this.f2284c, i11, jArr, 0, i12);
        System.arraycopy((Object[]) this.f2285d, this.f2282a, objArr, 0, i12);
        int i13 = this.f2282a;
        if (i13 > 0) {
            System.arraycopy((long[]) this.f2284c, 0, jArr, i12, i13);
            System.arraycopy((Object[]) this.f2285d, 0, objArr, i12, this.f2282a);
        }
        this.f2284c = jArr;
        this.f2285d = objArr;
        this.f2282a = 0;
    }

    public Object d(long j10, boolean z5) {
        Object obj = null;
        long j11 = Long.MAX_VALUE;
        while (this.f2283b > 0) {
            long j12 = j10 - ((long[]) this.f2284c)[this.f2282a];
            if (j12 < 0 && (z5 || (-j12) >= j11)) {
                break;
            }
            obj = g();
            j11 = j12;
        }
        return obj;
    }

    public synchronized Object e() {
        return this.f2283b == 0 ? null : g();
    }

    public synchronized Object f(long j10) {
        return d(j10, true);
    }

    public Object g() {
        P4.y.x(this.f2283b > 0);
        Object[] objArr = (Object[]) this.f2285d;
        int i10 = this.f2282a;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f2282a = (i10 + 1) % objArr.length;
        this.f2283b--;
        return obj;
    }

    public synchronized int h() {
        return this.f2283b;
    }
}
