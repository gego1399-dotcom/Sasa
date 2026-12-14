package pg;

import Dc.g;
import android.media.MediaFormat;
import kg.C4044d;
import kotlin.jvm.internal.k;
import mg.InterfaceC4255b;

/* loaded from: classes4.dex */
public final class c extends k {
    @Override // kotlin.jvm.internal.k
    public final InterfaceC4255b B(String str) {
        return new g(str);
    }

    @Override // kotlin.jvm.internal.k
    public final MediaFormat D(C4044d c4044d) {
        int i10 = c4044d.f50697p;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", "audio/raw");
        mediaFormat.setInteger("sample-rate", c4044d.f50686c);
        mediaFormat.setInteger("channel-count", i10);
        mediaFormat.setInteger("x-frame-size-in-bytes", (i10 * 16) / 8);
        return mediaFormat;
    }

    @Override // kotlin.jvm.internal.k
    public final String E() {
        return "audio/raw";
    }

    @Override // kotlin.jvm.internal.k
    public final boolean F() {
        return true;
    }
}
