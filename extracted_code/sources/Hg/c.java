package Hg;

import android.content.Intent;
import com.shakebugs.shake.internal.C2723b2;
import com.shakebugs.shake.internal.C2767m2;
import com.shakebugs.shake.internal.a7;
import com.shakebugs.shake.internal.b7;
import com.shakebugs.shake.internal.f7;
import com.shakebugs.shake.internal.shake.recording.ScreenRecordingService;
import java.io.File;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6515a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScreenRecordingService f6516b;

    public /* synthetic */ c(ScreenRecordingService screenRecordingService, int i10) {
        this.f6515a = i10;
        this.f6516b = screenRecordingService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f7 f7Var;
        b7 b7Var;
        int i10;
        Intent intent;
        f7 f7Var2;
        b7 b7Var2;
        C2767m2 c2767m2;
        a7 a7Var;
        switch (this.f6515a) {
            case 0:
                ScreenRecordingService screenRecordingService = this.f6516b;
                f7Var = screenRecordingService.f41105f;
                String b7 = f7Var.b();
                b7Var = screenRecordingService.f41106g;
                b7Var.a(b7);
                i10 = screenRecordingService.f41108i;
                intent = screenRecordingService.f41109j;
                screenRecordingService.a(i10, intent);
                break;
            default:
                ScreenRecordingService screenRecordingService2 = this.f6516b;
                f7Var2 = screenRecordingService2.f41105f;
                String b8 = f7Var2.b();
                b7Var2 = screenRecordingService2.f41106g;
                b7Var2.a(b8);
                c2767m2 = screenRecordingService2.f41104e;
                String g8 = c2767m2.g();
                C2723b2.a(new File(b8), new File(g8), false);
                a7Var = screenRecordingService2.f41107h;
                a7Var.a(g8);
                break;
        }
    }
}
