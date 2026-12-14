package l1;

import A0.AbstractC0073q;
import A0.InterfaceC0074s;
import A0.P;
import android.text.TextPaint;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.C2843n;
import d1.p;
import java.util.ArrayList;
import o1.C4475l;

/* loaded from: classes3.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final k f51214a = new k(false);

    public static final void a(C2843n c2843n, InterfaceC0074s interfaceC0074s, AbstractC0073q abstractC0073q, float f6, P p10, C4475l c4475l, C0.e eVar) {
        ArrayList arrayList = c2843n.f41696h;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            p pVar = (p) arrayList.get(i10);
            pVar.f41699a.g(interfaceC0074s, abstractC0073q, f6, p10, c4475l, eVar);
            interfaceC0074s.h(BitmapDescriptorFactory.HUE_RED, pVar.f41699a.b());
        }
    }

    public static final void b(TextPaint textPaint, float f6) {
        if (Float.isNaN(f6)) {
            return;
        }
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            f6 = 0.0f;
        }
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f6 * 255));
    }
}
