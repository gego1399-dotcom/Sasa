package ei;

import P4.y;
import de.C2960k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class t {

    /* renamed from: b, reason: collision with root package name */
    public static final C2960k f44173b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ t[] f44174c;

    /* renamed from: a, reason: collision with root package name */
    public final int f44175a;

    static {
        t[] tVarArr = {new t("REAR", 0, 0), new t("FRONT", 1, 1)};
        f44174c = tVarArr;
        y.P(tVarArr);
        f44173b = new C2960k(7);
    }

    public t(String str, int i10, int i11) {
        this.f44175a = i11;
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f44174c.clone();
    }

    public final int a() {
        return this.f44175a;
    }
}
