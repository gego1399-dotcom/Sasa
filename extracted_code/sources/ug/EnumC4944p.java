package ug;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4944p {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55729b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4944p f55730c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4944p f55731d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC4944p f55732e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC4944p f55733f;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC4944p f55734g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC4944p f55735h;

    /* renamed from: i, reason: collision with root package name */
    public static final EnumC4944p f55736i;

    /* renamed from: j, reason: collision with root package name */
    public static final EnumC4944p f55737j;

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ EnumC4944p[] f55738k;

    /* renamed from: a, reason: collision with root package name */
    public final int f55739a;

    static {
        EnumC4944p enumC4944p = new EnumC4944p("BROADCAST", 0, 0);
        f55730c = enumC4944p;
        EnumC4944p enumC4944p2 = new EnumC4944p("READ", 1, 1);
        f55731d = enumC4944p2;
        EnumC4944p enumC4944p3 = new EnumC4944p("WRITE_WITHOUT_RESPONSE", 2, 2);
        f55732e = enumC4944p3;
        EnumC4944p enumC4944p4 = new EnumC4944p("WRITE", 3, 3);
        f55733f = enumC4944p4;
        EnumC4944p enumC4944p5 = new EnumC4944p("NOTIFY", 4, 4);
        f55734g = enumC4944p5;
        EnumC4944p enumC4944p6 = new EnumC4944p("INDICATE", 5, 5);
        f55735h = enumC4944p6;
        EnumC4944p enumC4944p7 = new EnumC4944p("AUTHENTICATED_SIGNED_WRITES", 6, 6);
        f55736i = enumC4944p7;
        EnumC4944p enumC4944p8 = new EnumC4944p("EXTENDED_PROPERTIES", 7, 7);
        f55737j = enumC4944p8;
        EnumC4944p[] enumC4944pArr = {enumC4944p, enumC4944p2, enumC4944p3, enumC4944p4, enumC4944p5, enumC4944p6, enumC4944p7, enumC4944p8};
        f55738k = enumC4944pArr;
        P4.y.P(enumC4944pArr);
        f55729b = new tj.c(12);
    }

    public EnumC4944p(String str, int i10, int i11) {
        this.f55739a = i11;
    }

    public static EnumC4944p valueOf(String str) {
        return (EnumC4944p) Enum.valueOf(EnumC4944p.class, str);
    }

    public static EnumC4944p[] values() {
        return (EnumC4944p[]) f55738k.clone();
    }

    public final int a() {
        return this.f55739a;
    }
}
