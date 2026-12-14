package Xj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class i extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18404c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f18405d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(j jVar, int i10) {
        super(0);
        this.f18404c = i10;
        this.f18405d = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f18404c) {
            case 0:
                return n.f18484j.c(this.f18405d.f18415b);
            default:
                return n.f18484j.c(this.f18405d.f18414a);
        }
    }
}
