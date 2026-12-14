package V2;

import C2.P;
import I2.V;
import I2.W;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import c3.AbstractC1557a;
import c3.C1550C;
import c3.InterfaceC1548A;
import c3.InterfaceC1551D;
import c3.InterfaceC1581z;
import c3.Z;
import c3.g0;
import java.io.IOException;
import java.util.ArrayList;
import z2.Q;

/* loaded from: classes3.dex */
public final class i implements InterfaceC1551D, InterfaceC1581z, Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1557a f16460a;

    /* renamed from: b, reason: collision with root package name */
    public final j f16461b;

    /* renamed from: c, reason: collision with root package name */
    public final g3.e f16462c = new g3.e();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f16463d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final Handler f16464e = P.r(new h(0, this));

    /* renamed from: f, reason: collision with root package name */
    public final HandlerThread f16465f;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f16466g;

    /* renamed from: h, reason: collision with root package name */
    public Q f16467h;

    /* renamed from: i, reason: collision with root package name */
    public k3.y f16468i;

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC1548A[] f16469j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f16470k;

    public i(AbstractC1557a abstractC1557a, j jVar) {
        this.f16460a = abstractC1557a;
        this.f16461b = jVar;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadHelper");
        this.f16465f = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.f16466g = handler;
        handler.sendEmptyMessage(1);
    }

    @Override // c3.InterfaceC1551D
    public final void a(AbstractC1557a abstractC1557a, Q q5) {
        InterfaceC1548A[] interfaceC1548AArr;
        if (this.f16467h != null) {
            return;
        }
        if (q5.m(0, new z2.P(), 0L).a()) {
            this.f16464e.obtainMessage(2, new g()).sendToTarget();
            return;
        }
        this.f16467h = q5;
        this.f16469j = new InterfaceC1548A[q5.h()];
        int i10 = 0;
        while (true) {
            interfaceC1548AArr = this.f16469j;
            if (i10 >= interfaceC1548AArr.length) {
                break;
            }
            InterfaceC1548A b7 = this.f16460a.b(new C1550C(q5.l(i10)), this.f16462c, 0L);
            this.f16469j[i10] = b7;
            this.f16463d.add(b7);
            i10++;
        }
        for (InterfaceC1548A interfaceC1548A : interfaceC1548AArr) {
            interfaceC1548A.k(this, 0L);
        }
    }

    public final void b(k3.y yVar) {
        this.f16468i = yVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        Handler handler = this.f16466g;
        AbstractC1557a abstractC1557a = this.f16460a;
        if (i10 == 1) {
            if (abstractC1557a instanceof Z) {
                ((Z) abstractC1557a).u = this;
            }
            abstractC1557a.l(this, null, J2.i.f8195c);
            handler.sendEmptyMessage(2);
            return true;
        }
        ArrayList arrayList = this.f16463d;
        int i11 = 0;
        if (i10 == 2) {
            try {
                if (this.f16469j == null) {
                    abstractC1557a.k();
                } else {
                    while (i11 < arrayList.size()) {
                        ((InterfaceC1548A) arrayList.get(i11)).l();
                        i11++;
                    }
                }
                handler.sendEmptyMessageDelayed(2, 100L);
                return true;
            } catch (IOException e10) {
                this.f16464e.obtainMessage(2, e10).sendToTarget();
                return true;
            }
        }
        if (i10 == 3) {
            InterfaceC1548A interfaceC1548A = (InterfaceC1548A) message.obj;
            if (arrayList.contains(interfaceC1548A)) {
                V v10 = new V();
                v10.f7105a = 0L;
                interfaceC1548A.c(new W(v10));
            }
            return true;
        }
        if (i10 != 4) {
            return false;
        }
        InterfaceC1548A[] interfaceC1548AArr = this.f16469j;
        if (interfaceC1548AArr != null) {
            int length = interfaceC1548AArr.length;
            while (i11 < length) {
                abstractC1557a.q(interfaceC1548AArr[i11]);
                i11++;
            }
        }
        if (abstractC1557a instanceof Z) {
            ((Z) abstractC1557a).u = null;
        }
        abstractC1557a.r(this);
        handler.removeCallbacksAndMessages(null);
        this.f16465f.quit();
        return true;
    }

    @Override // c3.f0
    public final void j(g0 g0Var) {
        InterfaceC1548A interfaceC1548A = (InterfaceC1548A) g0Var;
        if (this.f16463d.contains(interfaceC1548A)) {
            this.f16466g.obtainMessage(3, interfaceC1548A).sendToTarget();
        }
    }

    @Override // c3.InterfaceC1581z
    public final void o(InterfaceC1548A interfaceC1548A) {
        ArrayList arrayList = this.f16463d;
        arrayList.remove(interfaceC1548A);
        if (arrayList.isEmpty()) {
            this.f16466g.removeMessages(2);
            this.f16464e.sendEmptyMessage(1);
        }
    }
}
