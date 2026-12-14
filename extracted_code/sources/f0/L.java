package f0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public static final L f44321a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ L[] f44322b;

    /* JADX INFO: Fake field, exist only in values array */
    L EF0;

    static {
        L l10 = new L("Filled", 0);
        L l11 = new L("Outlined", 1);
        f44321a = l11;
        f44322b = new L[]{l10, l11};
    }

    public static L valueOf(String str) {
        return (L) Enum.valueOf(L.class, str);
    }

    public static L[] values() {
        return (L[]) f44322b.clone();
    }
}
