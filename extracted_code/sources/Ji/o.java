package ji;

import java.util.List;

/* loaded from: classes4.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final List f50125a;

    public o(List list) {
        this.f50125a = list;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f50125a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kotlin.jvm.internal.j.w(kotlin.collections.o.h(this.f50125a), kotlin.collections.o.h(((o) obj).f50125a));
    }

    public final int hashCode() {
        return kotlin.collections.o.h(this.f50125a).hashCode();
    }

    public final String toString() {
        return "NativeAudioTrackData(exoPlayerTracks=" + this.f50125a + ")";
    }
}
