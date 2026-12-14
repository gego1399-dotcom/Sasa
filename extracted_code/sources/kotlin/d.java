package kotlin;

import P4.y;
import com.huawei.hms.flutter.map.constants.Param;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f50859a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ d[] f50860b;

    static {
        d dVar = new d("WARNING", 0);
        f50859a = dVar;
        d[] dVarArr = {dVar, new d(Param.ERROR, 1), new d("HIDDEN", 2)};
        f50860b = dVarArr;
        y.P(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f50860b.clone();
    }
}
