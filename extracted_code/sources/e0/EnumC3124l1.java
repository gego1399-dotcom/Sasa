package e0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: e0.l1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC3124l1 {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC3124l1 f43671a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC3124l1 f43672b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC3124l1 f43673c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC3124l1 f43674d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC3124l1 f43675e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC3124l1[] f43676f;

    static {
        EnumC3124l1 enumC3124l1 = new EnumC3124l1("TopBar", 0);
        f43671a = enumC3124l1;
        EnumC3124l1 enumC3124l12 = new EnumC3124l1("MainContent", 1);
        f43672b = enumC3124l12;
        EnumC3124l1 enumC3124l13 = new EnumC3124l1("Snackbar", 2);
        f43673c = enumC3124l13;
        EnumC3124l1 enumC3124l14 = new EnumC3124l1("Fab", 3);
        f43674d = enumC3124l14;
        EnumC3124l1 enumC3124l15 = new EnumC3124l1("BottomBar", 4);
        f43675e = enumC3124l15;
        f43676f = new EnumC3124l1[]{enumC3124l1, enumC3124l12, enumC3124l13, enumC3124l14, enumC3124l15};
    }

    public static EnumC3124l1 valueOf(String str) {
        return (EnumC3124l1) Enum.valueOf(EnumC3124l1.class, str);
    }

    public static EnumC3124l1[] values() {
        return (EnumC3124l1[]) f43676f.clone();
    }
}
