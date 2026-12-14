package com.google.firebase;

import Dd.g;
import Gd.c;
import Gd.d;
import Id.a;
import Id.b;
import Id.j;
import Id.t;
import com.google.firebase.components.ComponentRegistrar;
import dl.AbstractC3026C;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "LId/b;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        a a2 = b.a(new t(Gd.a.class, AbstractC3026C.class));
        a2.a(new j(new t(Gd.a.class, Executor.class), 1, 0));
        a2.f7875g = g.f3541b;
        b b7 = a2.b();
        a a10 = b.a(new t(c.class, AbstractC3026C.class));
        a10.a(new j(new t(c.class, Executor.class), 1, 0));
        a10.f7875g = g.f3542c;
        b b8 = a10.b();
        a a11 = b.a(new t(Gd.b.class, AbstractC3026C.class));
        a11.a(new j(new t(Gd.b.class, Executor.class), 1, 0));
        a11.f7875g = g.f3543d;
        b b10 = a11.b();
        a a12 = b.a(new t(d.class, AbstractC3026C.class));
        a12.a(new j(new t(d.class, Executor.class), 1, 0));
        a12.f7875g = g.f3544e;
        return CollectionsKt.listOf(b7, b8, b10, a12.b());
    }
}
