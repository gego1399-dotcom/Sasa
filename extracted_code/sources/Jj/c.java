package jj;

import E6.m;
import fj.e;
import fj.f;

/* loaded from: classes4.dex */
public final class c extends d {

    /* renamed from: a, reason: collision with root package name */
    public final b f50151a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f50152b;

    /* renamed from: c, reason: collision with root package name */
    public m f50153c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f50154d;

    public c(b bVar) {
        this.f50151a = bVar;
    }

    @Override // Wi.b
    public final void b(Wi.d dVar) {
        this.f50151a.a(dVar);
    }

    @Override // Wi.d
    public final void c(Xi.b bVar) {
        boolean z5 = true;
        if (!this.f50154d) {
            synchronized (this) {
                try {
                    if (!this.f50154d) {
                        if (this.f50152b) {
                            m mVar = this.f50153c;
                            if (mVar == null) {
                                mVar = new m(14, false);
                                this.f50153c = mVar;
                            }
                            mVar.a(new fj.d(bVar));
                            return;
                        }
                        this.f50152b = true;
                        z5 = false;
                    }
                } finally {
                }
            }
        }
        if (z5) {
            bVar.dispose();
        } else {
            this.f50151a.c(bVar);
            d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [Xi.b, java.lang.Object] */
    public final void d() {
        m mVar;
        Object obj;
        while (true) {
            synchronized (this) {
                try {
                    mVar = this.f50153c;
                    if (mVar == null) {
                        this.f50152b = false;
                        return;
                    }
                    this.f50153c = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Object[] objArr = (Object[]) mVar.f4071b;
            while (true) {
                if (objArr != null) {
                    for (int i10 = 0; i10 < 4 && (obj = objArr[i10]) != null; i10++) {
                        b bVar = this.f50151a;
                        if (obj == f.f44776a) {
                            bVar.onComplete();
                            break;
                        } else {
                            if (obj instanceof e) {
                                bVar.onError(((e) obj).f44775a);
                                break;
                            }
                            if (obj instanceof fj.d) {
                                bVar.c(((fj.d) obj).f44774a);
                            } else {
                                bVar.onNext(obj);
                            }
                        }
                    }
                    objArr = (Object[]) objArr[4];
                }
            }
        }
    }

    @Override // Wi.d
    public final void onComplete() {
        if (this.f50154d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f50154d) {
                    return;
                }
                this.f50154d = true;
                if (!this.f50152b) {
                    this.f50152b = true;
                    this.f50151a.onComplete();
                    return;
                }
                m mVar = this.f50153c;
                if (mVar == null) {
                    mVar = new m(14, false);
                    this.f50153c = mVar;
                }
                mVar.a(f.f44776a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Wi.d
    public final void onError(Throwable th2) {
        if (this.f50154d) {
            K0.c.J(th2);
            return;
        }
        synchronized (this) {
            try {
                boolean z5 = true;
                if (!this.f50154d) {
                    this.f50154d = true;
                    if (this.f50152b) {
                        m mVar = this.f50153c;
                        if (mVar == null) {
                            mVar = new m(14, false);
                            this.f50153c = mVar;
                        }
                        ((Object[]) mVar.f4071b)[0] = new e(th2);
                        return;
                    }
                    this.f50152b = true;
                    z5 = false;
                }
                if (z5) {
                    K0.c.J(th2);
                } else {
                    this.f50151a.onError(th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // Wi.d
    public final void onNext(Object obj) {
        if (this.f50154d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f50154d) {
                    return;
                }
                if (!this.f50152b) {
                    this.f50152b = true;
                    this.f50151a.onNext(obj);
                    d();
                } else {
                    m mVar = this.f50153c;
                    if (mVar == null) {
                        mVar = new m(14, false);
                        this.f50153c = mVar;
                    }
                    mVar.a(obj);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
