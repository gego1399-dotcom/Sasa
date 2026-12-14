package M0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public static final B f9932a;

    /* renamed from: b, reason: collision with root package name */
    public static final B f9933b;

    /* renamed from: c, reason: collision with root package name */
    public static final B f9934c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ B[] f9935d;

    static {
        B b7 = new B("Unknown", 0);
        f9932a = b7;
        B b8 = new B("Dispatching", 1);
        f9933b = b8;
        B b10 = new B("NotDispatching", 2);
        f9934c = b10;
        B[] bArr = {b7, b8, b10};
        f9935d = bArr;
        P4.y.P(bArr);
    }

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) f9935d.clone();
    }
}
