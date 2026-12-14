package fm;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f44856a;

    /* renamed from: b, reason: collision with root package name */
    public static final c f44857b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c[] f44858c;

    static {
        c cVar = new c("Singleton", 0);
        f44856a = cVar;
        c cVar2 = new c("Factory", 1);
        f44857b = cVar2;
        c[] cVarArr = {cVar, cVar2, new c("Scoped", 2)};
        f44858c = cVarArr;
        y.P(cVarArr);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f44858c.clone();
    }
}
