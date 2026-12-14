package y2;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import rk.C4745q;

/* renamed from: y2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC5288a extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5290c f58184a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC5288a(C5290c c5290c, Looper looper) {
        super(looper);
        this.f58184a = c5290c;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        C4745q[] c4745qArr;
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        C5290c c5290c = this.f58184a;
        while (true) {
            synchronized (c5290c.f58192b) {
                try {
                    size = c5290c.f58194d.size();
                    if (size <= 0) {
                        return;
                    }
                    c4745qArr = new C4745q[size];
                    c5290c.f58194d.toArray(c4745qArr);
                    c5290c.f58194d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                C4745q c4745q = c4745qArr[i10];
                int size2 = ((ArrayList) c4745q.f54677c).size();
                for (int i11 = 0; i11 < size2; i11++) {
                    C5289b c5289b = (C5289b) ((ArrayList) c4745q.f54677c).get(i11);
                    if (!c5289b.f58188d) {
                        c5289b.f58186b.onReceive(c5290c.f58191a, (Intent) c4745q.f54676b);
                    }
                }
            }
        }
    }
}
