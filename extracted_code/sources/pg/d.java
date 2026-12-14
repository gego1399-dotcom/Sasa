package pg;

import android.media.MediaFormat;
import kg.C4044d;
import kotlin.jvm.internal.k;
import mg.C4256c;
import mg.InterfaceC4255b;

/* loaded from: classes4.dex */
public final class d extends k {

    /* renamed from: a, reason: collision with root package name */
    public int f53972a;

    @Override // kotlin.jvm.internal.k
    public final InterfaceC4255b B(String str) {
        if (str != null) {
            return new C4256c(str, this.f53972a);
        }
        throw new IllegalArgumentException("Path not provided. Stream is not supported.");
    }

    @Override // kotlin.jvm.internal.k
    public final MediaFormat D(C4044d c4044d) {
        int i10 = c4044d.f50697p;
        this.f53972a = (i10 * 16) / 8;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", "audio/raw");
        mediaFormat.setInteger("sample-rate", c4044d.f50686c);
        mediaFormat.setInteger("channel-count", i10);
        mediaFormat.setInteger("x-frame-size-in-bytes", this.f53972a);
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
