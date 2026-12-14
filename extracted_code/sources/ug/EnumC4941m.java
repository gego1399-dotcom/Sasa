package ug;

import com.huawei.hms.flutter.map.constants.Param;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4941m {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55707b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4941m f55708c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4941m f55709d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC4941m f55710e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC4941m f55711f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC4941m[] f55712g;

    /* renamed from: a, reason: collision with root package name */
    public final int f55713a;

    static {
        EnumC4941m enumC4941m = new EnumC4941m("NONE", 0, 0);
        f55708c = enumC4941m;
        EnumC4941m enumC4941m2 = new EnumC4941m(Param.ERROR, 1, 1);
        f55709d = enumC4941m2;
        EnumC4941m enumC4941m3 = new EnumC4941m("WARNING", 2, 2);
        EnumC4941m enumC4941m4 = new EnumC4941m("INFO", 3, 3);
        EnumC4941m enumC4941m5 = new EnumC4941m("DEBUG", 4, 4);
        f55710e = enumC4941m5;
        EnumC4941m enumC4941m6 = new EnumC4941m("VERBOSE", 5, 5);
        f55711f = enumC4941m6;
        EnumC4941m[] enumC4941mArr = {enumC4941m, enumC4941m2, enumC4941m3, enumC4941m4, enumC4941m5, enumC4941m6};
        f55712g = enumC4941mArr;
        P4.y.P(enumC4941mArr);
        f55707b = new tj.c(10);
    }

    public EnumC4941m(String str, int i10, int i11) {
        this.f55713a = i11;
    }

    public static EnumC4941m valueOf(String str) {
        return (EnumC4941m) Enum.valueOf(EnumC4941m.class, str);
    }

    public static EnumC4941m[] values() {
        return (EnumC4941m[]) f55712g.clone();
    }

    public final int a() {
        return this.f55713a;
    }
}
