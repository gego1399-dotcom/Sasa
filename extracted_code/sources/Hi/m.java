package hi;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public Long f46413a;

    /* renamed from: b, reason: collision with root package name */
    public Double f46414b;

    public static m a(ArrayList arrayList) {
        Long valueOf;
        m mVar = new m();
        Object obj = arrayList.get(0);
        if (obj == null) {
            valueOf = null;
        } else {
            valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
        }
        if (valueOf == null) {
            throw new IllegalStateException("Nonnull field \"textureId\" is null.");
        }
        mVar.f46413a = valueOf;
        Double d7 = (Double) arrayList.get(1);
        if (d7 == null) {
            throw new IllegalStateException("Nonnull field \"volume\" is null.");
        }
        mVar.f46414b = d7;
        return mVar;
    }

    public final Long b() {
        return this.f46413a;
    }

    public final Double c() {
        return this.f46414b;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f46413a);
        arrayList.add(this.f46414b);
        return arrayList;
    }
}
