package Ed;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4230a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f4231b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a[] f4232c;

    static {
        a aVar = new a("GRANTED", 0);
        f4230a = aVar;
        a aVar2 = new a("DENIED", 1);
        f4231b = aVar2;
        f4232c = new a[]{aVar, aVar2};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f4232c.clone();
    }
}
