package com.deliveryhero.adtechsdk.presentation;

import I2.C0490h;
import I2.C0494l;
import I2.C0497o;
import J2.i;
import P4.y;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LI2/o;", "Lcom/deliveryhero/adtechsdk/presentation/LoadConfig;", "config", "setLoadConfig", "(LI2/o;Lcom/deliveryhero/adtechsdk/presentation/LoadConfig;)LI2/o;", "adtechsdk-video_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdPlayerConfigKt {
    public static final C0497o setLoadConfig(C0497o c0497o, LoadConfig config) {
        Intrinsics.d(c0497o, "<this>");
        Intrinsics.d(config, "config");
        HashMap hashMap = new HashMap();
        hashMap.put(i.f8196d.f8197a, 144179200);
        int minBufferMs = config.getMinBufferMs();
        int maxBufferMs = config.getMaxBufferMs();
        int bufferForPlaybackMs = config.getBufferForPlaybackMs();
        int bufferForPlaybackAfterRebufferMs = config.getBufferForPlaybackAfterRebufferMs();
        C0490h.a(bufferForPlaybackMs, "bufferForPlaybackMs", 0, "0");
        C0490h.a(bufferForPlaybackAfterRebufferMs, "bufferForPlaybackAfterRebufferMs", 0, "0");
        C0490h.a(minBufferMs, "minBufferMs", bufferForPlaybackMs, "bufferForPlaybackMs");
        C0490h.a(minBufferMs, "minBufferMs", bufferForPlaybackAfterRebufferMs, "bufferForPlaybackAfterRebufferMs");
        C0490h.a(maxBufferMs, "maxBufferMs", minBufferMs, "minBufferMs");
        int backBufferDurationMs = config.getBackBufferDurationMs();
        boolean retainBackBufferFromKeyframe = config.getRetainBackBufferFromKeyframe();
        C0490h.a(backBufferDurationMs, "backBufferDurationMs", 0, "0");
        C0490h c0490h = new C0490h(new g3.e(), minBufferMs, minBufferMs, maxBufferMs, maxBufferMs, bufferForPlaybackMs, bufferForPlaybackMs, bufferForPlaybackAfterRebufferMs, bufferForPlaybackAfterRebufferMs, false, backBufferDurationMs, retainBackBufferFromKeyframe, hashMap);
        y.x(!c0497o.f7325z);
        c0497o.f7308f = new C0494l(c0490h);
        return c0497o;
    }
}
