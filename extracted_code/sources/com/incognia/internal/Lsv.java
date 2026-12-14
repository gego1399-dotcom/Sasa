package com.incognia.internal;

import A2.a;
import K2.RunnableC0556v;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import dg.C2983n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* loaded from: classes.dex */
public abstract class Lsv {

    /* renamed from: W, reason: collision with root package name */
    public static final W6 f35873W;

    /* renamed from: b, reason: collision with root package name */
    public static final sG0 f35874b;

    /* renamed from: f9, reason: collision with root package name */
    public static final Pwm f35875f9;
    public static final AtomicReference sVU;

    static {
        sG0 sg0;
        W6 w6;
        Context context;
        try {
            sg0 = new sG0();
            f35874b = sg0;
            w6 = new W6();
            f35873W = w6;
            context = OQ.f36095b;
        } catch (Throwable unused) {
        }
        if (context == null) {
            throw new NullPointerException("Using SDK context before initialization");
        }
        f35875f9 = new Pwm(new C7a(context, w6, yL2.f38683W, o.h(yL2.f38684b), sg0));
        sVU = new AtomicReference();
    }

    public static final void W(Throwable th2, boolean z5) {
        W6 w6 = f35873W;
        (w6 != null ? w6 : null).getClass();
        long currentTimeMillis = System.currentTimeMillis();
        if (w6 == null) {
            w6 = null;
        }
        w6.getClass();
        String id2 = TimeZone.getDefault().getID();
        String message = th2.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        String str = message;
        String X10 = k.X(th2);
        hc hcVar = hc.f37343b;
        PIe pIe = new PIe(currentTimeMillis, id2, str, X10, z5, false, null, null, null, null, null, null, null, null, null, null, (String) wGk.lK.getValue(), 655232);
        Pwm pwm = f35875f9;
        Pwm pwm2 = pwm != null ? pwm : null;
        XnD xnD = new XnD(currentTimeMillis, pIe);
        pwm2.getClass();
        s sVar = new s();
        pwm2.f37752b.b(new VZP(sVar, pwm2));
        if (sVar.f50898a) {
            s sVar2 = new s();
            pwm2.f37752b.b(new VZP(sVar2, pwm2));
            if (sVar2.f50898a) {
                pwm2.f37752b.W(new bFl(pwm2));
                pwm2.f37752b.b(nc.f37749b);
            }
        }
        pwm2.f36248f9.b(new kV(xnD, pwm2));
    }

    public static final void b(Thread thread, Throwable th2) {
    }

    public static Handler f9() {
        AtomicReference atomicReference = sVU;
        HandlerThread handlerThread = (HandlerThread) atomicReference.get();
        if (handlerThread == null) {
            HandlerThread b7 = TVm.b(new C2983n(0));
            while (!atomicReference.compareAndSet(null, b7) && atomicReference.get() == null) {
            }
            handlerThread = (HandlerThread) atomicReference.get();
        }
        return new Handler(handlerThread.getLooper());
    }

    public static void b(Throwable th2, boolean z5) {
        f9().post(new RunnableC0556v(z5, 2, th2));
    }

    public static void b(PIe pIe) {
        f9().post(new Ye.p(10, pIe));
    }

    public static void b(ArrayList arrayList) {
        f9().post(new Ye.p(11, arrayList));
    }

    public static void b(YWS yws) {
        f9().post(new a(12, yws));
    }

    public static void b() {
        f9().post(new Fa.b(9));
    }

    public static final void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PIe pIe = (PIe) it.next();
            Pwm pwm = f35875f9;
            if (pwm == null) {
                pwm = null;
            }
            XnD xnD = new XnD(pIe.f36205b, pIe);
            pwm.getClass();
            s sVar = new s();
            pwm.f37752b.b(new VZP(sVar, pwm));
            if (sVar.f50898a) {
                s sVar2 = new s();
                pwm.f37752b.b(new VZP(sVar2, pwm));
                if (sVar2.f50898a) {
                    pwm.f37752b.W(new bFl(pwm));
                    pwm.f37752b.b(nc.f37749b);
                }
            }
            pwm.f36248f9.b(new kV(xnD, pwm));
        }
    }

    public static final void W() {
        Pwm pwm = f35875f9;
        if (pwm == null) {
            pwm = null;
        }
        pwm.f37752b.b(new Lz(pwm));
    }

    public static final void W(YWS yws) {
        int collectionSizeOrDefault;
        try {
            Pwm pwm = f35875f9;
            if (pwm == null) {
                pwm = null;
            }
            pwm.getClass();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            pwm.f36248f9.W(new z2e(pwm, objectRef));
            List list = (List) objectRef.f50892a;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((XnD) it.next()).sVU);
            }
            yws.b(arrayList);
        } catch (Throwable unused) {
            Pwm pwm2 = f35875f9;
            Pwm pwm3 = pwm2 != null ? pwm2 : null;
            pwm3.f37752b.b(new Lz(pwm3));
            yws.b(CollectionsKt.emptyList());
        }
    }

    public static final void W(PIe pIe) {
        Pwm pwm = f35875f9;
        if (pwm == null) {
            pwm = null;
        }
        XnD xnD = new XnD(pIe.f36205b, pIe);
        pwm.getClass();
        s sVar = new s();
        pwm.f37752b.b(new VZP(sVar, pwm));
        if (sVar.f50898a) {
            s sVar2 = new s();
            pwm.f37752b.b(new VZP(sVar2, pwm));
            if (sVar2.f50898a) {
                pwm.f37752b.W(new bFl(pwm));
                pwm.f37752b.b(nc.f37749b);
            }
        }
        pwm.f36248f9.b(new kV(xnD, pwm));
    }
}
