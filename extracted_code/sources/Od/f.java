package Od;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f11304a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f11305b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f[] f11306c;

    /* JADX INFO: Fake field, exist only in values array */
    f EF0;

    static {
        f fVar = new f("X86_32", 0);
        f fVar2 = new f("X86_64", 1);
        f fVar3 = new f("ARM_UNKNOWN", 2);
        f fVar4 = new f("PPC", 3);
        f fVar5 = new f("PPC64", 4);
        f fVar6 = new f("ARMV6", 5);
        f fVar7 = new f("ARMV7", 6);
        f fVar8 = new f(GrsBaseInfo.CountryCodeSource.UNKNOWN, 7);
        f11304a = fVar8;
        f fVar9 = new f("ARMV7S", 8);
        f fVar10 = new f("ARM64", 9);
        f11306c = new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10};
        HashMap hashMap = new HashMap(4);
        f11305b = hashMap;
        hashMap.put("armeabi-v7a", fVar7);
        hashMap.put("armeabi", fVar6);
        hashMap.put("arm64-v8a", fVar10);
        hashMap.put("x86", fVar);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f11306c.clone();
    }
}
