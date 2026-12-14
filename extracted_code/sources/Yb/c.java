package Yb;

import Rh.C;
import android.app.PendingIntent;
import android.os.Binder;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.util.UidVerifier;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class c extends h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18702b = 1;

    /* renamed from: q, reason: collision with root package name */
    public final Object f18703q;

    public c(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", 0);
        this.f18703q = revocationBoundService;
    }

    @Override // Yb.h
    public final boolean F0(int i10, Parcel parcel, Parcel parcel2) {
        switch (this.f18702b) {
            case 0:
                if (i10 != 1) {
                    return false;
                }
                Status status = (Status) i.a(parcel, Status.CREATOR);
                PendingIntent pendingIntent = (PendingIntent) i.a(parcel, PendingIntent.CREATOR);
                i.b(parcel);
                TaskUtil.setResultOrApiException(status, pendingIntent, (C4874j) this.f18703q);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) this.f18703q;
                if (i10 != 1) {
                    if (i10 != 2) {
                        return false;
                    }
                    I0();
                    com.google.android.gms.auth.api.signin.internal.i R5 = com.google.android.gms.auth.api.signin.internal.i.R(revocationBoundService);
                    synchronized (R5) {
                        ((Storage) R5.f28677b).clear();
                        R5.f28678c = null;
                        R5.f28679d = null;
                    }
                    return true;
                }
                I0();
                Storage storage = Storage.getInstance(revocationBoundService);
                GoogleSignInAccount savedDefaultGoogleSignInAccount = storage.getSavedDefaultGoogleSignInAccount();
                GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.f28613k;
                if (savedDefaultGoogleSignInAccount != null) {
                    googleSignInOptions = storage.getSavedDefaultGoogleSignInOptions();
                }
                Db.a a2 = com.google.android.gms.auth.api.signin.a.a(revocationBoundService, googleSignInOptions);
                if (savedDefaultGoogleSignInAccount != null) {
                    a2.d();
                    return true;
                }
                a2.e();
                return true;
        }
    }

    public void I0() {
        if (!UidVerifier.isGooglePlayServicesUid((RevocationBoundService) this.f18703q, Binder.getCallingUid())) {
            throw new SecurityException(C.j(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(C4874j c4874j) {
        super("com.google.android.gms.auth.api.identity.internal.IGetPhoneNumberHintIntentCallback", 0);
        this.f18703q = c4874j;
    }
}
