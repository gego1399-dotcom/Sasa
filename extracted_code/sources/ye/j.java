package Ye;

import android.os.Handler;
import android.os.Message;
import io.flutter.plugin.platform.y;

/* loaded from: classes3.dex */
public final class j extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18774a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f18775b = false;

    /* renamed from: c, reason: collision with root package name */
    public Runnable f18776c = null;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f18777d;

    public /* synthetic */ j(a aVar, int i10) {
        this.f18774a = i10;
        this.f18777d = aVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        i iVar;
        i iVar2;
        switch (this.f18774a) {
            case 0:
                if (message.what == 1) {
                    this.f18775b = false;
                    if (((i) this.f18776c) != null) {
                        sendEmptyMessage(0);
                        return;
                    }
                    return;
                }
                removeMessages(0);
                if (this.f18775b || ((i) this.f18776c) == null) {
                    return;
                }
                y l10 = ((k) this.f18777d).f18780a.l();
                synchronized (this) {
                    iVar = (i) this.f18776c;
                    this.f18776c = null;
                    this.f18775b = true;
                }
                iVar.f18772f = new A2.b(29, this);
                iVar.f18769c = l10;
                iVar.f18771e = ((k) this.f18777d).f18780a.k().f30692b;
                iVar.f18770d = new cf.b(Math.pow(2.0d, Math.min(r7, ((k) iVar.f18773g).n)) * 256.0d);
                ((k) this.f18777d).f18785f.execute(iVar);
                return;
            default:
                if (message.what == 1) {
                    this.f18775b = false;
                    if (((i) this.f18776c) != null) {
                        sendEmptyMessage(0);
                        return;
                    }
                    return;
                }
                removeMessages(0);
                if (this.f18775b || ((i) this.f18776c) == null) {
                    return;
                }
                y l11 = ((q) this.f18777d).f18815a.l();
                synchronized (this) {
                    iVar2 = (i) this.f18776c;
                    this.f18776c = null;
                    this.f18775b = true;
                }
                iVar2.f18772f = new p(0, this);
                iVar2.f18769c = l11;
                iVar2.f18771e = ((q) this.f18777d).f18815a.k().f30692b;
                iVar2.f18770d = new cf.b(Math.pow(2.0d, Math.min(r7, ((q) iVar2.f18773g).n)) * 256.0d);
                ((q) this.f18777d).f18820f.execute(iVar2);
                return;
        }
    }
}
