package A;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public static final T f70a;

    /* renamed from: b, reason: collision with root package name */
    public static final T f71b;

    /* renamed from: c, reason: collision with root package name */
    public static final T f72c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ T[] f73d;

    static {
        T t9 = new T("PreEnter", 0);
        f70a = t9;
        T t10 = new T("Visible", 1);
        f71b = t10;
        T t11 = new T("PostExit", 2);
        f72c = t11;
        T[] tArr = {t9, t10, t11};
        f73d = tArr;
        P4.y.P(tArr);
    }

    public static T valueOf(String str) {
        return (T) Enum.valueOf(T.class, str);
    }

    public static T[] values() {
        return (T[]) f73d.clone();
    }
}
