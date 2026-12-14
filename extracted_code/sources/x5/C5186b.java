package x5;

import Na.C0625v;
import java.util.Map;

/* renamed from: x5.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5186b {

    /* renamed from: a, reason: collision with root package name */
    public final String f57394a;

    /* renamed from: b, reason: collision with root package name */
    public final String f57395b;

    /* renamed from: c, reason: collision with root package name */
    public final String f57396c;

    /* renamed from: d, reason: collision with root package name */
    public final C0625v f57397d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f57398e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f57399f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f57400g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f57401h;

    public C5186b(String str, String str2, String str3, C0625v c0625v, boolean z5, boolean z6, boolean z10, Integer num) {
        this.f57394a = str;
        this.f57395b = str2;
        this.f57396c = str3;
        this.f57397d = c0625v;
        this.f57398e = z5;
        this.f57399f = z6;
        this.f57400g = z10;
        this.f57401h = num;
    }

    public static C5186b i(Map map) {
        if (map == null) {
            return null;
        }
        Map map2 = (Map) map.get("notificationIcon");
        C0625v c0625v = map2 == null ? null : new C0625v((String) map2.get("name"), (String) map2.get("defType"));
        String str = (String) map.get("notificationTitle");
        String str2 = (String) map.get("notificationChannelName");
        String str3 = (String) map.get("notificationText");
        Boolean bool = (Boolean) map.get("enableWifiLock");
        Boolean bool2 = (Boolean) map.get("enableWakeLock");
        Boolean bool3 = (Boolean) map.get("setOngoing");
        Object obj = map.get("color");
        return new C5186b(str, str3, str2, c0625v, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), obj != null ? Integer.valueOf(((Number) obj).intValue()) : null);
    }

    public final Integer a() {
        return this.f57401h;
    }

    public final String b() {
        return this.f57396c;
    }

    public final C0625v c() {
        return this.f57397d;
    }

    public final String d() {
        return this.f57395b;
    }

    public final String e() {
        return this.f57394a;
    }

    public final boolean f() {
        return this.f57399f;
    }

    public final boolean g() {
        return this.f57398e;
    }

    public final boolean h() {
        return this.f57400g;
    }
}
