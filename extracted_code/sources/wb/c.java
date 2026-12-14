package wb;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.huawei.hms.framework.common.ContainerUtils;
import dc.AbstractC2903d;
import dc.C2884C;
import dc.C2907f;
import dc.C2942x;
import dc.C2944y;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* loaded from: classes3.dex */
public final class c extends AbstractC2903d {

    /* renamed from: c, reason: collision with root package name */
    public boolean f56986c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f56987d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f56988e;

    /* renamed from: f, reason: collision with root package name */
    public final C2942x f56989f;

    /* renamed from: g, reason: collision with root package name */
    public final C2944y f56990g;

    public c(C2907f c2907f) {
        super(c2907f);
        HashMap hashMap = new HashMap();
        this.f56987d = hashMap;
        this.f56988e = new HashMap();
        hashMap.put("&tid", "_GTM_DEFAULT_TRACKER_");
        hashMap.put("useSecure", "1");
        hashMap.put("&a", Integer.toString(new Random().nextInt(Integer.MAX_VALUE) + 1));
        this.f56989f = new C2942x((Clock) ((C2907f) this.f1059a).f42078c);
        this.f56990g = new C2944y(c2907f, 2);
    }

    public static String f3(Map.Entry entry) {
        String str = (String) entry.getKey();
        if (!str.startsWith(ContainerUtils.FIELD_DELIMITER) || str.length() < 2) {
            return null;
        }
        return ((String) entry.getKey()).substring(1);
    }

    public static void g3(Map map, HashMap hashMap) {
        Preconditions.checkNotNull(hashMap);
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String f32 = f3(entry);
            if (f32 != null) {
                hashMap.put(f32, (String) entry.getValue());
            }
        }
    }

    @Override // dc.AbstractC2903d
    public final void c3() {
        this.f56990g.b3();
        C2907f c2907f = (C2907f) this.f1059a;
        C2884C c2884c = (C2884C) c2907f.f42084i;
        C2907f.a(c2884c);
        c2884c.d3();
        String str = c2884c.f41896d;
        HashMap hashMap = this.f56987d;
        if (str != null) {
            Preconditions.checkNotNull("&an", "Key should be non-null");
            if (!TextUtils.isEmpty("&an")) {
                hashMap.put("&an", str);
            }
        }
        C2884C c2884c2 = (C2884C) c2907f.f42084i;
        C2907f.a(c2884c2);
        c2884c2.d3();
        String str2 = c2884c2.f41895c;
        if (str2 != null) {
            Preconditions.checkNotNull("&av", "Key should be non-null");
            if (TextUtils.isEmpty("&av")) {
                return;
            }
            hashMap.put("&av", str2);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:70:0x012f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final void e3(java.util.Map r12) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wb.c.e3(java.util.Map):void");
    }
}
