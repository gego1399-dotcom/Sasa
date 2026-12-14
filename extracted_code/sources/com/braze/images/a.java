package com.braze.images;

import A.B;
import B5.C0179e;
import P4.y;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.braze.lrucache.j;
import com.braze.support.BrazeLogger;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.lrucache.f f24559a;

    public a(File file) {
        Pattern pattern = com.braze.lrucache.f.f24592o;
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else if (!file2.renameTo(file3)) {
                throw new IOException();
            }
        }
        com.braze.lrucache.f fVar = new com.braze.lrucache.f(file);
        if (fVar.f24596b.exists()) {
            try {
                fVar.c();
                fVar.b();
            } catch (IOException e10) {
                BrazeLogger.w(com.braze.lrucache.f.f24593p, "DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                synchronized (fVar) {
                    try {
                        if (fVar.f24603i != null) {
                            Iterator it = new ArrayList(fVar.f24604j.values()).iterator();
                            while (it.hasNext()) {
                                com.braze.lrucache.d dVar = ((com.braze.lrucache.g) it.next()).f24610d;
                                if (dVar != null) {
                                    dVar.f24590d.a(dVar, false);
                                }
                            }
                            while (fVar.f24602h > fVar.f24600f) {
                                fVar.d((String) ((Map.Entry) fVar.f24604j.entrySet().iterator().next()).getKey());
                            }
                            fVar.f24603i.close();
                            fVar.f24603i = null;
                        }
                        j.a(fVar.f24595a);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.f24559a = fVar;
        }
        file.mkdirs();
        fVar = new com.braze.lrucache.f(file);
        fVar.d();
        this.f24559a = fVar;
    }

    public static final String c(String str, String str2) {
        return B.B("Failed to load image from disk cache: ", str, "/", str2);
    }

    public static final String d(String str, String str2) {
        return B.B("Error while producing output stream or compressing bitmap for key ", str, " diskKey ", str2);
    }

    public final boolean a(String key) {
        Intrinsics.d(key, "key");
        String valueOf = String.valueOf(key.hashCode());
        try {
            com.braze.lrucache.e b7 = this.f24559a.b(valueOf);
            boolean z5 = b7 != null;
            y.A(b7, null);
            return z5;
        } catch (Throwable th2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, th2, false, (Function0) new C0179e(key, valueOf, 7), 4, (Object) null);
            return false;
        }
    }

    public final Bitmap b(String key) {
        Intrinsics.d(key, "key");
        String valueOf = String.valueOf(key.hashCode());
        try {
            com.braze.lrucache.e b7 = this.f24559a.b(valueOf);
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(b7.f24591a[0]);
                b7.close();
                return decodeStream;
            } finally {
            }
        } catch (Throwable th2) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25326E, th2, false, (Function0) new C0179e(key, valueOf, 9), 4, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0179e(key, valueOf, 10), 7, (Object) null);
            return null;
        }
    }

    public static final String a(String str, String str2) {
        return B.B("Error while retrieving disk for key ", str, " diskKey ", str2);
    }

    public static final String b(String str, String str2) {
        return B.B("Failed to get bitmap from disk cache for key ", str, " diskKey ", str2);
    }

    public final void a() {
        try {
            com.braze.lrucache.f fVar = this.f24559a;
            synchronized (fVar) {
                try {
                    if (fVar.f24603i == null) {
                        return;
                    }
                    Iterator it = new ArrayList(fVar.f24604j.values()).iterator();
                    while (it.hasNext()) {
                        com.braze.lrucache.d dVar = ((com.braze.lrucache.g) it.next()).f24610d;
                        if (dVar != null) {
                            dVar.f24590d.a(dVar, false);
                        }
                    }
                    while (fVar.f24602h > fVar.f24600f) {
                        fVar.d((String) ((Map.Entry) fVar.f24604j.entrySet().iterator().next()).getKey());
                    }
                    fVar.f24603i.close();
                    fVar.f24603i = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, th3, false, (Function0) new H5.f(4), 4, (Object) null);
        }
    }

    public static final String b() {
        return "Failed to shutdown disk cache";
    }

    public final void a(String key, Bitmap bitmap) {
        Intrinsics.d(key, "key");
        Intrinsics.d(bitmap, "bitmap");
        String valueOf = String.valueOf(key.hashCode());
        try {
            com.braze.lrucache.d a2 = this.f24559a.a(valueOf);
            OutputStream a10 = a2.a();
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, a10);
                a10.flush();
                Unit unit = Unit.INSTANCE;
                a10.close();
                if (a2.f24589c) {
                    a2.f24590d.a(a2, false);
                    a2.f24590d.d(a2.f24587a.f24607a);
                } else {
                    a2.f24590d.a(a2, true);
                }
            } finally {
            }
        } catch (Throwable th2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, th2, false, (Function0) new C0179e(key, valueOf, 8), 4, (Object) null);
        }
    }
}
