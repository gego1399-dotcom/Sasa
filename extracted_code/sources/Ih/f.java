package Ih;

import Bd.o;
import I2.C0491i;
import android.content.Context;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.r;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f8117a = new ArrayList();

    public f(Context context, String[] strArr) {
        Mh.d dVar = (Mh.d) o.M().f1973b;
        if (dVar.f10314a) {
            return;
        }
        dVar.e(context.getApplicationContext());
        dVar.a(context.getApplicationContext(), strArr);
    }

    public final c a(C0491i c0491i) {
        c cVar;
        Context context = (Context) c0491i.f7246c;
        Jh.a aVar = (Jh.a) c0491i.f7247d;
        String str = (String) c0491i.f7248e;
        ArrayList arrayList = (ArrayList) c0491i.f7249f;
        r rVar = new r();
        boolean z5 = c0491i.f7244a;
        boolean z6 = c0491i.f7245b;
        if (aVar == null) {
            Mh.d dVar = (Mh.d) o.M().f1973b;
            if (!dVar.f10314a) {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
            aVar = new Jh.a((String) dVar.f10317d.f9293c, "main");
        }
        ArrayList arrayList2 = this.f8117a;
        if (arrayList2.size() == 0) {
            cVar = new c(context, null, rVar, z5, z6);
            if (str != null) {
                ((MethodChannel) cVar.f8096i.f2418a).a("setInitialRoute", str, null);
            }
            cVar.f8090c.d(aVar, arrayList);
        } else {
            c cVar2 = (c) arrayList2.get(0);
            if (!cVar2.f8088a.isAttached()) {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
            cVar = new c(context, cVar2.f8088a.spawn(aVar.f8496c, aVar.f8495b, str, arrayList, c.f8086x), rVar, z5, z6);
        }
        arrayList2.add(cVar);
        cVar.u.add(new e(this, cVar));
        return cVar;
    }
}
