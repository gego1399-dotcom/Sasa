package Qg;

import D.C0229b;
import G8.o;
import Gl.A;
import Gl.C;
import Gl.D;
import Gl.F;
import Gl.I;
import Gl.L;
import L.E;
import Uj.o0;
import W7.k;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.lifecycle.C1344s;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.r;
import com.google.android.recaptcha.internal.AbstractC2550t6;
import com.google.android.recaptcha.internal.C2394c2;
import com.google.android.recaptcha.internal.C2403d2;
import com.google.android.recaptcha.internal.C2412e2;
import com.google.android.recaptcha.internal.C2421f2;
import com.google.android.recaptcha.internal.C2440h3;
import com.google.android.recaptcha.internal.C2446i0;
import com.google.android.recaptcha.internal.C2449i3;
import com.google.android.recaptcha.internal.C2465k1;
import com.google.android.recaptcha.internal.C2474l1;
import com.google.android.recaptcha.internal.C2484m2;
import com.google.android.recaptcha.internal.C2495n4;
import com.google.android.recaptcha.internal.C2501o1;
import com.google.android.recaptcha.internal.C2504o4;
import com.google.android.recaptcha.internal.C2565v3;
import com.google.android.recaptcha.internal.C2574w3;
import com.google.android.recaptcha.internal.C2583x3;
import com.google.android.recaptcha.internal.C2584x4;
import com.google.android.recaptcha.internal.C2590y1;
import com.google.android.recaptcha.internal.C2592y3;
import com.google.android.recaptcha.internal.E3;
import com.google.android.recaptcha.internal.Q2;
import com.google.android.recaptcha.internal.S2;
import com.google.android.recaptcha.internal.S3;
import com.google.android.recaptcha.internal.S5;
import com.shakebugs.shake.internal.C2723b2;
import com.shakebugs.shake.internal.domain.models.Attachment;
import com.shakebugs.shake.internal.g8;
import com.shakebugs.shake.internal.k9;
import com.shakebugs.shake.internal.p3;
import com.shakebugs.shake.internal.p8;
import com.shakebugs.shake.internal.u4;
import com.shakebugs.shake.internal.view.BlurImageView;
import com.shakebugs.shake.internal.view.InkView;
import de.C2959j;
import dl.E0;
import dl.G;
import dl.InterfaceC3061p0;
import dl.J;
import dl.J0;
import dl.N;
import f2.C3252b;
import h0.H0;
import h0.InterfaceC3475b0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p4.SharedPreferencesC4562b;
import p9.C4575i;
import p9.InterfaceC4576j;
import q1.w;
import sa.C4796a;

/* loaded from: classes4.dex */
public final class g extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f12929j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f12930k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f12931l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f12929j = i10;
        this.f12930k = obj;
        this.f12931l = obj2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation completion) {
        switch (this.f12929j) {
            case 0:
                return new g((i) this.f12930k, (HashMap) this.f12931l, completion, 0);
            case 1:
                g gVar = new g((Context) this.f12931l, completion, 1);
                gVar.f12930k = obj;
                return gVar;
            case 2:
                return new g((k) this.f12930k, (o) this.f12931l, completion, 2);
            case 3:
                g gVar2 = new g((Y.f) this.f12931l, completion, 3);
                gVar2.f12930k = obj;
                return gVar2;
            case 4:
                g gVar3 = new g((C1344s) this.f12931l, completion, 4);
                gVar3.f12930k = obj;
                return gVar3;
            case 5:
                g gVar4 = new g((Q2) this.f12931l, completion, 5);
                gVar4.f12930k = obj;
                return gVar4;
            case 6:
                return new g((C2501o1) this.f12930k, (S2) this.f12931l, completion, 6);
            case 7:
                return new g((C2590y1) this.f12930k, (S2) this.f12931l, completion, 7);
            case 8:
                g gVar5 = new g((C2449i3) this.f12931l, completion, 8);
                gVar5.f12930k = obj;
                return gVar5;
            case 9:
                g gVar6 = new g((C2574w3) this.f12931l, completion, 9);
                gVar6.f12930k = obj;
                return gVar6;
            case 10:
                return new g((S3) this.f12930k, (String) this.f12931l, completion, 10);
            case 11:
                return new g((com.google.android.gms.auth.api.signin.internal.i) this.f12930k, (C2484m2) this.f12931l, completion, 11);
            case 12:
                return new g((g8) this.f12930k, (String) this.f12931l, completion, 12);
            case 13:
                return new g((Attachment) this.f12930k, (k9) this.f12931l, completion, 13);
            case 14:
                return new g((p8) this.f12930k, (Activity) this.f12931l, completion, 14);
            case 15:
                return new g((u4) this.f12930k, (String) this.f12931l, completion, 15);
            case 16:
                g gVar7 = new g((o0) this.f12931l, completion, 16);
                gVar7.f12930k = obj;
                return gVar7;
            case 17:
                g gVar8 = new g((e4.c) this.f12931l, completion, 17);
                gVar8.f12930k = obj;
                return gVar8;
            case 18:
                g gVar9 = new g((List) this.f12931l, completion, 18);
                gVar9.f12930k = obj;
                return gVar9;
            case 19:
                return new g((lh.j) this.f12930k, (String) this.f12931l, completion, 19);
            case 20:
                Intrinsics.d(completion, "completion");
                return new g((C2959j) this.f12930k, (ArrayList) this.f12931l, completion, 20);
            case 21:
                return new g((Function0) this.f12930k, (InterfaceC3475b0) this.f12931l, completion, 21);
            case 22:
                return new g((S9.f) this.f12930k, (String) this.f12931l, completion, 22);
            default:
                g gVar10 = new g((x9.e) this.f12931l, completion, 23);
                gVar10.f12930k = obj;
                return gVar10;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12929j) {
            case 0:
                return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return new g((k) this.f12930k, (o) this.f12931l, (Continuation) obj2, 2).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((g) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((g) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((g) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((g) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((g) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return ((g) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 11:
                return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 13:
                return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 14:
                return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 15:
                return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 16:
                return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 17:
                ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                throw null;
            case 18:
                return ((g) create((C3252b) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 19:
                return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 20:
                return ((g) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 21:
                return new g((Function0) this.f12930k, (InterfaceC3475b0) this.f12931l, (Continuation) obj2, 21).invokeSuspend(Unit.INSTANCE);
            case 22:
                return new g((S9.f) this.f12930k, (String) this.f12931l, (Continuation) obj2, 22).invokeSuspend(Unit.INSTANCE);
            default:
                g gVar = new g((x9.e) this.f12931l, (Continuation) obj2, 23);
                gVar.f12930k = (G9.e) obj;
                return gVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object m66constructorimpl;
        Function1 function1;
        String str;
        BlurImageView blurImageView;
        p3 p3Var;
        int i10;
        Object obj2;
        Object obj3;
        int i11 = 12;
        boolean z5 = true;
        int i12 = 0;
        boolean z6 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        switch (this.f12929j) {
            case 0:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                Sh.h hVar = ((i) this.f12930k).f12937c;
                if (hVar != null) {
                    hVar.success((HashMap) this.f12931l);
                }
                return Unit.INSTANCE;
            case 1:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                Context context = (Context) this.f12931l;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    m66constructorimpl = Result.m66constructorimpl(Boolean.valueOf(D0.o.d(context)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
                }
                return Result.m72isFailureimpl(m66constructorimpl) ? Boolean.FALSE : m66constructorimpl;
            case 2:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                k kVar = (k) this.f12930k;
                InterfaceC4576j q5 = kVar.f17650C.q();
                if (q5 == null || (q5 instanceof C4575i)) {
                    o oVar = (o) this.f12931l;
                    k9.b l10 = kVar.l();
                    if (l10 != null && (function1 = oVar.f5627b) != null) {
                        function1.invoke(l10);
                    }
                }
                return Unit.INSTANCE;
            case 3:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                G g8 = (G) this.f12930k;
                Y.f fVar = (Y.f) this.f12931l;
                InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) fVar.f18529b.getAndSet(null);
                AtomicReference atomicReference = fVar.f18529b;
                E0 x10 = J.x(g8, null, null, new C0229b(interfaceC3061p0, fVar, z6 ? 1 : 0, 22), 3);
                while (true) {
                    if (!atomicReference.compareAndSet(null, x10)) {
                        if (atomicReference.get() != null) {
                            z5 = false;
                        }
                    }
                }
                return Boolean.valueOf(z5);
            case 4:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                G g9 = (G) this.f12930k;
                C1344s c1344s = (C1344s) this.f12931l;
                r rVar = c1344s.f21747a;
                if (rVar.b().compareTo(EnumC1343q.f21741b) >= 0) {
                    rVar.a(c1344s);
                } else {
                    J.g(g9.getCoroutineContext(), null);
                }
                return Unit.INSTANCE;
            case 5:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C2584x4 c2584x4 = (C2584x4) this.f12930k;
                int i13 = Build.VERSION.SDK_INT;
                C2465k1 w6 = C2474l1.w();
                String str2 = c2584x4.f32809c.f32697c;
                w6.b();
                ((C2474l1) w6.f31925b).x(str2);
                Q2 q22 = (Q2) this.f12931l;
                String packageName = q22.f31926a.getPackageName();
                w6.b();
                ((C2474l1) w6.f31925b).y(packageName);
                Qf.c cVar = q22.f31927b;
                int i14 = cVar.d() + (-2) != 1 ? 4 : 3;
                w6.b();
                ((C2474l1) w6.f31925b).G(i14);
                w6.b();
                ((C2474l1) w6.f31925b).z("18.9.1");
                String valueOf = String.valueOf(i13);
                w6.b();
                ((C2474l1) w6.f31925b).A(valueOf);
                String str3 = c2584x4.f32809c.f32698d;
                w6.b();
                ((C2474l1) w6.f31925b).B(str3);
                boolean z14 = cVar.d() == 3;
                w6.b();
                ((C2474l1) w6.f31925b).C(z14);
                boolean b7 = cVar.b();
                w6.b();
                ((C2474l1) w6.f31925b).D(b7);
                String c2 = cVar.c();
                w6.b();
                ((C2474l1) w6.f31925b).E(c2);
                String l11 = C2446i0.l();
                w6.b();
                ((C2474l1) w6.f31925b).F(l11);
                byte[] d7 = ((C2474l1) w6.e()).d();
                String d8 = S5.f32001d.d(d7.length, d7);
                C2394c2 x11 = C2421f2.x();
                C2403d2 w10 = C2412e2.w();
                w10.g(d8);
                x11.g(kotlin.collections.o.h((C2412e2) w10.e()));
                return AbstractC2550t6.b(q22, (C2421f2) x11.e());
            case 6:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C2501o1 c2501o1 = (C2501o1) this.f12930k;
                if (c2501o1 == null || (str = c2501o1.w()) == null) {
                    str = "";
                }
                S2 s22 = (S2) this.f12931l;
                C2394c2 x12 = C2421f2.x();
                C2403d2 w11 = C2412e2.w();
                w11.g(str);
                x12.g(kotlin.collections.o.h(w11.e()));
                return AbstractC2550t6.b(s22, (C2421f2) x12.e());
            case 7:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                if (((C2590y1) this.f12930k).x().length() != 0) {
                    return Unit.INSTANCE;
                }
                ((S2) this.f12931l).f31991a = false;
                throw new C2592y3(C2583x3.f32727B0, C2583x3.f32796v, (String) (z10 ? 1 : 0), i11);
            case 8:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C2584x4 c2584x42 = (C2584x4) this.f12930k;
                C2449i3 c2449i3 = (C2449i3) this.f12931l;
                if (!c2449i3.f32382e) {
                    new Timer().schedule(new C2440h3(c2449i3, c2584x42), 28800000L, 28800000L);
                    c2449i3.f32382e = true;
                }
                return Unit.INSTANCE;
            case 9:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C2584x4 c2584x43 = (C2584x4) this.f12930k;
                C2574w3 c2574w3 = (C2574w3) this.f12931l;
                synchronized (c2584x43) {
                    try {
                        N n = c2574w3.f32714b;
                        if (n != null) {
                            if (n.S()) {
                            }
                        }
                        c2574w3.f32714b = J.e(c2574w3.f32716d.f31632b, null, new C2565v3(c2584x43, c2574w3, z11 ? 1 : 0, i12), 3);
                    } finally {
                    }
                }
                return Unit.INSTANCE;
            case 10:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                S3 s32 = (S3) this.f12930k;
                if (Intrinsics.areEqual(s32.f31993b, (String) this.f12931l)) {
                    return s32;
                }
                throw new C2592y3(C2583x3.f32731D0, C2583x3.f32802y, (String) (z12 ? 1 : 0), i11);
            case 11:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                try {
                    com.google.android.gms.auth.api.signin.internal.i iVar = (com.google.android.gms.auth.api.signin.internal.i) this.f12930k;
                    C2446i0 c2446i0 = (C2446i0) iVar.f28677b;
                    byte[] d10 = ((C2484m2) this.f12931l).d();
                    c2446i0.j(kotlin.collections.o.h(new C2495n4(0, System.currentTimeMillis(), S5.f32000c.d(d10.length, d10))));
                    J.x(((E3) iVar.f28679d).f31635e, null, null, new E(iVar, 20, z13 ? 1 : 0, z5 ? 1 : 0), 3);
                } catch (Exception unused) {
                }
                return Unit.INSTANCE;
            case 12:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                ((g8) this.f12930k).a(3, (String) this.f12931l);
                return Unit.INSTANCE;
            case 13:
                k9 k9Var = (k9) this.f12931l;
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                Attachment attachment = (Attachment) this.f12930k;
                Bitmap a2 = C2723b2.a(attachment != null ? attachment.getOriginalFile() : null);
                blurImageView = k9Var.blurView;
                if (blurImageView != null) {
                    blurImageView.a(a2, attachment != null ? attachment.getBlurs() : null);
                }
                InkView inkView = k9Var.inkView;
                if (inkView != null) {
                    inkView.setDrawings(attachment != null ? attachment.getDrawings() : null);
                }
                return Unit.INSTANCE;
            case 14:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                p3Var = ((p8) this.f12930k).f40979d;
                p3Var.b((Context) this.f12931l);
                return Unit.INSTANCE;
            case 15:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                ((u4) this.f12930k).e().setValue((String) this.f12931l);
                return Unit.INSTANCE;
            case 16:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                Aj.k coroutineContext = ((G) this.f12930k).getCoroutineContext();
                o0 o0Var = (o0) this.f12931l;
                try {
                    J0 j02 = new J0();
                    j02.f42950f = J.t(J.q(coroutineContext), j02);
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = J0.f42948g;
                    try {
                        do {
                            i10 = atomicIntegerFieldUpdater.get(j02);
                            if (i10 != 0) {
                                if (i10 != 2 && i10 != 3) {
                                    J0.m(i10);
                                    throw null;
                                }
                            }
                            return o0Var.invoke();
                        } while (!atomicIntegerFieldUpdater.compareAndSet(j02, i10, 0));
                        return o0Var.invoke();
                    } finally {
                        j02.l();
                    }
                } catch (InterruptedException e10) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e10);
                }
            case 17:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                throw null;
            case 18:
                C3252b c3252b = (C3252b) this.f12930k;
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                List list = (List) this.f12931l;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        c3252b.e(za.f.w((String) it.next()));
                    }
                } else {
                    c3252b.d();
                    c3252b.f44407a.clear();
                }
                return Unit.INSTANCE;
            case 19:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                Context context2 = ((lh.j) this.f12930k).f51477b;
                if (context2 == null) {
                    Intrinsics.k("applicationContext");
                    throw null;
                }
                SharedPreferences N4 = za.f.N(context2);
                String str4 = (String) this.f12931l;
                SharedPreferences.Editor edit = ((SharedPreferencesC4562b) N4).edit();
                edit.remove(str4);
                edit.apply();
                return Unit.INSTANCE;
            case 20:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C2959j c2959j = (C2959j) this.f12930k;
                String payload = ((com.google.gson.i) ((Lazy) c2959j.f42406e).getValue()).h((ArrayList) this.f12931l);
                ra.c cVar2 = (ra.c) c2959j.f42404c;
                Intrinsics.c(payload, "payload");
                F k10 = A2.k.k(payload, ra.c.f54581c);
                C c4 = new C(0);
                c4.o(cVar2.f54583b);
                c4.j("POST", k10);
                D b8 = c4.b();
                ra.b bVar = ra.b.f54580c;
                try {
                    I e11 = ((A) cVar2.f54582a.getValue()).b(b8).e();
                    try {
                        if (e11.b()) {
                            obj3 = (w) bVar.invoke(e11);
                        } else {
                            L l12 = e11.f5858g;
                            obj3 = new sa.b(l12 != null ? l12.d() : "unknown failure");
                        }
                        e11.close();
                        obj2 = obj3;
                    } finally {
                    }
                } catch (Throwable th3) {
                    obj2 = new C4796a(th3);
                }
                if (!(obj2 instanceof sa.c) && (obj2 instanceof sa.b)) {
                    String message = "Failed to send logging data: ".concat(((sa.b) obj2).f54862a);
                    Intrinsics.d(message, "message");
                }
                return Unit.INSTANCE;
            case 21:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                if (((Boolean) ((InterfaceC3475b0) this.f12931l).getValue()).booleanValue()) {
                    ((Function0) this.f12930k).invoke();
                }
                return Unit.INSTANCE;
            case 22:
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                S9.f fVar2 = (S9.f) this.f12930k;
                String url = (String) this.f12931l;
                fVar2.getClass();
                Intrinsics.d(url, "url");
                ((H0) fVar2.f15069a).setValue(Boolean.TRUE);
                ((H0) fVar2.f15070b).setValue(url);
                return Unit.INSTANCE;
            default:
                G9.e eVar = (G9.e) this.f12930k;
                Bj.h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                ((x9.e) this.f12931l).f57496C.i(eVar);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f12929j = i10;
        this.f12931l = obj;
    }
}
