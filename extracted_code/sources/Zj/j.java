package Zj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f19362a;

    /* renamed from: b, reason: collision with root package name */
    public static final j f19363b;

    /* renamed from: c, reason: collision with root package name */
    public static final j f19364c;

    /* renamed from: d, reason: collision with root package name */
    public static final j f19365d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ j[] f19366e;

    static {
        j jVar = new j("HIDDEN", 0);
        f19362a = jVar;
        j jVar2 = new j("VISIBLE", 1);
        f19363b = jVar2;
        j jVar3 = new j("NOT_CONSIDERED", 2);
        f19364c = jVar3;
        j jVar4 = new j("DROP", 3);
        f19365d = jVar4;
        f19366e = new j[]{jVar, jVar2, jVar3, jVar4};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f19366e.clone();
    }
}
