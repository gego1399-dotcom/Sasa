package androidx.media;

import android.media.AudioAttributes;

/* loaded from: classes3.dex */
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributes f21763a;

    /* renamed from: b, reason: collision with root package name */
    public int f21764b = -1;

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f21763a.equals(((AudioAttributesImplApi21) obj).f21763a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21763a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f21763a;
    }
}
