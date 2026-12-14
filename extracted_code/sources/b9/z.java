package b9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final z f22957a;

    /* renamed from: b, reason: collision with root package name */
    public static final z f22958b;

    /* renamed from: c, reason: collision with root package name */
    public static final z f22959c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ z[] f22960d;

    static {
        z zVar = new z("INFO_TEXT", 0);
        f22957a = zVar;
        z zVar2 = new z("CHANGE_TEXT", 1);
        f22958b = zVar2;
        z zVar3 = new z("CONTINUE_WITHOUT_SAVED_DETAILS_TEXT", 2);
        f22959c = zVar3;
        z[] zVarArr = {zVar, zVar2, zVar3};
        f22960d = zVarArr;
        P4.y.P(zVarArr);
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f22960d.clone();
    }
}
