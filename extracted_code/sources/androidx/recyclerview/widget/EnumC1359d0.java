package androidx.recyclerview.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.recyclerview.widget.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC1359d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1359d0 f22222a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC1359d0[] f22223b;

    static {
        EnumC1359d0 enumC1359d0 = new EnumC1359d0("ALLOW", 0);
        f22222a = enumC1359d0;
        f22223b = new EnumC1359d0[]{enumC1359d0, new EnumC1359d0("PREVENT_WHEN_EMPTY", 1), new EnumC1359d0("PREVENT", 2)};
    }

    public static EnumC1359d0 valueOf(String str) {
        return (EnumC1359d0) Enum.valueOf(EnumC1359d0.class, str);
    }

    public static EnumC1359d0[] values() {
        return (EnumC1359d0[]) f22223b.clone();
    }
}
