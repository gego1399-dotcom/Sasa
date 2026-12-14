package com.braze.brazeplugin;

import Sh.f;
import Sh.g;
import Sh.i;
import Sh.j;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/braze/brazeplugin/BrazeUIHandler;", "LSh/i;", "LSh/f;", "binaryMessenger", "<init>", "(LSh/f;)V", "", "arguments", "LSh/g;", "events", "", "onListen", "(Ljava/lang/Object;LSh/g;)V", "onCancel", "(Ljava/lang/Object;)V", "", Param.HEIGHT, "", "identifier", "sendResizeEvent", "(DLjava/lang/String;)V", "eventSink", "LSh/g;", "braze_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BrazeUIHandler implements i {
    private g eventSink;

    public BrazeUIHandler(f binaryMessenger) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        new j(binaryMessenger, "braze_banner_view_channel").a(this);
    }

    @Override // Sh.i
    public void onCancel(Object arguments) {
        this.eventSink = null;
    }

    @Override // Sh.i
    public void onListen(Object arguments, g events) {
        Intrinsics.d(events, "events");
        this.eventSink = events;
    }

    public final void sendResizeEvent(double height, String identifier) {
        Intrinsics.d(identifier, "identifier");
        Map q5 = y.q(new Pair(Param.HEIGHT, Double.valueOf(height)), new Pair("containerId", identifier));
        g gVar = this.eventSink;
        if (gVar != null) {
            gVar.success(q5);
        }
    }
}
