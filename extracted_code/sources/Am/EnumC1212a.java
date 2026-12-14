package am;

import a4.C1123a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: am.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1212a implements k {

    /* renamed from: b, reason: collision with root package name */
    public static final C1123a f20115b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1212a f20116c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1212a f20117d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1212a f20118e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1212a f20119f;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC1212a f20120g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC1212a f20121h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumC1212a[] f20122i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ Dj.b f20123j;

    /* renamed from: a, reason: collision with root package name */
    public final int f20124a;

    static {
        EnumC1212a enumC1212a = new EnumC1212a("LDPI", 0, 120);
        f20116c = enumC1212a;
        EnumC1212a enumC1212a2 = new EnumC1212a("MDPI", 1, 160);
        f20117d = enumC1212a2;
        EnumC1212a enumC1212a3 = new EnumC1212a("HDPI", 2, 240);
        f20118e = enumC1212a3;
        EnumC1212a enumC1212a4 = new EnumC1212a("XHDPI", 3, 320);
        f20119f = enumC1212a4;
        EnumC1212a enumC1212a5 = new EnumC1212a("XXHDPI", 4, 480);
        f20120g = enumC1212a5;
        EnumC1212a enumC1212a6 = new EnumC1212a("XXXHDPI", 5, 640);
        f20121h = enumC1212a6;
        EnumC1212a[] enumC1212aArr = {enumC1212a, enumC1212a2, enumC1212a3, enumC1212a4, enumC1212a5, enumC1212a6};
        f20122i = enumC1212aArr;
        f20123j = P4.y.P(enumC1212aArr);
        f20115b = new C1123a(2);
    }

    public EnumC1212a(String str, int i10, int i11) {
        this.f20124a = i11;
    }

    public static EnumC1212a valueOf(String str) {
        return (EnumC1212a) Enum.valueOf(EnumC1212a.class, str);
    }

    public static EnumC1212a[] values() {
        return (EnumC1212a[]) f20122i.clone();
    }
}
