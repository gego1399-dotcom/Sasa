package md;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public static final E f51786a;

    /* renamed from: b, reason: collision with root package name */
    public static final E f51787b;

    /* renamed from: c, reason: collision with root package name */
    public static final E f51788c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ E[] f51789d;

    static {
        E e10 = new E("NOT_RUN", 0);
        f51786a = e10;
        E e11 = new E("CANCELLED", 1);
        f51787b = e11;
        E e12 = new E("STARTED", 2);
        f51788c = e12;
        f51789d = new E[]{e10, e11, e12};
    }

    public static E valueOf(String str) {
        return (E) Enum.valueOf(E.class, str);
    }

    public static E[] values() {
        return (E[]) f51789d.clone();
    }
}
