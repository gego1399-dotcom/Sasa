package k9;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f50578a;

    /* renamed from: b, reason: collision with root package name */
    public static final h f50579b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ h[] f50580c;

    static {
        h hVar = new h("DEFAULT", 0);
        f50578a = hVar;
        h hVar2 = new h("ALL_CARDS", 1);
        f50579b = hVar2;
        h[] hVarArr = {hVar, hVar2};
        f50580c = hVarArr;
        y.P(hVarArr);
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f50580c.clone();
    }
}
