package androidx.room;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f22501a;

    /* renamed from: b, reason: collision with root package name */
    public static final r f22502b;

    /* renamed from: c, reason: collision with root package name */
    public static final r f22503c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ r[] f22504d;

    static {
        r rVar = new r("NO_OP", 0);
        f22501a = rVar;
        r rVar2 = new r("ADD", 1);
        f22502b = rVar2;
        r rVar3 = new r("REMOVE", 2);
        f22503c = rVar3;
        r[] rVarArr = {rVar, rVar2, rVar3};
        f22504d = rVarArr;
        P4.y.P(rVarArr);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f22504d.clone();
    }
}
