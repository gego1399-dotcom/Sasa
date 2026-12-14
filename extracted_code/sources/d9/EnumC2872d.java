package d9;

import P4.y;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: d9.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC2872d {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC2872d f41859b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC2872d f41860c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC2872d f41861d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC2872d f41862e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC2872d f41863f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC2872d[] f41864g;

    /* renamed from: a, reason: collision with root package name */
    public final String f41865a;

    static {
        EnumC2872d enumC2872d = new EnumC2872d("BLANK_CLIENT_TOKEN", 0, "Client token is null or blank");
        f41859b = enumC2872d;
        EnumC2872d enumC2872d2 = new EnumC2872d("OTP_INCORRECT_CODE", 1, "Incorrect verification code. Try again.");
        f41860c = enumC2872d2;
        EnumC2872d enumC2872d3 = new EnumC2872d("OTP_MAX_RETRIES_REACHED", 2, "Max retries reached.");
        f41861d = enumC2872d3;
        EnumC2872d enumC2872d4 = new EnumC2872d("OTP_EXPIRED", 3, "The code has expired. Request a new one.");
        f41862e = enumC2872d4;
        EnumC2872d enumC2872d5 = new EnumC2872d(GrsBaseInfo.CountryCodeSource.UNKNOWN, 4, "An unknown error occurred. Please try again later.");
        f41863f = enumC2872d5;
        EnumC2872d[] enumC2872dArr = {enumC2872d, enumC2872d2, enumC2872d3, enumC2872d4, enumC2872d5};
        f41864g = enumC2872dArr;
        y.P(enumC2872dArr);
    }

    public EnumC2872d(String str, int i10, String str2) {
        this.f41865a = str2;
    }

    public static EnumC2872d valueOf(String str) {
        return (EnumC2872d) Enum.valueOf(EnumC2872d.class, str);
    }

    public static EnumC2872d[] values() {
        return (EnumC2872d[]) f41864g.clone();
    }
}
