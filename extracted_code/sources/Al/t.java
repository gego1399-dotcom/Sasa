package al;

import R1.Y;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.A;
import wl.C5128A;

/* loaded from: classes4.dex */
public final class t implements Iterable, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20096a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f20097b;

    public /* synthetic */ t(int i10, Object obj) {
        this.f20096a = i10;
        this.f20097b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f20096a) {
            case 0:
                return ((k) this.f20097b).iterator();
            case 1:
                return A.g((Object[]) this.f20097b);
            case 2:
                return new kotlin.collections.w((Iterator) ((Function0) this.f20097b).invoke());
            default:
                return new Y((C5128A) this.f20097b);
        }
    }
}
