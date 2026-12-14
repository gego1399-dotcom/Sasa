package dc;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: dc.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2896a extends AbstractC2903d {

    /* renamed from: h, reason: collision with root package name */
    public static boolean f42034h;

    /* renamed from: c, reason: collision with root package name */
    public AdvertisingIdClient.Info f42035c;

    /* renamed from: d, reason: collision with root package name */
    public final F.S0 f42036d;

    /* renamed from: e, reason: collision with root package name */
    public String f42037e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f42038f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f42039g;

    public C2896a(C2907f c2907f) {
        super(c2907f);
        this.f42038f = false;
        this.f42039g = new Object();
        this.f42036d = new F.S0((Clock) c2907f.f42078c);
    }

    public static String h3(String str) {
        MessageDigest messageDigest;
        int i10 = 0;
        while (true) {
            if (i10 >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                break;
            }
            i10++;
        }
        if (messageDigest == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigest.digest(str.getBytes())));
    }

    @Override // dc.AbstractC2903d
    public final void c3() {
    }

    public final boolean e3(AdvertisingIdClient.Info info, AdvertisingIdClient.Info info2) {
        Future future;
        String id2 = info2 == null ? null : info2.getId();
        if (TextUtils.isEmpty(id2)) {
            return true;
        }
        C2925o c2925o = (C2925o) ((C2907f) this.f1059a).f42087l;
        C2907f.a(c2925o);
        String f32 = c2925o.f3();
        synchronized (this.f42039g) {
            try {
                if (!this.f42038f) {
                    this.f42037e = g3();
                    this.f42038f = true;
                } else if (TextUtils.isEmpty(this.f42037e)) {
                    String id3 = info == null ? null : info.getId();
                    if (id3 == null) {
                        String valueOf = String.valueOf(id2);
                        String valueOf2 = String.valueOf(f32);
                        return i3(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
                    }
                    String valueOf3 = String.valueOf(f32);
                    this.f42037e = h3(valueOf3.length() != 0 ? id3.concat(valueOf3) : new String(id3));
                }
                String valueOf4 = String.valueOf(id2);
                String valueOf5 = String.valueOf(f32);
                String h32 = h3(valueOf5.length() != 0 ? valueOf4.concat(valueOf5) : new String(valueOf4));
                if (TextUtils.isEmpty(h32)) {
                    return false;
                }
                if (h32.equals(this.f42037e)) {
                    return true;
                }
                if (!TextUtils.isEmpty(this.f42037e)) {
                    Y2("Resetting the client id because Advertising Id changed.");
                    C2925o c2925o2 = (C2925o) ((C2907f) this.f1059a).f42087l;
                    C2907f.a(c2925o2);
                    synchronized (c2925o2) {
                        c2925o2.f42189c = null;
                        wb.i T22 = c2925o2.T2();
                        CallableC2927p callableC2927p = new CallableC2927p(c2925o2, 1);
                        T22.getClass();
                        Preconditions.checkNotNull(callableC2927p);
                        if (Thread.currentThread() instanceof wb.h) {
                            FutureTask futureTask = new FutureTask(callableC2927p);
                            futureTask.run();
                            future = futureTask;
                        } else {
                            future = ((C2895N) T22.f56997c).submit(callableC2927p);
                        }
                        c2925o2.f42190d = future;
                    }
                    f32 = c2925o2.f3();
                    N2(f32, "New client Id");
                }
                String valueOf6 = String.valueOf(id2);
                String valueOf7 = String.valueOf(f32);
                return i3(valueOf7.length() != 0 ? valueOf6.concat(valueOf7) : new String(valueOf6));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0010, B:8:0x0031, B:10:0x0039, B:11:0x003e, B:16:0x001e, B:18:0x0022, B:13:0x002b, B:19:0x004d), top: B:2:0x0001, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003e A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0010, B:8:0x0031, B:10:0x0039, B:11:0x003e, B:16:0x001e, B:18:0x0022, B:13:0x002b, B:19:0x004d), top: B:2:0x0001, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.google.android.gms.ads.identifier.AdvertisingIdClient.Info f3() {
        /*
            r3 = this;
            monitor-enter(r3)
            F.S0 r0 = r3.f42036d     // Catch: java.lang.Throwable -> L3c
            r1 = 1000(0x3e8, double:4.94E-321)
            boolean r0 = r0.R(r1)     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L4d
            F.S0 r0 = r3.f42036d     // Catch: java.lang.Throwable -> L3c
            r0.Q()     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r0 = r3.f1059a     // Catch: java.lang.Exception -> L1d java.lang.IllegalStateException -> L2b java.lang.Throwable -> L3c
            dc.f r0 = (dc.C2907f) r0     // Catch: java.lang.Exception -> L1d java.lang.IllegalStateException -> L2b java.lang.Throwable -> L3c
            java.lang.Object r0 = r0.f42076a     // Catch: java.lang.Exception -> L1d java.lang.IllegalStateException -> L2b java.lang.Throwable -> L3c
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Exception -> L1d java.lang.IllegalStateException -> L2b java.lang.Throwable -> L3c
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r0 = com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(r0)     // Catch: java.lang.Exception -> L1d java.lang.IllegalStateException -> L2b java.lang.Throwable -> L3c
            goto L31
        L1d:
            r0 = move-exception
            boolean r1 = dc.C2896a.f42034h     // Catch: java.lang.Throwable -> L3c
            if (r1 != 0) goto L30
            r1 = 1
            dc.C2896a.f42034h = r1     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = "Error getting advertiser id"
            r3.W2(r1, r0)     // Catch: java.lang.Throwable -> L3c
            goto L30
        L2b:
            java.lang.String r0 = "IllegalStateException getting Ad Id Info. If you would like to see Audience reports, please ensure that you have added '<meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />' to your application manifest file. See http://goo.gl/naFqQk for details."
            r3.Z2(r0)     // Catch: java.lang.Throwable -> L3c
        L30:
            r0 = 0
        L31:
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r1 = r3.f42035c     // Catch: java.lang.Throwable -> L3c
            boolean r1 = r3.e3(r1, r0)     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto L3e
            r3.f42035c = r0     // Catch: java.lang.Throwable -> L3c
            goto L4d
        L3c:
            r0 = move-exception
            goto L51
        L3e:
            java.lang.String r0 = "Failed to reset client id on adid change. Not using adid"
            r3.a3(r0)     // Catch: java.lang.Throwable -> L3c
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r0 = new com.google.android.gms.ads.identifier.AdvertisingIdClient$Info     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = ""
            r2 = 0
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L3c
            r3.f42035c = r0     // Catch: java.lang.Throwable -> L3c
        L4d:
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r0 = r3.f42035c     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r3)
            return r0
        L51:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2896a.f3():com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
    }

    public final String g3() {
        C2907f c2907f = (C2907f) this.f1059a;
        String str = null;
        try {
            FileInputStream openFileInput = ((Context) c2907f.f42076a).openFileInput("gaClientIdData");
            byte[] bArr = new byte[128];
            int read = openFileInput.read(bArr, 0, 128);
            if (openFileInput.available() > 0) {
                Z2("Hash file seems corrupted, deleting it.");
                openFileInput.close();
                ((Context) c2907f.f42076a).deleteFile("gaClientIdData");
                return null;
            }
            if (read <= 0) {
                Y2("Hash file is empty.");
                openFileInput.close();
                return null;
            }
            String str2 = new String(bArr, 0, read);
            try {
                openFileInput.close();
                return str2;
            } catch (FileNotFoundException unused) {
                return str2;
            } catch (IOException e10) {
                e = e10;
                str = str2;
                W2("Error reading Hash file, deleting it", e);
                ((Context) c2907f.f42076a).deleteFile("gaClientIdData");
                return str;
            }
        } catch (FileNotFoundException unused2) {
            return null;
        } catch (IOException e11) {
            e = e11;
        }
    }

    public final boolean i3(String str) {
        try {
            String h32 = h3(str);
            Y2("Storing hashed adid.");
            FileOutputStream openFileOutput = ((Context) ((C2907f) this.f1059a).f42076a).openFileOutput("gaClientIdData", 0);
            openFileOutput.write(h32.getBytes());
            openFileOutput.close();
            this.f42037e = h32;
            return true;
        } catch (IOException e10) {
            X2(e10, "Error creating hash file");
            return false;
        }
    }
}
