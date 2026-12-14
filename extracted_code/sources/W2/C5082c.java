package w2;

import W2.o;
import androidx.lifecycle.K;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;

/* renamed from: w2.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5082c implements K {

    /* renamed from: a, reason: collision with root package name */
    public final o f56921a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f56922b = false;

    public C5082c(com.google.android.gms.auth.api.signin.internal.b bVar, o oVar) {
        this.f56921a = oVar;
    }

    @Override // androidx.lifecycle.K
    public final void a(Object obj) {
        this.f56922b = true;
        o oVar = this.f56921a;
        oVar.getClass();
        SignInHubActivity signInHubActivity = (SignInHubActivity) oVar.f17407b;
        signInHubActivity.setResult(signInHubActivity.f28649x, signInHubActivity.f28650y);
        signInHubActivity.finish();
    }

    public final String toString() {
        return this.f56921a.toString();
    }
}
