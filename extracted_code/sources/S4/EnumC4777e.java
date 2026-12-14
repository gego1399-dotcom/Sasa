package s4;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: s4.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC4777e {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC4777e f54752a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4777e f54753b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4777e f54754c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4777e f54755d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC4777e f54756e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC4777e[] f54757f;

    static {
        EnumC4777e enumC4777e = new EnumC4777e("ON_CONFIGURE", 0);
        f54752a = enumC4777e;
        EnumC4777e enumC4777e2 = new EnumC4777e("ON_CREATE", 1);
        f54753b = enumC4777e2;
        EnumC4777e enumC4777e3 = new EnumC4777e("ON_UPGRADE", 2);
        f54754c = enumC4777e3;
        EnumC4777e enumC4777e4 = new EnumC4777e("ON_DOWNGRADE", 3);
        f54755d = enumC4777e4;
        EnumC4777e enumC4777e5 = new EnumC4777e("ON_OPEN", 4);
        f54756e = enumC4777e5;
        EnumC4777e[] enumC4777eArr = {enumC4777e, enumC4777e2, enumC4777e3, enumC4777e4, enumC4777e5};
        f54757f = enumC4777eArr;
        y.P(enumC4777eArr);
    }

    public static EnumC4777e valueOf(String str) {
        return (EnumC4777e) Enum.valueOf(EnumC4777e.class, str);
    }

    public static EnumC4777e[] values() {
        return (EnumC4777e[]) f54757f.clone();
    }
}
