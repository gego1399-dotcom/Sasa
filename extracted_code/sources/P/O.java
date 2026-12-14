package P;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public static final O f11680a;

    /* renamed from: b, reason: collision with root package name */
    public static final O f11681b;

    /* renamed from: c, reason: collision with root package name */
    public static final O f11682c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ O[] f11683d;

    static {
        O o3 = new O("None", 0);
        f11680a = o3;
        O o10 = new O("Selection", 1);
        f11681b = o10;
        O o11 = new O("Cursor", 2);
        f11682c = o11;
        O[] oArr = {o3, o10, o11};
        f11683d = oArr;
        P4.y.P(oArr);
    }

    public static O valueOf(String str) {
        return (O) Enum.valueOf(O.class, str);
    }

    public static O[] values() {
        return (O[]) f11683d.clone();
    }
}
