package Kf;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final j f9185a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f9186b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f9187c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9188d;

    /* renamed from: e, reason: collision with root package name */
    public final String f9189e;

    /* renamed from: f, reason: collision with root package name */
    public final String f9190f;

    /* renamed from: g, reason: collision with root package name */
    public final e f9191g;

    public d(j jVar, String str, List list, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        this.f9186b = arrayList;
        this.f9187c = new HashMap();
        this.f9185a = jVar;
        this.f9188d = str;
        this.f9191g = e.NATIVE;
        arrayList.addAll(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            this.f9187c.put(UUID.randomUUID().toString(), kVar);
        }
        this.f9190f = str2;
        this.f9189e = str3;
    }

    public static d a(j jVar, String str, List list, String str2, String str3) {
        if (str3 == null || str3.length() <= 256) {
            return new d(jVar, str, list, str2, str3);
        }
        throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
    }
}
