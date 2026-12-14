package com.huawei.hms.hatool;

import java.util.Calendar;
import java.util.UUID;

/* loaded from: classes4.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    private long f34319a = 1800000;

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f34320b = false;

    /* renamed from: c, reason: collision with root package name */
    private a f34321c = null;

    public class a {

        /* renamed from: a, reason: collision with root package name */
        String f34322a = UUID.randomUUID().toString().replace("-", "");

        /* renamed from: b, reason: collision with root package name */
        boolean f34323b;

        /* renamed from: c, reason: collision with root package name */
        private long f34324c;

        public a(long j10) {
            this.f34322a += "_" + j10;
            this.f34324c = j10;
            this.f34323b = true;
            p0.this.f34320b = false;
        }

        private void b(long j10) {
            v.c("hmsSdk", "getNewSession() session is flush!");
            String uuid = UUID.randomUUID().toString();
            this.f34322a = uuid;
            this.f34322a = uuid.replace("-", "");
            this.f34322a += "_" + j10;
            this.f34324c = j10;
            this.f34323b = true;
        }

        public void a(long j10) {
            if (p0.this.f34320b) {
                p0.this.f34320b = false;
                b(j10);
            } else if (b(this.f34324c, j10) || a(this.f34324c, j10)) {
                b(j10);
            } else {
                this.f34324c = j10;
                this.f34323b = false;
            }
        }

        private boolean a(long j10, long j11) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j10);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j11);
            return (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? false : true;
        }

        private boolean b(long j10, long j11) {
            return j11 - j10 >= p0.this.f34319a;
        }
    }

    public String a() {
        a aVar = this.f34321c;
        if (aVar != null) {
            return aVar.f34322a;
        }
        v.f("hmsSdk", "getSessionName(): session not prepared. onEvent() must be called first.");
        return "";
    }

    public void a(long j10) {
        a aVar = this.f34321c;
        if (aVar != null) {
            aVar.a(j10);
        } else {
            v.c("hmsSdk", "Session is first flush");
            this.f34321c = new a(j10);
        }
    }

    public boolean b() {
        a aVar = this.f34321c;
        if (aVar != null) {
            return aVar.f34323b;
        }
        v.f("hmsSdk", "isFirstEvent(): session not prepared. onEvent() must be called first.");
        return false;
    }
}
