package Uj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: Uj.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0943a0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16290c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0945b0 f16291d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0943a0(C0945b0 c0945b0, int i10) {
        super(0);
        this.f16290c = i10;
        this.f16291d = c0945b0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f16290c) {
            case 0:
                return new Z(this.f16291d);
            default:
                return this.f16291d.w();
        }
    }
}
