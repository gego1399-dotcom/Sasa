package mi;

import android.webkit.WebChromeClient;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mi.O, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4272O {

    /* renamed from: a, reason: collision with root package name */
    public final Gl.C f51960a;

    public AbstractC4272O(Gl.C c2) {
        this.f51960a = c2;
    }

    public final void a(WebChromeClient.FileChooserParams pigeon_instanceArg, C4285f c4285f) {
        Intrinsics.d(pigeon_instanceArg, "pigeon_instanceArg");
        Gl.C c2 = this.f51960a;
        C4279c c4279c = (C4279c) c2.f5825c;
        if (c4279c.d(pigeon_instanceArg)) {
            Result.Companion companion = Result.INSTANCE;
            c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
            return;
        }
        long b7 = c4279c.b(pigeon_instanceArg);
        boolean isCaptureEnabled = pigeon_instanceArg.isCaptureEnabled();
        List asList = Arrays.asList(pigeon_instanceArg.getAcceptTypes());
        int mode = pigeon_instanceArg.getMode();
        new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance", c2.e(), null, 3).p(CollectionsKt.listOf(Long.valueOf(b7), Boolean.valueOf(isCaptureEnabled), asList, mode != 0 ? mode != 1 ? mode != 3 ? EnumC4312t.f52064f : EnumC4312t.f52063e : EnumC4312t.f52062d : EnumC4312t.f52061c, pigeon_instanceArg.getFilenameHint()), new io.sentry.android.replay.capture.i(11, c4285f));
    }
}
