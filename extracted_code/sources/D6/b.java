package D6;

import I6.z;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.f;
import com.bumptech.glide.load.data.e;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public final class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3394a;

    /* renamed from: b, reason: collision with root package name */
    public final Comparable f3395b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3396c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3397d;

    public /* synthetic */ b(int i10, Comparable comparable, Object obj) {
        this.f3394a = i10;
        this.f3395b = comparable;
        this.f3396c = obj;
    }

    public static b c(Context context, Uri uri, c cVar) {
        return new b(0, uri, new d(com.bumptech.glide.b.a(context).f25480c.a().e(), cVar, com.bumptech.glide.b.a(context).f25481d, context.getContentResolver()));
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        switch (this.f3394a) {
            case 0:
                InputStream inputStream = (InputStream) this.f3397d;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        break;
                    } catch (IOException unused) {
                        return;
                    }
                }
                break;
            case 1:
                try {
                    ((ByteArrayInputStream) this.f3397d).close();
                    break;
                } catch (IOException unused2) {
                    return;
                }
            default:
                Object obj = this.f3397d;
                if (obj != null) {
                    try {
                        switch (((z) this.f3396c).f7578a) {
                            case 8:
                                ((ParcelFileDescriptor) obj).close();
                                break;
                            default:
                                ((InputStream) obj).close();
                                break;
                        }
                        break;
                    } catch (IOException unused3) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        switch (this.f3394a) {
            case 0:
                return InputStream.class;
            case 1:
                ((z) this.f3396c).getClass();
                return InputStream.class;
            default:
                return ((z) this.f3396c).c();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i10 = this.f3394a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int d() {
        switch (this.f3394a) {
        }
        return 1;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(f fVar, com.bumptech.glide.load.data.d dVar) {
        Object open;
        switch (this.f3394a) {
            case 0:
                try {
                    InputStream i10 = i();
                    this.f3397d = i10;
                    dVar.f(i10);
                    break;
                } catch (FileNotFoundException e10) {
                    Log.isLoggable("MediaStoreThumbFetcher", 3);
                    dVar.c(e10);
                    return;
                }
            case 1:
                try {
                    ByteArrayInputStream a2 = z.a((String) this.f3395b);
                    this.f3397d = a2;
                    dVar.f(a2);
                    break;
                } catch (IllegalArgumentException e11) {
                    dVar.c(e11);
                    return;
                }
            default:
                try {
                    z zVar = (z) this.f3396c;
                    File file = (File) this.f3395b;
                    switch (zVar.f7578a) {
                        case 8:
                            open = ParcelFileDescriptor.open(file, 268435456);
                            break;
                        default:
                            open = new FileInputStream(file);
                            break;
                    }
                    this.f3397d = open;
                    dVar.f(open);
                    break;
                } catch (FileNotFoundException e12) {
                    Log.isLoggable("FileLoader", 3);
                    dVar.c(e12);
                }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0029, code lost:
    
        if (r6 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x003d, code lost:
    
        if (r6 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002b, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002e, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.io.InputStream i() {
        /*
            r11 = this;
            java.lang.String r0 = "ThumbStreamOpener"
            java.lang.Object r1 = r11.f3396c
            D6.d r1 = (D6.d) r1
            android.content.ContentResolver r2 = r1.f3400c
            java.lang.Comparable r3 = r11.f3395b
            android.net.Uri r3 = (android.net.Uri) r3
            r4 = 3
            r5 = 0
            D6.c r6 = r1.f3398a     // Catch: java.lang.Throwable -> L30 java.lang.SecurityException -> L33
            android.database.Cursor r6 = r6.a(r3)     // Catch: java.lang.Throwable -> L30 java.lang.SecurityException -> L33
            if (r6 == 0) goto L29
            boolean r7 = r6.moveToFirst()     // Catch: java.lang.Throwable -> L25 java.lang.SecurityException -> L34
            if (r7 == 0) goto L29
            r7 = 0
            java.lang.String r7 = r6.getString(r7)     // Catch: java.lang.Throwable -> L25 java.lang.SecurityException -> L34
            r6.close()
            goto L40
        L25:
            r0 = move-exception
            r5 = r6
            goto Lbf
        L29:
            if (r6 == 0) goto L2e
        L2b:
            r6.close()
        L2e:
            r7 = r5
            goto L40
        L30:
            r0 = move-exception
            goto Lbf
        L33:
            r6 = r5
        L34:
            boolean r7 = android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L25
            if (r7 == 0) goto L3d
            java.util.Objects.toString(r3)     // Catch: java.lang.Throwable -> L25
        L3d:
            if (r6 == 0) goto L2e
            goto L2b
        L40:
            boolean r6 = android.text.TextUtils.isEmpty(r7)
            if (r6 == 0) goto L48
        L46:
            r6 = r5
            goto L89
        L48:
            java.io.File r6 = new java.io.File
            r6.<init>(r7)
            boolean r7 = r6.exists()
            if (r7 == 0) goto L46
            r7 = 0
            long r9 = r6.length()
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 >= 0) goto L46
            android.net.Uri r6 = android.net.Uri.fromFile(r6)
            java.io.InputStream r6 = r2.openInputStream(r6)     // Catch: java.lang.NullPointerException -> L66
            goto L89
        L66:
            r0 = move-exception
            java.io.FileNotFoundException r1 = new java.io.FileNotFoundException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "NPE opening uri: "
            r2.<init>(r4)
            r2.append(r3)
            java.lang.String r3 = " -> "
            r2.append(r3)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            java.lang.Throwable r0 = r1.initCause(r0)
            java.io.FileNotFoundException r0 = (java.io.FileNotFoundException) r0
            throw r0
        L89:
            r7 = -1
            if (r6 == 0) goto Lb5
            java.io.InputStream r5 = r2.openInputStream(r3)     // Catch: java.lang.Throwable -> L9e java.lang.Throwable -> La0
            java.util.ArrayList r2 = r1.f3401d     // Catch: java.lang.Throwable -> L9e java.lang.Throwable -> La0
            F6.f r1 = r1.f3399b     // Catch: java.lang.Throwable -> L9e java.lang.Throwable -> La0
            int r0 = io.sentry.config.a.J(r2, r5, r1)     // Catch: java.lang.Throwable -> L9e java.lang.Throwable -> La0
            if (r5 == 0) goto Lb6
            r5.close()     // Catch: java.io.IOException -> Lb6
            goto Lb6
        L9e:
            r0 = move-exception
            goto Laf
        La0:
            boolean r0 = android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L9e
            if (r0 == 0) goto La9
            java.util.Objects.toString(r3)     // Catch: java.lang.Throwable -> L9e
        La9:
            if (r5 == 0) goto Lb5
            r5.close()     // Catch: java.io.IOException -> Lb5
            goto Lb5
        Laf:
            if (r5 == 0) goto Lb4
            r5.close()     // Catch: java.io.IOException -> Lb4
        Lb4:
            throw r0
        Lb5:
            r0 = r7
        Lb6:
            if (r0 == r7) goto Lbe
            com.bumptech.glide.load.data.i r1 = new com.bumptech.glide.load.data.i
            r1.<init>(r0, r6)
            r6 = r1
        Lbe:
            return r6
        Lbf:
            if (r5 == 0) goto Lc4
            r5.close()
        Lc4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: D6.b.i():java.io.InputStream");
    }
}
