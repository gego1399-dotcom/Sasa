package hi;

import android.content.Context;
import android.net.Uri;
import androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory;
import c3.C1572p;
import c3.InterfaceC1549B;
import hd.l0;
import java.util.Collections;
import java.util.List;
import nc.C4421w;
import z2.C5373B;
import z2.C5391q;
import z2.C5392s;
import z2.C5393t;
import z2.C5394u;
import z2.C5395v;
import z2.C5396w;
import z2.C5398y;

/* renamed from: hi.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3604d extends s {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f46394b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3604d(String str, int i10) {
        super(str, 0);
        this.f46394b = i10;
    }

    @Override // hi.s
    public final C5398y d() {
        switch (this.f46394b) {
            case 0:
                C5391q c5391q = new C5391q();
                new C4421w();
                List list = Collections.EMPTY_LIST;
                l0 l0Var = l0.f46302e;
                C5393t c5393t = new C5393t();
                C5396w c5396w = C5396w.f58970a;
                String str = this.f46426a;
                Uri parse = str == null ? null : Uri.parse(str);
                return new C5398y("", new C5392s(c5391q), parse != null ? new C5395v(parse, null, null, list, null, l0Var, -9223372036854775807L) : null, new C5394u(c5393t), C5373B.f58735B, c5396w);
            default:
                C5391q c5391q2 = new C5391q();
                new C4421w();
                List list2 = Collections.EMPTY_LIST;
                l0 l0Var2 = l0.f46302e;
                C5393t c5393t2 = new C5393t();
                C5396w c5396w2 = C5396w.f58970a;
                String str2 = this.f46426a;
                Uri parse2 = str2 == null ? null : Uri.parse(str2);
                return new C5398y("", new C5392s(c5391q2), parse2 != null ? new C5395v(parse2, null, null, list2, null, l0Var2, -9223372036854775807L) : null, new C5394u(c5393t2), C5373B.f58735B, c5396w2);
        }
    }

    @Override // hi.s
    public final InterfaceC1549B e(Context context) {
        switch (this.f46394b) {
            case 0:
                return new C1572p(context);
            default:
                return new RtspMediaSource$Factory();
        }
    }
}
