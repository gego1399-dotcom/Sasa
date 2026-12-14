package C2;

import android.os.Message;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public Message f2279a;

    public final void a() {
        this.f2279a = null;
        ArrayList arrayList = K.f2280b;
        synchronized (arrayList) {
            try {
                if (arrayList.size() < 50) {
                    arrayList.add(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        Message message = this.f2279a;
        message.getClass();
        message.sendToTarget();
        a();
    }
}
