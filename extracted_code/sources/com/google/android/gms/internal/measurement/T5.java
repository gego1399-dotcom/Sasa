package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import md.InterfaceC4223A;

/* loaded from: classes3.dex */
public final /* synthetic */ class T5 implements InterfaceC4223A {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ T5 f29977b = new T5(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ T5 f29978c = new T5(2);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29979a;

    public /* synthetic */ T5(int i10) {
        this.f29979a = i10;
    }

    @Override // md.InterfaceC4223A
    public final ListenableFuture apply(Object obj) {
        switch (this.f29979a) {
            case 0:
                Fb.c cVar = (Fb.c) obj;
                throw new S5(cVar.f5104a.f28743a, cVar.getMessage(), cVar);
            case 1:
                throw null;
            default:
                return md.M.b("");
        }
    }
}
