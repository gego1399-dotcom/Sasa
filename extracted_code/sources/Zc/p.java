package Zc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class p extends Yb.h implements ed.t {

    /* renamed from: b, reason: collision with root package name */
    public final C4874j f19273b;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ r f19274q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f19275r;

    /* renamed from: s, reason: collision with root package name */
    public final ed.x f19276s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ r f19277t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, C4874j c4874j, byte b7) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback", 5);
        this.f19274q = rVar;
        this.f19273b = c4874j;
    }

    @Override // Yb.h
    public final boolean E0(int i10, Parcel parcel) {
        if (i10 == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) ed.o.a(parcel);
            ed.o.b(parcel);
            m0(bundle);
            return true;
        }
        if (i10 == 3) {
            Parcelable.Creator creator2 = Bundle.CREATOR;
            Bundle bundle2 = (Bundle) ed.o.a(parcel);
            ed.o.b(parcel);
            m(bundle2);
            return true;
        }
        C4874j c4874j = this.f19273b;
        r rVar = this.f19274q;
        if (i10 == 4) {
            Parcelable.Creator creator3 = Bundle.CREATOR;
            ed.o.b(parcel);
            rVar.f19283e.c(c4874j);
            return true;
        }
        if (i10 != 5) {
            return false;
        }
        Parcelable.Creator creator4 = Bundle.CREATOR;
        ed.o.b(parcel);
        rVar.f19283e.c(c4874j);
        return true;
    }

    public final void I0(Bundle bundle) {
        this.f19274q.f19283e.c(this.f19273b);
    }

    public final void J0(Bundle bundle) {
        this.f19274q.f19283e.c(this.f19273b);
    }

    @Override // ed.t
    public void m(Bundle bundle) {
        switch (this.f19275r) {
            case 0:
                I0(bundle);
                this.f19276s.b("onRequestExpressIntegrityToken", new Object[0]);
                Fb.c h6 = this.f19277t.f19282d.h(bundle);
                C4874j c4874j = this.f19273b;
                if (h6 != null) {
                    c4874j.c(h6);
                    return;
                }
                bundle.getLong("request.token.sid");
                j0.f.e(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat("IntegrityDialogWrapper");
                String string = bundle.getString("token");
                if (string == null) {
                    throw new NullPointerException("Null token");
                }
                c4874j.d(new t(string));
                return;
            default:
                I0(bundle);
                return;
        }
    }

    @Override // ed.t
    public void m0(Bundle bundle) {
        switch (this.f19275r) {
            case 1:
                J0(bundle);
                this.f19276s.b("onWarmUpExpressIntegrityToken", new Object[0]);
                Fb.c h6 = this.f19277t.f19282d.h(bundle);
                C4874j c4874j = this.f19273b;
                if (h6 == null) {
                    c4874j.d(Long.valueOf(bundle.getLong("warm.up.sid")));
                    break;
                } else {
                    c4874j.c(h6);
                    break;
                }
            default:
                J0(bundle);
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(r rVar, C4874j c4874j, int i10) {
        this(rVar, c4874j, (byte) 0);
        this.f19275r = i10;
        switch (i10) {
            case 1:
                this.f19277t = rVar;
                this(rVar, c4874j, (byte) 0);
                this.f19276s = new ed.x("OnWarmUpIntegrityTokenCallback");
                break;
            default:
                this.f19277t = rVar;
                this.f19276s = new ed.x("OnRequestIntegrityTokenCallback");
                break;
        }
    }
}
