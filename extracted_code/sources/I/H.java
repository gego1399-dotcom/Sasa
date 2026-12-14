package I;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public static final H f6731a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ H[] f6732b;

    static {
        H h6 = new H("Visible", 0);
        H h10 = new H("Clip", 1);
        f6731a = h10;
        H[] hArr = {h6, h10, new H("ExpandIndicator", 2), new H("ExpandOrCollapseIndicator", 3)};
        f6732b = hArr;
        P4.y.P(hArr);
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f6732b.clone();
    }
}
