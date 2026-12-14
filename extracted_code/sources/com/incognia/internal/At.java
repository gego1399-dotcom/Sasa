package com.incognia.internal;

import android.content.Context;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class At {

    /* renamed from: W, reason: collision with root package name */
    public static VJU f35170W;

    /* renamed from: b, reason: collision with root package name */
    public static final long f35171b = TimeUnit.MINUTES.toMillis(3);

    public static VJU b() {
        VJU vju = f35170W;
        if (vju != null) {
            return vju;
        }
        Context context = OQ.f36095b;
        if (context == null) {
            throw new NullPointerException("Using SDK context before initialization");
        }
        Zno zno = new Zno(context, new pl2(ZH6.f36830b, true));
        kT kTVar = QHn.f36286b;
        String str = Zno.f36858f9;
        M39 m39 = (M39) kTVar.b(bFB.f36958b, str);
        if (m39 == null) {
            m39 = zno.b();
            if (m39 != null) {
                kTVar.b(str, m39, sb.f38095b);
            } else {
                m39 = null;
            }
        }
        int i10 = m39 != null ? m39.f35884W : 0;
        hi hiVar = hi.f37355b;
        return new VJU((Long) null, (Long) null, (Long) null, i10, (String) wGk.Ev.getValue(), (List) null, 79);
    }
}
