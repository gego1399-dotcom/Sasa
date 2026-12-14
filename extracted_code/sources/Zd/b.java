package Zd;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.recaptcha.internal.I7;
import com.google.firebase.auth.GetTokenResult;
import com.google.firebase.internal.api.FirebaseNoSignedInUserException;
import de.RunnableC2953d;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements OnSuccessListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I7 f19298a;

    public /* synthetic */ b(I7 i72) {
        this.f19298a = i72;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        boolean z5 = exc instanceof Dd.b;
        I7 i72 = this.f19298a;
        if (z5 || (exc instanceof FirebaseNoSignedInUserException)) {
            i72.D(null);
        } else {
            ((ScheduledExecutorService) i72.f31782a).execute(new RunnableC2953d((be.f) i72.f31783b, exc.getMessage(), 1));
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        this.f19298a.D(((GetTokenResult) obj).f33023a);
    }
}
