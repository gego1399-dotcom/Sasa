package xi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f57595a;

    /* renamed from: b, reason: collision with root package name */
    public static final j f57596b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ j[] f57597c;

    static {
        j jVar = new j("Default", 0);
        f57595a = jVar;
        j jVar2 = new j("OkHttp", 1);
        f57596b = jVar2;
        j[] jVarArr = {jVar, jVar2};
        f57597c = jVarArr;
        P4.y.P(jVarArr);
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f57597c.clone();
    }
}
