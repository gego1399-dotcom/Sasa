package F2;

import C2.P;
import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.adjust.sdk.network.ErrorCodes;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes3.dex */
public final class u extends AbstractC0370c {

    /* renamed from: e, reason: collision with root package name */
    public RandomAccessFile f4882e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f4883f;

    /* renamed from: g, reason: collision with root package name */
    public long f4884g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f4885h;

    public u() {
        super(false);
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        this.f4883f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f4882e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e10) {
                throw new t(2000, e10);
            }
        } finally {
            this.f4882e = null;
            if (this.f4885h) {
                this.f4885h = false;
                e();
            }
        }
    }

    @Override // F2.InterfaceC0375h
    public final long d(l lVar) {
        Uri uri = lVar.f4842a;
        long j10 = lVar.f4847f;
        this.f4883f = uri;
        g();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f4882e = randomAccessFile;
            try {
                randomAccessFile.seek(j10);
                long j11 = lVar.f4848g;
                if (j11 == -1) {
                    j11 = this.f4882e.length() - j10;
                }
                this.f4884g = j11;
                if (j11 < 0) {
                    throw new t(2008, null, null);
                }
                this.f4885h = true;
                h(lVar);
                return this.f4884g;
            } catch (IOException e10) {
                throw new t(2000, e10);
            }
        } catch (FileNotFoundException e11) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new t(((e11.getCause() instanceof ErrnoException) && ((ErrnoException) e11.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005, e11);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder p10 = j0.f.p("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            p10.append(fragment);
            throw new t(ErrorCodes.PROTOCOL_EXCEPTION, e11, p10.toString());
        } catch (SecurityException e12) {
            throw new t(2006, e12);
        } catch (RuntimeException e13) {
            throw new t(2000, e13);
        }
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return this.f4883f;
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f4884g;
        if (j10 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f4882e;
            String str = P.f2293a;
            int read = randomAccessFile.read(bArr, i10, (int) Math.min(j10, i11));
            if (read > 0) {
                this.f4884g -= read;
                a(read);
            }
            return read;
        } catch (IOException e10) {
            throw new t(2000, e10);
        }
    }
}
