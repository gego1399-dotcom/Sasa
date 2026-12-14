package com.google.android.recaptcha.internal;

import V7.C1005j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import nl.C4452c;
import nl.InterfaceC4450a;

/* loaded from: classes3.dex */
public final class H2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public C4452c f31750j;

    /* renamed from: k, reason: collision with root package name */
    public L6 f31751k;

    /* renamed from: l, reason: collision with root package name */
    public String f31752l;
    public D0.a m;
    public String n;

    /* renamed from: o, reason: collision with root package name */
    public int f31753o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f31754p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ L6 f31755q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f31756r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ D0.a f31757s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f31758t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H2(L6 l62, String str, D0.a aVar, String str2, Continuation continuation) {
        super(2, continuation);
        this.f31755q = l62;
        this.f31756r = str;
        this.f31757s = aVar;
        this.f31758t = str2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        H2 h22 = new H2(this.f31755q, this.f31756r, this.f31757s, this.f31758t, continuation);
        h22.f31754p = obj;
        return h22;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((H2) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C2584x4 c2584x4;
        L6 l62;
        String str;
        C4452c c4452c;
        D0.a aVar;
        String str2;
        String str3;
        L6 l63;
        C2584x4 c2584x42;
        C4452c c4452c2;
        InterfaceC4450a interfaceC4450a;
        P p10;
        C1005j c1005j;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f31753o;
        try {
            try {
                if (i10 == 0) {
                    ResultKt.a(obj);
                    c2584x4 = (C2584x4) this.f31754p;
                    l62 = this.f31755q;
                    C4452c c4452c3 = (C4452c) l62.f31833e;
                    this.f31754p = c2584x4;
                    this.f31750j = c4452c3;
                    this.f31751k = l62;
                    str = this.f31756r;
                    this.f31752l = str;
                    D0.a aVar2 = this.f31757s;
                    this.m = aVar2;
                    String str4 = this.f31758t;
                    this.n = str4;
                    this.f31753o = 1;
                    if (c4452c3.a(this) != coroutine_suspended) {
                        c4452c = c4452c3;
                        aVar = aVar2;
                        str2 = str4;
                    }
                    return coroutine_suspended;
                }
                if (i10 != 1) {
                    interfaceC4450a = (InterfaceC4450a) this.f31754p;
                    try {
                        ResultKt.a(obj);
                        Unit unit = Unit.INSTANCE;
                        interfaceC4450a.c(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC4450a.c(null);
                        throw th;
                    }
                }
                String str5 = this.n;
                D0.a aVar3 = this.m;
                str = this.f31752l;
                l62 = this.f31751k;
                C4452c c4452c4 = this.f31750j;
                c2584x4 = (C2584x4) this.f31754p;
                ResultKt.a(obj);
                str2 = str5;
                aVar = aVar3;
                c4452c = c4452c4;
                if (p10.l(5, 100L, 1000L, 2.0d, c1005j, this) != coroutine_suspended) {
                    interfaceC4450a = c4452c2;
                    Unit unit2 = Unit.INSTANCE;
                    interfaceC4450a.c(null);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                interfaceC4450a = c4452c2;
                interfaceC4450a.c(null);
                throw th;
            }
            p10 = P.f31900f;
            c1005j = new C1005j(c2584x42, l63, str3, aVar, str2, null);
            this.f31754p = c4452c;
            this.f31750j = null;
            this.f31751k = null;
            this.f31752l = null;
            this.m = null;
            this.n = null;
            this.f31753o = 2;
            c4452c2 = c4452c;
        } catch (Throwable th4) {
            th = th4;
            c4452c2 = c4452c;
        }
        str3 = str;
        l63 = l62;
        c2584x42 = c2584x4;
    }
}
