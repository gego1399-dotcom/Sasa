package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class Q0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40198c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2752j f40199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NetworkRequest f40200e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q0(C2752j c2752j, NetworkRequest networkRequest, int i10) {
        super(0);
        this.f40198c = i10;
        this.f40199d = c2752j;
        this.f40200e = networkRequest;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f40198c) {
            case 0:
                this.f40199d.b(this.f40200e);
                break;
            case 1:
                this.f40199d.b(this.f40200e);
                break;
            default:
                this.f40199d.b(this.f40200e);
                break;
        }
        return Unit.INSTANCE;
    }
}
