package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.User;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class Y1 implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40264a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u4 f40265b;

    public /* synthetic */ Y1(u4 u4Var, int i10) {
        this.f40264a = i10;
        this.f40265b = u4Var;
    }

    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f40264a) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f40265b.f().setValue(bool);
                break;
            default:
                this.f40265b.a((User) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
