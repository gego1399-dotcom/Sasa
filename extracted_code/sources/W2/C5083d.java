package w2;

import V3.C0991v;
import androidx.lifecycle.f0;
import y.V;

/* renamed from: w2.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C5083d extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public static final C0991v f56923A = new C0991v(1);

    /* renamed from: y, reason: collision with root package name */
    public final V f56924y = new V(0);

    /* renamed from: z, reason: collision with root package name */
    public boolean f56925z = false;

    @Override // androidx.lifecycle.f0
    public final void onCleared() {
        super.onCleared();
        V v10 = this.f56924y;
        int f6 = v10.f();
        for (int i10 = 0; i10 < f6; i10++) {
            C5081b c5081b = (C5081b) v10.g(i10);
            com.google.android.gms.auth.api.signin.internal.b bVar = c5081b.f56918c;
            bVar.a();
            bVar.f28660c = true;
            C5082c c5082c = c5081b.f56920e;
            if (c5082c != null) {
                c5081b.removeObserver(c5082c);
            }
            C5081b c5081b2 = bVar.f28658a;
            if (c5081b2 == null) {
                throw new IllegalStateException("No listener register");
            }
            if (c5081b2 != c5081b) {
                throw new IllegalArgumentException("Attempting to unregister the wrong listener");
            }
            bVar.f28658a = null;
            if (c5082c != null) {
                boolean z5 = c5082c.f56922b;
            }
            bVar.f28661d = true;
            bVar.f28659b = false;
            bVar.f28660c = false;
            bVar.f28662e = false;
        }
        int i11 = v10.f57906d;
        Object[] objArr = v10.f57905c;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        v10.f57906d = 0;
        v10.f57903a = false;
    }
}
