package w0;

import A0.AbstractC0060d;
import A0.C0059c;
import A0.InterfaceC0074s;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import kotlin.jvm.functions.Function1;
import q1.C4634f;
import q1.InterfaceC4633e;
import q1.t;

/* loaded from: classes3.dex */
public final class b extends View.DragShadowBuilder {

    /* renamed from: a, reason: collision with root package name */
    public final C4634f f56907a;

    /* renamed from: b, reason: collision with root package name */
    public final long f56908b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f56909c;

    public b(C4634f c4634f, long j10, Function1 function1) {
        this.f56907a = c4634f;
        this.f56908b = j10;
        this.f56909c = function1;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        C0.b bVar = new C0.b();
        t tVar = t.f54259a;
        Canvas canvas2 = AbstractC0060d.f289a;
        C0059c c0059c = new C0059c();
        c0059c.f286a = canvas;
        C0.a aVar = bVar.f2200a;
        InterfaceC4633e interfaceC4633e = aVar.f2196a;
        t tVar2 = aVar.f2197b;
        InterfaceC0074s interfaceC0074s = aVar.f2198c;
        long j10 = aVar.f2199d;
        aVar.f2196a = this.f56907a;
        aVar.f2197b = tVar;
        aVar.f2198c = c0059c;
        aVar.f2199d = this.f56908b;
        c0059c.k();
        this.f56909c.invoke(bVar);
        c0059c.i();
        aVar.f2196a = interfaceC4633e;
        aVar.f2197b = tVar2;
        aVar.f2198c = interfaceC0074s;
        aVar.f2199d = j10;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j10 = this.f56908b;
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        C4634f c4634f = this.f56907a;
        point.set(c4634f.F(intBitsToFloat / c4634f.getDensity()), c4634f.F(Float.intBitsToFloat((int) (j10 & 4294967295L)) / c4634f.getDensity()));
        point2.set(point.x / 2, point.y / 2);
    }
}
