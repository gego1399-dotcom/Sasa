package F2;

import C2.P;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: F2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0369b extends AbstractC0370c {

    /* renamed from: e, reason: collision with root package name */
    public final AssetManager f4807e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f4808f;

    /* renamed from: g, reason: collision with root package name */
    public InputStream f4809g;

    /* renamed from: h, reason: collision with root package name */
    public long f4810h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f4811i;

    public C0369b(Context context) {
        super(false);
        this.f4807e = context.getAssets();
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        this.f4808f = null;
        try {
            try {
                InputStream inputStream = this.f4809g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e10) {
                throw new C0368a(e10, 2000);
            }
        } finally {
            this.f4809g = null;
            if (this.f4811i) {
                this.f4811i = false;
                e();
            }
        }
    }

    @Override // F2.InterfaceC0375h
    public final long d(l lVar) {
        try {
            Uri uri = lVar.f4842a;
            long j10 = lVar.f4847f;
            this.f4808f = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            g();
            InputStream open = this.f4807e.open(path, 1);
            this.f4809g = open;
            if (open.skip(j10) < j10) {
                throw new C0368a(null, 2008);
            }
            long j11 = lVar.f4848g;
            if (j11 != -1) {
                this.f4810h = j11;
            } else {
                long available = this.f4809g.available();
                this.f4810h = available;
                if (available == 2147483647L) {
                    this.f4810h = -1L;
                }
            }
            this.f4811i = true;
            h(lVar);
            return this.f4810h;
        } catch (C0368a e10) {
            throw e10;
        } catch (IOException e11) {
            throw new C0368a(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return this.f4808f;
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f4810h;
        if (j10 != 0) {
            if (j10 != -1) {
                try {
                    i11 = (int) Math.min(j10, i11);
                } catch (IOException e10) {
                    throw new C0368a(e10, 2000);
                }
            }
            InputStream inputStream = this.f4809g;
            String str = P.f2293a;
            int read = inputStream.read(bArr, i10, i11);
            if (read != -1) {
                long j11 = this.f4810h;
                if (j11 != -1) {
                    this.f4810h = j11 - read;
                }
                a(read);
                return read;
            }
        }
        return -1;
    }
}
