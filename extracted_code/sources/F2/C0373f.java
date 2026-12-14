package F2;

import A.AbstractC0032a;
import C2.P;
import android.net.Uri;
import android.util.Base64;
import j$.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* renamed from: F2.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0373f extends AbstractC0370c {

    /* renamed from: e, reason: collision with root package name */
    public l f4822e;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f4823f;

    /* renamed from: g, reason: collision with root package name */
    public int f4824g;

    /* renamed from: h, reason: collision with root package name */
    public int f4825h;

    public C0373f() {
        super(false);
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        if (this.f4823f != null) {
            this.f4823f = null;
            e();
        }
        this.f4822e = null;
    }

    @Override // F2.InterfaceC0375h
    public final long d(l lVar) {
        g();
        this.f4822e = lVar;
        Uri uri = lVar.f4842a;
        long j10 = lVar.f4848g;
        Uri normalizeScheme = uri.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        P4.y.i("Unsupported scheme: %s", scheme, "data".equals(scheme));
        String schemeSpecificPart = normalizeScheme.getSchemeSpecificPart();
        String str = P.f2293a;
        String[] split = schemeSpecificPart.split(",", -1);
        if (split.length != 2) {
            throw new z2.F(0, AbstractC0032a.e(normalizeScheme, "Unexpected URI format: "), null, true);
        }
        String str2 = split[1];
        if (split[0].contains(";base64")) {
            try {
                this.f4823f = Base64.decode(str2, 0);
            } catch (IllegalArgumentException e10) {
                throw new z2.F(0, Rh.C.p("Error while parsing Base64 encoded string: ", str2), e10, true);
            }
        } else {
            this.f4823f = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        long j11 = lVar.f4847f;
        byte[] bArr = this.f4823f;
        if (j11 > bArr.length) {
            this.f4823f = null;
            throw new i(2008);
        }
        int i10 = (int) j11;
        this.f4824g = i10;
        int length = bArr.length - i10;
        this.f4825h = length;
        if (j10 != -1) {
            this.f4825h = (int) Math.min(length, j10);
        }
        h(lVar);
        return j10 != -1 ? j10 : this.f4825h;
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        l lVar = this.f4822e;
        if (lVar != null) {
            return lVar.f4842a;
        }
        return null;
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f4825h;
        if (i12 == 0) {
            return -1;
        }
        int min = Math.min(i11, i12);
        byte[] bArr2 = this.f4823f;
        String str = P.f2293a;
        System.arraycopy(bArr2, this.f4824g, bArr, i10, min);
        this.f4824g += min;
        this.f4825h -= min;
        a(min);
        return min;
    }
}
