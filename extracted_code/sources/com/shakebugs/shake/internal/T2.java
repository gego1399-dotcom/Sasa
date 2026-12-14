package com.shakebugs.shake.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class T2 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40232c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z4 f40233d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e3 f40234e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T2(z4 z4Var, e3 e3Var, int i10) {
        super(1);
        this.f40232c = i10;
        this.f40233d = z4Var;
        this.f40234e = e3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f40232c) {
            case 0:
                String text = (String) obj;
                Intrinsics.d(text, "text");
                this.f40233d.a(this.f40234e, text);
                break;
            case 1:
                String text2 = (String) obj;
                Intrinsics.d(text2, "text");
                this.f40233d.a(this.f40234e, text2);
                break;
            case 2:
                String text3 = (String) obj;
                Intrinsics.d(text3, "text");
                this.f40233d.a(this.f40234e, text3);
                break;
            default:
                this.f40233d.a(this.f40234e, ((Boolean) obj).booleanValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
