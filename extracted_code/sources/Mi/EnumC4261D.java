package mi;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mi.D, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4261D {

    /* renamed from: b, reason: collision with root package name */
    public static final ie.i f51921b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4261D f51922c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC4261D[] f51923d;

    /* renamed from: a, reason: collision with root package name */
    public final int f51924a;

    static {
        EnumC4261D enumC4261D = new EnumC4261D("ALWAYS", 0, 0);
        EnumC4261D enumC4261D2 = new EnumC4261D("IF_CONTENT_SCROLLS", 1, 1);
        EnumC4261D enumC4261D3 = new EnumC4261D("NEVER", 2, 2);
        EnumC4261D enumC4261D4 = new EnumC4261D(GrsBaseInfo.CountryCodeSource.UNKNOWN, 3, 3);
        f51922c = enumC4261D4;
        EnumC4261D[] enumC4261DArr = {enumC4261D, enumC4261D2, enumC4261D3, enumC4261D4};
        f51923d = enumC4261DArr;
        P4.y.P(enumC4261DArr);
        f51921b = new ie.i(25);
    }

    public EnumC4261D(String str, int i10, int i11) {
        this.f51924a = i11;
    }

    public static EnumC4261D valueOf(String str) {
        return (EnumC4261D) Enum.valueOf(EnumC4261D.class, str);
    }

    public static EnumC4261D[] values() {
        return (EnumC4261D[]) f51923d.clone();
    }

    public final int a() {
        return this.f51924a;
    }
}
