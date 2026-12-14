package z2;

import android.net.Uri;
import java.util.Arrays;

/* renamed from: z2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5375a {

    /* renamed from: a, reason: collision with root package name */
    public final int f58863a;

    /* renamed from: b, reason: collision with root package name */
    public final int f58864b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri[] f58865c;

    /* renamed from: d, reason: collision with root package name */
    public final C5398y[] f58866d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f58867e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f58868f;

    /* renamed from: g, reason: collision with root package name */
    public final String[] f58869g;

    /* renamed from: h, reason: collision with root package name */
    public final AbstractC5376b[] f58870h;

    static {
        j0.f.q(0, 1, 2, 3, 4);
        j0.f.q(5, 6, 7, 8, 9);
        C2.P.L(10);
        C2.P.L(11);
    }

    public C5375a(int i10, int i11, int[] iArr, C5398y[] c5398yArr, long[] jArr, String[] strArr, AbstractC5376b[] abstractC5376bArr) {
        Uri uri;
        int i12 = 0;
        P4.y.k(iArr.length == c5398yArr.length);
        P4.y.k(iArr.length == abstractC5376bArr.length);
        this.f58863a = i10;
        this.f58864b = i11;
        this.f58867e = iArr;
        this.f58866d = c5398yArr;
        this.f58868f = jArr;
        this.f58865c = new Uri[c5398yArr.length];
        while (true) {
            Uri[] uriArr = this.f58865c;
            if (i12 >= uriArr.length) {
                this.f58869g = strArr;
                this.f58870h = abstractC5376bArr;
                return;
            }
            C5398y c5398y = c5398yArr[i12];
            if (c5398y == null) {
                uri = null;
            } else {
                C5395v c5395v = c5398y.f58972b;
                c5395v.getClass();
                uri = c5395v.f58964a;
            }
            uriArr[i12] = uri;
            i12++;
        }
    }

    public final int a(int i10) {
        int i11;
        int i12 = i10 + 1;
        while (true) {
            int[] iArr = this.f58867e;
            if (i12 >= iArr.length || (i11 = iArr[i12]) == 0 || i11 == 1) {
                break;
            }
            i12++;
        }
        return i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5375a.class != obj.getClass()) {
            return false;
        }
        C5375a c5375a = (C5375a) obj;
        return this.f58863a == c5375a.f58863a && this.f58864b == c5375a.f58864b && Arrays.equals(this.f58866d, c5375a.f58866d) && Arrays.equals(this.f58867e, c5375a.f58867e) && Arrays.equals(this.f58868f, c5375a.f58868f) && Arrays.equals(this.f58869g, c5375a.f58869g) && Arrays.equals(this.f58870h, c5375a.f58870h);
    }

    public final int hashCode() {
        int i10 = ((this.f58863a * 31) + this.f58864b) * 31;
        int i11 = (int) 0;
        return (Arrays.hashCode(this.f58870h) + ((((((Arrays.hashCode(this.f58868f) + ((Arrays.hashCode(this.f58867e) + ((Arrays.hashCode(this.f58866d) + ((i10 + i11) * 31)) * 31)) * 31)) * 31) + i11) * 961) + Arrays.hashCode(this.f58869g)) * 31)) * 31;
    }
}
