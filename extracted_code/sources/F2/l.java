package F2;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import z2.AbstractC5399z;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f4841j = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f4842a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4843b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4844c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f4845d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f4846e;

    /* renamed from: f, reason: collision with root package name */
    public final long f4847f;

    /* renamed from: g, reason: collision with root package name */
    public final long f4848g;

    /* renamed from: h, reason: collision with root package name */
    public final String f4849h;

    /* renamed from: i, reason: collision with root package name */
    public final int f4850i;

    static {
        AbstractC5399z.a("media3.datasource");
    }

    public l(Uri uri) {
        this(uri, 0L, -1L);
    }

    public final k a() {
        k kVar = new k();
        kVar.f4832a = this.f4842a;
        kVar.f4833b = this.f4843b;
        kVar.f4834c = this.f4844c;
        kVar.f4835d = this.f4845d;
        kVar.f4836e = this.f4846e;
        kVar.f4837f = this.f4847f;
        kVar.f4838g = this.f4848g;
        kVar.f4839h = this.f4849h;
        kVar.f4840i = this.f4850i;
        return kVar;
    }

    public final l b(long j10) {
        long j11 = this.f4848g;
        return c(j10, j11 != -1 ? j11 - j10 : -1L);
    }

    public final l c(long j10, long j11) {
        if (j10 == 0 && this.f4848g == j11) {
            return this;
        }
        return new l(this.f4842a, this.f4843b, this.f4844c, this.f4845d, this.f4846e, this.f4847f + j10, j11, this.f4849h, this.f4850i);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("DataSpec[");
        int i10 = this.f4844c;
        if (i10 == 1) {
            str = "GET";
        } else if (i10 == 2) {
            str = "POST";
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        sb2.append(str);
        sb2.append(" ");
        sb2.append(this.f4842a);
        sb2.append(", ");
        sb2.append(this.f4847f);
        sb2.append(", ");
        sb2.append(this.f4848g);
        sb2.append(", ");
        sb2.append(this.f4849h);
        sb2.append(", ");
        return Rh.C.k(this.f4850i, "]", sb2);
    }

    public l(Uri uri, long j10, long j11) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, j10, j11, null, 0);
    }

    public l(Uri uri, long j10, int i10, byte[] bArr, Map map, long j11, long j12, String str, int i11) {
        P4.y.k(j10 + j11 >= 0);
        P4.y.k(j11 >= 0);
        P4.y.k(j12 > 0 || j12 == -1);
        uri.getClass();
        this.f4842a = uri;
        this.f4843b = j10;
        this.f4844c = i10;
        this.f4845d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.f4846e = Collections.unmodifiableMap(new HashMap(map));
        this.f4847f = j11;
        this.f4848g = j12;
        this.f4849h = str;
        this.f4850i = i11;
    }
}
