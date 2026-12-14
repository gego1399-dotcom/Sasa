package I6;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class l implements com.bumptech.glide.load.data.e {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f7543d = {"_data"};

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7544a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7545b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7546c;

    public /* synthetic */ l(int i10, Object obj, Object obj2) {
        this.f7544a = i10;
        this.f7545b = obj;
        this.f7546c = obj2;
    }

    private final void c() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        int i10 = this.f7544a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        switch (this.f7544a) {
            case 0:
                return File.class;
            default:
                return ((z) this.f7546c).c();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i10 = this.f7544a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int d() {
        switch (this.f7544a) {
        }
        return 1;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.f fVar, com.bumptech.glide.load.data.d dVar) {
        Object wrap;
        switch (this.f7544a) {
            case 0:
                Cursor query = ((Context) this.f7545b).getContentResolver().query((Uri) this.f7546c, f7543d, null, null, null);
                if (query != null) {
                    try {
                        r0 = query.moveToFirst() ? query.getString(query.getColumnIndexOrThrow("_data")) : null;
                        query.close();
                    } catch (Throwable th2) {
                        query.close();
                        throw th2;
                    }
                }
                if (!TextUtils.isEmpty(r0)) {
                    dVar.f(new File(r0));
                    return;
                }
                dVar.c(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.f7546c)));
                return;
            default:
                z zVar = (z) this.f7546c;
                byte[] bArr = (byte[]) this.f7545b;
                switch (zVar.f7578a) {
                    case 1:
                        wrap = ByteBuffer.wrap(bArr);
                        break;
                    default:
                        wrap = new ByteArrayInputStream(bArr);
                        break;
                }
                dVar.f(wrap);
                return;
        }
    }
}
