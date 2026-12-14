package androidx.media;

import A4.a;
import A4.b;
import android.media.AudioAttributes;

/* loaded from: classes3.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(a aVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f21763a = (AudioAttributes) aVar.g(audioAttributesImplApi21.f21763a, 1);
        audioAttributesImplApi21.f21764b = aVar.f(audioAttributesImplApi21.f21764b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, a aVar) {
        aVar.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi21.f21763a;
        aVar.i(1);
        ((b) aVar).f634e.writeParcelable(audioAttributes, 0);
        aVar.j(audioAttributesImplApi21.f21764b, 2);
    }
}
