package io.flutter.plugin.common;

import Jh.g;
import Sh.o;
import android.util.Log;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class b implements Sh.d {

    /* renamed from: a, reason: collision with root package name */
    public final d f47345a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MethodChannel f47346b;

    public b(MethodChannel methodChannel, d dVar) {
        this.f47346b = methodChannel;
        this.f47345a = dVar;
    }

    @Override // Sh.d
    public final void p(ByteBuffer byteBuffer, g gVar) {
        MethodChannel methodChannel = this.f47346b;
        o oVar = methodChannel.f47341c;
        try {
            this.f47345a.onMethodCall(oVar.a(byteBuffer), new a(this, gVar));
        } catch (RuntimeException e10) {
            Log.e("MethodChannel#" + methodChannel.f47340b, "Failed to handle method call", e10);
            gVar.a(oVar.e(e10.getMessage(), Log.getStackTraceString(e10)));
        }
    }
}
