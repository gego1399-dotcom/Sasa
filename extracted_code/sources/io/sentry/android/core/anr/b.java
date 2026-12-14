package io.sentry.android.core.anr;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final StackTraceElement[] f48314a;

    /* renamed from: b, reason: collision with root package name */
    public final int f48315b;

    /* renamed from: c, reason: collision with root package name */
    public final int f48316c;

    /* renamed from: d, reason: collision with root package name */
    public final int f48317d;

    public b(StackTraceElement[] stackTraceElementArr, int i10, int i11) {
        this.f48314a = stackTraceElementArr;
        this.f48315b = i10;
        this.f48316c = i11;
        int i12 = 1;
        while (i10 <= this.f48316c) {
            i12 = (i12 * 31) + this.f48314a[i10].hashCode();
            i10++;
        }
        this.f48317d = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        int i10 = bVar.f48315b;
        if (this.f48317d != bVar.f48317d) {
            return false;
        }
        int i11 = this.f48316c;
        int i12 = this.f48315b;
        int i13 = (i11 - i12) + 1;
        if (i13 != (bVar.f48316c - i10) + 1) {
            return false;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            if (!this.f48314a[i12 + i14].equals(bVar.f48314a[i10 + i14])) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f48317d;
    }
}
