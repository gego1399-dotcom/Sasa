package al;

import java.util.Iterator;

/* loaded from: classes4.dex */
public final class s implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20094a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20095b;

    public /* synthetic */ s(int i10, Object obj) {
        this.f20094a = i10;
        this.f20095b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Iterator] */
    private final Iterator b() {
        return this.f20095b;
    }

    @Override // al.k
    public final Iterator iterator() {
        switch (this.f20094a) {
            case 0:
                return new Zk.m(1, this.f20095b);
            default:
                return b();
        }
    }
}
