package hi;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public Long f46407a;

    /* renamed from: b, reason: collision with root package name */
    public Long f46408b;

    public static i a(ArrayList arrayList) {
        Long valueOf;
        i iVar = new i();
        Object obj = arrayList.get(0);
        Long l10 = null;
        if (obj == null) {
            valueOf = null;
        } else {
            valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
        }
        if (valueOf == null) {
            throw new IllegalStateException("Nonnull field \"textureId\" is null.");
        }
        iVar.f46407a = valueOf;
        Object obj2 = arrayList.get(1);
        if (obj2 != null) {
            l10 = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
        }
        if (l10 == null) {
            throw new IllegalStateException("Nonnull field \"position\" is null.");
        }
        iVar.f46408b = l10;
        return iVar;
    }

    public final Long b() {
        return this.f46408b;
    }

    public final Long c() {
        return this.f46407a;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f46407a);
        arrayList.add(this.f46408b);
        return arrayList;
    }
}
