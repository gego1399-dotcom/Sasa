package Oi;

import L6.E;
import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final E f11467a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ f[] f11468b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ Dj.b f11469c;

    static {
        f[] fVarArr = {new f("MONDAY", 0), new f("TUESDAY", 1), new f("WEDNESDAY", 2), new f("THURSDAY", 3), new f("FRIDAY", 4), new f("SATURDAY", 5), new f("SUNDAY", 6)};
        f11468b = fVarArr;
        f11469c = y.P(fVarArr);
        f11467a = new E(10);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f11468b.clone();
    }
}
