package com.google.android.gms.internal.auth;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class B {

    /* renamed from: g, reason: collision with root package name */
    public static final Object f29339g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public static volatile C2085u f29340h;

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicInteger f29341i;

    /* renamed from: a, reason: collision with root package name */
    public final Dc.c f29342a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29343b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f29344c;

    /* renamed from: d, reason: collision with root package name */
    public volatile int f29345d = -1;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f29346e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f29347f;

    static {
        new AtomicReference();
        f29341i = new AtomicInteger();
    }

    public /* synthetic */ B(Dc.c cVar, String str, Object obj, int i10) {
        this.f29347f = i10;
        if (((Uri) cVar.f3498c) == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f29342a = cVar;
        this.f29343b = str;
        this.f29344c = obj;
    }

    public static void c(Context context) {
        Context context2;
        if (f29340h != null || context == null) {
            return;
        }
        Object obj = f29339g;
        synchronized (obj) {
            try {
                if (f29340h == null) {
                    synchronized (obj) {
                        try {
                            C2085u c2085u = f29340h;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (c2085u != null) {
                                if (c2085u.f29453a != context) {
                                }
                            }
                            C2087v.b();
                            D.a();
                            synchronized (C2091x.class) {
                                C2091x c2091x = C2091x.f29473c;
                                if (c2091x != null && (context2 = (Context) c2091x.f29474a) != null && ((r) c2091x.f29475b) != null) {
                                    context2.getContentResolver().unregisterContentObserver((r) C2091x.f29473c.f29475b);
                                }
                                C2091x.f29473c = null;
                            }
                            f29340h = new C2085u(context, AbstractC2083t.P(new C2065j0(3, context)));
                            f29341i.incrementAndGet();
                        } catch (Throwable th2) {
                            throw th2;
                        } finally {
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0037, code lost:
    
        android.util.Log.e("PhenotypeFlag", "Invalid double value for " + r2.f29343b + ": " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
    
        android.util.Log.e("PhenotypeFlag", "Invalid long value for " + r2.f29343b + ": " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
    
        android.util.Log.e("PhenotypeFlag", "Invalid byte[] value for " + r2.f29343b + ": " + r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = r2.f29347f
            switch(r0) {
                case 0: goto L93;
                case 1: goto L56;
                case 2: goto L2e;
                default: goto L5;
            }
        L5:
            r0 = 3
            byte[] r0 = android.util.Base64.decode(r3, r0)     // Catch: java.lang.Throwable -> Lf
            com.google.android.gms.internal.auth.M0 r3 = com.google.android.gms.internal.auth.M0.j(r0)     // Catch: java.lang.Throwable -> Lf
            goto L2d
        Lf:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid byte[] value for "
            r0.<init>(r1)
            java.lang.String r1 = r2.f29343b
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "PhenotypeFlag"
            android.util.Log.e(r0, r3)
            r3 = 0
        L2d:
            return r3
        L2e:
            double r0 = java.lang.Double.parseDouble(r3)     // Catch: java.lang.NumberFormatException -> L37
            java.lang.Double r3 = java.lang.Double.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L37
            goto L55
        L37:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid double value for "
            r0.<init>(r1)
            java.lang.String r1 = r2.f29343b
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "PhenotypeFlag"
            android.util.Log.e(r0, r3)
            r3 = 0
        L55:
            return r3
        L56:
            java.util.regex.Pattern r0 = com.google.android.gms.internal.auth.AbstractC2081s.f29438b
            java.util.regex.Matcher r0 = r0.matcher(r3)
            boolean r0 = r0.matches()
            if (r0 == 0) goto L65
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            goto L92
        L65:
            java.util.regex.Pattern r0 = com.google.android.gms.internal.auth.AbstractC2081s.f29439c
            java.util.regex.Matcher r0 = r0.matcher(r3)
            boolean r0 = r0.matches()
            if (r0 == 0) goto L74
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            goto L92
        L74:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid boolean value for "
            r0.<init>(r1)
            java.lang.String r1 = r2.f29343b
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "PhenotypeFlag"
            android.util.Log.e(r0, r3)
            r3 = 0
        L92:
            return r3
        L93:
            long r0 = java.lang.Long.parseLong(r3)     // Catch: java.lang.NumberFormatException -> L9c
            java.lang.Long r3 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L9c
            goto Lba
        L9c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid long value for "
            r0.<init>(r1)
            java.lang.String r1 = r2.f29343b
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "PhenotypeFlag"
            android.util.Log.e(r0, r3)
            r3 = 0
        Lba:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.B.a(java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d A[Catch: all -> 0x0055, TryCatch #3 {all -> 0x0055, all -> 0x00ca, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0016, B:11:0x0024, B:13:0x0037, B:16:0x0048, B:19:0x005d, B:21:0x0065, B:23:0x006d, B:24:0x007d, B:31:0x009b, B:33:0x00a3, B:35:0x00ad, B:37:0x00b3, B:38:0x00b7, B:49:0x00d6, B:52:0x00e0, B:54:0x00e6, B:55:0x00de, B:60:0x00ec, B:63:0x00ef, B:65:0x00f3, B:68:0x00fb, B:69:0x00fe, B:70:0x0102, B:84:0x0097, B:86:0x0107, B:87:0x0109, B:88:0x010a, B:89:0x010f, B:92:0x0110, B:26:0x007e, B:74:0x0088, B:76:0x008d, B:28:0x0094, B:40:0x00b8, B:42:0x00bc, B:44:0x00c4, B:45:0x00d1, B:46:0x00cc, B:47:0x00d3, B:48:0x00d5), top: B:4:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a A[Catch: all -> 0x0055, TryCatch #3 {all -> 0x0055, all -> 0x00ca, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0016, B:11:0x0024, B:13:0x0037, B:16:0x0048, B:19:0x005d, B:21:0x0065, B:23:0x006d, B:24:0x007d, B:31:0x009b, B:33:0x00a3, B:35:0x00ad, B:37:0x00b3, B:38:0x00b7, B:49:0x00d6, B:52:0x00e0, B:54:0x00e6, B:55:0x00de, B:60:0x00ec, B:63:0x00ef, B:65:0x00f3, B:68:0x00fb, B:69:0x00fe, B:70:0x0102, B:84:0x0097, B:86:0x0107, B:87:0x0109, B:88:0x010a, B:89:0x010f, B:92:0x0110, B:26:0x007e, B:74:0x0088, B:76:0x008d, B:28:0x0094, B:40:0x00b8, B:42:0x00bc, B:44:0x00c4, B:45:0x00d1, B:46:0x00cc, B:47:0x00d3, B:48:0x00d5), top: B:4:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b() {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.B.b():java.lang.Object");
    }
}
