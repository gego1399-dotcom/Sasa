package B;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public static final T f1073a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ T[] f1074b;

    static {
        T t9 = new T("Default", 0);
        f1073a = t9;
        T[] tArr = {t9, new T("UserInput", 1), new T("PreventUserInput", 2)};
        f1074b = tArr;
        P4.y.P(tArr);
    }

    public static T valueOf(String str) {
        return (T) Enum.valueOf(T.class, str);
    }

    public static T[] values() {
        return (T[]) f1074b.clone();
    }
}
