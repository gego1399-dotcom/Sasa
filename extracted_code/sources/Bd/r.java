package Bd;

import com.google.android.gms.internal.measurement.AbstractC2173f8;
import com.google.android.gms.internal.measurement.AbstractC2280q5;
import com.google.android.gms.internal.measurement.C2302s8;
import com.google.android.gms.internal.measurement.F;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.WeakHashMap;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public final class r extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1979a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f1979a) {
            case 0:
                SecureRandom secureRandom = new SecureRandom();
                secureRandom.nextLong();
                return secureRandom;
            case 1:
                return 0L;
            case 2:
                F f6 = new F();
                f6.f29652a = 0;
                return f6;
            case 3:
                AbstractC2280q5.c(Thread.currentThread());
                C2302s8 c2302s8 = new C2302s8();
                c2302s8.f30424a = false;
                c2302s8.f30425b = null;
                Thread currentThread = Thread.currentThread();
                WeakHashMap weakHashMap = AbstractC2173f8.f30204c;
                synchronized (weakHashMap) {
                    weakHashMap.put(currentThread, c2302s8);
                }
                return c2302s8;
            case 4:
                return new DecimalFormat("#.################", DecimalFormatSymbols.getInstance(Locale.ROOT));
            case 5:
                return new io.sentry.util.k();
            default:
                try {
                    return (Cipher) l.f1968e.a("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e10) {
                    throw new IllegalStateException(e10);
                }
        }
    }
}
