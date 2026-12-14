package f0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f44391a;

    /* renamed from: b, reason: collision with root package name */
    public static final s f44392b;

    /* renamed from: c, reason: collision with root package name */
    public static final s f44393c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ s[] f44394d;

    static {
        s sVar = new s("Focused", 0);
        f44391a = sVar;
        s sVar2 = new s("UnfocusedEmpty", 1);
        f44392b = sVar2;
        s sVar3 = new s("UnfocusedNotEmpty", 2);
        f44393c = sVar3;
        f44394d = new s[]{sVar, sVar2, sVar3};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f44394d.clone();
    }
}
