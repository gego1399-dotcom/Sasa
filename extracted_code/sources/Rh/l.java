package Rh;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f14505a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ l[] f14506b;

    static {
        l lVar = new l("PLAIN_TEXT", 0);
        f14505a = lVar;
        f14506b = new l[]{lVar};
    }

    public static l a(String str) {
        for (l lVar : values()) {
            lVar.getClass();
            if ("text/plain".equals(str)) {
                return lVar;
            }
        }
        throw new NoSuchFieldException(C.p("No such ClipboardContentFormat: ", str));
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f14506b.clone();
    }
}
