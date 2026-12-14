package ei;

import P4.y;
import de.C2960k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final C2960k f44126b;

    /* renamed from: c, reason: collision with root package name */
    public static final c f44127c;

    /* renamed from: d, reason: collision with root package name */
    public static final c f44128d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ c[] f44129e;

    /* renamed from: a, reason: collision with root package name */
    public final int f44130a;

    static {
        c cVar = new c("IMAGE", 0, 0);
        f44127c = cVar;
        c cVar2 = new c("VIDEO", 1, 1);
        f44128d = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f44129e = cVarArr;
        y.P(cVarArr);
        f44126b = new C2960k(6);
    }

    public c(String str, int i10, int i11) {
        this.f44130a = i11;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f44129e.clone();
    }

    public final int a() {
        return this.f44130a;
    }
}
