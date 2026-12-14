package pg;

import S0.C0867f0;
import android.media.MediaFormat;
import kg.C4044d;
import kg.EnumC4041a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import mg.C4256c;
import mg.InterfaceC4255b;

/* renamed from: pg.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4587a extends k {

    /* renamed from: a, reason: collision with root package name */
    public int f53967a;

    /* renamed from: b, reason: collision with root package name */
    public int f53968b;

    /* renamed from: c, reason: collision with root package name */
    public int f53969c;

    @Override // kotlin.jvm.internal.k
    public final InterfaceC4255b B(String str) {
        if (str != null) {
            return new C0867f0(0, str, true);
        }
        int i10 = this.f53969c;
        if (i10 == 2) {
            return new C4256c(this.f53967a, this.f53968b, i10);
        }
        throw new IllegalArgumentException("Stream is not supported.");
    }

    @Override // kotlin.jvm.internal.k
    public final MediaFormat D(C4044d c4044d) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", "audio/mp4a-latm");
        mediaFormat.setInteger("sample-rate", c4044d.f50686c);
        mediaFormat.setInteger("channel-count", c4044d.f50697p);
        mediaFormat.setInteger("bitrate", c4044d.f50685b);
        EnumC4041a enumC4041a = c4044d.f50699r;
        if (enumC4041a == EnumC4041a.f50664a) {
            mediaFormat.setInteger("aac-profile", 2);
        } else if (enumC4041a == EnumC4041a.f50665b) {
            mediaFormat.setInteger("aac-profile", 39);
        } else if (enumC4041a == EnumC4041a.f50666c) {
            mediaFormat.setInteger("aac-profile", 5);
        }
        this.f53967a = mediaFormat.getInteger("sample-rate");
        this.f53968b = mediaFormat.getInteger("channel-count");
        this.f53969c = mediaFormat.getInteger("aac-profile");
        return mediaFormat;
    }

    @Override // kotlin.jvm.internal.k
    public final String E() {
        return "audio/mp4a-latm";
    }

    @Override // kotlin.jvm.internal.k
    public final boolean F() {
        return false;
    }

    @Override // kotlin.jvm.internal.k
    public final void k(MediaFormat format, int i10) {
        Intrinsics.d(format, "format");
        super.k(format, i10);
        this.f53968b = i10;
    }

    @Override // kotlin.jvm.internal.k
    public final void l(MediaFormat format, int i10) {
        Intrinsics.d(format, "format");
        super.l(format, i10);
        this.f53967a = i10;
    }
}
