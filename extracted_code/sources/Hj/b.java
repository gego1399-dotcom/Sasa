package Hj;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f6665a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f6666b;

    /* renamed from: c, reason: collision with root package name */
    public static final b f6667c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b[] f6668d;

    static {
        b bVar = new b("PRESENT", 0);
        f6665a = bVar;
        b bVar2 = new b("ABSENT", 1);
        f6666b = bVar2;
        b bVar3 = new b("PRESENT_OPTIONAL", 2);
        f6667c = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3, new b("ABSENT_OPTIONAL", 3)};
        f6668d = bVarArr;
        y.P(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f6668d.clone();
    }
}
