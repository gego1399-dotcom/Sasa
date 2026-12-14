package Jm;

import Sh.i;
import Sh.j;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.y;

/* loaded from: classes.dex */
public final class f implements i {

    /* renamed from: a, reason: collision with root package name */
    public final j f8640a;

    /* renamed from: b, reason: collision with root package name */
    public Sh.h f8641b;

    public f(j jVar) {
        this.f8640a = jVar;
        jVar.a(this);
    }

    public final void a(String str, HashMap hashMap) {
        Sh.h hVar = this.f8641b;
        if (hVar != null) {
            hVar.success(y.u(hashMap, new Pair("event", str)));
        }
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        this.f8641b = null;
    }

    @Override // Sh.i
    public final void onListen(Object obj, Sh.g gVar) {
        this.f8641b = (Sh.h) gVar;
    }
}
