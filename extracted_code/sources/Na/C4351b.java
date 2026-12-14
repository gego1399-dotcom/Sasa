package na;

import io.sentry.SentryBaseEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: na.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4351b {

    /* renamed from: b, reason: collision with root package name */
    @Ne.c(SentryBaseEvent.JsonKeys.ENVIRONMENT)
    public final String f52231b;

    /* renamed from: c, reason: collision with root package name */
    @Ne.c("appPackageName")
    public final String f52232c;

    /* renamed from: d, reason: collision with root package name */
    @Ne.c("appPackageVersion")
    public final String f52233d;

    /* renamed from: e, reason: collision with root package name */
    @Ne.c("appInstallID")
    public final String f52234e;

    /* renamed from: f, reason: collision with root package name */
    @Ne.c("deviceName")
    public final String f52235f;

    /* renamed from: h, reason: collision with root package name */
    @Ne.c("osVersion")
    public final String f52237h;

    /* renamed from: i, reason: collision with root package name */
    @Ne.c("event")
    public final Map<String, Object> f52238i;

    /* renamed from: a, reason: collision with root package name */
    @Ne.c("productVersion")
    public final String f52230a = "1.0.1";

    /* renamed from: g, reason: collision with root package name */
    @Ne.c(SentryBaseEvent.JsonKeys.PLATFORM)
    public final String f52236g = "Android";

    public C4351b(String str, String str2, String str3, String str4, String str5, String str6, LinkedHashMap linkedHashMap) {
        this.f52231b = str;
        this.f52232c = str2;
        this.f52233d = str3;
        this.f52234e = str4;
        this.f52235f = str5;
        this.f52237h = str6;
        this.f52238i = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4351b)) {
            return false;
        }
        C4351b c4351b = (C4351b) obj;
        return Intrinsics.areEqual(this.f52230a, c4351b.f52230a) && Intrinsics.areEqual(this.f52231b, c4351b.f52231b) && Intrinsics.areEqual(this.f52232c, c4351b.f52232c) && Intrinsics.areEqual(this.f52233d, c4351b.f52233d) && Intrinsics.areEqual(this.f52234e, c4351b.f52234e) && Intrinsics.areEqual(this.f52235f, c4351b.f52235f) && Intrinsics.areEqual(this.f52236g, c4351b.f52236g) && Intrinsics.areEqual(this.f52237h, c4351b.f52237h) && Intrinsics.areEqual(this.f52238i, c4351b.f52238i);
    }

    public final int hashCode() {
        String str = this.f52230a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f52231b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f52232c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f52233d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f52234e;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f52235f;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f52236g;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.f52237h;
        int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        Map<String, Object> map = this.f52238i;
        return hashCode8 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "LogEventDTO(productVersion=" + this.f52230a + ", environment=" + this.f52231b + ", appPackageName=" + this.f52232c + ", appPackageVersion=" + this.f52233d + ", appInstallID=" + this.f52234e + ", deviceName=" + this.f52235f + ", platform=" + this.f52236g + ", osVersion=" + this.f52237h + ", event=" + this.f52238i + ")";
    }
}
