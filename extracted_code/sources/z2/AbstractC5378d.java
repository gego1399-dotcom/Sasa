package z2;

import android.media.AudioAttributes;

/* renamed from: z2.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5378d {
    public static void a(AudioAttributes.Builder builder) {
        builder.setIsContentSpatialized(false);
    }

    public static void b(AudioAttributes.Builder builder) {
        builder.setSpatializationBehavior(0);
    }
}
