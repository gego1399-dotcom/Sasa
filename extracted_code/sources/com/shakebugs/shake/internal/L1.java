package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.chat.ChatNotification;
import com.shakebugs.shake.internal.o8;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class L1 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public o8 f40140j;

    /* renamed from: k, reason: collision with root package name */
    public ChatNotification f40141k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f40142l;
    public final /* synthetic */ o8 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L1(o8 o8Var, Continuation continuation) {
        super(continuation);
        this.m = o8Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f40142l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.a((o8.a) null, (Continuation) this);
    }
}
