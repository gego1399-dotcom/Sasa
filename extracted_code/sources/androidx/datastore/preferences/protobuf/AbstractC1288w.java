package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1288w implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1290y f21337a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractC1290y f21338b;

    public AbstractC1288w(AbstractC1290y abstractC1290y) {
        this.f21337a = abstractC1290y;
        if (abstractC1290y.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f21338b = abstractC1290y.i();
    }

    public final AbstractC1290y a() {
        AbstractC1290y b7 = b();
        b7.getClass();
        if (AbstractC1290y.f(b7, true)) {
            return b7;
        }
        throw new e0();
    }

    public final AbstractC1290y b() {
        if (!this.f21338b.g()) {
            return this.f21338b;
        }
        AbstractC1290y abstractC1290y = this.f21338b;
        abstractC1290y.getClass();
        X x10 = X.f21243c;
        x10.getClass();
        x10.a(abstractC1290y.getClass()).a(abstractC1290y);
        abstractC1290y.h();
        return this.f21338b;
    }

    public final void c() {
        if (this.f21338b.g()) {
            return;
        }
        AbstractC1290y i10 = this.f21337a.i();
        AbstractC1290y abstractC1290y = this.f21338b;
        X x10 = X.f21243c;
        x10.getClass();
        x10.a(i10.getClass()).d(i10, abstractC1290y);
        this.f21338b = i10;
    }

    public final Object clone() {
        AbstractC1288w abstractC1288w = (AbstractC1288w) this.f21337a.c(5);
        abstractC1288w.f21338b = b();
        return abstractC1288w;
    }
}
