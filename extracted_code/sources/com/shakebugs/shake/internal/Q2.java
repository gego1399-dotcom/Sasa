package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.User;
import gl.InterfaceC3448j;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class Q2 implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40204a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z2 f40205b;

    public /* synthetic */ Q2(z2 z2Var, int i10) {
        this.f40204a = i10;
        this.f40205b = z2Var;
    }

    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        C2806x1 c2806x1;
        switch (this.f40204a) {
            case 0:
                z2 z2Var = this.f40205b;
                z2Var.n = (List) obj;
                z2Var.b();
                c2806x1 = z2Var.f41471c;
                if (c2806x1 != null) {
                    AbstractC2797u1.a(c2806x1, null, 1, null);
                }
                break;
            case 1:
                z2 z2Var2 = this.f40205b;
                z2Var2.m = (List) obj;
                z2Var2.b();
                break;
            default:
                z2 z2Var3 = this.f40205b;
                z2Var3.f41481o = (User) obj;
                z2Var3.b();
                break;
        }
        return Unit.INSTANCE;
    }
}
