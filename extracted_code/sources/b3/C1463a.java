package b3;

import C2.P;
import G2.e;
import Q2.b;
import V2.B;
import V2.x;
import W2.o;
import android.net.Uri;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import z2.C5390p;
import z2.C5395v;
import z2.C5398y;

/* renamed from: b3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1463a extends x {
    public C1463a(e eVar) {
        super(eVar, new o(11));
    }

    @Override // V2.x
    public final B a(C5398y c5398y) {
        C5390p a2 = c5398y.a();
        C5395v c5395v = c5398y.f58972b;
        c5395v.getClass();
        Uri uri = c5395v.f58964a;
        String path = uri.getPath();
        if (path != null) {
            Matcher matcher = P.f2299g.matcher(path);
            if (matcher.matches() && matcher.group(1) == null) {
                uri = Uri.withAppendedPath(uri, "Manifest");
            }
        }
        a2.f58941b = uri;
        return new b(a2.a(), this.f16538b, this.f16537a, this.f16539c, this.f16540d, this.f16541e, 1);
    }

    @Override // V2.x
    public final x b(long j10) {
        this.f16541e = j10;
        return this;
    }

    @Override // V2.x
    public final x c(Executor executor) {
        this.f16539c = executor;
        return this;
    }

    @Override // V2.x
    public final x d(long j10) {
        this.f16540d = j10;
        return this;
    }
}
