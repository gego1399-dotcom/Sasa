package ib;

import java.util.ArrayList;
import java.util.List;

/* renamed from: ib.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3742u extends AbstractC3717G {

    /* renamed from: a, reason: collision with root package name */
    public final long f47105a;

    /* renamed from: b, reason: collision with root package name */
    public final long f47106b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC3747z f47107c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f47108d;

    /* renamed from: e, reason: collision with root package name */
    public final String f47109e;

    /* renamed from: f, reason: collision with root package name */
    public final List f47110f;

    /* renamed from: g, reason: collision with root package name */
    public final EnumC3721K f47111g;

    public C3742u(long j10, long j11, C3735n c3735n, Integer num, String str, ArrayList arrayList, EnumC3721K enumC3721K) {
        this.f47105a = j10;
        this.f47106b = j11;
        this.f47107c = c3735n;
        this.f47108d = num;
        this.f47109e = str;
        this.f47110f = arrayList;
        this.f47111g = enumC3721K;
    }

    public final boolean equals(Object obj) {
        AbstractC3747z abstractC3747z;
        Integer num;
        String str;
        List list;
        EnumC3721K enumC3721K;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3717G) {
            C3742u c3742u = (C3742u) ((AbstractC3717G) obj);
            EnumC3721K enumC3721K2 = c3742u.f47111g;
            List list2 = c3742u.f47110f;
            String str2 = c3742u.f47109e;
            Integer num2 = c3742u.f47108d;
            AbstractC3747z abstractC3747z2 = c3742u.f47107c;
            if (this.f47105a == c3742u.f47105a && this.f47106b == c3742u.f47106b && ((abstractC3747z = this.f47107c) != null ? abstractC3747z.equals(abstractC3747z2) : abstractC3747z2 == null) && ((num = this.f47108d) != null ? num.equals(num2) : num2 == null) && ((str = this.f47109e) != null ? str.equals(str2) : str2 == null) && ((list = this.f47110f) != null ? list.equals(list2) : list2 == null) && ((enumC3721K = this.f47111g) != null ? enumC3721K.equals(enumC3721K2) : enumC3721K2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f47105a;
        long j11 = this.f47106b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        AbstractC3747z abstractC3747z = this.f47107c;
        int hashCode = (i10 ^ (abstractC3747z == null ? 0 : abstractC3747z.hashCode())) * 1000003;
        Integer num = this.f47108d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f47109e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f47110f;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        EnumC3721K enumC3721K = this.f47111g;
        return hashCode4 ^ (enumC3721K != null ? enumC3721K.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f47105a + ", requestUptimeMs=" + this.f47106b + ", clientInfo=" + this.f47107c + ", logSource=" + this.f47108d + ", logSourceName=" + this.f47109e + ", logEvents=" + this.f47110f + ", qosTier=" + this.f47111g + "}";
    }
}
