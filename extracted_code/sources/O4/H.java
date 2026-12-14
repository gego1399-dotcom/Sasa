package O4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public static final H f11076a;

    /* renamed from: b, reason: collision with root package name */
    public static final H f11077b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ H[] f11078c;

    static {
        H h6 = new H("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        f11076a = h6;
        H h10 = new H("DROP_WORK_REQUEST", 1);
        f11077b = h10;
        H[] hArr = {h6, h10};
        f11078c = hArr;
        P4.y.P(hArr);
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f11078c.clone();
    }
}
