package Gl;

import A0.ViewOnAttachStateChangeListenerC0062f;
import Ak.AbstractC0106c;
import Qk.AbstractC0744z;
import Rd.A0;
import T0.AbstractC0891a;
import T0.W0;
import Uj.C0966x;
import Uj.r0;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import e0.B0;
import e0.C3149y0;
import e0.J1;
import e0.t1;
import e0.u1;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Type;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import mk.C4327a;
import nk.AbstractC4436A;

/* renamed from: Gl.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0409f extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5909c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5911e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5912f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0409f(Object obj, Object obj2, Object obj3, int i10) {
        super(0);
        this.f5909c = i10;
        this.f5910d = obj;
        this.f5911e = obj2;
        this.f5912f = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int collectionSizeOrDefault;
        J1 G5;
        switch (this.f5909c) {
            case 0:
                List list = (List) this.f5911e;
                A0 a02 = ((C0410g) this.f5910d).f5915b;
                if (a02 != null) {
                    list = a02.m((String) this.f5912f, list);
                }
                List<Certificate> list2 = list;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                for (Certificate certificate : list2) {
                    Intrinsics.b(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            case 1:
                return ((AbstractC0106c) ((Ak.z) this.f5910d)).b((ByteArrayInputStream) this.f5911e, ((Mk.i) ((Ok.p) this.f5912f).f11535b.f1728b).f10385p);
            case 2:
                AbstractC0891a abstractC0891a = (AbstractC0891a) this.f5910d;
                abstractC0891a.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC0062f) this.f5911e);
                W0 listener = (W0) this.f5912f;
                Intrinsics.d(listener, "listener");
                jc.g.B(abstractC0891a).f18151a.remove(listener);
                return Unit.INSTANCE;
            case 3:
                C0966x c0966x = (C0966x) this.f5911e;
                Uj.A a2 = (Uj.A) this.f5912f;
                InterfaceC1188g j10 = ((AbstractC0744z) this.f5910d).x().j();
                if (!(j10 instanceof InterfaceC1186e)) {
                    throw new r0("Supertype not a class: " + j10);
                }
                Class l10 = Uj.A0.l((InterfaceC1186e) j10);
                if (l10 == null) {
                    throw new r0("Unsupported superclass of " + c0966x + ": " + j10);
                }
                Class cls = a2.f16241b;
                if (Intrinsics.areEqual(cls.getSuperclass(), l10)) {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    Intrinsics.c(genericSuperclass, "{\n                      …ass\n                    }");
                    return genericSuperclass;
                }
                Class<?>[] interfaces = cls.getInterfaces();
                Intrinsics.c(interfaces, "jClass.interfaces");
                int P5 = ArraysKt.P(interfaces, l10);
                if (P5 >= 0) {
                    Type type = cls.getGenericInterfaces()[P5];
                    Intrinsics.c(type, "{\n                      …ex]\n                    }");
                    return type;
                }
                throw new r0("No superclass of " + c0966x + " in Java reflection for " + j10);
            case 4:
                kotlin.jvm.internal.t tVar = (kotlin.jvm.internal.t) this.f5912f;
                kotlin.jvm.internal.t tVar2 = (kotlin.jvm.internal.t) this.f5911e;
                Km.f fVar = (Km.f) this.f5910d;
                Float valueOf = (fVar == null || (G5 = fVar.G()) == null) ? null : Float.valueOf(G5.c());
                float f6 = tVar2.f50899a - tVar.f50899a;
                if (valueOf == null || valueOf.floatValue() != f6) {
                    J1 G10 = fVar != null ? fVar.G() : null;
                    if (G10 != null) {
                        G10.f43257a.g(tVar2.f50899a - tVar.f50899a);
                    }
                }
                return Unit.INSTANCE;
            case 5:
                t1 t1Var = (t1) this.f5910d;
                if (((Boolean) t1Var.f43756b.f44361d.invoke(u1.f43764a)).booleanValue()) {
                    dl.J.x((dl.G) this.f5911e, null, null, new C3149y0(t1Var, null, 3), 3).l(new B0(t1Var, (Function0) this.f5912f, 0));
                }
                return Unit.INSTANCE;
            case 6:
                if (((Boolean) ((t1) this.f5910d).f43756b.f44361d.invoke(u1.f43765b)).booleanValue()) {
                    dl.J.x((dl.G) this.f5911e, null, null, new C3149y0((t1) this.f5912f, null, 4), 3);
                }
                return Boolean.TRUE;
            case 7:
                Integer num = (Integer) this.f5911e;
                ReplayCache replayCache = ((io.sentry.android.replay.capture.d) this.f5912f).f48775i;
                if (replayCache != null) {
                    replayCache.d("segment.id", String.valueOf(num));
                }
                return Unit.INSTANCE;
            case 8:
                SentryReplayEvent.ReplayType replayType = (SentryReplayEvent.ReplayType) this.f5911e;
                ReplayCache replayCache2 = ((io.sentry.android.replay.capture.d) this.f5912f).f48775i;
                if (replayCache2 != null) {
                    replayCache2.d("replay.type", String.valueOf(replayType));
                }
                return Unit.INSTANCE;
            case 9:
                Boolean bool = (Boolean) this.f5911e;
                ReplayCache replayCache3 = ((io.sentry.android.replay.capture.d) this.f5912f).f48775i;
                if (replayCache3 != null) {
                    replayCache3.d("replay.flushed", String.valueOf(bool));
                }
                return Unit.INSTANCE;
            default:
                AbstractC4436A abstractC4436A = (AbstractC4436A) this.f5910d;
                Pk.o oVar = ((C4327a) abstractC4436A.f53191b.f9360b).f52081a;
                nk.x xVar = new nk.x(abstractC4436A, (gk.x) this.f5911e, (lk.f) this.f5912f);
                Pk.l lVar = (Pk.l) oVar;
                lVar.getClass();
                return new Pk.h(lVar, xVar);
        }
    }
}
