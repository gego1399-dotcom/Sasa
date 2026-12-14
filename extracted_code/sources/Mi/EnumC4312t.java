package mi;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mi.t, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4312t {

    /* renamed from: b, reason: collision with root package name */
    public static final ie.i f52060b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4312t f52061c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4312t f52062d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC4312t f52063e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC4312t f52064f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC4312t[] f52065g;

    /* renamed from: a, reason: collision with root package name */
    public final int f52066a;

    static {
        EnumC4312t enumC4312t = new EnumC4312t("OPEN", 0, 0);
        f52061c = enumC4312t;
        EnumC4312t enumC4312t2 = new EnumC4312t("OPEN_MULTIPLE", 1, 1);
        f52062d = enumC4312t2;
        EnumC4312t enumC4312t3 = new EnumC4312t("SAVE", 2, 2);
        f52063e = enumC4312t3;
        EnumC4312t enumC4312t4 = new EnumC4312t(GrsBaseInfo.CountryCodeSource.UNKNOWN, 3, 3);
        f52064f = enumC4312t4;
        EnumC4312t[] enumC4312tArr = {enumC4312t, enumC4312t2, enumC4312t3, enumC4312t4};
        f52065g = enumC4312tArr;
        P4.y.P(enumC4312tArr);
        f52060b = new ie.i(23);
    }

    public EnumC4312t(String str, int i10, int i11) {
        this.f52066a = i11;
    }

    public static EnumC4312t valueOf(String str) {
        return (EnumC4312t) Enum.valueOf(EnumC4312t.class, str);
    }

    public static EnumC4312t[] values() {
        return (EnumC4312t[]) f52065g.clone();
    }

    public final int a() {
        return this.f52066a;
    }
}
