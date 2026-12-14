package z2;

import java.util.Arrays;

/* renamed from: z2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5377c {

    /* renamed from: c, reason: collision with root package name */
    public static final C5377c f58872c = new C5377c(new C5375a[0]);

    /* renamed from: d, reason: collision with root package name */
    public static final C5375a f58873d;

    /* renamed from: a, reason: collision with root package name */
    public final int f58874a;

    /* renamed from: b, reason: collision with root package name */
    public final C5375a[] f58875b;

    static {
        C5375a c5375a = new C5375a(-1, -1, new int[0], new C5398y[0], new long[0], new String[0], new AbstractC5376b[0]);
        int[] iArr = c5375a.f58867e;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = c5375a.f58868f;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        C5398y[] c5398yArr = (C5398y[]) Arrays.copyOf(c5375a.f58866d, 0);
        String[] strArr = (String[]) Arrays.copyOf(c5375a.f58869g, 0);
        AbstractC5376b[] abstractC5376bArr = c5375a.f58870h;
        f58873d = new C5375a(0, c5375a.f58864b, copyOf, c5398yArr, copyOf2, strArr, (AbstractC5376b[]) Arrays.copyOf(abstractC5376bArr, Math.max(0, abstractC5376bArr.length)));
        C2.P.L(1);
        C2.P.L(2);
        C2.P.L(3);
        C2.P.L(4);
    }

    public C5377c(C5375a[] c5375aArr) {
        this.f58874a = c5375aArr.length;
        this.f58875b = c5375aArr;
    }

    public final C5375a a(int i10) {
        return i10 < 0 ? f58873d : this.f58875b[i10];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5377c.class != obj.getClass()) {
            return false;
        }
        C5377c c5377c = (C5377c) obj;
        return this.f58874a == c5377c.f58874a && Arrays.equals(this.f58875b, c5377c.f58875b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f58875b) + (((((this.f58874a * 961) + ((int) 0)) * 31) + ((int) (-9223372036854775807L))) * 961);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i10 = 0;
        while (true) {
            C5375a[] c5375aArr = this.f58875b;
            if (i10 >= c5375aArr.length) {
                sb2.append("])");
                return sb2.toString();
            }
            sb2.append("adGroup(timeUs=0, ads=[");
            c5375aArr[i10].getClass();
            for (int i11 = 0; i11 < c5375aArr[i10].f58867e.length; i11++) {
                sb2.append("ad(state=");
                int i12 = c5375aArr[i10].f58867e[i11];
                if (i12 == 0) {
                    sb2.append('_');
                } else if (i12 == 1) {
                    sb2.append('R');
                } else if (i12 == 2) {
                    sb2.append('S');
                } else if (i12 == 3) {
                    sb2.append('P');
                } else if (i12 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(c5375aArr[i10].f58868f[i11]);
                sb2.append(')');
                if (i11 < c5375aArr[i10].f58867e.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < c5375aArr.length - 1) {
                sb2.append(", ");
            }
            i10++;
        }
    }
}
