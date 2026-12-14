package ci;

import a.AbstractC1046a;
import a4.C1123a;
import android.content.res.AssetManager;
import com.google.android.gms.maps.model.MarkerOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f23799a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f23800b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f23801c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final C1658z f23802d;

    /* renamed from: e, reason: collision with root package name */
    public Ze.a f23803e;

    /* renamed from: f, reason: collision with root package name */
    public final C1624g f23804f;

    /* renamed from: g, reason: collision with root package name */
    public final AssetManager f23805g;

    /* renamed from: h, reason: collision with root package name */
    public final float f23806h;

    /* renamed from: i, reason: collision with root package name */
    public final C1123a f23807i;

    /* renamed from: j, reason: collision with root package name */
    public final A0 f23808j;

    public J(C1658z c1658z, C1624g c1624g, AssetManager assetManager, float f6, C1123a c1123a, A0 a02) {
        this.f23802d = c1658z;
        this.f23804f = c1624g;
        this.f23805g = assetManager;
        this.f23806h = f6;
        this.f23807i = c1123a;
        this.f23808j = a02;
    }

    public final void a(List list) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            x0 x0Var = (x0) it.next();
            String str = x0Var.f24078l;
            String str2 = x0Var.m;
            C1611G c1611g = new C1611G(str, str2, this.f23808j);
            AbstractC1626h.j(x0Var, c1611g, this.f23805g, this.f23806h, this.f23807i);
            this.f23799a.put(str, c1611g);
            if (str2 == null) {
                arrayList.add(c1611g);
            } else {
                ((List) hashMap.computeIfAbsent(str2, new Ag.a(16))).add(c1611g);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1611G c1611g2 = (C1611G) it2.next();
            String str3 = c1611g2.f23782d;
            MarkerOptions markerOptions = c1611g2.f23779a;
            Ze.a aVar = this.f23803e;
            lc.f d7 = aVar.f19315g.f19317b.d(markerOptions);
            aVar.f19309a.add(d7);
            aVar.f19310b.f19316a.put(d7, aVar);
            this.f23800b.put(str3, new H(d7, c1611g2.f23783e));
            this.f23801c.put(d7.a(), str3);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            this.f23804f.b((String) entry.getKey(), (List) entry.getValue());
        }
    }

    public final boolean b(String markerIdArg) {
        r rVar = new r(2);
        C1658z c1658z = this.f23802d;
        c1658z.getClass();
        Intrinsics.d(markerIdArg, "markerIdArg");
        String str = c1658z.f24096b;
        String p10 = Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerTap", str.length() > 0 ? ".".concat(str) : "");
        Sh.f fVar = c1658z.f24095a;
        Lazy lazy = C1658z.f24094c;
        new Em.X(fVar, p10, AbstractC1046a.D(), null, 3).p(kotlin.collections.o.h(markerIdArg), new bh.l(rVar, p10, 8));
        H h6 = (H) this.f23800b.get(markerIdArg);
        if (h6 != null) {
            return h6.f23791c;
        }
        return false;
    }
}
