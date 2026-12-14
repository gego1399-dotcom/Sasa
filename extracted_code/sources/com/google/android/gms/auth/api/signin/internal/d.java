package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class d extends Yb.h implements j {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28669b;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ zbl f28670q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(zbl zblVar, int i10) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", 0);
        this.f28669b = i10;
        this.f28670q = zblVar;
    }

    @Override // Yb.h
    public final boolean F0(int i10, Parcel parcel, Parcel parcel2) {
        switch (i10) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) Yb.i.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) Yb.i.a(parcel, Status.CREATOR);
                Yb.i.b(parcel);
                v(googleSignInAccount, status);
                break;
            case 102:
                Status status2 = (Status) Yb.i.a(parcel, Status.CREATOR);
                Yb.i.b(parcel);
                l0(status2);
                break;
            case 103:
                Status status3 = (Status) Yb.i.a(parcel, Status.CREATOR);
                Yb.i.b(parcel);
                j0(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.j
    public void j0(Status status) {
        switch (this.f28669b) {
            case 2:
                ((g) this.f28670q).setResult((g) status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.android.gms.auth.api.signin.internal.j
    public void l0(Status status) {
        switch (this.f28669b) {
            case 1:
                ((f) this.f28670q).setResult((f) status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.android.gms.auth.api.signin.internal.j
    public void v(GoogleSignInAccount googleSignInAccount, Status status) {
        switch (this.f28669b) {
            case 0:
                e eVar = (e) this.f28670q;
                if (googleSignInAccount != null) {
                    i R5 = i.R(eVar.f28671o);
                    GoogleSignInOptions googleSignInOptions = eVar.f28672p;
                    synchronized (R5) {
                        ((Storage) R5.f28677b).saveDefaultGoogleSignInAccount(googleSignInAccount, googleSignInOptions);
                        R5.f28678c = googleSignInAccount;
                        R5.f28679d = googleSignInOptions;
                    }
                }
                eVar.setResult((e) new Db.b(googleSignInAccount, status));
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
