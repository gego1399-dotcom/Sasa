package Xj;

import Qk.F;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public final class f implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18395a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f18396b;

    public /* synthetic */ f(h hVar, int i10) {
        this.f18395a = i10;
        this.f18396b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = this.f18395a;
        h hVar = this.f18396b;
        switch (i10) {
            case 0:
                return Arrays.asList(hVar.k().Q1(n.f18484j), hVar.k().Q1(n.f18486l), hVar.k().Q1(n.m), hVar.k().Q1(n.f18485k));
            default:
                EnumMap enumMap = new EnumMap(j.class);
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                for (j jVar : j.values()) {
                    String b7 = jVar.f18414a.b();
                    if (b7 == null) {
                        h.a(46);
                        throw null;
                    }
                    F m = hVar.j(b7).m();
                    if (m == null) {
                        h.a(47);
                        throw null;
                    }
                    String b8 = jVar.f18415b.b();
                    if (b8 == null) {
                        h.a(46);
                        throw null;
                    }
                    F m6 = hVar.j(b8).m();
                    if (m6 == null) {
                        h.a(47);
                        throw null;
                    }
                    enumMap.put((EnumMap) jVar, (j) m6);
                    hashMap.put(m, m6);
                    hashMap2.put(m6, m);
                }
                return new g(enumMap, hashMap, hashMap2);
        }
    }
}
