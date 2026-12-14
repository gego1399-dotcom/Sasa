package ji;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: ji.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3957g {

    /* renamed from: a, reason: collision with root package name */
    public final long f50102a;

    /* renamed from: b, reason: collision with root package name */
    public final long f50103b;

    /* renamed from: c, reason: collision with root package name */
    public final String f50104c;

    /* renamed from: d, reason: collision with root package name */
    public final String f50105d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f50106e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f50107f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f50108g;

    /* renamed from: h, reason: collision with root package name */
    public final Long f50109h;

    /* renamed from: i, reason: collision with root package name */
    public final String f50110i;

    public C3957g(long j10, long j11, String str, String str2, boolean z5, Long l10, Long l11, Long l12, String str3) {
        this.f50102a = j10;
        this.f50103b = j11;
        this.f50104c = str;
        this.f50105d = str2;
        this.f50106e = z5;
        this.f50107f = l10;
        this.f50108g = l11;
        this.f50109h = l12;
        this.f50110i = str3;
    }

    public final List a() {
        return CollectionsKt.listOf(Long.valueOf(this.f50102a), Long.valueOf(this.f50103b), this.f50104c, this.f50105d, Boolean.valueOf(this.f50106e), this.f50107f, this.f50108g, this.f50109h, this.f50110i);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3957g)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kotlin.jvm.internal.j.w(a(), ((C3957g) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        StringBuilder n = j0.f.n("ExoPlayerAudioTrackData(groupIndex=", this.f50102a, ", trackIndex=");
        n.append(this.f50103b);
        n.append(", label=");
        n.append(this.f50104c);
        n.append(", language=");
        n.append(this.f50105d);
        n.append(", isSelected=");
        n.append(this.f50106e);
        n.append(", bitrate=");
        n.append(this.f50107f);
        n.append(", sampleRate=");
        n.append(this.f50108g);
        n.append(", channelCount=");
        n.append(this.f50109h);
        n.append(", codec=");
        n.append(this.f50110i);
        n.append(")");
        return n.toString();
    }
}
