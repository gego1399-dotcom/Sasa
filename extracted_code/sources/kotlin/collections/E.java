package kotlin.collections;

/* loaded from: classes4.dex */
public final class E extends AbstractC4072b {

    /* renamed from: c, reason: collision with root package name */
    public int f50819c;

    /* renamed from: d, reason: collision with root package name */
    public int f50820d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F f50821e;

    public E(F f6) {
        this.f50821e = f6;
        this.f50819c = f6.f50825d;
        this.f50820d = f6.f50824c;
    }

    @Override // kotlin.collections.AbstractC4072b
    public final void a() {
        int i10 = this.f50819c;
        if (i10 == 0) {
            this.f50834a = 2;
            return;
        }
        F f6 = this.f50821e;
        Object[] objArr = f6.f50822a;
        int i11 = this.f50820d;
        this.f50835b = objArr[i11];
        this.f50834a = 1;
        this.f50820d = (i11 + 1) % f6.f50823b;
        this.f50819c = i10 - 1;
    }
}
