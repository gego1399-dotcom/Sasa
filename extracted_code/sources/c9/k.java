package c9;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f23635a;

    /* renamed from: b, reason: collision with root package name */
    public static final k f23636b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ k[] f23637c;

    static {
        k kVar = new k("Normal", 0);
        f23635a = kVar;
        k kVar2 = new k("Italic", 1);
        f23636b = kVar2;
        k[] kVarArr = {kVar, kVar2};
        f23637c = kVarArr;
        y.P(kVarArr);
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f23637c.clone();
    }
}
