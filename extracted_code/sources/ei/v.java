package ei;

import P4.y;
import de.C2960k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class v {

    /* renamed from: b, reason: collision with root package name */
    public static final C2960k f44178b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ v[] f44179c;

    /* renamed from: a, reason: collision with root package name */
    public final int f44180a;

    static {
        v[] vVarArr = {new v("CAMERA", 0, 0), new v("GALLERY", 1, 1)};
        f44179c = vVarArr;
        y.P(vVarArr);
        f44178b = new C2960k(8);
    }

    public v(String str, int i10, int i11) {
        this.f44180a = i11;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f44179c.clone();
    }

    public final int a() {
        return this.f44180a;
    }
}
