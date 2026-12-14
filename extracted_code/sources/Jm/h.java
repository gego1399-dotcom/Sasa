package Jm;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f8644a;

    /* renamed from: b, reason: collision with root package name */
    public static final h f8645b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ h[] f8646c;

    static {
        h hVar = new h("RELEASE", 0);
        f8644a = hVar;
        h hVar2 = new h("LOOP", 1);
        f8645b = hVar2;
        h[] hVarArr = {hVar, hVar2, new h("STOP", 2)};
        f8646c = hVarArr;
        y.P(hVarArr);
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f8646c.clone();
    }
}
