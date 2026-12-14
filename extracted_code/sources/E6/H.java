package E6;

import A.AbstractC0032a;
import android.os.Handler;
import android.os.Message;

/* loaded from: classes3.dex */
public final class H implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3992a;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f3992a) {
            case 0:
                if (message.what != 1) {
                    return false;
                }
                ((E) message.obj).b();
                return true;
            default:
                int i10 = message.what;
                if (i10 == 0) {
                    throw AbstractC0032a.d(message.obj);
                }
                if (i10 != 1) {
                    return false;
                }
                throw AbstractC0032a.d(message.obj);
        }
    }
}
