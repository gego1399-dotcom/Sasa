package U2;

import A3.c;
import Rh.C;
import r2.AbstractC4687a;
import u3.C4904b;
import x3.C5181a;
import y3.C5299i;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f16003a = new a();

    public final AbstractC4687a a(androidx.media3.common.b bVar) {
        String str = bVar.n;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new C4904b(0);
                case "application/x-icy":
                    return new C5181a();
                case "application/id3":
                    return new C5299i();
                case "application/x-emsg":
                    return new C4904b(1);
                case "application/x-scte35":
                    return new c();
            }
        }
        throw new IllegalArgumentException(C.p("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public final boolean b(androidx.media3.common.b bVar) {
        String str = bVar.n;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}
