package w2;

import androidx.lifecycle.J;
import androidx.lifecycle.K;

/* renamed from: w2.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5081b extends J {

    /* renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.b f56918c;

    /* renamed from: d, reason: collision with root package name */
    public Object f56919d;

    /* renamed from: e, reason: collision with root package name */
    public C5082c f56920e;

    public C5081b(com.google.android.gms.auth.api.signin.internal.b bVar) {
        this.f56918c = bVar;
        if (bVar.f28658a != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        bVar.f28658a = this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.x, java.lang.Object] */
    public final void b() {
        ?? r02 = this.f56919d;
        C5082c c5082c = this.f56920e;
        if (r02 == 0 || c5082c == null) {
            return;
        }
        super.removeObserver(c5082c);
        observe(r02, c5082c);
    }

    @Override // androidx.lifecycle.G
    public final void onActive() {
        com.google.android.gms.auth.api.signin.internal.b bVar = this.f56918c;
        bVar.f28659b = true;
        bVar.f28661d = false;
        bVar.f28660c = false;
        bVar.f28666i.drainPermits();
        bVar.c();
    }

    @Override // androidx.lifecycle.G
    public final void onInactive() {
        this.f56918c.f28659b = false;
    }

    @Override // androidx.lifecycle.G
    public final void removeObserver(K k10) {
        super.removeObserver(k10);
        this.f56919d = null;
        this.f56920e = null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("LoaderInfo{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" #0 : ");
        Class<?> cls = this.f56918c.getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append("}}");
        return sb2.toString();
    }
}
