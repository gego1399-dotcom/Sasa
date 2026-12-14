package Yj;

import Xj.n;
import xe.C5200d;
import zk.C5432c;
import zk.C5435f;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static final C5200d f18958c;

    /* renamed from: d, reason: collision with root package name */
    public static final e f18959d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f18960e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f18961f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f18962g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ e[] f18963h;

    /* renamed from: a, reason: collision with root package name */
    public final C5432c f18964a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18965b;

    static {
        e eVar = new e("Function", 0, n.f18484j, "Function");
        f18959d = eVar;
        e eVar2 = new e("SuspendFunction", 1, n.f18479e, "SuspendFunction");
        f18960e = eVar2;
        C5432c c5432c = n.f18482h;
        e eVar3 = new e("KFunction", 2, c5432c, "KFunction");
        f18961f = eVar3;
        e eVar4 = new e("KSuspendFunction", 3, c5432c, "KSuspendFunction");
        f18962g = eVar4;
        f18963h = new e[]{eVar, eVar2, eVar3, eVar4};
        f18958c = new C5200d(7);
    }

    public e(String str, int i10, C5432c c5432c, String str2) {
        this.f18964a = c5432c;
        this.f18965b = str2;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f18963h.clone();
    }

    public final C5435f a(int i10) {
        return C5435f.e(this.f18965b + i10);
    }
}
