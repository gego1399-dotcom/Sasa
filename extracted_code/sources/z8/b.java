package Z8;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f19157a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f19158b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b[] f19159c;

    static {
        b bVar = new b("CHALLENGE", 0);
        f19157a = bVar;
        b bVar2 = new b("OTP", 1);
        f19158b = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f19159c = bVarArr;
        y.P(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f19159c.clone();
    }
}
