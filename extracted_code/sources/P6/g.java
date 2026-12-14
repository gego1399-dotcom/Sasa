package P6;

import android.os.Handler;
import android.os.Message;
import com.adjust.sdk.Constants;
import dc.C2910g0;
import dc.C2912h0;
import dc.HandlerC2887F;

/* loaded from: classes3.dex */
public final class g implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12379a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12380b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f12379a = i10;
        this.f12380b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f12379a) {
            case 0:
                h hVar = (h) this.f12380b;
                int i10 = message.what;
                if (i10 == 1) {
                    hVar.b((e) message.obj);
                    return true;
                }
                if (i10 == 2) {
                    hVar.f12384d.i((e) message.obj);
                }
                return false;
            case 1:
                if (message.what != 0) {
                    return false;
                }
                Vc.c cVar = (Vc.c) this.f12380b;
                if (message.obj != null) {
                    throw new ClassCastException();
                }
                synchronized (cVar.f17009a) {
                    throw null;
                }
            default:
                C2912h0 c2912h0 = (C2912h0) this.f12380b;
                C2910g0 c2910g0 = (C2910g0) c2912h0.f42120c;
                if (1 == message.what) {
                    Object obj = C2910g0.f42097l;
                    if (obj.equals(message.obj)) {
                        c2910g0.a();
                        if (!c2910g0.b()) {
                            long j10 = Constants.THIRTY_MINUTES;
                            HandlerC2887F handlerC2887F = (HandlerC2887F) c2912h0.f42119b;
                            handlerC2887F.removeMessages(1, obj);
                            handlerC2887F.sendMessageDelayed(handlerC2887F.obtainMessage(1, obj), j10);
                        }
                    }
                }
                return true;
        }
    }
}
