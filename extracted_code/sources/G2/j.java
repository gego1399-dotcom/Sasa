package G2;

import Rh.C;
import java.io.File;

/* loaded from: classes3.dex */
public abstract class j implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final String f5500a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5501b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5502c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5503d;

    /* renamed from: e, reason: collision with root package name */
    public final File f5504e;

    /* renamed from: f, reason: collision with root package name */
    public final long f5505f;

    public j(String str, long j10, long j11, long j12, File file) {
        this.f5500a = str;
        this.f5501b = j10;
        this.f5502c = j11;
        this.f5503d = file != null;
        this.f5504e = file;
        this.f5505f = j12;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j jVar) {
        String str = jVar.f5500a;
        String str2 = this.f5500a;
        if (!str2.equals(str)) {
            return str2.compareTo(jVar.f5500a);
        }
        long j10 = this.f5501b - jVar.f5501b;
        if (j10 == 0) {
            return 0;
        }
        return j10 < 0 ? -1 : 1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(this.f5501b);
        sb2.append(", ");
        return C.l(this.f5502c, "]", sb2);
    }
}
