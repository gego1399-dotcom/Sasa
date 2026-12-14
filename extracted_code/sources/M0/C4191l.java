package m0;

/* renamed from: m0.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4191l extends AbstractC4190k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f51593d;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f51593d) {
            case 0:
                int i10 = this.f51592c;
                this.f51592c = i10 + 2;
                Object[] objArr = this.f51590a;
                return new Mi.j(1, objArr[i10], objArr[i10 + 1]);
            case 1:
                int i11 = this.f51592c;
                this.f51592c = i11 + 2;
                return this.f51590a[i11];
            default:
                int i12 = this.f51592c;
                this.f51592c = i12 + 2;
                return this.f51590a[i12 + 1];
        }
    }
}
