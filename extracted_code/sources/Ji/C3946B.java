package ji;

import Rh.J;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ji.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3946B {

    /* renamed from: a, reason: collision with root package name */
    public final J f50074a;

    public /* synthetic */ C3946B(J j10) {
        this.f50074a = j10;
    }

    public static C3946B a(Sh.f messenger, String instanceName) {
        J j10 = new J(21);
        C3946B c3946b = new C3946B(j10);
        Intrinsics.d(messenger, "messenger");
        Intrinsics.d(instanceName, "instanceName");
        new Sh.j(messenger, instanceName.length() > 0 ? "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents.".concat(instanceName) : "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents", m.f50122a).a(new n(0, c3946b));
        return new C3946B(j10);
    }
}
