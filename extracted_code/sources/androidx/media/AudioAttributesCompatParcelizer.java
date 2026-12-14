package androidx.media;

import A4.a;
import A4.c;

/* loaded from: classes3.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        c cVar = audioAttributesCompat.f21762a;
        if (aVar.e(1)) {
            cVar = aVar.h();
        }
        audioAttributesCompat.f21762a = (AudioAttributesImpl) cVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, a aVar) {
        aVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f21762a;
        aVar.i(1);
        aVar.k(audioAttributesImpl);
    }
}
