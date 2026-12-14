package mi;

import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mi.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4293j {

    /* renamed from: b, reason: collision with root package name */
    public static final ie.i f52034b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4293j f52035c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4293j f52036d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC4293j f52037e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC4293j f52038f;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC4293j f52039g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC4293j f52040h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumC4293j[] f52041i;

    /* renamed from: a, reason: collision with root package name */
    public final int f52042a;

    static {
        EnumC4293j enumC4293j = new EnumC4293j("DEBUG", 0, 0);
        f52035c = enumC4293j;
        EnumC4293j enumC4293j2 = new EnumC4293j(Param.ERROR, 1, 1);
        f52036d = enumC4293j2;
        EnumC4293j enumC4293j3 = new EnumC4293j("LOG", 2, 2);
        f52037e = enumC4293j3;
        EnumC4293j enumC4293j4 = new EnumC4293j("TIP", 3, 3);
        f52038f = enumC4293j4;
        EnumC4293j enumC4293j5 = new EnumC4293j("WARNING", 4, 4);
        f52039g = enumC4293j5;
        EnumC4293j enumC4293j6 = new EnumC4293j(GrsBaseInfo.CountryCodeSource.UNKNOWN, 5, 5);
        f52040h = enumC4293j6;
        EnumC4293j[] enumC4293jArr = {enumC4293j, enumC4293j2, enumC4293j3, enumC4293j4, enumC4293j5, enumC4293j6};
        f52041i = enumC4293jArr;
        P4.y.P(enumC4293jArr);
        f52034b = new ie.i(22);
    }

    public EnumC4293j(String str, int i10, int i11) {
        this.f52042a = i11;
    }

    public static EnumC4293j valueOf(String str) {
        return (EnumC4293j) Enum.valueOf(EnumC4293j.class, str);
    }

    public static EnumC4293j[] values() {
        return (EnumC4293j[]) f52041i.clone();
    }

    public final int a() {
        return this.f52042a;
    }
}
