package Zc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class n extends q {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f19265c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4874j f19266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f19267e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r rVar, C4874j c4874j, long j10, C4874j c4874j2) {
        super(rVar, c4874j);
        this.f19265c = j10;
        this.f19266d = c4874j2;
        this.f19267e = rVar;
    }

    @Override // ed.y
    public final void b() {
        C4874j c4874j = this.f19266d;
        long j10 = this.f19265c;
        r rVar = this.f19267e;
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
            Bundle b7 = r.b(rVar, j10);
            p pVar = new p(rVar, c4874j, 1);
            ed.q qVar = (ed.q) sVar;
            qVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(qVar.f18701q);
            int i10 = ed.o.f44056a;
            obtain.writeInt(1);
            b7.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(pVar);
            qVar.E0(2, obtain);
        } catch (RemoteException e10) {
            rVar.f19279a.a(e10, "warmUpIntegrityToken(%s)", Long.valueOf(j10));
            c4874j.c(new b(-100, e10));
        }
    }
}
