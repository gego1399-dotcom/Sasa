package E6;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class r implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4088a;

    public r(ArrayList arrayList) {
        this.f4088a = arrayList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f4088a.iterator();
    }
}
