package Qd;

import android.util.Log;
import com.adjust.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;

/* loaded from: classes.dex */
public final class o implements d {

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f12870c = Charset.forName(Constants.ENCODING);

    /* renamed from: a, reason: collision with root package name */
    public final File f12871a;

    /* renamed from: b, reason: collision with root package name */
    public m f12872b;

    public o(File file) {
        this.f12871a = file;
    }

    @Override // Qd.d
    public final void a() {
        Od.g.b(this.f12872b, "There was a problem closing the Crashlytics log file.");
        this.f12872b = null;
    }

    public final void b() {
        File file = this.f12871a;
        if (this.f12872b == null) {
            try {
                this.f12872b = new m(file);
            } catch (IOException e10) {
                Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e10);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0048  */
    @Override // Qd.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String d() {
        /*
            r7 = this;
            java.io.File r0 = r7.f12871a
            boolean r0 = r0.exists()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto Lc
        La:
            r4 = r2
            goto L39
        Lc:
            r7.b()
            Qd.m r0 = r7.f12872b
            if (r0 != 0) goto L14
            goto La
        L14:
            int[] r3 = new int[]{r1}
            int r0 = r0.j()
            byte[] r0 = new byte[r0]
            Qd.m r4 = r7.f12872b     // Catch: java.io.IOException -> L2a
            Y.i r5 = new Y.i     // Catch: java.io.IOException -> L2a
            r6 = 0
            r5.<init>(r0, r3, r6)     // Catch: java.io.IOException -> L2a
            r4.c(r5)     // Catch: java.io.IOException -> L2a
            goto L32
        L2a:
            r4 = move-exception
            java.lang.String r5 = "A problem occurred while reading the Crashlytics log file."
            java.lang.String r6 = "FirebaseCrashlytics"
            android.util.Log.e(r6, r5, r4)
        L32:
            Qd.n r4 = new Qd.n
            r3 = r3[r1]
            r4.<init>(r3, r0)
        L39:
            if (r4 != 0) goto L3d
            r3 = r2
            goto L46
        L3d:
            int r0 = r4.f12869b
            byte[] r3 = new byte[r0]
            byte[] r4 = r4.f12868a
            java.lang.System.arraycopy(r4, r1, r3, r1, r0)
        L46:
            if (r3 == 0) goto L50
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r1 = Qd.o.f12870c
            r0.<init>(r3, r1)
            return r0
        L50:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Qd.o.d():java.lang.String");
    }

    @Override // Qd.d
    public final void f(long j10, String str) {
        b();
        if (this.f12872b == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            if (str.length() > 16384) {
                str = "..." + str.substring(str.length() - 16384);
            }
            this.f12872b.a(String.format(Locale.US, "%d %s%n", Long.valueOf(j10), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f12870c));
            while (!this.f12872b.d() && this.f12872b.j() > 65536) {
                this.f12872b.g();
            }
        } catch (IOException e10) {
            Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e10);
        }
    }
}
