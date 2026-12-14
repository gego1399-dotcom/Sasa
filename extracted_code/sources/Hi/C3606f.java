package hi;

import java.util.ArrayList;

/* renamed from: hi.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3606f {

    /* renamed from: a, reason: collision with root package name */
    public Long f46402a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f46403b;

    public static C3606f a(ArrayList arrayList) {
        Long valueOf;
        C3606f c3606f = new C3606f();
        Object obj = arrayList.get(0);
        if (obj == null) {
            valueOf = null;
        } else {
            valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
        }
        if (valueOf == null) {
            throw new IllegalStateException("Nonnull field \"textureId\" is null.");
        }
        c3606f.f46402a = valueOf;
        Boolean bool = (Boolean) arrayList.get(1);
        if (bool == null) {
            throw new IllegalStateException("Nonnull field \"isLooping\" is null.");
        }
        c3606f.f46403b = bool;
        return c3606f;
    }

    public final Boolean b() {
        return this.f46403b;
    }

    public final Long c() {
        return this.f46402a;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f46402a);
        arrayList.add(this.f46403b);
        return arrayList;
    }
}
