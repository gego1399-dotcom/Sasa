package be;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f23022a;

    /* renamed from: b, reason: collision with root package name */
    public static final m f23023b;

    /* renamed from: c, reason: collision with root package name */
    public static final m f23024c;

    /* renamed from: d, reason: collision with root package name */
    public static final m f23025d;

    /* renamed from: e, reason: collision with root package name */
    public static final m f23026e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ m[] f23027f;

    static {
        m mVar = new m("Disconnected", 0);
        f23022a = mVar;
        m mVar2 = new m("GettingToken", 1);
        f23023b = mVar2;
        m mVar3 = new m("Connecting", 2);
        f23024c = mVar3;
        m mVar4 = new m("Authenticating", 3);
        f23025d = mVar4;
        m mVar5 = new m("Connected", 4);
        f23026e = mVar5;
        f23027f = new m[]{mVar, mVar2, mVar3, mVar4, mVar5};
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f23027f.clone();
    }
}
