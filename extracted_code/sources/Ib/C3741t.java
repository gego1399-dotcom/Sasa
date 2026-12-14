package ib;

import java.util.Arrays;

/* renamed from: ib.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3741t extends AbstractC3716F {

    /* renamed from: a, reason: collision with root package name */
    public final long f47096a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f47097b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC3712B f47098c;

    /* renamed from: d, reason: collision with root package name */
    public final long f47099d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f47100e;

    /* renamed from: f, reason: collision with root package name */
    public final String f47101f;

    /* renamed from: g, reason: collision with root package name */
    public final long f47102g;

    /* renamed from: h, reason: collision with root package name */
    public final AbstractC3720J f47103h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC3713C f47104i;

    public C3741t(long j10, Integer num, C3736o c3736o, long j11, byte[] bArr, String str, long j12, C3744w c3744w, C3737p c3737p) {
        this.f47096a = j10;
        this.f47097b = num;
        this.f47098c = c3736o;
        this.f47099d = j11;
        this.f47100e = bArr;
        this.f47101f = str;
        this.f47102g = j12;
        this.f47103h = c3744w;
        this.f47104i = c3737p;
    }

    public final boolean equals(Object obj) {
        Integer num;
        AbstractC3712B abstractC3712B;
        String str;
        AbstractC3720J abstractC3720J;
        AbstractC3713C abstractC3713C;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3716F) {
            AbstractC3716F abstractC3716F = (AbstractC3716F) obj;
            C3741t c3741t = (C3741t) abstractC3716F;
            AbstractC3713C abstractC3713C2 = c3741t.f47104i;
            AbstractC3720J abstractC3720J2 = c3741t.f47103h;
            String str2 = c3741t.f47101f;
            AbstractC3712B abstractC3712B2 = c3741t.f47098c;
            Integer num2 = c3741t.f47097b;
            if (this.f47096a == c3741t.f47096a && ((num = this.f47097b) != null ? num.equals(num2) : num2 == null) && ((abstractC3712B = this.f47098c) != null ? abstractC3712B.equals(abstractC3712B2) : abstractC3712B2 == null) && this.f47099d == c3741t.f47099d) {
                if (Arrays.equals(this.f47100e, abstractC3716F instanceof C3741t ? ((C3741t) abstractC3716F).f47100e : c3741t.f47100e) && ((str = this.f47101f) != null ? str.equals(str2) : str2 == null) && this.f47102g == c3741t.f47102g && ((abstractC3720J = this.f47103h) != null ? abstractC3720J.equals(abstractC3720J2) : abstractC3720J2 == null) && ((abstractC3713C = this.f47104i) != null ? abstractC3713C.equals(abstractC3713C2) : abstractC3713C2 == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f47096a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f47097b;
        int hashCode = (i10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        AbstractC3712B abstractC3712B = this.f47098c;
        int hashCode2 = (hashCode ^ (abstractC3712B == null ? 0 : abstractC3712B.hashCode())) * 1000003;
        long j11 = this.f47099d;
        int hashCode3 = (((hashCode2 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f47100e)) * 1000003;
        String str = this.f47101f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j12 = this.f47102g;
        int i11 = (hashCode4 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        AbstractC3720J abstractC3720J = this.f47103h;
        int hashCode5 = (i11 ^ (abstractC3720J == null ? 0 : abstractC3720J.hashCode())) * 1000003;
        AbstractC3713C abstractC3713C = this.f47104i;
        return hashCode5 ^ (abstractC3713C != null ? abstractC3713C.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f47096a + ", eventCode=" + this.f47097b + ", complianceData=" + this.f47098c + ", eventUptimeMs=" + this.f47099d + ", sourceExtension=" + Arrays.toString(this.f47100e) + ", sourceExtensionJsonProto3=" + this.f47101f + ", timezoneOffsetSeconds=" + this.f47102g + ", networkConnectionInfo=" + this.f47103h + ", experimentIds=" + this.f47104i + "}";
    }
}
