package hi;

import java.util.ArrayList;

/* renamed from: hi.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3607g {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f46404a;

    public static C3607g a(ArrayList arrayList) {
        C3607g c3607g = new C3607g();
        Boolean bool = (Boolean) arrayList.get(0);
        if (bool == null) {
            throw new IllegalStateException("Nonnull field \"mixWithOthers\" is null.");
        }
        c3607g.f46404a = bool;
        return c3607g;
    }

    public final Boolean b() {
        return this.f46404a;
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.f46404a);
        return arrayList;
    }
}
