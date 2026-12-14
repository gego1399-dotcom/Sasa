package Ae;

import A.B;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f783a;

    /* renamed from: b, reason: collision with root package name */
    public int f784b;

    /* renamed from: c, reason: collision with root package name */
    public String f785c;

    /* renamed from: d, reason: collision with root package name */
    public String f786d;

    /* renamed from: e, reason: collision with root package name */
    public long f787e;

    /* renamed from: f, reason: collision with root package name */
    public long f788f;

    /* renamed from: g, reason: collision with root package name */
    public String f789g;

    /* renamed from: h, reason: collision with root package name */
    public byte f790h;

    public final b a() {
        if (this.f790h == 3 && this.f784b != 0) {
            return new b(this.f783a, this.f784b, this.f785c, this.f786d, this.f787e, this.f788f, this.f789g);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f784b == 0) {
            sb2.append(" registrationStatus");
        }
        if ((this.f790h & 1) == 0) {
            sb2.append(" expiresInSecs");
        }
        if ((this.f790h & 2) == 0) {
            sb2.append(" tokenCreationEpochInSecs");
        }
        throw new IllegalStateException(B.p(sb2, "Missing required properties:"));
    }
}
