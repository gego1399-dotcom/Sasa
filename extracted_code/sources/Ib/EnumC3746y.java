package ib;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ib.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC3746y {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC3746y f47115a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC3746y[] f47116b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC3746y EF0;

    static {
        EnumC3746y enumC3746y = new EnumC3746y(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
        EnumC3746y enumC3746y2 = new EnumC3746y("ANDROID_FIREBASE", 1);
        f47115a = enumC3746y2;
        f47116b = new EnumC3746y[]{enumC3746y, enumC3746y2};
    }

    public static EnumC3746y valueOf(String str) {
        return (EnumC3746y) Enum.valueOf(EnumC3746y.class, str);
    }

    public static EnumC3746y[] values() {
        return (EnumC3746y[]) f47116b.clone();
    }
}
