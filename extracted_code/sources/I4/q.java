package i4;

import android.app.Activity;
import android.content.Context;
import io.sentry.android.replay.Recorder;
import io.sentry.flutter.SafeReplayRecorderCallbacks;
import io.sentry.flutter.SentryFlutterPlugin;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import m4.C4209a;
import nc.J0;
import s4.C4778f;
import s4.C4779g;

/* loaded from: classes.dex */
public final /* synthetic */ class q implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46911a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f46912b;

    public /* synthetic */ q(int i10, Object obj) {
        this.f46911a = i10;
        this.f46912b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Recorder recorder;
        C4778f c4778f;
        switch (this.f46911a) {
            case 0:
                s sVar = (s) this.f46912b;
                return sVar.f46915a.d(sVar.f46916b);
            case 1:
                recorder = SentryFlutterPlugin.Companion.setupReplay$lambda$6((SafeReplayRecorderCallbacks) this.f46912b);
                return recorder;
            case 2:
                m4.f fVar = (m4.f) this.f46912b;
                fVar.getLifecycle().a(new C4209a(fVar, 0));
                return Unit.INSTANCE;
            case 3:
                C4779g c4779g = (C4779g) this.f46912b;
                String str = c4779g.f54767b;
                if (str == null || !c4779g.f54769d) {
                    c4778f = new C4778f(c4779g.f54766a, c4779g.f54767b, new J0(6), c4779g.f54768c, c4779g.f54770e);
                } else {
                    Context context = c4779g.f54766a;
                    Intrinsics.d(context, "context");
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    Intrinsics.c(noBackupFilesDir, "getNoBackupFilesDir(...)");
                    c4778f = new C4778f(c4779g.f54766a, new File(noBackupFilesDir, str).getAbsolutePath(), new J0(6), c4779g.f54768c, c4779g.f54770e);
                }
                c4778f.setWriteAheadLoggingEnabled(c4779g.f54772g);
                return c4778f;
            default:
                Gl.C c2 = (Gl.C) this.f46912b;
                Context context2 = (Activity) c2.f5825c;
                if (context2 != null) {
                    Intrinsics.checkNotNull(context2);
                } else {
                    context2 = (Context) c2.f5824b;
                }
                return j0.f.h(context2.getPackageName(), ".flutter.share_provider");
        }
    }
}
