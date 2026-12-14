package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.adjust.sdk.E;
import io.sentry.util.g;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import v4.InterfaceC5020b;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC5020b {
    @Override // v4.InterfaceC5020b
    public final Object create(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback(this) { // from class: f4.e
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                (Build.VERSION.SDK_INT >= 28 ? AbstractC3276f.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new E(applicationContext, 1), new Random().nextInt(Math.max(1000, 1)) + 5000);
            }
        });
        return new g(12);
    }

    @Override // v4.InterfaceC5020b
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
