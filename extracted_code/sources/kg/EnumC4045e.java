package kg;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: kg.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4045e {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4045e f50700b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4045e f50701c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4045e f50702d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC4045e[] f50703e;

    /* renamed from: a, reason: collision with root package name */
    public final int f50704a;

    static {
        EnumC4045e enumC4045e = new EnumC4045e("PAUSE", 0, 0);
        f50700b = enumC4045e;
        EnumC4045e enumC4045e2 = new EnumC4045e("RECORD", 1, 1);
        f50701c = enumC4045e2;
        EnumC4045e enumC4045e3 = new EnumC4045e("STOP", 2, 2);
        f50702d = enumC4045e3;
        EnumC4045e[] enumC4045eArr = {enumC4045e, enumC4045e2, enumC4045e3};
        f50703e = enumC4045eArr;
        y.P(enumC4045eArr);
    }

    public EnumC4045e(String str, int i10, int i11) {
        this.f50704a = i11;
    }

    public static EnumC4045e valueOf(String str) {
        return (EnumC4045e) Enum.valueOf(EnumC4045e.class, str);
    }

    public static EnumC4045e[] values() {
        return (EnumC4045e[]) f50703e.clone();
    }
}
