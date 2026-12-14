package com.braze.managers;

import A.B;
import M5.C0599c;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.k2;
import com.braze.storage.n1;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.events.d f24765a;

    /* renamed from: b, reason: collision with root package name */
    public final k2 f24766b;

    /* renamed from: c, reason: collision with root package name */
    public final n1 f24767c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f24768d;

    public s(Context applicationContext, com.braze.events.d eventPublisher, k2 serverConfigStorageProvider) {
        Intrinsics.d(applicationContext, "applicationContext");
        Intrinsics.d(eventPublisher, "eventPublisher");
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        this.f24765a = eventPublisher;
        this.f24766b = serverConfigStorageProvider;
        this.f24767c = new n1(applicationContext);
    }

    public static final String c() {
        return "Publishing new messaging session event.";
    }

    public static final String d() {
        return "Messaging session not started.";
    }

    public final boolean a() {
        long r5 = this.f24766b.r();
        if (r5 == -1 || this.f24768d) {
            return false;
        }
        Long readLong = this.f24767c.readLong(DataStoreKey.MESSAGING_SESSION_END_TIMESTAMP, -1L);
        long longValue = readLong != null ? readLong.longValue() : -1L;
        long nowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.y(0, r5, nowInSeconds, longValue), 7, (Object) null);
        return r5 + longValue < nowInSeconds;
    }

    public final void b() {
        if (!a()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.v(16), 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.v(15), 7, (Object) null);
        this.f24765a.b(com.braze.events.internal.n.f24532a, com.braze.events.internal.n.class);
        this.f24768d = true;
    }

    public final void e() {
        long nowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0599c(nowInSeconds, 7), 7, (Object) null);
        this.f24767c.writeData(DataStoreKey.MESSAGING_SESSION_END_TIMESTAMP, Long.valueOf(nowInSeconds));
        this.f24768d = false;
    }

    public static final String a(long j10, long j11, long j12) {
        StringBuilder n = j0.f.n("Messaging session timeout: ", j10, ", current diff: ");
        n.append(j11 - j12);
        return n.toString();
    }

    public static final String a(long j10) {
        return B.k(j10, "Messaging session stopped. Adding new messaging session timestamp: ");
    }
}
