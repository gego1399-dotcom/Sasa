package um;

import A.B;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class f extends e implements ym.a {
    public ArrayList m;

    @Override // ym.a
    public final ArrayList R1() {
        return this.m;
    }

    @Override // um.a, um.h
    public final String getName() {
        return B.q(new StringBuilder("enc("), this.f56476a, ")");
    }

    public final String toString() {
        return B.q(new StringBuilder("PiffMp4TrackImpl{handler='"), this.f56492k, "'}");
    }
}
