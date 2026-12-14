package y;

/* loaded from: classes3.dex */
public final class W extends kotlin.collections.x {

    /* renamed from: a, reason: collision with root package name */
    public int f57907a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V f57908b;

    public W(V v10) {
        this.f57908b = v10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f57907a < this.f57908b.f();
    }

    @Override // kotlin.collections.x
    public final int nextInt() {
        int i10 = this.f57907a;
        this.f57907a = i10 + 1;
        return this.f57908b.d(i10);
    }
}
