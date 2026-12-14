package n5;

import android.os.SystemClock;
import com.adjust.sdk.Constants;

/* loaded from: classes3.dex */
public final class i extends im.c {
    @Override // im.c
    public final boolean g(k5.f fVar) {
        Zl.b bVar = fVar.f50532a;
        if ((bVar instanceof k5.a ? ((k5.a) bVar).f50527a : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        Zl.b bVar2 = fVar.f50533b;
        return (bVar2 instanceof k5.a ? ((k5.a) bVar2).f50527a : Integer.MAX_VALUE) > 100;
    }

    @Override // im.c
    public final boolean h() {
        boolean z5;
        synchronized (g.f52156a) {
            try {
                int i10 = g.f52158c;
                g.f52158c = i10 + 1;
                if (i10 >= 30 || SystemClock.uptimeMillis() > g.f52159d + Constants.CONNECTION_TIMEOUT_VERIFY) {
                    g.f52158c = 0;
                    g.f52159d = SystemClock.uptimeMillis();
                    String[] list = g.f52157b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    g.f52160e = list.length < 800;
                }
                z5 = g.f52160e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }
}
