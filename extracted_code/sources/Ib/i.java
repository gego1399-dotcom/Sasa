package Ib;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.fragment.app.I;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* loaded from: classes3.dex */
public abstract class i implements DialogInterface.OnClickListener {
    public static g b(Activity activity, Intent intent, int i10) {
        return new g(intent, activity, i10, 0);
    }

    public static g c(I i10, Intent intent, int i11) {
        return new g(intent, i10, i11, 1);
    }

    public static h d(Intent intent, LifecycleFragment lifecycleFragment) {
        return new h(intent, lifecycleFragment);
    }

    public abstract void a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        try {
            try {
                a();
            } catch (ActivityNotFoundException e10) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e10);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
