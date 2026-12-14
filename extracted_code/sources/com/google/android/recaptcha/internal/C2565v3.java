package com.google.android.recaptcha.internal;

import android.net.Uri;
import android.view.InputEvent;
import com.checkout.components.rememberme.di.DiComponent;
import d0.C2816a;
import d4.C2862a;
import dl.InterfaceC3061p0;
import f0.C3245m;
import f2.C3255e;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import h0.C3495l0;
import h0.C3503p0;
import i9.C3710e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.v3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2565v3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f32692j;

    /* renamed from: k, reason: collision with root package name */
    public Object f32693k;

    /* renamed from: l, reason: collision with root package name */
    public int f32694l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2565v3(L6 l62, C2584x4 c2584x4, Continuation continuation) {
        super(2, continuation);
        this.f32692j = 2;
        this.n = l62;
        this.m = c2584x4;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f32692j) {
            case 0:
                return new C2565v3((C2584x4) this.m, (C2574w3) this.n, continuation, 0);
            case 1:
                C2565v3 c2565v3 = new C2565v3((H3) this.n, continuation, 1);
                c2565v3.m = obj;
                return c2565v3;
            case 2:
                return new C2565v3((L6) this.n, (C2584x4) this.m, continuation);
            case 3:
                C2565v3 c2565v32 = new C2565v3((com.google.android.gms.auth.api.signin.internal.i) this.n, continuation, 3);
                c2565v32.m = obj;
                return c2565v32;
            case 4:
                C2565v3 c2565v33 = new C2565v3((G.j) this.m, (C2816a) this.n, continuation, 4);
                c2565v33.f32693k = obj;
                return c2565v33;
            case 5:
                return new C2565v3((C2862a) this.f32693k, (Uri) this.m, (InputEvent) this.n, continuation, 5);
            case 6:
                C2565v3 c2565v34 = new C2565v3((Kj.n) this.m, (C3245m) this.n, continuation, 6);
                c2565v34.f32693k = obj;
                return c2565v34;
            case 7:
                C2565v3 c2565v35 = new C2565v3((Kj.o) this.m, (C3245m) this.n, continuation, 7);
                c2565v35.f32693k = obj;
                return c2565v35;
            case 8:
                C2565v3 c2565v36 = new C2565v3((fl.z) this.m, this.n, continuation, 8);
                c2565v36.f32693k = obj;
                return c2565v36;
            case 9:
                C2565v3 c2565v37 = new C2565v3((C3503p0) this.m, (h0.X) this.n, continuation, 9);
                c2565v37.f32693k = obj;
                return c2565v37;
            case 10:
                C2565v3 c2565v38 = new C2565v3((Aj.k) this.m, (InterfaceC3447i) this.n, continuation, 10);
                c2565v38.f32693k = obj;
                return c2565v38;
            case 11:
                return new C2565v3((hl.k) this.f32693k, (InterfaceC3448j) this.m, this.n, continuation, 11);
            case 12:
                return new C2565v3((C3710e) this.f32693k, (String) this.m, (List) this.n, continuation, 12);
            case 13:
                return new C2565v3((String) this.m, (I7.a) this.n, continuation, 13);
            case 14:
                return new C2565v3((oe.b) this.f32693k, (C3255e) this.m, (Long) this.n, continuation, 14);
            case 15:
                return new C2565v3((Aj.k) this.f32693k, (InterfaceC3447i) this.m, (C3495l0) this.n, continuation, 15);
            case 16:
                C2565v3 c2565v39 = new C2565v3(this.m, (Ci.c) this.n, continuation, 16);
                c2565v39.f32693k = obj;
                return c2565v39;
            case 17:
                return new C2565v3((Long) this.f32693k, (Bi.c) this.m, (InterfaceC3061p0) this.n, continuation, 17);
            case 18:
                return new C2565v3((O9.n) this.f32693k, (String) this.m, (String) this.n, continuation, 18);
            case 19:
                return new C2565v3((H9.l) this.f32693k, (String) this.m, (List) this.n, continuation, 19);
            default:
                return new C2565v3((DiComponent) this.f32693k, (Function1) this.m, (Function1) this.n, continuation, 20);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f32692j) {
            case 13:
                break;
        }
        return ((C2565v3) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:368:0x079a, code lost:
    
        if (((com.google.android.recaptcha.internal.C2557u4) r2).f32679a.invoke(r3, r31) == r0) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x07a1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x078c, code lost:
    
        if (r2 != r0) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0763, code lost:
    
        if (r2 != r0) goto L352;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:345:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:349:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0871  */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r2v30, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v36, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v72, types: [Cj.i, Kj.n] */
    /* JADX WARN: Type inference failed for: r4v37, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v9, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 2332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2565v3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2565v3(Object obj, Object obj2, Object obj3, Continuation continuation, int i10) {
        super(2, continuation);
        this.f32692j = i10;
        this.f32693k = obj;
        this.m = obj2;
        this.n = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2565v3(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f32692j = i10;
        this.m = obj;
        this.n = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2565v3(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f32692j = i10;
        this.n = obj;
    }
}
