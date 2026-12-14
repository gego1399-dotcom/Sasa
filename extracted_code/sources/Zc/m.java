package Zc;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.room.ServiceConnectionC1409n;
import ed.AbstractC3201d;
import ed.C3199b;
import java.util.Iterator;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class m extends ed.y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19262b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19263c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19264d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, C4874j c4874j, Context context) {
        super(c4874j);
        this.f19263c = context;
        this.f19264d = rVar;
    }

    @Override // ed.y
    public final void b() {
        int i10 = this.f19262b;
        Object obj = this.f19263c;
        Object obj2 = this.f19264d;
        switch (i10) {
            case 0:
                ((r) obj2).f19281c.d(Integer.valueOf(AbstractC3201d.a((Context) obj)));
                break;
            default:
                C3199b c3199b = (C3199b) ((ServiceConnectionC1409n) obj2).f22486b;
                IBinder iBinder = (IBinder) obj;
                IInterface iInterface = null;
                switch (c3199b.f44032i.f16457a) {
                    case 21:
                        int i11 = ed.v.f44060b;
                        if (iBinder != null) {
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
                            if (!(queryLocalInterface instanceof ed.w)) {
                                iInterface = new ed.u(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService", 4);
                                break;
                            } else {
                                iInterface = (ed.w) queryLocalInterface;
                                break;
                            }
                        }
                        break;
                    default:
                        int i12 = ed.r.f44059b;
                        if (iBinder != null) {
                            IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
                            if (!(queryLocalInterface2 instanceof ed.s)) {
                                iInterface = new ed.q(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService", 4);
                                break;
                            } else {
                                iInterface = (ed.s) queryLocalInterface2;
                                break;
                            }
                        }
                        break;
                }
                c3199b.n = iInterface;
                ed.x xVar = c3199b.f44025b;
                xVar.b("linkToDeath", new Object[0]);
                try {
                    c3199b.n.asBinder().linkToDeath(c3199b.f44034k, 0);
                } catch (RemoteException e10) {
                    xVar.a(e10, "linkToDeath failed", new Object[0]);
                }
                c3199b.f44030g = false;
                Iterator it = c3199b.f44027d.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                c3199b.f44027d.clear();
                break;
        }
    }

    public m(ServiceConnectionC1409n serviceConnectionC1409n, IBinder iBinder) {
        this.f19263c = iBinder;
        this.f19264d = serviceConnectionC1409n;
    }
}
