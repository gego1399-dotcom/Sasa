package com.google.firebase.messaging;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import tc.C4874j;
import tc.C4881q;
import y.C5263f;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: i, reason: collision with root package name */
    public static final long f33052i = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f33053j = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Context f33054a;

    /* renamed from: b, reason: collision with root package name */
    public final s f33055b;

    /* renamed from: c, reason: collision with root package name */
    public final q f33056c;

    /* renamed from: d, reason: collision with root package name */
    public final FirebaseMessaging f33057d;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f33059f;

    /* renamed from: h, reason: collision with root package name */
    public final C f33061h;

    /* renamed from: e, reason: collision with root package name */
    public final C5263f f33058e = new C5263f(0);

    /* renamed from: g, reason: collision with root package name */
    public boolean f33060g = false;

    public E(FirebaseMessaging firebaseMessaging, s sVar, C c2, q qVar, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f33057d = firebaseMessaging;
        this.f33055b = sVar;
        this.f33061h = c2;
        this.f33056c = qVar;
        this.f33054a = context;
        this.f33059f = scheduledThreadPoolExecutor;
    }

    public static void a(C4881q c4881q) {
        try {
            androidx.room.I.K(c4881q, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e10) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e10);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e11);
            }
            throw ((RuntimeException) cause);
        }
    }

    public final void b(String str) {
        String blockingGetToken = this.f33057d.blockingGetToken();
        q qVar = this.f33056c;
        qVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        a(qVar.a(qVar.c(blockingGetToken, "/topics/" + str, bundle)));
    }

    public final void c(String str) {
        String blockingGetToken = this.f33057d.blockingGetToken();
        q qVar = this.f33056c;
        qVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        bundle.putString("delete", "1");
        a(qVar.a(qVar.c(blockingGetToken, "/topics/" + str, bundle)));
    }

    public final C4881q d(B b7) {
        ArrayDeque arrayDeque;
        C c2 = this.f33061h;
        synchronized (c2) {
            Gl.C c4 = c2.f33045a;
            String str = b7.f33043c;
            c4.getClass();
            if (!TextUtils.isEmpty(str) && !str.contains((String) c4.f5826d)) {
                synchronized (((ArrayDeque) c4.f5827e)) {
                    if (((ArrayDeque) c4.f5827e).add(str)) {
                        ((ScheduledThreadPoolExecutor) c4.f5828f).execute(new Ye.p(7, c4));
                    }
                }
            }
        }
        C4874j c4874j = new C4874j();
        synchronized (this.f33058e) {
            try {
                String str2 = b7.f33043c;
                if (this.f33058e.containsKey(str2)) {
                    arrayDeque = (ArrayDeque) this.f33058e.get(str2);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.f33058e.put(str2, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(c4874j);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4874j.f55147a;
    }

    public final synchronized void e(boolean z5) {
        this.f33060g = z5;
    }

    public final void f() {
        boolean z5;
        if (this.f33061h.a() != null) {
            synchronized (this) {
                z5 = this.f33060g;
            }
            if (z5) {
                return;
            }
            h(0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g() {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.E.g():boolean");
    }

    public final void h(long j10) {
        this.f33059f.schedule(new G(this, this.f33054a, this.f33055b, Math.min(Math.max(30L, 2 * j10), f33052i)), j10, TimeUnit.SECONDS);
        e(true);
    }
}
