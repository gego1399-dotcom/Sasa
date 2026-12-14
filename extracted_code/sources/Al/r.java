package al;

import java.util.Iterator;
import kotlin.jvm.internal.A;

/* loaded from: classes.dex */
public final class r implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20092a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f20093b;

    public /* synthetic */ r(int i10, Object obj) {
        this.f20092a = i10;
        this.f20093b = obj;
    }

    @Override // al.k
    public final Iterator iterator() {
        switch (this.f20092a) {
            case 0:
                return (Iterator) this.f20093b;
            case 1:
                return A.g((Object[]) this.f20093b);
            case 2:
                return ((Iterable) this.f20093b).iterator();
            default:
                return new kotlin.io.k(this);
        }
    }
}
