package com.incognia.internal;

import android.content.Context;
import android.telephony.CellInfo;
import android.telephony.TelephonyManager;
import bg.a;
import com.incognia.internal.G5G;
import dg.C2971b;
import dg.C2972c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class G5G implements Gg {
    public boolean DOu;
    public final TelephonyManager PqK;
    public final DuP Qs;

    /* renamed from: V, reason: collision with root package name */
    public final Ha f35545V;

    /* renamed from: W, reason: collision with root package name */
    public final L8H f35546W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f35547b;

    /* renamed from: f9, reason: collision with root package name */
    public final tNn f35548f9;
    public final KDK gmP;
    public final Executor olU;
    public final Oqz sVU;

    /* renamed from: J, reason: collision with root package name */
    public D5f f35543J = aNe.f36890b;

    /* renamed from: R, reason: collision with root package name */
    public final LinkedHashSet f35544R = new LinkedHashSet();
    public final mNr IB = new mNr(this);

    public G5G(Context context, pl2 pl2Var, L8H l8h, tNn tnn, Oqz oqz, KDK kdk, W6 w6) {
        this.f35547b = pl2Var;
        this.f35546W = l8h;
        this.f35548f9 = tnn;
        this.sVU = oqz;
        this.gmP = kdk;
        this.PqK = (TelephonyManager) context.getSystemService("phone");
        this.f35545V = new Ha(w6);
        this.olU = Q4n.b(pl2Var);
        this.Qs = CnH.b(CnH.f35271b, 31, 0, 2) ? new DuP(new vfl(this)) : null;
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.f35543J = tOI.f38169b;
    }

    public final Boolean PqK() {
        try {
            if (CnH.b(CnH.f35271b, 29, 0, 2)) {
                return Boolean.valueOf(this.PqK.isDataRoamingEnabled());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void V() {
        if (this.gmP.b("android.permission.READ_PHONE_STATE") && !this.DOu) {
            if (CnH.b(CnH.f35271b, 31, 0, 2)) {
                DuP duP = this.Qs;
                if (duP != null) {
                    this.PqK.registerTelephonyCallback(this.olU, duP);
                }
            } else {
                this.PqK.listen(this.IB, 32);
            }
            this.DOu = true;
        }
    }

    public final void W(KYK kyk) {
        njO.b(this, new C2971b(1, this, kyk));
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f35547b;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.f35543J = b66.f36939b;
        njO.b(this, new a(3, this));
    }

    public final Integer gmP() {
        if (!this.gmP.b("android.permission.READ_PHONE_STATE")) {
            KDK kdk = this.gmP;
            kdk.getClass();
            if (!(CnH.b(CnH.f35271b, 33, 0, 2) ? kdk.b("android.permission.READ_BASIC_PHONE_STATE") : false)) {
                return null;
            }
        }
        try {
            CnH cnH = CnH.f35271b;
            if (CnH.b(cnH, 30, 0, 2)) {
                return Integer.valueOf(this.PqK.getDataNetworkType());
            }
            if (CnH.b(cnH, 24, 0, 2)) {
                return Integer.valueOf(this.PqK.getNetworkType());
            }
            return null;
        } catch (Throwable th2) {
            this.f35546W.b(th2, false);
            return null;
        }
    }

    public final void olU() {
        if (this.gmP.b("android.permission.READ_PHONE_STATE") && this.DOu) {
            if (CnH.b(CnH.f35271b, 31, 0, 2)) {
                DuP duP = this.Qs;
                if (duP != null) {
                    this.PqK.unregisterTelephonyCallback(duP);
                }
            } else {
                this.PqK.listen(this.IB, 0);
            }
            this.DOu = false;
        }
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.f35543J;
    }

    public static final void W(G5G g5g, KYK kyk) {
        g5g.f35544R.remove(kyk);
        if (g5g.f35544R.isEmpty() && g5g.DOu) {
            g5g.olU();
        }
    }

    public static final void b(G5G g5g) {
        if (g5g.f35544R.isEmpty()) {
            return;
        }
        g5g.V();
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(2, this, cj0));
    }

    public static final void b(G5G g5g, Function0 function0) {
        g5g.f35544R.clear();
        g5g.olU();
        g5g.DOu = false;
        g5g.f35543J = L4.f35829b;
        function0.invoke();
    }

    public final ArrayList W() {
        if (this.sVU.W() && this.f35548f9.gmP()) {
            try {
                List<CellInfo> allCellInfo = this.PqK.getAllCellInfo();
                if (allCellInfo == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = allCellInfo.iterator();
                while (it.hasNext()) {
                    zhK W5 = this.f35545V.W((CellInfo) it.next());
                    if (W5 != null) {
                        arrayList.add(W5);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    if (((zhK) obj).b()) {
                        arrayList2.add(obj);
                    }
                }
                return arrayList2;
            } catch (Throwable th2) {
                this.f35546W.b(th2, false);
            }
        }
        return null;
    }

    public final void b(KYK kyk) {
        njO.b(this, new C2972c(1, this, kyk));
    }

    public static final void b(G5G g5g, KYK kyk) {
        if (g5g.f35544R.isEmpty() || !g5g.DOu) {
            g5g.V();
        }
        g5g.f35544R.add(kyk);
    }

    public final void b(final int i10) {
        njO.b(this, new d7p() { // from class: dg.h
            @Override // com.incognia.internal.d7p
            public final void run() {
                G5G.b(i10, this);
            }
        });
    }

    public static final void b(int i10, G5G g5g) {
        int i11 = R0t.f36326W;
        R0t b7 = lW.b(i10);
        Iterator it = g5g.f35544R.iterator();
        while (it.hasNext()) {
            ((KYK) it.next()).b(b7);
        }
    }
}
