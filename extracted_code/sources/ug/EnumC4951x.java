package ug;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.x, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4951x {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55822b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4951x[] f55823c;

    /* renamed from: a, reason: collision with root package name */
    public final int f55824a;

    static {
        EnumC4951x[] enumC4951xArr = {new EnumC4951x("READABLE", 0, 0), new EnumC4951x("WRITEABLE", 1, 1), new EnumC4951x("READ_ENCRYPTION_REQUIRED", 2, 2), new EnumC4951x("WRITE_ENCRYPTION_REQUIRED", 3, 3)};
        f55823c = enumC4951xArr;
        P4.y.P(enumC4951xArr);
        f55822b = new tj.c(13);
    }

    public EnumC4951x(String str, int i10, int i11) {
        this.f55824a = i11;
    }

    public static EnumC4951x valueOf(String str) {
        return (EnumC4951x) Enum.valueOf(EnumC4951x.class, str);
    }

    public static EnumC4951x[] values() {
        return (EnumC4951x[]) f55823c.clone();
    }

    public final int a() {
        return this.f55824a;
    }
}
