package ae;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class k implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final long f19929a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19930b;

    public k(int i10) {
        int i11 = i10 + 1;
        int floor = (int) Math.floor(Math.log(i11) / Math.log(2.0d));
        this.f19930b = floor;
        this.f19929a = (((long) Math.pow(2.0d, floor)) - 1) & i11;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new j(this);
    }
}
