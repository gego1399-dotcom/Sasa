package W7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public static final v f17727a;

    /* renamed from: b, reason: collision with root package name */
    public static final v f17728b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ v[] f17729c;

    static {
        v vVar = new v("PAYMENT", 0);
        f17727a = vVar;
        v vVar2 = new v("ACCOUNT", 1);
        f17728b = vVar2;
        v[] vVarArr = {vVar, vVar2};
        f17729c = vVarArr;
        P4.y.P(vVarArr);
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f17729c.clone();
    }
}
