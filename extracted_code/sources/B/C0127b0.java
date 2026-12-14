package B;

import F.C0335h;
import F.C0344l0;
import F.InterfaceC0327d;
import a0.C1067V;
import a5.C1127c;
import android.graphics.Bitmap;
import androidx.lifecycle.EnumC1343q;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.google.android.recaptcha.internal.C2504o4;
import com.google.android.recaptcha.internal.C2565v3;
import com.google.android.recaptcha.internal.C2584x4;
import com.google.android.recaptcha.internal.K4;
import com.google.android.recaptcha.internal.L6;
import com.shakebugs.shake.internal.data.api.models.ApiChatMessage;
import com.shakebugs.shake.internal.data.api.models.ReplyTicketRequest;
import com.shakebugs.shake.internal.data.db.models.DbChatMessage;
import com.shakebugs.shake.internal.data.db.models.DbTicket;
import com.shakebugs.shake.internal.o9;
import com.shakebugs.shake.internal.v7;
import dl.InterfaceC3061p0;
import gl.InterfaceC3447i;
import h0.C3495l0;
import h0.InterfaceC3475b0;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import nl.InterfaceC4450a;
import vi.C5066c;

/* renamed from: B.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0127b0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1126j;

    /* renamed from: k, reason: collision with root package name */
    public int f1127k;

    /* renamed from: l, reason: collision with root package name */
    public Object f1128l;
    public Object m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public Object f1129o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1130p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0127b0(M0.A a2, Kj.n nVar, Function1 function1, C0344l0 c0344l0, Continuation continuation) {
        super(2, continuation);
        this.f1126j = 2;
        this.m = a2;
        this.n = (Cj.i) nVar;
        this.f1129o = function1;
        this.f1130p = c0344l0;
    }

    private final Object d(Object obj) {
        String str;
        InterfaceC4450a interfaceC4450a;
        K4 k42;
        InterfaceC4450a interfaceC4450a2;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f1127k;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                K4 k43 = (K4) this.f1128l;
                str = (String) this.f1130p;
                interfaceC4450a = k43.f31949e;
                this.m = interfaceC4450a;
                this.n = k43;
                this.f1129o = str;
                this.f1127k = 1;
                if (interfaceC4450a.a(this) != coroutine_suspended) {
                    k42 = k43;
                }
                return coroutine_suspended;
            }
            if (i10 != 1) {
                interfaceC4450a2 = (InterfaceC4450a) this.m;
                try {
                    ResultKt.a(obj);
                    Unit unit = Unit.INSTANCE;
                    interfaceC4450a2.c(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC4450a2.c(null);
                    throw th;
                }
            }
            str = (String) this.f1129o;
            k42 = (K4) this.n;
            interfaceC4450a = (InterfaceC4450a) this.m;
            ResultKt.a(obj);
            C5066c c5066c = k42.f31810j;
            String str2 = k42.f31947c;
            StringBuilder sb2 = new StringBuilder(str2.length() + String.valueOf(str).length());
            sb2.append(str2);
            sb2.append(str);
            String sb3 = sb2.toString();
            this.m = interfaceC4450a;
            this.n = null;
            this.f1129o = null;
            this.f1127k = 2;
            if (c5066c.I(sb3, this) != coroutine_suspended) {
                interfaceC4450a2 = interfaceC4450a;
                Unit unit2 = Unit.INSTANCE;
                interfaceC4450a2.c(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            interfaceC4450a2 = interfaceC4450a;
            interfaceC4450a2.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x019f, code lost:
    
        if (r14 == r3) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0277, code lost:
    
        if (((com.google.android.recaptcha.internal.C2557u4) r14).f32679a.invoke(r1.f32567a, r13) != r3) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x02ad, code lost:
    
        if (((com.google.android.recaptcha.internal.C2557u4) r14).f32679a.invoke(r1.f32567a, r13) != r3) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f9, code lost:
    
        if (((com.google.android.recaptcha.internal.C2557u4) r14).f32679a.invoke(r1.f32567a, r13) != r3) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c5  */
    /* JADX WARN: Type inference failed for: r14v21, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r14v26, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r14v31, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r14v41, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r14v46, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r14v6, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object e(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0127b0.e(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x007b, code lost:
    
        if (r7 == r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0081, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006e, code lost:
    
        if (r7 != r0) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.f1127k
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 == r3) goto L10
            kotlin.ResultKt.a(r7)
            goto L7e
        L10:
            java.lang.Object r1 = r6.f1128l
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            kotlin.ResultKt.a(r7)
            goto L70
        L18:
            kotlin.ResultKt.a(r7)
            java.lang.Object r7 = r6.f1128l
            r1 = r7
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            java.lang.Object r7 = r6.m
            java.lang.String r7 = (java.lang.String) r7
            com.google.android.recaptcha.internal.n1 r4 = com.google.android.recaptcha.internal.C2501o1.B()
            r4.b()
            com.google.android.recaptcha.internal.T r5 = r4.f31925b
            com.google.android.recaptcha.internal.o1 r5 = (com.google.android.recaptcha.internal.C2501o1) r5
            r5.D(r7)
            java.lang.Object r7 = r6.n
            com.google.android.recaptcha.internal.E r7 = (com.google.android.recaptcha.internal.E) r7
            r4.b()
            com.google.android.recaptcha.internal.T r5 = r4.f31925b
            com.google.android.recaptcha.internal.o1 r5 = (com.google.android.recaptcha.internal.C2501o1) r5
            r5.H(r7)
            java.lang.Object r7 = r6.f1129o
            com.google.android.recaptcha.internal.E r7 = (com.google.android.recaptcha.internal.E) r7
            r4.b()
            com.google.android.recaptcha.internal.T r5 = r4.f31925b
            com.google.android.recaptcha.internal.o1 r5 = (com.google.android.recaptcha.internal.C2501o1) r5
            r5.E(r7)
            com.google.android.recaptcha.internal.T r7 = r4.e()
            com.google.android.recaptcha.internal.o1 r7 = (com.google.android.recaptcha.internal.C2501o1) r7
            java.lang.Object r4 = r6.f1130p
            com.google.android.gms.auth.api.signin.internal.i r4 = (com.google.android.gms.auth.api.signin.internal.i) r4
            java.lang.Object r4 = r4.f28678c
            com.google.android.recaptcha.internal.J4 r4 = (com.google.android.recaptcha.internal.J4) r4
            r6.f1128l = r1
            r6.f1127k = r3
            B.g r3 = new B.g
            r5 = 9
            r3.<init>(r4, r7, r2, r5)
            com.google.android.recaptcha.internal.t4 r7 = new com.google.android.recaptcha.internal.t4
            int r4 = r4.f31953i
            r7.<init>(r4, r3, r2)
            if (r7 == r0) goto L81
        L70:
            com.google.android.recaptcha.internal.t4 r7 = (com.google.android.recaptcha.internal.C2548t4) r7
            r6.f1128l = r2
            r2 = 2
            r6.f1127k = r2
            java.lang.Object r7 = r7.a(r1, r6)
            if (r7 != r0) goto L7e
            goto L81
        L7e:
            com.google.android.recaptcha.internal.o1 r7 = (com.google.android.recaptcha.internal.C2501o1) r7
            return r7
        L81:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0127b0.f(java.lang.Object):java.lang.Object");
    }

    private final Object l(Object obj) {
        String str;
        v7 v7Var;
        String str2;
        DbChatMessage dbChatMessage = (DbChatMessage) this.f1129o;
        o9 o9Var = (o9) this.f1128l;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f1127k;
        if (i10 == 0) {
            ResultKt.a(obj);
            String id2 = dbChatMessage.getId();
            String str3 = "";
            if (id2 == null) {
                id2 = "";
            }
            try {
                String ticketId = dbChatMessage.getTicketId();
                if (ticketId == null) {
                    ticketId = "";
                }
                String body = dbChatMessage.getBody();
                if (body == null) {
                    body = "";
                }
                String type = o9Var.f40908a.e(dbChatMessage.getTicketId()).getType();
                if (type != null) {
                    str3 = type;
                }
                ReplyTicketRequest replyTicketRequest = new ReplyTicketRequest(ticketId, str3, body);
                v7Var = o9Var.f40909b;
                String str4 = (String) this.f1130p;
                this.m = id2;
                this.n = ticketId;
                this.f1127k = 1;
                Object a2 = v7Var.a(str4, replyTicketRequest, this);
                if (a2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = id2;
                obj = a2;
                str2 = ticketId;
            } catch (Exception unused) {
                str = id2;
                DbChatMessage c2 = o9Var.f40908a.c(str);
                c2.setFailed(1);
                o9Var.f40908a.a(c2);
                return Unit.INSTANCE;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) this.n;
            str = (String) this.m;
            try {
                ResultKt.a(obj);
            } catch (Exception unused2) {
                DbChatMessage c22 = o9Var.f40908a.c(str);
                c22.setFailed(1);
                o9Var.f40908a.a(c22);
                return Unit.INSTANCE;
            }
        }
        o9Var.f40908a.a(str, o9Var.f40910c.a((ApiChatMessage) obj, str2));
        o9Var.c(str2);
        return Unit.INSTANCE;
    }

    private final Object m(Object obj) {
        String str;
        o9 o9Var;
        Iterator it;
        Object a2;
        o9 o9Var2 = (o9) this.f1128l;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f1127k;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                List l10 = o9Var2.f40908a.l();
                Intrinsics.c(l10, "db.unsyncedTickets");
                str = (String) this.f1130p;
                o9Var = o9Var2;
                it = l10.iterator();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.f1129o;
                str = (String) this.n;
                o9Var = (o9) this.m;
                ResultKt.a(obj);
            }
            while (it.hasNext()) {
                DbTicket dbTicket = (DbTicket) it.next();
                this.m = o9Var;
                this.n = str;
                this.f1129o = it;
                this.f1127k = 1;
                a2 = o9Var.a(str, dbTicket, this);
                if (a2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object n(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0127b0.n(java.lang.Object):java.lang.Object");
    }

    private final Object p(Object obj) {
        Object k10;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f1127k;
        if (i10 == 0) {
            ResultKt.a(obj);
            C3495l0 c3495l0 = (C3495l0) this.f1128l;
            androidx.lifecycle.r rVar = (androidx.lifecycle.r) this.m;
            EnumC1343q enumC1343q = (EnumC1343q) this.n;
            Continuation continuation = null;
            C2565v3 c2565v3 = new C2565v3((Aj.k) this.f1129o, (InterfaceC3447i) this.f1130p, c3495l0, continuation, 15);
            this.f1127k = 1;
            if (enumC1343q == EnumC1343q.f21741b) {
                throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
            }
            if (rVar.b() == EnumC1343q.f21740a) {
                k10 = Unit.INSTANCE;
            } else {
                k10 = dl.J.k(new C0134f(rVar, enumC1343q, c2565v3, continuation, 12), this);
                if (k10 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    k10 = Unit.INSTANCE;
                }
            }
            if (k10 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [Cj.i, Kj.n] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f1126j) {
            case 0:
                return new C0127b0((C0143j0) this.f1129o, this.f1128l, (I0) this.f1130p, continuation, 0);
            case 1:
                C0127b0 c0127b0 = new C0127b0((F.V0) this.m, (C0335h) this.n, (InterfaceC0327d) this.f1129o, (InterfaceC3061p0) this.f1130p, continuation, 1);
                c0127b0.f1128l = obj;
                return c0127b0;
            case 2:
                C0127b0 c0127b02 = new C0127b0((M0.A) this.m, (Kj.n) this.n, (Function1) this.f1129o, (C0344l0) this.f1130p, continuation);
                c0127b02.f1128l = obj;
                return c0127b02;
            case 3:
                C0127b0 c0127b03 = new C0127b0((Li.i) this.m, this.n, (KSerializer) this.f1129o, (Charset) this.f1130p, continuation, 3);
                c0127b03.f1128l = obj;
                return c0127b03;
            case 4:
                C0127b0 c0127b04 = new C0127b0(this.n, this.f1129o, this.f1130p, continuation, 4, false);
                c0127b04.f1128l = obj;
                return c0127b04;
            case 5:
                return new C0127b0((P.Z) this.m, (InterfaceC3475b0) this.n, (i1.x) this.f1129o, (C1067V) this.f1128l, (i1.k) this.f1130p, continuation, 5);
            case 6:
                return new C0127b0((M.b) this.m, (i1.w) this.n, (P.Z) this.f1129o, (P.y0) this.f1128l, (i1.q) this.f1130p, continuation, 6);
            case 7:
                return new C0127b0((W7.k) this.n, (PaymentMethodComponent) this.f1129o, (G8.o) this.m, (android.support.v4.media.session.a) this.f1128l, (String) this.f1130p, continuation);
            case 8:
                return new C0127b0((W7.a) this.m, (PaymentMethodComponent) this.n, (G8.o) this.f1129o, (String) this.f1128l, (Map) this.f1130p, continuation, 8);
            case 9:
                C0127b0 c0127b05 = new C0127b0((W3.i) this.m, (InterfaceC3475b0) this.n, (h0.C0) this.f1129o, (InterfaceC3475b0) this.f1130p, continuation, 9);
                c0127b05.f1128l = obj;
                return c0127b05;
            case 10:
                C0127b0 c0127b06 = new C0127b0((T0.U) this.m, (Function1) this.n, (Y.b) this.f1129o, (Y.j) this.f1130p, continuation, 10);
                c0127b06.f1128l = obj;
                return c0127b06;
            case 11:
                return new C0127b0((j5.j) this.m, (a5.g) this.n, (k5.f) this.f1129o, (C1127c) this.f1128l, (Bitmap) this.f1130p, continuation, 11);
            case 12:
                return new C0127b0(this.n, this.f1129o, this.f1128l, this.f1130p, continuation, 12, false);
            case 13:
                C0127b0 c0127b07 = new C0127b0((D0.a) this.f1129o, (L6) this.f1130p, continuation, 13);
                c0127b07.f1128l = obj;
                return c0127b07;
            case 14:
                return new C0127b0(this.n, this.f1129o, this.f1128l, this.f1130p, continuation, 14, false);
            case 15:
                C0127b0 c0127b08 = new C0127b0(this.n, this.f1129o, this.f1130p, continuation, 15, false);
                c0127b08.f1128l = obj;
                return c0127b08;
            case 16:
                return new C0127b0(this.f1128l, (String) this.f1130p, continuation, 16);
            case 17:
                return new C0127b0(this.f1128l, (String) this.f1130p, continuation, 17);
            case 18:
                C0127b0 c0127b09 = new C0127b0((com.google.android.gms.auth.api.signin.internal.i) this.f1129o, (C2584x4) this.f1130p, continuation, 18);
                c0127b09.n = obj;
                return c0127b09;
            case 19:
                C0127b0 c0127b010 = new C0127b0((String) this.m, (com.google.android.recaptcha.internal.E) this.n, (com.google.android.recaptcha.internal.E) this.f1129o, (com.google.android.gms.auth.api.signin.internal.i) this.f1130p, continuation, 19);
                c0127b010.f1128l = obj;
                return c0127b010;
            case 20:
                return new C0127b0((DbChatMessage) this.f1129o, (o9) this.f1128l, (String) this.f1130p, continuation, 20);
            case 21:
                return new C0127b0(this.f1128l, (String) this.f1130p, continuation, 21);
            case 22:
                C0127b0 c0127b011 = new C0127b0(this.n, this.f1129o, this.f1130p, continuation, 22, false);
                c0127b011.f1128l = obj;
                return c0127b011;
            case 23:
                C0127b0 c0127b012 = new C0127b0((androidx.lifecycle.r) this.m, (EnumC1343q) this.n, (Aj.k) this.f1129o, (InterfaceC3447i) this.f1130p, continuation, 23);
                c0127b012.f1128l = obj;
                return c0127b012;
            default:
                return new C0127b0(this.n, this.f1129o, this.f1128l, this.f1130p, continuation, 24, false);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1126j) {
            case 0:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((C0127b0) create((F.D0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((C0127b0) create((io.ktor.utils.io.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((C0127b0) create((InterfaceC3447i) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 11:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 13:
                return ((C0127b0) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 14:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 15:
                return ((C0127b0) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 16:
                return ((C0127b0) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 17:
                return ((C0127b0) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 18:
                return ((C0127b0) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 19:
                return ((C0127b0) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 20:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 21:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 22:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 23:
                return ((C0127b0) create((C3495l0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((C0127b0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:454:0x0acc, code lost:
    
        if (B.C0143j0.d3(r2, r26) == r13) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x0ac0, code lost:
    
        if (B.C0143j0.c3(r2, r26) == r13) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x0a07, code lost:
    
        if (B.C0143j0.e3(r2, r26) == r13) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x09fd, code lost:
    
        if (r11 == r13) goto L476;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x07b0 A[Catch: all -> 0x0779, TRY_LEAVE, TryCatch #13 {all -> 0x0779, blocks: (B:334:0x0770, B:337:0x07aa, B:339:0x07b0, B:400:0x078e), top: B:328:0x0761 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v25, types: [byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v56, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r7v17, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r7v29, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r8v12, types: [Cj.i, Kj.n] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:325:0x0810 -> B:303:0x0811). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:348:0x082b -> B:304:0x07aa). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 2832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0127b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0127b0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1126j = i10;
        this.m = obj;
        this.n = obj2;
        this.f1129o = obj3;
        this.f1128l = obj4;
        this.f1130p = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0127b0(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1126j = i10;
        this.m = obj;
        this.n = obj2;
        this.f1129o = obj3;
        this.f1130p = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0127b0(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, int i10, boolean z5) {
        super(2, continuation);
        this.f1126j = i10;
        this.n = obj;
        this.f1129o = obj2;
        this.f1128l = obj3;
        this.f1130p = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0127b0(Object obj, Object obj2, Object obj3, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1126j = i10;
        this.f1129o = obj;
        this.f1128l = obj2;
        this.f1130p = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0127b0(Object obj, Object obj2, Object obj3, Continuation continuation, int i10, boolean z5) {
        super(2, continuation);
        this.f1126j = i10;
        this.n = obj;
        this.f1129o = obj2;
        this.f1130p = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0127b0(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1126j = i10;
        this.f1129o = obj;
        this.f1130p = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0127b0(Object obj, String str, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1126j = i10;
        this.f1128l = obj;
        this.f1130p = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0127b0(W7.k kVar, PaymentMethodComponent paymentMethodComponent, G8.o oVar, android.support.v4.media.session.a aVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f1126j = 7;
        this.m = oVar;
        this.n = kVar;
        this.f1129o = paymentMethodComponent;
        this.f1128l = aVar;
        this.f1130p = str;
    }
}
