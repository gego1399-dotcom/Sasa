package Rd;

import java.util.List;

/* loaded from: classes.dex */
public final class K extends T0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f13996a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13997b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13998c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13999d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f14000e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14001f;

    /* renamed from: g, reason: collision with root package name */
    public final B0 f14002g;

    /* renamed from: h, reason: collision with root package name */
    public final S0 f14003h;

    /* renamed from: i, reason: collision with root package name */
    public final R0 f14004i;

    /* renamed from: j, reason: collision with root package name */
    public final C0 f14005j;

    /* renamed from: k, reason: collision with root package name */
    public final List f14006k;

    /* renamed from: l, reason: collision with root package name */
    public final int f14007l;

    public K(String str, String str2, String str3, long j10, Long l10, boolean z5, B0 b0, S0 s02, R0 r02, C0 c0, List list, int i10) {
        this.f13996a = str;
        this.f13997b = str2;
        this.f13998c = str3;
        this.f13999d = j10;
        this.f14000e = l10;
        this.f14001f = z5;
        this.f14002g = b0;
        this.f14003h = s02;
        this.f14004i = r02;
        this.f14005j = c0;
        this.f14006k = list;
        this.f14007l = i10;
    }

    @Override // Rd.T0
    public final J a() {
        J j10 = new J();
        j10.f13984a = this.f13996a;
        j10.f13985b = this.f13997b;
        j10.f13986c = this.f13998c;
        j10.f13987d = this.f13999d;
        j10.f13988e = this.f14000e;
        j10.f13989f = this.f14001f;
        j10.f13990g = this.f14002g;
        j10.f13991h = this.f14003h;
        j10.f13992i = this.f14004i;
        j10.f13993j = this.f14005j;
        j10.f13994k = this.f14006k;
        j10.f13995l = this.f14007l;
        j10.m = (byte) 7;
        return j10;
    }

    public final boolean equals(Object obj) {
        String str;
        Long l10;
        S0 s02;
        R0 r02;
        C0 c0;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof T0) {
            K k10 = (K) ((T0) obj);
            List list2 = k10.f14006k;
            C0 c02 = k10.f14005j;
            R0 r03 = k10.f14004i;
            S0 s03 = k10.f14003h;
            Long l11 = k10.f14000e;
            String str2 = k10.f13998c;
            if (this.f13996a.equals(k10.f13996a) && this.f13997b.equals(k10.f13997b) && ((str = this.f13998c) != null ? str.equals(str2) : str2 == null) && this.f13999d == k10.f13999d && ((l10 = this.f14000e) != null ? l10.equals(l11) : l11 == null) && this.f14001f == k10.f14001f && this.f14002g.equals(k10.f14002g) && ((s02 = this.f14003h) != null ? s02.equals(s03) : s03 == null) && ((r02 = this.f14004i) != null ? r02.equals(r03) : r03 == null) && ((c0 = this.f14005j) != null ? c0.equals(c02) : c02 == null) && ((list = this.f14006k) != null ? list.equals(list2) : list2 == null) && this.f14007l == k10.f14007l) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((this.f13996a.hashCode() ^ 1000003) * 1000003) ^ this.f13997b.hashCode()) * 1000003;
        String str = this.f13998c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j10 = this.f13999d;
        int i10 = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        Long l10 = this.f14000e;
        int hashCode3 = (((((i10 ^ (l10 == null ? 0 : l10.hashCode())) * 1000003) ^ (this.f14001f ? 1231 : 1237)) * 1000003) ^ this.f14002g.hashCode()) * 1000003;
        S0 s02 = this.f14003h;
        int hashCode4 = (hashCode3 ^ (s02 == null ? 0 : s02.hashCode())) * 1000003;
        R0 r02 = this.f14004i;
        int hashCode5 = (hashCode4 ^ (r02 == null ? 0 : r02.hashCode())) * 1000003;
        C0 c0 = this.f14005j;
        int hashCode6 = (hashCode5 ^ (c0 == null ? 0 : c0.hashCode())) * 1000003;
        List list = this.f14006k;
        return ((hashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f14007l;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Session{generator=");
        sb2.append(this.f13996a);
        sb2.append(", identifier=");
        sb2.append(this.f13997b);
        sb2.append(", appQualitySessionId=");
        sb2.append(this.f13998c);
        sb2.append(", startedAt=");
        sb2.append(this.f13999d);
        sb2.append(", endedAt=");
        sb2.append(this.f14000e);
        sb2.append(", crashed=");
        sb2.append(this.f14001f);
        sb2.append(", app=");
        sb2.append(this.f14002g);
        sb2.append(", user=");
        sb2.append(this.f14003h);
        sb2.append(", os=");
        sb2.append(this.f14004i);
        sb2.append(", device=");
        sb2.append(this.f14005j);
        sb2.append(", events=");
        sb2.append(this.f14006k);
        sb2.append(", generatorType=");
        return Rh.C.k(this.f14007l, "}", sb2);
    }
}
