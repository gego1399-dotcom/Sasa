package jk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jk.L, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class EnumC3970L {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC3970L f50199b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC3970L f50200c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC3970L f50201d;

    /* renamed from: e, reason: collision with root package name */
    public static final C3969K f50202e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC3970L[] f50203f;

    /* renamed from: a, reason: collision with root package name */
    public final Object f50204a;

    static {
        EnumC3970L enumC3970L = new EnumC3970L(0, "NULL", null);
        f50199b = enumC3970L;
        EnumC3970L enumC3970L2 = new EnumC3970L(1, "INDEX", -1);
        f50200c = enumC3970L2;
        EnumC3970L enumC3970L3 = new EnumC3970L(2, "FALSE", Boolean.FALSE);
        f50201d = enumC3970L3;
        C3969K c3969k = new C3969K(3, "MAP_GET_OR_DEFAULT", null);
        f50202e = c3969k;
        f50203f = new EnumC3970L[]{enumC3970L, enumC3970L2, enumC3970L3, c3969k};
    }

    public EnumC3970L(int i10, String str, Object obj) {
        this.f50204a = obj;
    }

    public static EnumC3970L valueOf(String str) {
        return (EnumC3970L) Enum.valueOf(EnumC3970L.class, str);
    }

    public static EnumC3970L[] values() {
        return (EnumC3970L[]) f50203f.clone();
    }
}
