package Ae;

import A.AbstractC0032a;
import A.B;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f791h = 0;

    /* renamed from: a, reason: collision with root package name */
    public final String f792a;

    /* renamed from: b, reason: collision with root package name */
    public final int f793b;

    /* renamed from: c, reason: collision with root package name */
    public final String f794c;

    /* renamed from: d, reason: collision with root package name */
    public final String f795d;

    /* renamed from: e, reason: collision with root package name */
    public final long f796e;

    /* renamed from: f, reason: collision with root package name */
    public final long f797f;

    /* renamed from: g, reason: collision with root package name */
    public final String f798g;

    static {
        byte b7 = (byte) (((byte) (0 | 2)) | 1);
        if (b7 == 3) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b7 & 1) == 0) {
            sb2.append(" expiresInSecs");
        }
        if ((b7 & 2) == 0) {
            sb2.append(" tokenCreationEpochInSecs");
        }
        throw new IllegalStateException(B.p(sb2, "Missing required properties:"));
    }

    public b(String str, int i10, String str2, String str3, long j10, long j11, String str4) {
        this.f792a = str;
        this.f793b = i10;
        this.f794c = str2;
        this.f795d = str3;
        this.f796e = j10;
        this.f797f = j11;
        this.f798g = str4;
    }

    public final a a() {
        a aVar = new a();
        aVar.f783a = this.f792a;
        aVar.f784b = this.f793b;
        aVar.f785c = this.f794c;
        aVar.f786d = this.f795d;
        aVar.f787e = this.f796e;
        aVar.f788f = this.f797f;
        aVar.f789g = this.f798g;
        aVar.f790h = (byte) 3;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        String str = bVar.f798g;
        String str2 = bVar.f795d;
        String str3 = bVar.f794c;
        String str4 = bVar.f792a;
        String str5 = this.f792a;
        if (str5 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str5.equals(str4)) {
            return false;
        }
        if (!AbstractC3328c.c(this.f793b, bVar.f793b)) {
            return false;
        }
        String str6 = this.f794c;
        if (str6 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str6.equals(str3)) {
            return false;
        }
        String str7 = this.f795d;
        if (str7 == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str7.equals(str2)) {
            return false;
        }
        if (this.f796e != bVar.f796e || this.f797f != bVar.f797f) {
            return false;
        }
        String str8 = this.f798g;
        return str8 == null ? str == null : str8.equals(str);
    }

    public final int hashCode() {
        String str = this.f792a;
        int hashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ AbstractC3328c.d(this.f793b)) * 1000003;
        String str2 = this.f794c;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f795d;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f796e;
        int i10 = (hashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f797f;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f798g;
        return (str4 != null ? str4.hashCode() : 0) ^ i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb2.append(this.f792a);
        sb2.append(", registrationStatus=");
        sb2.append(AbstractC0032a.n(this.f793b));
        sb2.append(", authToken=");
        sb2.append(this.f794c);
        sb2.append(", refreshToken=");
        sb2.append(this.f795d);
        sb2.append(", expiresInSecs=");
        sb2.append(this.f796e);
        sb2.append(", tokenCreationEpochInSecs=");
        sb2.append(this.f797f);
        sb2.append(", fisError=");
        return B.q(sb2, this.f798g, "}");
    }
}
