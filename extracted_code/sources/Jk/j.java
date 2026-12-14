package Jk;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class j extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8580c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f8581d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i10, Function0 function0) {
        super(0);
        this.f8580c = i10;
        this.f8581d = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f8580c) {
            case 0:
                o oVar = (o) this.f8581d.invoke();
                if (oVar instanceof k) {
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                this.f8581d.invoke();
                break;
            default:
                this.f8581d.invoke();
                break;
        }
        return Boolean.TRUE;
    }
}
