package Db;

import Fb.k;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class b implements k {

    /* renamed from: a, reason: collision with root package name */
    public final Status f3488a;

    /* renamed from: b, reason: collision with root package name */
    public final GoogleSignInAccount f3489b;

    public b(GoogleSignInAccount googleSignInAccount, Status status) {
        this.f3489b = googleSignInAccount;
        this.f3488a = status;
    }

    @Override // Fb.k
    public final Status getStatus() {
        return this.f3488a;
    }
}
