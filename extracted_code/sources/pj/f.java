package pj;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Dl.e f54029a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f54030b;

    /* renamed from: c, reason: collision with root package name */
    public static final d f54031c;

    static {
        Dl.e eVar = new Dl.e();
        eVar.put("open", 0);
        eVar.put("close", 1);
        eVar.put("ping", 2);
        eVar.put("pong", 3);
        eVar.put("message", 4);
        eVar.put("upgrade", 5);
        eVar.put("noop", 6);
        f54029a = eVar;
        f54030b = new HashMap();
        for (Map.Entry entry : eVar.entrySet()) {
            f54030b.put(entry.getValue(), entry.getKey());
        }
        f54031c = new d("parser error", UiComponentContainer.RESULT_ERROR);
    }

    public static d a(String str) {
        int i10;
        try {
            i10 = Character.getNumericValue(str.charAt(0));
        } catch (IndexOutOfBoundsException unused) {
            i10 = -1;
        }
        if (i10 >= 0) {
            HashMap hashMap = f54030b;
            if (i10 < hashMap.size()) {
                if (str.length() <= 1) {
                    return new d(null, (String) hashMap.get(Integer.valueOf(i10)));
                }
                return new d(str.substring(1), (String) hashMap.get(Integer.valueOf(i10)));
            }
        }
        return f54031c;
    }

    public static void b(d dVar, e eVar) {
        Object obj = dVar.f54028b;
        if (obj instanceof byte[]) {
            eVar.c(obj);
            return;
        }
        String valueOf = String.valueOf(f54029a.get(dVar.f54027a));
        Object obj2 = dVar.f54028b;
        eVar.c(valueOf.concat(obj2 != null ? String.valueOf(obj2) : ""));
    }
}
