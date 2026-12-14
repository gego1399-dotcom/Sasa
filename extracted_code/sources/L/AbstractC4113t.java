package l;

import android.os.PowerManager;
import java.util.Locale;

/* renamed from: l.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4113t {
    public static boolean a(PowerManager powerManager) {
        return powerManager.isPowerSaveMode();
    }

    public static String b(Locale locale) {
        return locale.toLanguageTag();
    }
}
