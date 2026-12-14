package ji;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: ji.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3955e {

    /* renamed from: a, reason: collision with root package name */
    public final String f50090a;

    /* renamed from: b, reason: collision with root package name */
    public final String f50091b;

    /* renamed from: c, reason: collision with root package name */
    public final String f50092c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f50093d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f50094e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f50095f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f50096g;

    /* renamed from: h, reason: collision with root package name */
    public final String f50097h;

    public C3955e(String str, String str2, String str3, boolean z5, Long l10, Long l11, Long l12, String str4) {
        this.f50090a = str;
        this.f50091b = str2;
        this.f50092c = str3;
        this.f50093d = z5;
        this.f50094e = l10;
        this.f50095f = l11;
        this.f50096g = l12;
        this.f50097h = str4;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f50090a, this.f50091b, this.f50092c, Boolean.valueOf(this.f50093d), this.f50094e, this.f50095f, this.f50096g, this.f50097h);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3955e)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return kotlin.jvm.internal.j.w(a(), ((C3955e) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("AudioTrackMessage(id=", this.f50090a, ", label=", this.f50091b, ", language=");
        p10.append(this.f50092c);
        p10.append(", isSelected=");
        p10.append(this.f50093d);
        p10.append(", bitrate=");
        p10.append(this.f50094e);
        p10.append(", sampleRate=");
        p10.append(this.f50095f);
        p10.append(", channelCount=");
        p10.append(this.f50096g);
        p10.append(", codec=");
        p10.append(this.f50097h);
        p10.append(")");
        return p10.toString();
    }
}
