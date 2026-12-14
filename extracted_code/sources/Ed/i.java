package ed;

import java.util.Set;

/* loaded from: classes3.dex */
public abstract class i extends AbstractC3202e implements Set {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f44045c = 0;

    /* renamed from: b, reason: collision with root package name */
    public transient j f44046b;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (set.size() == 0) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }
}
