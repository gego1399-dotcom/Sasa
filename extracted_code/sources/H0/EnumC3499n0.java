package h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: h0.n0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC3499n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC3499n0 f45851a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC3499n0 f45852b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC3499n0 f45853c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC3499n0 f45854d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC3499n0 f45855e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC3499n0 f45856f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC3499n0[] f45857g;

    static {
        EnumC3499n0 enumC3499n0 = new EnumC3499n0("ShutDown", 0);
        f45851a = enumC3499n0;
        EnumC3499n0 enumC3499n02 = new EnumC3499n0("ShuttingDown", 1);
        f45852b = enumC3499n02;
        EnumC3499n0 enumC3499n03 = new EnumC3499n0("Inactive", 2);
        f45853c = enumC3499n03;
        EnumC3499n0 enumC3499n04 = new EnumC3499n0("InactivePendingWork", 3);
        f45854d = enumC3499n04;
        EnumC3499n0 enumC3499n05 = new EnumC3499n0("Idle", 4);
        f45855e = enumC3499n05;
        EnumC3499n0 enumC3499n06 = new EnumC3499n0("PendingWork", 5);
        f45856f = enumC3499n06;
        EnumC3499n0[] enumC3499n0Arr = {enumC3499n0, enumC3499n02, enumC3499n03, enumC3499n04, enumC3499n05, enumC3499n06};
        f45857g = enumC3499n0Arr;
        P4.y.P(enumC3499n0Arr);
    }

    public static EnumC3499n0 valueOf(String str) {
        return (EnumC3499n0) Enum.valueOf(EnumC3499n0.class, str);
    }

    public static EnumC3499n0[] values() {
        return (EnumC3499n0[]) f45857g.clone();
    }
}
