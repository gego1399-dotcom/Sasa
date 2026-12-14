package Lm;

import A.AbstractC0032a;
import Km.k;
import android.media.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d implements c {

    /* renamed from: a, reason: collision with root package name */
    public final String f9914a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9915b;

    public d(String str, boolean z5) {
        this.f9914a = str;
        this.f9915b = z5;
    }

    @Override // Lm.c
    public final void a(MediaPlayer mediaPlayer) {
        Intrinsics.d(mediaPlayer, "mediaPlayer");
        mediaPlayer.setDataSource(this.f9914a);
    }

    @Override // Lm.c
    public final void b(k kVar) {
        kVar.release();
        kVar.b(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f9914a, dVar.f9914a) && this.f9915b == dVar.f9915b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f9915b) + (this.f9914a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UrlSource(url=");
        sb2.append(this.f9914a);
        sb2.append(", isLocal=");
        return AbstractC0032a.h(sb2, this.f9915b, ')');
    }
}
