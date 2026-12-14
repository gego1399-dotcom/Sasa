package Zc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class o extends q {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f19268c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f19269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f19270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C4874j f19271f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f19272g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, C4874j c4874j, x xVar, long j10, long j11, C4874j c4874j2) {
        super(rVar, c4874j);
        this.f19268c = xVar;
        this.f19269d = j10;
        this.f19270e = j11;
        this.f19271f = c4874j2;
        this.f19272g = rVar;
    }

    @Override // ed.y
    public final void b() {
        x xVar = this.f19268c;
        C4874j c4874j = this.f19271f;
        r rVar = this.f19272g;
        if (r.d(rVar)) {
            a(new b(-2, null));
            return;
        }
        if (r.c(rVar)) {
            a(new b(-14, null));
            return;
        }
        try {
            ed.s sVar = (ed.s) rVar.f19283e.n;
            Bundle a2 = r.a(rVar, xVar, this.f19269d, this.f19270e);
            p pVar = new p(rVar, c4874j, 0);
            ed.q qVar = (ed.q) sVar;
            qVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(qVar.f18701q);
            int i10 = ed.o.f44056a;
            obtain.writeInt(1);
            a2.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(pVar);
            qVar.E0(3, obtain);
        } catch (RemoteException e10) {
            rVar.f19279a.a(e10, "requestExpressIntegrityToken(%s, %s, %s)", xVar.f19291a, xVar.f19292b, Long.valueOf(this.f19269d));
            c4874j.c(new b(-100, e10));
        }
    }
}
