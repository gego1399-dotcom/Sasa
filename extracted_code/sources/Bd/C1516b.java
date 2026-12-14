package bd;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.ServiceConnectionC1409n;
import cd.e;
import cd.h;
import cd.i;
import java.util.ArrayList;
import java.util.Iterator;
import tc.C4874j;

/* renamed from: bd.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1516b extends e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22983b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22984c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22985d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1516b(Object obj, C4874j c4874j, Object obj2, int i10) {
        super(c4874j);
        this.f22983b = i10;
        this.f22985d = obj;
        this.f22984c = obj2;
    }

    @Override // cd.e
    public final void a() {
        cd.d bVar;
        int i10 = this.f22983b;
        Object obj = this.f22984c;
        Object obj2 = this.f22985d;
        switch (i10) {
            case 0:
                C4874j c4874j = (C4874j) obj;
                C1517c c1517c = (C1517c) obj2;
                try {
                    c1517c.f22987a.m.b(c1517c.f22988b, AbstractC1518d.a(), new com.google.android.play.core.review.c(c1517c, c4874j));
                    break;
                } catch (RemoteException e10) {
                    D2.a aVar = C1517c.f22986c;
                    Object[] objArr = {c1517c.f22988b};
                    aVar.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", D2.a.x(aVar.f3158b, "error requesting in-app review for %s", objArr), e10);
                    }
                    c4874j.c(new RuntimeException(e10));
                    return;
                }
            case 1:
                h hVar = (h) obj2;
                C1516b c1516b = (C1516b) obj;
                cd.d dVar = hVar.m;
                D2.a aVar2 = hVar.f23701b;
                ArrayList arrayList = hVar.f23703d;
                if (dVar == null && !hVar.f23706g) {
                    aVar2.w("Initiate binding to the service.", new Object[0]);
                    arrayList.add(c1516b);
                    ServiceConnectionC1409n serviceConnectionC1409n = new ServiceConnectionC1409n(1, hVar);
                    hVar.f23711l = serviceConnectionC1409n;
                    hVar.f23706g = true;
                    if (!hVar.f23700a.bindService(hVar.f23707h, serviceConnectionC1409n, 1)) {
                        aVar2.w("Failed to bind to the service.", new Object[0]);
                        hVar.f23706g = false;
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            e eVar = (e) it.next();
                            i iVar = new i();
                            C4874j c4874j2 = eVar.f23695a;
                            if (c4874j2 != null) {
                                c4874j2.c(iVar);
                            }
                        }
                        arrayList.clear();
                        break;
                    }
                } else if (!hVar.f23706g) {
                    c1516b.run();
                    break;
                } else {
                    aVar2.w("Waiting to bind to the service.", new Object[0]);
                    arrayList.add(c1516b);
                    break;
                }
                break;
            default:
                h hVar2 = (h) ((ServiceConnectionC1409n) obj2).f22486b;
                IBinder iBinder = (IBinder) obj;
                int i11 = cd.c.f23694b;
                if (iBinder == null) {
                    bVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    bVar = queryLocalInterface instanceof cd.d ? (cd.d) queryLocalInterface : new cd.b(iBinder);
                }
                hVar2.m = bVar;
                hVar2.f23701b.w("linkToDeath", new Object[0]);
                try {
                    hVar2.m.asBinder().linkToDeath(hVar2.f23709j, 0);
                } catch (RemoteException e11) {
                    D2.a aVar3 = hVar2.f23701b;
                    Object[] objArr2 = new Object[0];
                    aVar3.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", D2.a.x(aVar3.f3158b, "linkToDeath failed", objArr2), e11);
                    }
                }
                hVar2.f23706g = false;
                Iterator it2 = hVar2.f23703d.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                hVar2.f23703d.clear();
                break;
        }
    }

    public C1516b(ServiceConnectionC1409n serviceConnectionC1409n, IBinder iBinder) {
        this.f22983b = 2;
        this.f22985d = serviceConnectionC1409n;
        this.f22984c = iBinder;
    }
}
