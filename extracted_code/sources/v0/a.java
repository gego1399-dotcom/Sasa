package v0;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f56549a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f56550b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a[] f56551c;

    static {
        a aVar = new a("SHOW_ORIGINAL", 0);
        f56549a = aVar;
        a aVar2 = new a("SHOW_TRANSLATED", 1);
        f56550b = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f56551c = aVarArr;
        y.P(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f56551c.clone();
    }
}
