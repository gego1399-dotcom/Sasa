package Zc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import ed.C3200c;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class e extends ed.y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ byte[] f19242b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4874j f19243c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f19244d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f19245e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, C4874j c4874j, byte[] bArr, C4874j c4874j2, i iVar) {
        super(c4874j);
        this.f19242b = bArr;
        this.f19243c = c4874j2;
        this.f19244d = iVar;
        this.f19245e = gVar;
    }

    @Override // ed.y
    public final void a(Exception exc) {
        if (exc instanceof C3200c) {
            super.a(new a(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // ed.y
    public final void b() {
        C4874j c4874j = this.f19243c;
        g gVar = this.f19245e;
        try {
            ed.w wVar = (ed.w) gVar.f19253e.n;
            Bundle a2 = g.a(gVar, this.f19242b);
            f fVar = new f(gVar, c4874j);
            ed.u uVar = (ed.u) wVar;
            uVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(uVar.f18701q);
            int i10 = ed.o.f44056a;
            obtain.writeInt(1);
            a2.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(fVar);
            uVar.E0(2, obtain);
        } catch (RemoteException e10) {
            gVar.f19249a.a(e10, "requestIntegrityToken(%s)", this.f19244d);
            c4874j.c(new a(-100, e10));
        }
    }
}
