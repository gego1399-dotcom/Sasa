package kotlin;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f50883a;

    /* renamed from: b, reason: collision with root package name */
    public static final j f50884b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ j[] f50885c;

    static {
        j jVar = new j("SYNCHRONIZED", 0);
        j jVar2 = new j("PUBLICATION", 1);
        f50883a = jVar2;
        j jVar3 = new j("NONE", 2);
        f50884b = jVar3;
        j[] jVarArr = {jVar, jVar2, jVar3};
        f50885c = jVarArr;
        y.P(jVarArr);
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f50885c.clone();
    }
}
