package I;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public static final X f6776a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ X[] f6777b;

    static {
        X x10 = new X("Horizontal", 0);
        f6776a = x10;
        X[] xArr = {x10, new X("Vertical", 1)};
        f6777b = xArr;
        P4.y.P(xArr);
    }

    public static X valueOf(String str) {
        return (X) Enum.valueOf(X.class, str);
    }

    public static X[] values() {
        return (X[]) f6777b.clone();
    }
}
