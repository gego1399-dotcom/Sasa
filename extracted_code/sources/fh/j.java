package fh;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f44745a;

    /* renamed from: b, reason: collision with root package name */
    public static final j f44746b;

    /* renamed from: c, reason: collision with root package name */
    public static final j f44747c;

    /* renamed from: d, reason: collision with root package name */
    public static final j f44748d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f44749e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f44750f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j[] f44751g;

    static {
        j jVar = new j("WRITTEN", 0);
        f44745a = jVar;
        j jVar2 = new j("RESTORED", 1);
        f44746b = jVar2;
        j jVar3 = new j("MISMATCH", 2);
        f44747c = jVar3;
        j jVar4 = new j("UNCHANGED", 3);
        f44748d = jVar4;
        j jVar5 = new j("ABSENT", 4);
        f44749e = jVar5;
        j jVar6 = new j("FAILED", 5);
        f44750f = jVar6;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4, jVar5, jVar6};
        f44751g = jVarArr;
        y.P(jVarArr);
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f44751g.clone();
    }
}
