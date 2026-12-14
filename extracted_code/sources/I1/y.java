package i1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public static final y f46642a;

    /* renamed from: b, reason: collision with root package name */
    public static final y f46643b;

    /* renamed from: c, reason: collision with root package name */
    public static final y f46644c;

    /* renamed from: d, reason: collision with root package name */
    public static final y f46645d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f46646e;

    static {
        y yVar = new y("StartInput", 0);
        f46642a = yVar;
        y yVar2 = new y("StopInput", 1);
        f46643b = yVar2;
        y yVar3 = new y("ShowKeyboard", 2);
        f46644c = yVar3;
        y yVar4 = new y("HideKeyboard", 3);
        f46645d = yVar4;
        y[] yVarArr = {yVar, yVar2, yVar3, yVar4};
        f46646e = yVarArr;
        P4.y.P(yVarArr);
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f46646e.clone();
    }
}
