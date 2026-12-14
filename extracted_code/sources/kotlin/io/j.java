package kotlin.io;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f50878a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ j[] f50879b;

    static {
        j jVar = new j("TOP_DOWN", 0);
        j jVar2 = new j("BOTTOM_UP", 1);
        f50878a = jVar2;
        j[] jVarArr = {jVar, jVar2};
        f50879b = jVarArr;
        y.P(jVarArr);
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f50879b.clone();
    }
}
