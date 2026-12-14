package Na;

import com.huawei.hms.flutter.map.constants.Param;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Na.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0628y {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0628y f10734a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0628y f10735b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0628y f10736c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0628y f10737d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0628y[] f10738e;

    static {
        EnumC0628y enumC0628y = new EnumC0628y("NOT_LOADED", 0);
        f10734a = enumC0628y;
        EnumC0628y enumC0628y2 = new EnumC0628y("LOADING", 1);
        f10735b = enumC0628y2;
        EnumC0628y enumC0628y3 = new EnumC0628y("SUCCESS", 2);
        f10736c = enumC0628y3;
        EnumC0628y enumC0628y4 = new EnumC0628y(Param.ERROR, 3);
        f10737d = enumC0628y4;
        f10738e = new EnumC0628y[]{enumC0628y, enumC0628y2, enumC0628y3, enumC0628y4};
    }

    public static EnumC0628y valueOf(String value) {
        Intrinsics.d(value, "value");
        return (EnumC0628y) Enum.valueOf(EnumC0628y.class, value);
    }

    public static EnumC0628y[] values() {
        return (EnumC0628y[]) Arrays.copyOf(f10738e, 4);
    }
}
