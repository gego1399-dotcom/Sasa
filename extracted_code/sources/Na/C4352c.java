package na;

import io.sentry.protocol.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: na.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4352c {

    /* renamed from: a, reason: collision with root package name */
    @Ne.c("specversion")
    public final String f52239a;

    /* renamed from: b, reason: collision with root package name */
    @Ne.c(User.JsonKeys.ID)
    public final String f52240b;

    /* renamed from: c, reason: collision with root package name */
    @Ne.c("type")
    public final String f52241c;

    /* renamed from: d, reason: collision with root package name */
    @Ne.c("source")
    public final String f52242d;

    /* renamed from: e, reason: collision with root package name */
    @Ne.c("time")
    public final String f52243e;

    /* renamed from: f, reason: collision with root package name */
    @Ne.c("data")
    public final C4351b f52244f;

    /* renamed from: g, reason: collision with root package name */
    @Ne.c("cko")
    public final C4350a f52245g;

    public C4352c(String str, String type, String str2, C4351b c4351b, C4350a c4350a) {
        Intrinsics.d(type, "type");
        this.f52239a = "1.0";
        this.f52240b = str;
        this.f52241c = type;
        this.f52242d = "risk-android-sdk";
        this.f52243e = str2;
        this.f52244f = c4351b;
        this.f52245g = c4350a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4352c)) {
            return false;
        }
        C4352c c4352c = (C4352c) obj;
        return Intrinsics.areEqual(this.f52239a, c4352c.f52239a) && Intrinsics.areEqual(this.f52240b, c4352c.f52240b) && Intrinsics.areEqual(this.f52241c, c4352c.f52241c) && Intrinsics.areEqual(this.f52242d, c4352c.f52242d) && Intrinsics.areEqual(this.f52243e, c4352c.f52243e) && Intrinsics.areEqual(this.f52244f, c4352c.f52244f) && Intrinsics.areEqual(this.f52245g, c4352c.f52245g);
    }

    public final int hashCode() {
        String str = this.f52239a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f52240b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f52241c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f52242d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f52243e;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        C4351b c4351b = this.f52244f;
        int hashCode6 = (hashCode5 + (c4351b != null ? c4351b.hashCode() : 0)) * 31;
        C4350a c4350a = this.f52245g;
        return hashCode6 + (c4350a != null ? c4350a.hashCode() : 0);
    }

    public final String toString() {
        return "LoggingCloudEventDTO(specVersion=" + this.f52239a + ", id=" + this.f52240b + ", type=" + this.f52241c + ", source=" + this.f52242d + ", time=" + this.f52243e + ", data=" + this.f52244f + ", cko=" + this.f52245g + ")";
    }
}
