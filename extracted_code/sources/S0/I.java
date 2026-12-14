package S0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public static final I f14657a;

    /* renamed from: b, reason: collision with root package name */
    public static final I f14658b;

    /* renamed from: c, reason: collision with root package name */
    public static final I f14659c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ I[] f14660d;

    static {
        I i10 = new I("InMeasureBlock", 0);
        f14657a = i10;
        I i11 = new I("InLayoutBlock", 1);
        f14658b = i11;
        I i12 = new I("NotUsed", 2);
        f14659c = i12;
        I[] iArr = {i10, i11, i12};
        f14660d = iArr;
        P4.y.P(iArr);
    }

    public static I valueOf(String str) {
        return (I) Enum.valueOf(I.class, str);
    }

    public static I[] values() {
        return (I[]) f14660d.clone();
    }
}
