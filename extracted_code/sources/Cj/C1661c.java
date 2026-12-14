package cj;

import Wi.d;
import a4.C1123a;
import aj.EnumC1155a;
import bj.AbstractC1528b;
import com.google.android.gms.internal.auth.AbstractC2083t;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: cj.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1661c extends AtomicReference implements d, Xi.b {

    /* renamed from: a, reason: collision with root package name */
    public final Zi.a f24102a;

    /* renamed from: b, reason: collision with root package name */
    public final Zi.a f24103b;

    /* renamed from: c, reason: collision with root package name */
    public final C1123a f24104c = AbstractC1528b.f23157b;

    /* renamed from: d, reason: collision with root package name */
    public final C1123a f24105d = AbstractC1528b.f23158c;

    public C1661c(Zi.a aVar, Zi.a aVar2) {
        this.f24102a = aVar;
        this.f24103b = aVar2;
    }

    @Override // Xi.b
    public final boolean a() {
        return get() == EnumC1155a.f19994a;
    }

    @Override // Wi.d
    public final void c(Xi.b bVar) {
        if (EnumC1155a.e(this, bVar)) {
            try {
                this.f24105d.getClass();
            } catch (Throwable th2) {
                AbstractC2083t.O(th2);
                bVar.dispose();
                onError(th2);
            }
        }
    }

    @Override // Xi.b
    public final void dispose() {
        EnumC1155a.c(this);
    }

    @Override // Wi.d
    public final void onComplete() {
        if (a()) {
            return;
        }
        lazySet(EnumC1155a.f19994a);
        try {
            this.f24104c.getClass();
        } catch (Throwable th2) {
            AbstractC2083t.O(th2);
            K0.c.J(th2);
        }
    }

    @Override // Wi.d
    public final void onError(Throwable th2) {
        if (a()) {
            K0.c.J(th2);
            return;
        }
        lazySet(EnumC1155a.f19994a);
        try {
            this.f24103b.accept(th2);
        } catch (Throwable th3) {
            AbstractC2083t.O(th3);
            K0.c.J(new Yi.a(th2, th3));
        }
    }

    @Override // Wi.d
    public final void onNext(Object obj) {
        if (a()) {
            return;
        }
        try {
            this.f24102a.accept(obj);
        } catch (Throwable th2) {
            AbstractC2083t.O(th2);
            ((Xi.b) get()).dispose();
            onError(th2);
        }
    }
}
