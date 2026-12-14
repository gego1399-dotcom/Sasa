package N0;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f10468a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f10469b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b[] f10470c;

    static {
        b bVar = new b("Lsq2", 0);
        f10468a = bVar;
        b bVar2 = new b("Impulse", 1);
        f10469b = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f10470c = bVarArr;
        y.P(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f10470c.clone();
    }
}
