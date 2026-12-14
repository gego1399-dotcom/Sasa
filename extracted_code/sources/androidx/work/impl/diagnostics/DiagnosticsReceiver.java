package androidx.work.impl.diagnostics;

import O4.B;
import O4.C;
import O4.EnumC0646m;
import O4.y;
import P4.p;
import P4.w;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import java.util.List;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f22607a = y.d("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        y.c().getClass();
        try {
            Intrinsics.d(context, "context");
            w a2 = w.a(context);
            List h6 = o.h((C) new B(0, DiagnosticsWorker.class).a());
            if (h6.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new p(a2, null, EnumC0646m.f11136b, h6, 0).Z();
        } catch (IllegalStateException e10) {
            y.c().b(f22607a, "WorkManager is not initialized", e10);
        }
    }
}
