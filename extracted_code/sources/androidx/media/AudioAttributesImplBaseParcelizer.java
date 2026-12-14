package androidx.media;

import A4.a;

/* loaded from: classes3.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f21765a = aVar.f(audioAttributesImplBase.f21765a, 1);
        audioAttributesImplBase.f21766b = aVar.f(audioAttributesImplBase.f21766b, 2);
        audioAttributesImplBase.f21767c = aVar.f(audioAttributesImplBase.f21767c, 3);
        audioAttributesImplBase.f21768d = aVar.f(audioAttributesImplBase.f21768d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.getClass();
        aVar.j(audioAttributesImplBase.f21765a, 1);
        aVar.j(audioAttributesImplBase.f21766b, 2);
        aVar.j(audioAttributesImplBase.f21767c, 3);
        aVar.j(audioAttributesImplBase.f21768d, 4);
    }
}
