package ud;

import A.B;
import E1.C0280u;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import androidx.room.I;
import java.io.ByteArrayOutputStream;
import java.io.CharConversionException;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import v3.C5018a;
import x5.C5186b;

/* renamed from: ud.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4922b {

    /* renamed from: a, reason: collision with root package name */
    public Object f55476a;

    /* renamed from: b, reason: collision with root package name */
    public Object f55477b;

    public C4922b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f55477b = byteArrayOutputStream;
        this.f55476a = new DataOutputStream(byteArrayOutputStream);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ud.C4922b a(android.content.Context r5) {
        /*
            java.lang.String r0 = "generatefid.lock"
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: java.nio.channels.OverlappingFileLockException -> L32 java.lang.Error -> L36 java.io.IOException -> L38
            java.io.File r5 = r5.getFilesDir()     // Catch: java.nio.channels.OverlappingFileLockException -> L32 java.lang.Error -> L36 java.io.IOException -> L38
            r2.<init>(r5, r0)     // Catch: java.nio.channels.OverlappingFileLockException -> L32 java.lang.Error -> L36 java.io.IOException -> L38
            java.io.RandomAccessFile r5 = new java.io.RandomAccessFile     // Catch: java.nio.channels.OverlappingFileLockException -> L32 java.lang.Error -> L36 java.io.IOException -> L38
            java.lang.String r0 = "rw"
            r5.<init>(r2, r0)     // Catch: java.nio.channels.OverlappingFileLockException -> L32 java.lang.Error -> L36 java.io.IOException -> L38
            java.nio.channels.FileChannel r5 = r5.getChannel()     // Catch: java.nio.channels.OverlappingFileLockException -> L32 java.lang.Error -> L36 java.io.IOException -> L38
            java.nio.channels.FileLock r0 = r5.lock()     // Catch: java.nio.channels.OverlappingFileLockException -> L2b java.lang.Error -> L2e java.io.IOException -> L30
            ud.b r2 = new ud.b     // Catch: java.nio.channels.OverlappingFileLockException -> L25 java.lang.Error -> L27 java.io.IOException -> L29
            r2.<init>()     // Catch: java.nio.channels.OverlappingFileLockException -> L25 java.lang.Error -> L27 java.io.IOException -> L29
            r2.f55477b = r5     // Catch: java.nio.channels.OverlappingFileLockException -> L25 java.lang.Error -> L27 java.io.IOException -> L29
            r2.f55476a = r0     // Catch: java.nio.channels.OverlappingFileLockException -> L25 java.lang.Error -> L27 java.io.IOException -> L29
            return r2
        L25:
            r2 = move-exception
            goto L3a
        L27:
            r2 = move-exception
            goto L3a
        L29:
            r2 = move-exception
            goto L3a
        L2b:
            r2 = move-exception
        L2c:
            r0 = r1
            goto L3a
        L2e:
            r2 = move-exception
            goto L2c
        L30:
            r2 = move-exception
            goto L2c
        L32:
            r2 = move-exception
        L33:
            r5 = r1
            r0 = r5
            goto L3a
        L36:
            r2 = move-exception
            goto L33
        L38:
            r2 = move-exception
            goto L33
        L3a:
            java.lang.String r3 = "CrossProcessLock"
            java.lang.String r4 = "encountered error while creating and acquiring the lock, ignoring"
            android.util.Log.e(r3, r4, r2)
            if (r0 == 0) goto L46
            r0.release()     // Catch: java.io.IOException -> L46
        L46:
            if (r5 == 0) goto L4b
            r5.close()     // Catch: java.io.IOException -> L4b
        L4b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ud.C4922b.a(android.content.Context):ud.b");
    }

    public byte[] b(C5018a c5018a) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.f55476a;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.f55477b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(c5018a.f56616a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(c5018a.f56617b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(c5018a.f56618c);
            dataOutputStream.writeLong(c5018a.f56619d);
            dataOutputStream.write(c5018a.f56620e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public byte[] c() {
        String str = (String) this.f55476a;
        try {
            String string = ((SharedPreferences) this.f55477b).getString(str, null);
            if (string != null) {
                return I.y0(string);
            }
            throw new FileNotFoundException("can't read keyset; the pref value " + str + " does not exist");
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(B.m("can't read keyset; the pref value ", str, " is not a valid hex string"));
        }
    }

    public void d() {
        try {
            ((FileLock) this.f55476a).release();
            ((FileChannel) this.f55477b).close();
        } catch (IOException e10) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e10);
        }
    }

    public void e(C5186b c5186b, boolean z5) {
        Context context = (Context) this.f55477b;
        int identifier = context.getResources().getIdentifier(c5186b.c().e(), c5186b.c().b(), context.getPackageName());
        if (identifier == 0) {
            context.getResources().getIdentifier("ic_launcher.png", "mipmap", context.getPackageName());
        }
        C0280u c0280u = (C0280u) this.f55476a;
        c0280u.i(c5186b.e());
        c0280u.p(identifier);
        c0280u.h(c5186b.d());
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        PendingIntent pendingIntent = null;
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setPackage(null);
            launchIntentForPackage.setFlags(270532608);
            pendingIntent = PendingIntent.getActivity(context, 0, launchIntentForPackage, 201326592);
        }
        c0280u.g(pendingIntent);
        c0280u.n(c5186b.h());
        this.f55476a = c0280u;
        Integer a2 = c5186b.a();
        if (a2 != null) {
            C0280u c0280u2 = (C0280u) this.f55476a;
            c0280u2.f(a2.intValue());
            this.f55476a = c0280u2;
        }
        if (z5) {
            NotificationManagerCompat.from(context).notify(75415, ((C0280u) this.f55476a).b());
        }
    }

    public C4922b(Context context, String str, String str2, int i10) {
        switch (i10) {
            case 1:
                this.f55476a = str;
                Context applicationContext = context.getApplicationContext();
                if (str2 == null) {
                    this.f55477b = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
                    break;
                } else {
                    this.f55477b = applicationContext.getSharedPreferences(str2, 0).edit();
                    break;
                }
            default:
                this.f55476a = str;
                Context applicationContext2 = context.getApplicationContext();
                if (str2 == null) {
                    this.f55477b = PreferenceManager.getDefaultSharedPreferences(applicationContext2);
                    break;
                } else {
                    this.f55477b = applicationContext2.getSharedPreferences(str2, 0);
                    break;
                }
        }
    }
}
