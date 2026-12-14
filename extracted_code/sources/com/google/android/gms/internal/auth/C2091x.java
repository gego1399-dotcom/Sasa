package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.auth.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2091x {

    /* renamed from: c, reason: collision with root package name */
    public static C2091x f29473c;

    /* renamed from: a, reason: collision with root package name */
    public final Object f29474a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f29475b;

    public C2091x() {
        this.f29474a = null;
        this.f29475b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.String] */
    public Object a() {
        C2091x c2091x = (C2091x) this.f29474a;
        String str = (String) this.f29475b;
        ContentResolver contentResolver = ((Context) c2091x.f29474a).getContentResolver();
        Uri uri = AbstractC2081s.f29437a;
        synchronized (AbstractC2081s.class) {
            try {
                int i10 = 0;
                Handler handler = null;
                if (AbstractC2081s.f29441e == null) {
                    AbstractC2081s.f29440d.set(false);
                    AbstractC2081s.f29441e = new HashMap(16, 1.0f);
                    AbstractC2081s.f29446j = new Object();
                    contentResolver.registerContentObserver(AbstractC2081s.f29437a, true, new r(handler, i10));
                } else if (AbstractC2081s.f29440d.getAndSet(false)) {
                    AbstractC2081s.f29441e.clear();
                    AbstractC2081s.f29442f.clear();
                    AbstractC2081s.f29443g.clear();
                    AbstractC2081s.f29444h.clear();
                    AbstractC2081s.f29445i.clear();
                    AbstractC2081s.f29446j = new Object();
                }
                Object obj = AbstractC2081s.f29446j;
                if (AbstractC2081s.f29441e.containsKey(str)) {
                    ?? r02 = (String) AbstractC2081s.f29441e.get(str);
                    if (r02 != 0) {
                        handler = r02;
                    }
                    return handler;
                }
                int length = AbstractC2081s.f29447k.length;
                Cursor query = contentResolver.query(AbstractC2081s.f29437a, null, null, new String[]{str}, null);
                if (query != null) {
                    try {
                        if (!query.moveToFirst()) {
                            synchronized (AbstractC2081s.class) {
                                try {
                                    if (obj == AbstractC2081s.f29446j) {
                                        AbstractC2081s.f29441e.put(str, null);
                                    }
                                } finally {
                                }
                            }
                            return null;
                        }
                        String string = query.getString(1);
                        if (string != null && string.equals(null)) {
                            string = null;
                        }
                        synchronized (AbstractC2081s.class) {
                            try {
                                if (obj == AbstractC2081s.f29446j) {
                                    AbstractC2081s.f29441e.put(str, string);
                                }
                            } finally {
                            }
                        }
                        if (string != null) {
                            return string;
                        }
                    } finally {
                        query.close();
                    }
                }
                return null;
            } finally {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
    
        if (r5.isUserRunning(android.os.Process.myUserHandle()) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0042, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005a, code lost:
    
        if (r6 == false) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String b(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f29474a
            android.content.Context r0 = (android.content.Context) r0
            r1 = 0
            if (r0 == 0) goto L92
            boolean r2 = com.google.android.gms.internal.auth.AbstractC2083t.f29450b
            if (r2 == 0) goto Lc
            goto L5d
        Lc:
            java.lang.Class<com.google.android.gms.internal.auth.t> r2 = com.google.android.gms.internal.auth.AbstractC2083t.class
            monitor-enter(r2)
            boolean r3 = com.google.android.gms.internal.auth.AbstractC2083t.f29450b     // Catch: java.lang.Throwable -> L15
            if (r3 == 0) goto L18
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            goto L5d
        L15:
            r9 = move-exception
            goto L90
        L18:
            r3 = 1
            r4 = r3
        L1a:
            r5 = 2
            r6 = 0
            if (r4 > r5) goto L51
            android.os.UserManager r5 = com.google.android.gms.internal.auth.AbstractC2083t.f29449a     // Catch: java.lang.Throwable -> L15
            if (r5 != 0) goto L2c
            java.lang.Class<android.os.UserManager> r5 = android.os.UserManager.class
            java.lang.Object r5 = r0.getSystemService(r5)     // Catch: java.lang.Throwable -> L15
            android.os.UserManager r5 = (android.os.UserManager) r5     // Catch: java.lang.Throwable -> L15
            com.google.android.gms.internal.auth.AbstractC2083t.f29449a = r5     // Catch: java.lang.Throwable -> L15
        L2c:
            android.os.UserManager r5 = com.google.android.gms.internal.auth.AbstractC2083t.f29449a     // Catch: java.lang.Throwable -> L15
            if (r5 != 0) goto L32
            r6 = r3
            goto L55
        L32:
            boolean r7 = r5.isUserUnlocked()     // Catch: java.lang.Throwable -> L15 java.lang.NullPointerException -> L44
            if (r7 != 0) goto L42
            android.os.UserHandle r7 = android.os.Process.myUserHandle()     // Catch: java.lang.Throwable -> L15 java.lang.NullPointerException -> L44
            boolean r0 = r5.isUserRunning(r7)     // Catch: java.lang.Throwable -> L15 java.lang.NullPointerException -> L44
            if (r0 != 0) goto L51
        L42:
            r6 = r3
            goto L51
        L44:
            r5 = move-exception
            java.lang.String r6 = "DirectBootUtils"
            java.lang.String r7 = "Failed to check if user is unlocked."
            android.util.Log.w(r6, r7, r5)     // Catch: java.lang.Throwable -> L15
            com.google.android.gms.internal.auth.AbstractC2083t.f29449a = r1     // Catch: java.lang.Throwable -> L15
            int r4 = r4 + 1
            goto L1a
        L51:
            if (r6 == 0) goto L55
            com.google.android.gms.internal.auth.AbstractC2083t.f29449a = r1     // Catch: java.lang.Throwable -> L15
        L55:
            if (r6 == 0) goto L59
            com.google.android.gms.internal.auth.AbstractC2083t.f29450b = r3     // Catch: java.lang.Throwable -> L15
        L59:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            if (r6 != 0) goto L5d
            goto L92
        L5d:
            com.google.android.gms.internal.auth.x r0 = new com.google.android.gms.internal.auth.x     // Catch: java.lang.NullPointerException -> L75 java.lang.SecurityException -> L77 java.lang.IllegalStateException -> L79
            r0.<init>(r8, r9)     // Catch: java.lang.NullPointerException -> L75 java.lang.SecurityException -> L77 java.lang.IllegalStateException -> L79
            java.lang.Object r0 = r0.a()     // Catch: java.lang.SecurityException -> L67 java.lang.NullPointerException -> L75 java.lang.IllegalStateException -> L79
            goto L72
        L67:
            long r2 = android.os.Binder.clearCallingIdentity()     // Catch: java.lang.NullPointerException -> L75 java.lang.SecurityException -> L77 java.lang.IllegalStateException -> L79
            java.lang.Object r0 = r0.a()     // Catch: java.lang.Throwable -> L7b
            android.os.Binder.restoreCallingIdentity(r2)     // Catch: java.lang.NullPointerException -> L75 java.lang.SecurityException -> L77 java.lang.IllegalStateException -> L79
        L72:
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.NullPointerException -> L75 java.lang.SecurityException -> L77 java.lang.IllegalStateException -> L79
            return r0
        L75:
            r0 = move-exception
            goto L80
        L77:
            r0 = move-exception
            goto L80
        L79:
            r0 = move-exception
            goto L80
        L7b:
            r0 = move-exception
            android.os.Binder.restoreCallingIdentity(r2)     // Catch: java.lang.NullPointerException -> L75 java.lang.SecurityException -> L77 java.lang.IllegalStateException -> L79
            throw r0     // Catch: java.lang.NullPointerException -> L75 java.lang.SecurityException -> L77 java.lang.IllegalStateException -> L79
        L80:
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r2 = "Unable to read GServices for: "
            java.lang.String r3 = "GservicesLoader"
            java.lang.String r9 = r2.concat(r9)
            android.util.Log.e(r3, r9, r0)
            return r1
        L90:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r9
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.C2091x.b(java.lang.String):java.lang.String");
    }

    public /* synthetic */ C2091x(C2091x c2091x, String str) {
        this.f29474a = c2091x;
        this.f29475b = str;
    }

    public C2091x(Context context) {
        this.f29474a = context;
        r rVar = new r(null, 1);
        this.f29475b = rVar;
        context.getContentResolver().registerContentObserver(AbstractC2081s.f29437a, true, rVar);
    }
}
