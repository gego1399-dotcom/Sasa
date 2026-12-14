package S7;

import Bj.h;
import Cj.i;
import D0.o;
import H9.l;
import L.E;
import Vl.AbstractC1011b;
import Vl.C1016g;
import a0.C1088q;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.view.textclassifier.TextClassifier;
import androidx.lifecycle.InterfaceC1348w;
import androidx.lifecycle.g0;
import androidx.lifecycle.r;
import b2.X;
import b2.e0;
import c5.C1585d;
import com.checkout.components.paymentmethods.BaseOtpComponent;
import com.checkout.components.paymentmethods.BaseRedirectComponent;
import com.google.android.recaptcha.internal.AbstractC2550t6;
import com.google.android.recaptcha.internal.C2394c2;
import com.google.android.recaptcha.internal.C2403d2;
import com.google.android.recaptcha.internal.C2412e2;
import com.google.android.recaptcha.internal.C2421f2;
import com.google.android.recaptcha.internal.C2554u1;
import com.google.android.recaptcha.internal.C2583x3;
import com.google.android.recaptcha.internal.C2584x4;
import com.google.android.recaptcha.internal.C2592y3;
import com.google.android.recaptcha.internal.P2;
import com.google.android.recaptcha.internal.R2;
import com.shakebugs.shake.chat.UnreadChatMessagesListener;
import com.shakebugs.shake.internal.AbstractC2792t0;
import com.shakebugs.shake.internal.C2762l1;
import com.shakebugs.shake.internal.data.db.models.DbTicket;
import com.shakebugs.shake.internal.o9;
import com.shakebugs.shake.internal.u4;
import com.shakebugs.shake.internal.y3;
import dl.E0;
import dl.G;
import dl.J;
import gl.l0;
import hh.C3598b;
import hh.C3600d;
import io.sentry.hints.j;
import j5.s;
import j5.t;
import java.io.IOException;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l5.C4142a;
import n8.k;
import u1.p;
import w9.C5092c;

/* loaded from: classes3.dex */
public final class f extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f15048j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f15049k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f15048j = i10;
        this.f15049k = obj;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f15048j) {
            case 0:
                return new f((d) this.f15049k, continuation, 0);
            case 1:
                return new f((k) this.f15049k, continuation, 1);
            case 2:
                return new f((C1088q) this.f15049k, continuation, 2);
            case 3:
                return new f((X) this.f15049k, continuation, 3);
            case 4:
                return new f((C1585d) this.f15049k, continuation, 4);
            case 5:
                return new f((P2) this.f15049k, continuation, 5);
            case 6:
                return new f((R2) this.f15049k, continuation, 6);
            case 7:
                return new f((R2) this.f15049k, continuation, 7);
            case 8:
                return new f((C2554u1) this.f15049k, continuation, 8);
            case 9:
                return new f((o9) this.f15049k, continuation, 9);
            case 10:
                return new f((u4) this.f15049k, continuation, 10);
            case 11:
                return new f((y3) this.f15049k, continuation, 11);
            case 12:
                return new f((e9.b) this.f15049k, continuation, 12);
            case 13:
                return new f((C3600d) this.f15049k, continuation, 13);
            case 14:
                return new f((t) this.f15049k, continuation, 14);
            case 15:
                return new f((BaseOtpComponent) this.f15049k, continuation, 15);
            case 16:
                return new f((BaseRedirectComponent) this.f15049k, continuation, 16);
            case 17:
                return new f((p) this.f15049k, continuation, 17);
            case 18:
                return new f((l) this.f15049k, continuation, 18);
            default:
                return new f((C5092c) this.f15049k, continuation, 19);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f15048j) {
            case 0:
                return new f((d) this.f15049k, (Continuation) obj2, 0).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new f((k) this.f15049k, (Continuation) obj2, 1).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((f) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((f) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((f) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((f) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 11:
                return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((f) create((R8.f) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 13:
                return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 14:
                return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 15:
                new f((BaseOtpComponent) this.f15049k, (Continuation) obj2, 15).invokeSuspend(Unit.INSTANCE);
                throw null;
            case 16:
                new f((BaseRedirectComponent) this.f15049k, (Continuation) obj2, 16).invokeSuspend(Unit.INSTANCE);
                throw null;
            case 17:
                return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 18:
                return new f((l) this.f15049k, (Continuation) obj2, 18).invokeSuspend(Unit.INSTANCE);
            default:
                return new f((C5092c) this.f15049k, (Continuation) obj2, 19).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        String str;
        Object value;
        Object value2;
        switch (this.f15048j) {
            case 0:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                ((d) this.f15049k).f15042c.invoke();
                return Unit.INSTANCE;
            case 1:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                k kVar = (k) this.f15049k;
                if (!kVar.f52223e) {
                    kVar.f52223e = true;
                    Function1 function1 = kVar.f52219a.f53875f.f5626a;
                    if (function1 != null) {
                        function1.invoke(kVar.f52221c);
                    }
                }
                return Unit.INSTANCE;
            case 2:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C1088q c1088q = (C1088q) this.f15049k;
                TextClassifier c2 = o.c(c1088q.f19575b, c1088q.f19576c);
                c1088q.f19579f = c2;
                return c2;
            case 3:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                return new Integer(e0.f22729b.nativeIncrementAndGetCounterValue(((e0) ((X) this.f15049k).f22712i.getValue()).f22730a));
            case 4:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C1585d c1585d = (C1585d) this.f15049k;
                synchronized (c1585d) {
                    if (!c1585d.f23563l || c1585d.m) {
                        return Unit.INSTANCE;
                    }
                    try {
                        c1585d.k();
                    } catch (IOException unused) {
                        c1585d.n = true;
                    }
                    try {
                        if (c1585d.f23560i >= 2000) {
                            c1585d.m();
                        }
                    } catch (IOException unused2) {
                        c1585d.f23564o = true;
                        c1585d.f23561j = AbstractC1011b.b(new C1016g());
                    }
                    return Unit.INSTANCE;
                }
            case 5:
                C2583x3 c2583x3 = C2583x3.f32727B0;
                String str2 = "";
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                P2 p22 = (P2) this.f15049k;
                Cursor query = p22.f31910a.query(Uri.parse("content://com.google.android.gsf.gservices"), null, null, new String[]{"android_id"}, null);
                if (query != null && query.moveToFirst() && query.getColumnCount() >= 2) {
                    try {
                        str2 = String.valueOf(Long.parseLong(query.getString(1)));
                    } catch (Exception unused3) {
                    }
                    query.close();
                }
                if (str2.length() == 0) {
                    if (Build.VERSION.SDK_INT > 34) {
                        throw new C2592y3(c2583x3, C2583x3.f32747N, (String) null, 12);
                    }
                    throw new C2592y3(c2583x3, C2583x3.f32748O, (String) null, 12);
                }
                C2394c2 x10 = C2421f2.x();
                C2403d2 w6 = C2412e2.w();
                w6.g(str2);
                x10.g(kotlin.collections.o.h(w6.e()));
                return AbstractC2550t6.b(p22, (C2421f2) x10.e());
            case 6:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C2394c2 x11 = C2421f2.x();
                R2 r22 = (R2) this.f15049k;
                C2412e2 f6 = R2.f(Build.MANUFACTURER);
                C2412e2 f10 = R2.f(Build.MODEL);
                C2412e2 f11 = R2.f(Build.DEVICE);
                C2412e2 f12 = R2.f(Build.HARDWARE);
                C2412e2 f13 = R2.f(Build.FINGERPRINT);
                C2412e2 f14 = R2.f(Build.PRODUCT);
                C2412e2 f15 = R2.f(Build.BOARD);
                C2412e2 f16 = R2.f(Build.BRAND);
                C2412e2 f17 = R2.f(ArraysKt.S(Build.SUPPORTED_ABIS, ",", "[", "]", null, 56));
                long j10 = Build.TIME;
                C2403d2 w10 = C2412e2.w();
                w10.b();
                ((C2412e2) w10.f31925b).y();
                x11.g(CollectionsKt.listOf(f6, f10, f11, f12, f13, f14, f15, f16, f17, (C2412e2) w10.e(), R2.f(Build.ID), R2.f(Build.BOOTLOADER), R2.f(Build.DISPLAY), R2.f(Build.TYPE), R2.f(Build.TAGS)));
                return AbstractC2550t6.b(r22, (C2421f2) x11.e());
            case 7:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                R2 r23 = (R2) this.f15049k;
                int i10 = Build.VERSION.SDK_INT;
                C2394c2 x12 = C2421f2.x();
                C2403d2 w11 = C2412e2.w();
                w11.g(String.valueOf(i10));
                x12.g(kotlin.collections.o.h(w11.e()));
                return AbstractC2550t6.b(r23, (C2421f2) x12.e());
            case 8:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C2592y3 c2592y3 = new C2592y3(C2583x3.f32727B0, C2583x3.f32768f0, (String) null, 12);
                C2554u1 c2554u1 = (C2554u1) this.f15049k;
                if (!c2554u1.C()) {
                    throw c2592y3;
                }
                if (c2554u1.D().w().s() != 0) {
                    return Unit.INSTANCE;
                }
                throw c2592y3;
            case 9:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                try {
                    List h6 = ((o9) this.f15049k).f40908a.h();
                    Intrinsics.c(h6, "db.tickets");
                    DbTicket dbTicket = (DbTicket) CollectionsKt.L(h6);
                    if (dbTicket == null || (str = dbTicket.getLastActivity()) == null) {
                        str = "";
                    }
                    long c4 = C2762l1.c(str);
                    if (c4 != 0) {
                        c4++;
                    }
                    return new Long(c4);
                } catch (Exception unused4) {
                    return new Long(0L);
                }
            case 10:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                ((u4) this.f15049k).b();
                return Unit.INSTANCE;
            case 11:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                UnreadChatMessagesListener h10 = AbstractC2792t0.h();
                if (h10 == null) {
                    return null;
                }
                h10.onUnreadMessagesCountChanged(((y3) this.f15049k).b());
                return Unit.INSTANCE;
            case 12:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                l0 l0Var = ((e9.b) this.f15049k).f44008z;
                do {
                    value = l0Var.getValue();
                } while (!l0Var.h(value, Z8.a.a((Z8.a) value, Z8.b.f19158b)));
                return Unit.INSTANCE;
            case 13:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                C3600d c3600d = (C3600d) this.f15049k;
                j jVar = c3600d.f46383d;
                Context context = c3600d.f46381b;
                if (context == null) {
                    Intrinsics.k("applicationContext");
                    throw null;
                }
                jVar.getClass();
                String str3 = context.getApplicationInfo().dataDir;
                return str3 == null ? "" : str3;
            case 14:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                t tVar = (t) this.f15049k;
                s sVar = tVar.f49933d;
                if (sVar != null) {
                    r rVar = sVar.f49928d;
                    sVar.f49929e.b(null);
                    C4142a c4142a = sVar.f49927c;
                    if (c4142a instanceof InterfaceC1348w) {
                        rVar.c(c4142a);
                    }
                    rVar.c(sVar);
                }
                tVar.f49933d = null;
                return Unit.INSTANCE;
            case 15:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                ((BaseOtpComponent) this.f15049k).getViewModel();
                throw null;
            case 16:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                ((BaseRedirectComponent) this.f15049k).getViewModel();
                throw null;
            case 17:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                ((p) this.f15049k).show();
                return Unit.INSTANCE;
            case 18:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                l lVar = (l) this.f15049k;
                E0 e02 = lVar.f6276H;
                Continuation continuation = null;
                if (e02 != null) {
                    e02.b(null);
                }
                lVar.f6276H = J.x(g0.e(lVar), null, null, new C3598b(lVar, continuation, 11), 3);
                E0 e03 = lVar.f6277I;
                if (e03 != null) {
                    e03.b(null);
                }
                lVar.f6277I = J.x(g0.e(lVar), lVar.f6273E, null, new E(lVar, continuation, 3), 2);
                return Unit.INSTANCE;
            default:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                l0 l0Var2 = ((C5092c) this.f15049k).f56953z;
                do {
                    value2 = l0Var2.getValue();
                } while (!l0Var2.h(value2, G9.c.a((G9.c) value2, G9.d.f5693b)));
                return Unit.INSTANCE;
        }
    }
}
