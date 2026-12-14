package hi;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public Long f46409a;

    public static j a(ArrayList arrayList) {
        Long valueOf;
        j jVar = new j();
        Object obj = arrayList.get(0);
        if (obj == null) {
            valueOf = null;
        } else {
            valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
        }
        if (valueOf == null) {
            throw new IllegalStateException("Nonnull field \"textureId\" is null.");
        }
        jVar.f46409a = valueOf;
        return jVar;
    }

    public final Long b() {
        return this.f46409a;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.f46409a);
        return arrayList;
    }
}
