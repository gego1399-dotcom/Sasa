package Mf;

import Ih.g;
import h1.AbstractC3533l;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Map f10265a;

    public a(HashMap hashMap) {
        this.f10265a = AbstractC3533l.n(hashMap);
    }

    public a(g gVar) {
        this.f10265a = Collections.unmodifiableMap(new HashMap(gVar.f8121b));
    }
}
