package d3;

import java.util.NoSuchElementException;

/* renamed from: d3.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2851b implements n {

    /* renamed from: a, reason: collision with root package name */
    public final long f41742a;

    /* renamed from: b, reason: collision with root package name */
    public final long f41743b;

    /* renamed from: c, reason: collision with root package name */
    public long f41744c;

    public AbstractC2851b(long j10, long j11) {
        this.f41742a = j10;
        this.f41743b = j11;
        this.f41744c = j10 - 1;
    }

    public final void a() {
        long j10 = this.f41744c;
        if (j10 < this.f41742a || j10 > this.f41743b) {
            throw new NoSuchElementException();
        }
    }

    @Override // d3.n
    public final boolean next() {
        long j10 = this.f41744c + 1;
        this.f41744c = j10;
        return !(j10 > this.f41743b);
    }
}
