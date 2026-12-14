package ji;

import android.content.Context;
import android.net.Uri;
import androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory;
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

/* loaded from: classes4.dex */
public final class w extends y {
    public w(String str) {
        super(str);
    }

    @Override // ji.y
    public final C5398y i() {
        C5391q c5391q = new C5391q();
        new C4421w();
        List list = Collections.EMPTY_LIST;
        l0 l0Var = l0.f46302e;
        C5393t c5393t = new C5393t();
        C5396w c5396w = C5396w.f58970a;
        Uri parse = Uri.parse((String) this.f50144b);
        return new C5398y("", new C5392s(c5391q), parse != null ? new C5395v(parse, null, null, list, null, l0Var, -9223372036854775807L) : null, new C5394u(c5393t), C5373B.f58735B, c5396w);
    }

    @Override // ji.y
    public final InterfaceC1549B j(Context context) {
        return new RtspMediaSource$Factory();
    }
}
