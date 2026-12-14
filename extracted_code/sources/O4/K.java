package O4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ K[] f11086a;

    static {
        K[] kArr = {new K("NOT_APPLIED", 0), new K("APPLIED_IMMEDIATELY", 1), new K("APPLIED_FOR_NEXT_RUN", 2)};
        f11086a = kArr;
        P4.y.P(kArr);
    }

    public static K valueOf(String str) {
        return (K) Enum.valueOf(K.class, str);
    }

    public static K[] values() {
        return (K[]) f11086a.clone();
    }
}
