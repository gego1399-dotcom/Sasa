package Rd;

import java.util.List;

/* loaded from: classes.dex */
public final class D extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f13963a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13964b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13965c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13966d;

    /* renamed from: e, reason: collision with root package name */
    public final long f13967e;

    /* renamed from: f, reason: collision with root package name */
    public final long f13968f;

    /* renamed from: g, reason: collision with root package name */
    public final long f13969g;

    /* renamed from: h, reason: collision with root package name */
    public final String f13970h;

    /* renamed from: i, reason: collision with root package name */
    public final List f13971i;

    public D(int i10, String str, int i11, int i12, long j10, long j11, long j12, String str2, List list) {
        this.f13963a = i10;
        this.f13964b = str;
        this.f13965c = i11;
        this.f13966d = i12;
        this.f13967e = j10;
        this.f13968f = j11;
        this.f13969g = j12;
        this.f13970h = str2;
        this.f13971i = list;
    }

    public final boolean equals(Object obj) {
        String str;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof w0) {
            D d7 = (D) ((w0) obj);
            List list2 = d7.f13971i;
            String str2 = d7.f13970h;
            if (this.f13963a == d7.f13963a && this.f13964b.equals(d7.f13964b) && this.f13965c == d7.f13965c && this.f13966d == d7.f13966d && this.f13967e == d7.f13967e && this.f13968f == d7.f13968f && this.f13969g == d7.f13969g && ((str = this.f13970h) != null ? str.equals(str2) : str2 == null) && ((list = this.f13971i) != null ? list.equals(list2) : list2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((((this.f13963a ^ 1000003) * 1000003) ^ this.f13964b.hashCode()) * 1000003) ^ this.f13965c) * 1000003) ^ this.f13966d) * 1000003;
        long j10 = this.f13967e;
        int i10 = (hashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f13968f;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f13969g;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        String str = this.f13970h;
        int hashCode2 = (i12 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f13971i;
        return hashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ApplicationExitInfo{pid=" + this.f13963a + ", processName=" + this.f13964b + ", reasonCode=" + this.f13965c + ", importance=" + this.f13966d + ", pss=" + this.f13967e + ", rss=" + this.f13968f + ", timestamp=" + this.f13969g + ", traceFile=" + this.f13970h + ", buildIdMappingForArch=" + this.f13971i + "}";
    }
}
