package Nf;

import Dc.f;
import G6.g;
import Kf.l;
import Of.c;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f10827a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f10828b;

    public a(f fVar, float f6) {
        this.f10828b = fVar;
        this.f10827a = f6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = ((b) this.f10828b.f3502b).f10833e;
        float f6 = this.f10827a;
        gVar.f5569a = f6;
        if (((c) gVar.f5572d) == null) {
            gVar.f5572d = c.f11405c;
        }
        Iterator it = Collections.unmodifiableCollection(((c) gVar.f5572d).f11407b).iterator();
        while (it.hasNext()) {
            Vf.a aVar = ((l) it.next()).f9224e;
            Ol.l.h(aVar.f17040d, "setDeviceVolume", Float.valueOf(f6), aVar.f17037a);
        }
    }
}
