package jm;

import P4.y;
import com.huawei.hms.flutter.map.constants.Param;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jm.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC3996a {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC3996a f50273a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC3996a f50274b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC3996a f50275c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC3996a f50276d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC3996a f50277e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC3996a[] f50278f;

    static {
        EnumC3996a enumC3996a = new EnumC3996a("DEBUG", 0);
        f50273a = enumC3996a;
        EnumC3996a enumC3996a2 = new EnumC3996a("INFO", 1);
        f50274b = enumC3996a2;
        EnumC3996a enumC3996a3 = new EnumC3996a("WARNING", 2);
        f50275c = enumC3996a3;
        EnumC3996a enumC3996a4 = new EnumC3996a(Param.ERROR, 3);
        f50276d = enumC3996a4;
        EnumC3996a enumC3996a5 = new EnumC3996a("NONE", 4);
        f50277e = enumC3996a5;
        EnumC3996a[] enumC3996aArr = {enumC3996a, enumC3996a2, enumC3996a3, enumC3996a4, enumC3996a5};
        f50278f = enumC3996aArr;
        y.P(enumC3996aArr);
    }

    public static EnumC3996a valueOf(String str) {
        return (EnumC3996a) Enum.valueOf(EnumC3996a.class, str);
    }

    public static EnumC3996a[] values() {
        return (EnumC3996a[]) f50278f.clone();
    }
}
