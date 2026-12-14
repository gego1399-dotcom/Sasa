package mi;

import android.webkit.WebResourceError;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mi.k0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4296k0 {

    /* renamed from: a, reason: collision with root package name */
    public final Gl.C f52045a;

    public AbstractC4296k0(Gl.C c2) {
        this.f52045a = c2;
    }

    public final void a(WebResourceError pigeon_instanceArg, C4285f c4285f) {
        Intrinsics.d(pigeon_instanceArg, "pigeon_instanceArg");
        Gl.C c2 = this.f52045a;
        C4279c c4279c = (C4279c) c2.f5825c;
        if (c4279c.d(pigeon_instanceArg)) {
            Result.Companion companion = Result.INSTANCE;
            c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
            return;
        }
        String str = "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance";
        new Em.X((Sh.f) c2.f5824b, str, c2.e(), null, 3).p(CollectionsKt.listOf(Long.valueOf(c4279c.b(pigeon_instanceArg)), Long.valueOf(pigeon_instanceArg.getErrorCode()), pigeon_instanceArg.getDescription().toString()), new io.sentry.android.replay.capture.i(22, c4285f));
    }
}
