package ci;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class G0 {

    /* renamed from: b, reason: collision with root package name */
    public static final y0 f23784b;

    /* renamed from: c, reason: collision with root package name */
    public static final G0 f23785c;

    /* renamed from: d, reason: collision with root package name */
    public static final G0 f23786d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ G0[] f23787e;

    /* renamed from: a, reason: collision with root package name */
    public final int f23788a;

    static {
        G0 g02 = new G0("LEGACY", 0, 0);
        f23785c = g02;
        G0 g03 = new G0("LATEST", 1, 1);
        f23786d = g03;
        G0[] g0Arr = {g02, g03};
        f23787e = g0Arr;
        P4.y.P(g0Arr);
        f23784b = new y0(3);
    }

    public G0(String str, int i10, int i11) {
        this.f23788a = i11;
    }

    public static G0 valueOf(String str) {
        return (G0) Enum.valueOf(G0.class, str);
    }

    public static G0[] values() {
        return (G0[]) f23787e.clone();
    }

    public final int a() {
        return this.f23788a;
    }
}
