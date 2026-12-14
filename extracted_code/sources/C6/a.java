package C6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2620a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f2621b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f2622c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f2623d;

    static {
        a aVar = new a("PREFER_ARGB_8888", 0);
        f2620a = aVar;
        a aVar2 = new a("PREFER_RGB_565", 1);
        f2621b = aVar2;
        f2623d = new a[]{aVar, aVar2};
        f2622c = aVar;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f2623d.clone();
    }
}
