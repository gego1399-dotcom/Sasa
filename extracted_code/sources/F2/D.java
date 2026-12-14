package F2;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class D implements InterfaceC0375h {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0375h f4791a;

    /* renamed from: b, reason: collision with root package name */
    public long f4792b;

    /* renamed from: c, reason: collision with root package name */
    public Uri f4793c;

    /* renamed from: d, reason: collision with root package name */
    public Map f4794d;

    public D(InterfaceC0375h interfaceC0375h) {
        interfaceC0375h.getClass();
        this.f4791a = interfaceC0375h;
        this.f4793c = Uri.EMPTY;
        this.f4794d = Collections.EMPTY_MAP;
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        this.f4791a.close();
    }

    @Override // F2.InterfaceC0375h
    public final long d(l lVar) {
        InterfaceC0375h interfaceC0375h = this.f4791a;
        this.f4793c = lVar.f4842a;
        this.f4794d = Collections.EMPTY_MAP;
        try {
            return interfaceC0375h.d(lVar);
        } finally {
            Uri uri = interfaceC0375h.getUri();
            if (uri != null) {
                this.f4793c = uri;
            }
            this.f4794d = interfaceC0375h.n();
        }
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return this.f4791a.getUri();
    }

    @Override // F2.InterfaceC0375h
    public final Map n() {
        return this.f4791a.n();
    }

    @Override // F2.InterfaceC0375h
    public final void o(F f6) {
        f6.getClass();
        this.f4791a.o(f6);
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        int read = this.f4791a.read(bArr, i10, i11);
        if (read != -1) {
            this.f4792b += read;
        }
        return read;
    }
}
