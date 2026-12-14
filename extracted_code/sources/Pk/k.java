package Pk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f12499a;

    /* renamed from: b, reason: collision with root package name */
    public static final k f12500b;

    /* renamed from: c, reason: collision with root package name */
    public static final k f12501c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k[] f12502d;

    static {
        k kVar = new k("NOT_COMPUTED", 0);
        f12499a = kVar;
        k kVar2 = new k("COMPUTING", 1);
        f12500b = kVar2;
        k kVar3 = new k("RECURSION_WAS_DETECTED", 2);
        f12501c = kVar3;
        f12502d = new k[]{kVar, kVar2, kVar3};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f12502d.clone();
    }
}
