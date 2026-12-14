package d1;

import h1.AbstractC3533l;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: b, reason: collision with root package name */
    public static final u f41720b = new u(false);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f41721a;

    public u() {
        this.f41721a = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return this.f41721a == ((u) obj).f41721a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Boolean.hashCode(this.f41721a) * 31);
    }

    public final String toString() {
        return AbstractC3533l.l(new StringBuilder("PlatformParagraphStyle(includeFontPadding="), this.f41721a, ", emojiSupportMatch=EmojiSupportMatch.Default)");
    }

    public u(boolean z5) {
        this.f41721a = z5;
    }
}
