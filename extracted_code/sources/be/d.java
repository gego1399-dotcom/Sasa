package Be;

import W4.f;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import ze.j;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final long f1994d = TimeUnit.HOURS.toMillis(24);

    /* renamed from: e, reason: collision with root package name */
    public static final long f1995e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    public final j f1996a;

    /* renamed from: b, reason: collision with root package name */
    public long f1997b;

    /* renamed from: c, reason: collision with root package name */
    public int f1998c;

    public d() {
        if (f.f17551b == null) {
            Pattern pattern = j.f59178c;
            f.f17551b = new f(2);
        }
        f fVar = f.f17551b;
        if (j.f59179d == null) {
            j.f59179d = new j(fVar);
        }
        this.f1996a = j.f59179d;
    }

    public final synchronized boolean a() {
        boolean z5;
        if (this.f1998c != 0) {
            this.f1996a.f59180a.getClass();
            z5 = System.currentTimeMillis() > this.f1997b;
        }
        return z5;
    }

    public final synchronized void b(int i10) {
        long min;
        if ((i10 >= 200 && i10 < 300) || i10 == 401 || i10 == 404) {
            synchronized (this) {
                this.f1998c = 0;
            }
            return;
        }
        this.f1998c++;
        synchronized (this) {
            if (i10 == 429 || (i10 >= 500 && i10 < 600)) {
                double pow = Math.pow(2.0d, this.f1998c);
                this.f1996a.getClass();
                min = (long) Math.min(pow + ((long) (Math.random() * 1000.0d)), f1995e);
            } else {
                min = f1994d;
            }
            this.f1996a.f59180a.getClass();
            this.f1997b = System.currentTimeMillis() + min;
        }
        return;
    }
}
