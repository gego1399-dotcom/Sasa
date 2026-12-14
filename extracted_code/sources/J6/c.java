package J6;

import C6.i;
import I6.p;
import I6.q;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.f;
import com.bumptech.glide.load.data.e;
import com.shakebugs.shake.form.ShakePicker;
import java.io.File;
import java.io.FileNotFoundException;

/* loaded from: classes3.dex */
public final class c implements e {

    /* renamed from: k, reason: collision with root package name */
    public static final String[] f8259k = {"_data"};

    /* renamed from: a, reason: collision with root package name */
    public final Context f8260a;

    /* renamed from: b, reason: collision with root package name */
    public final q f8261b;

    /* renamed from: c, reason: collision with root package name */
    public final q f8262c;

    /* renamed from: d, reason: collision with root package name */
    public final Uri f8263d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8264e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8265f;

    /* renamed from: g, reason: collision with root package name */
    public final i f8266g;

    /* renamed from: h, reason: collision with root package name */
    public final Class f8267h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f8268i;

    /* renamed from: j, reason: collision with root package name */
    public volatile e f8269j;

    public c(Context context, q qVar, q qVar2, Uri uri, int i10, int i11, i iVar, Class cls) {
        this.f8260a = context.getApplicationContext();
        this.f8261b = qVar;
        this.f8262c = qVar2;
        this.f8263d = uri;
        this.f8264e = i10;
        this.f8265f = i11;
        this.f8266g = iVar;
        this.f8267h = cls;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        e eVar = this.f8269j;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        return this.f8267h;
    }

    public final e c() {
        p a2;
        boolean isExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        Context context = this.f8260a;
        i iVar = this.f8266g;
        int i10 = this.f8265f;
        int i11 = this.f8264e;
        if (isExternalStorageLegacy) {
            Uri uri = this.f8263d;
            try {
                Cursor query = context.getContentResolver().query(uri, f8259k, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            String string = query.getString(query.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            query.close();
                            a2 = this.f8261b.a(file, i11, i10, iVar);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            Uri uri2 = this.f8263d;
            boolean v10 = Qb.a.v(uri2);
            q qVar = this.f8262c;
            if (v10 && uri2.getPathSegments().contains(ShakePicker.TYPE)) {
                a2 = qVar.a(uri2, i11, i10, iVar);
            } else {
                if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                    uri2 = MediaStore.setRequireOriginal(uri2);
                }
                a2 = qVar.a(uri2, i11, i10, iVar);
            }
        }
        if (a2 != null) {
            return a2.f7553c;
        }
        return null;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f8268i = true;
        e eVar = this.f8269j;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int d() {
        return 1;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(f fVar, com.bumptech.glide.load.data.d dVar) {
        try {
            e c2 = c();
            if (c2 == null) {
                dVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f8263d));
            } else {
                this.f8269j = c2;
                if (this.f8268i) {
                    cancel();
                } else {
                    c2.e(fVar, dVar);
                }
            }
        } catch (FileNotFoundException e10) {
            dVar.c(e10);
        }
    }
}
