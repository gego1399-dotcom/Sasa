package io.sentry;

import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.User;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class Session implements P {

    /* renamed from: a, reason: collision with root package name */
    public final Date f47979a;

    /* renamed from: b, reason: collision with root package name */
    public Date f47980b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicInteger f47981c;

    /* renamed from: d, reason: collision with root package name */
    public final String f47982d;

    /* renamed from: e, reason: collision with root package name */
    public final String f47983e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f47984f;

    /* renamed from: g, reason: collision with root package name */
    public State f47985g;

    /* renamed from: h, reason: collision with root package name */
    public Long f47986h;

    /* renamed from: i, reason: collision with root package name */
    public Double f47987i;

    /* renamed from: j, reason: collision with root package name */
    public final String f47988j;

    /* renamed from: k, reason: collision with root package name */
    public String f47989k;

    /* renamed from: l, reason: collision with root package name */
    public final String f47990l;
    public final String m;
    public String n;

    /* renamed from: o, reason: collision with root package name */
    public final AutoClosableReentrantLock f47991o = new AutoClosableReentrantLock();

    /* renamed from: p, reason: collision with root package name */
    public ConcurrentHashMap f47992p;

    public enum State {
        Ok,
        Exited,
        Crashed,
        Abnormal
    }

    public Session(State state, Date date, Date date2, int i10, String str, String str2, Boolean bool, Long l10, Double d7, String str3, String str4, String str5, String str6, String str7) {
        this.f47985g = state;
        this.f47979a = date;
        this.f47980b = date2;
        this.f47981c = new AtomicInteger(i10);
        this.f47982d = str;
        this.f47983e = str2;
        this.f47984f = bool;
        this.f47986h = l10;
        this.f47987i = d7;
        this.f47988j = str3;
        this.f47989k = str4;
        this.f47990l = str5;
        this.m = str6;
        this.n = str7;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Session clone() {
        return new Session(this.f47985g, this.f47979a, this.f47980b, this.f47981c.get(), this.f47982d, this.f47983e, this.f47984f, this.f47986h, this.f47987i, this.f47988j, this.f47989k, this.f47990l, this.m, this.n);
    }

    public final void b(Date date) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47991o;
        autoClosableReentrantLock.a();
        try {
            this.f47984f = null;
            if (this.f47985g == State.Ok) {
                this.f47985g = State.Exited;
            }
            if (date != null) {
                this.f47980b = date;
            } else {
                this.f47980b = new Date();
            }
            if (this.f47980b != null) {
                this.f47987i = Double.valueOf(Math.abs(r6.getTime() - this.f47979a.getTime()) / 1000.0d);
                long time = this.f47980b.getTime();
                if (time < 0) {
                    time = Math.abs(time);
                }
                this.f47986h = Long.valueOf(time);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final boolean c(State state, String str, boolean z5, String str2) {
        boolean z6;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47991o;
        autoClosableReentrantLock.a();
        boolean z10 = true;
        if (state != null) {
            try {
                this.f47985g = state;
                z6 = true;
            } catch (Throwable th2) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } else {
            z6 = false;
        }
        if (str != null) {
            this.f47989k = str;
            z6 = true;
        }
        if (z5) {
            this.f47981c.addAndGet(1);
            z6 = true;
        }
        if (str2 != null) {
            this.n = str2;
        } else {
            z10 = z6;
        }
        if (z10) {
            this.f47984f = null;
            Date date = new Date();
            this.f47980b = date;
            long time = date.getTime();
            if (time < 0) {
                time = Math.abs(time);
            }
            this.f47986h = Long.valueOf(time);
        }
        autoClosableReentrantLock.close();
        return z10;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        String str = this.f47983e;
        if (str != null) {
            objectWriter.q("sid").u(str);
        }
        String str2 = this.f47982d;
        if (str2 != null) {
            objectWriter.q("did").u(str2);
        }
        if (this.f47984f != null) {
            objectWriter.q("init").L(this.f47984f);
        }
        objectWriter.q("started").I(iLogger, this.f47979a);
        objectWriter.q("status").I(iLogger, this.f47985g.name().toLowerCase(Locale.ROOT));
        if (this.f47986h != null) {
            objectWriter.q("seq").C(this.f47986h);
        }
        objectWriter.q("errors").e(this.f47981c.intValue());
        if (this.f47987i != null) {
            objectWriter.q(Param.DURATION).C(this.f47987i);
        }
        if (this.f47980b != null) {
            objectWriter.q("timestamp").I(iLogger, this.f47980b);
        }
        if (this.n != null) {
            objectWriter.q("abnormal_mechanism").I(iLogger, this.n);
        }
        objectWriter.q("attrs");
        objectWriter.D();
        objectWriter.q("release").I(iLogger, this.m);
        String str3 = this.f47990l;
        if (str3 != null) {
            objectWriter.q(SentryBaseEvent.JsonKeys.ENVIRONMENT).I(iLogger, str3);
        }
        String str4 = this.f47988j;
        if (str4 != null) {
            objectWriter.q(User.JsonKeys.IP_ADDRESS).I(iLogger, str4);
        }
        if (this.f47989k != null) {
            objectWriter.q("user_agent").I(iLogger, this.f47989k);
        }
        objectWriter.F();
        ConcurrentHashMap concurrentHashMap = this.f47992p;
        if (concurrentHashMap != null) {
            for (String str5 : concurrentHashMap.keySet()) {
                Rh.C.z(this.f47992p, str5, objectWriter, str5, iLogger);
            }
        }
        objectWriter.F();
    }
}
