package ug;

import com.huawei.hms.flutter.map.constants.Param;
import nc.C4421w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4949v {

    /* renamed from: b, reason: collision with root package name */
    public static final C4421w f55774b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4949v f55775c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4949v f55776d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC4949v f55777e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC4949v f55778f;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC4949v f55779g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumC4949v[] f55780h;

    /* renamed from: a, reason: collision with root package name */
    public final int f55781a;

    static {
        EnumC4949v enumC4949v = new EnumC4949v("IDLE", 0, 0);
        f55775c = enumC4949v;
        EnumC4949v enumC4949v2 = new EnumC4949v("STARTING", 1, 1);
        f55776d = enumC4949v2;
        EnumC4949v enumC4949v3 = new EnumC4949v("ADVERTISING", 2, 2);
        f55777e = enumC4949v3;
        EnumC4949v enumC4949v4 = new EnumC4949v("STOPPING", 3, 3);
        f55778f = enumC4949v4;
        EnumC4949v enumC4949v5 = new EnumC4949v(Param.ERROR, 4, 4);
        f55779g = enumC4949v5;
        EnumC4949v[] enumC4949vArr = {enumC4949v, enumC4949v2, enumC4949v3, enumC4949v4, enumC4949v5};
        f55780h = enumC4949vArr;
        P4.y.P(enumC4949vArr);
        f55774b = new C4421w(9);
    }

    public EnumC4949v(String str, int i10, int i11) {
        this.f55781a = i11;
    }

    public static EnumC4949v valueOf(String str) {
        return (EnumC4949v) Enum.valueOf(EnumC4949v.class, str);
    }

    public static EnumC4949v[] values() {
        return (EnumC4949v[]) f55780h.clone();
    }
}
