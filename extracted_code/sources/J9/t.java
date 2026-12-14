package J9;

import androidx.lifecycle.f0;
import com.shakebugs.shake.internal.O2;
import dl.AbstractC3026C;
import dl.E0;
import dl.W;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class t extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public final AbstractC3026C f8387A;

    /* renamed from: B, reason: collision with root package name */
    public E0 f8388B;

    /* renamed from: y, reason: collision with root package name */
    public final P8.a f8389y;

    /* renamed from: z, reason: collision with root package name */
    public final v f8390z;

    public t(P8.a checkIsAccountAvailableUseCase, v repository) {
        C4061e c4061e = W.f42970a;
        ExecutorC4060d networkDispatcher = ExecutorC4060d.f50774b;
        Intrinsics.d(checkIsAccountAvailableUseCase, "checkIsAccountAvailableUseCase");
        Intrinsics.d(repository, "repository");
        Intrinsics.d(networkDispatcher, "networkDispatcher");
        this.f8389y = checkIsAccountAvailableUseCase;
        this.f8390z = repository;
        this.f8387A = networkDispatcher;
    }

    public final F9.d x() {
        int i10 = 0;
        int i11 = 0;
        return new F9.d(new O2(1, this, t.class, "onEmailChange", "onEmailChange$rememberme_standardRelease(Ljava/lang/String;)V", 0, 27), new O2(1, this, t.class, "onPhoneNumberChange", "onPhoneNumberChange$rememberme_standardRelease(Ljava/lang/String;)V", i10, 28), new v9.x(i11, this, t.class, "onEmailEditClick", "onEmailEditClick$rememberme_standardRelease()V", i10, 0), new v9.x(i11, this, t.class, "onPhoneEditClick", "onPhoneEditClick$rememberme_standardRelease()V", i10, 1));
    }
}
