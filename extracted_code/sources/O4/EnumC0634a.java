package O4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0634a {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0634a f11096a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0634a f11097b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC0634a[] f11098c;

    static {
        EnumC0634a enumC0634a = new EnumC0634a("EXPONENTIAL", 0);
        f11096a = enumC0634a;
        EnumC0634a enumC0634a2 = new EnumC0634a("LINEAR", 1);
        f11097b = enumC0634a2;
        EnumC0634a[] enumC0634aArr = {enumC0634a, enumC0634a2};
        f11098c = enumC0634aArr;
        P4.y.P(enumC0634aArr);
    }

    public static EnumC0634a valueOf(String str) {
        return (EnumC0634a) Enum.valueOf(EnumC0634a.class, str);
    }

    public static EnumC0634a[] values() {
        return (EnumC0634a[]) f11098c.clone();
    }
}
