package Bk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public static final E f2088a;

    /* renamed from: b, reason: collision with root package name */
    public static final E f2089b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ E[] f2090c;

    /* JADX INFO: Fake field, exist only in values array */
    E EF0;

    static {
        E e10 = new E("PRETTY", 0);
        E e11 = new E("DEBUG", 1);
        f2088a = e11;
        E e12 = new E("NONE", 2);
        f2089b = e12;
        f2090c = new E[]{e10, e11, e12};
    }

    public static E valueOf(String str) {
        return (E) Enum.valueOf(E.class, str);
    }

    public static E[] values() {
        return (E[]) f2090c.clone();
    }
}
