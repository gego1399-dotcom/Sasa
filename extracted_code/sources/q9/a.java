package Q9;

import P4.y;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f12794b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f12795c;

    /* renamed from: d, reason: collision with root package name */
    public static final a f12796d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f12797e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f12798f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f12799g;

    /* renamed from: a, reason: collision with root package name */
    public final String f12800a;

    static {
        a aVar = new a("BLANK_CLIENT_TOKEN", "Client token is null or blank", 0);
        f12794b = aVar;
        a aVar2 = new a("OTP_INCORRECT_CODE", "Incorrect verification code. Try again.", 1);
        f12795c = aVar2;
        a aVar3 = new a("OTP_MAX_RETRIES_REACHED", "Max retries reached.", 2);
        f12796d = aVar3;
        a aVar4 = new a("OTP_EXPIRED", "The code has expired. Request a new one.", 3);
        f12797e = aVar4;
        a aVar5 = new a(GrsBaseInfo.CountryCodeSource.UNKNOWN, "An unknown error occurred. Please try again later.", 4);
        f12798f = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
        f12799g = aVarArr;
        y.P(aVarArr);
    }

    public a(String str, String str2, int i10) {
        this.f12800a = str2;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f12799g.clone();
    }
}
