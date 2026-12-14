package B;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: B.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC0142j {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0142j f1197a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0142j f1198b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC0142j[] f1199c;

    static {
        EnumC0142j enumC0142j = new EnumC0142j("BoundReached", 0);
        f1197a = enumC0142j;
        EnumC0142j enumC0142j2 = new EnumC0142j("Finished", 1);
        f1198b = enumC0142j2;
        EnumC0142j[] enumC0142jArr = {enumC0142j, enumC0142j2};
        f1199c = enumC0142jArr;
        P4.y.P(enumC0142jArr);
    }

    public static EnumC0142j valueOf(String str) {
        return (EnumC0142j) Enum.valueOf(EnumC0142j.class, str);
    }

    public static EnumC0142j[] values() {
        return (EnumC0142j[]) f1199c.clone();
    }
}
