package E5;

import com.braze.communication.dust.i;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3961a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f3962b;

    public /* synthetic */ d(i iVar, int i10) {
        this.f3961a = i10;
        this.f3962b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f3961a) {
            case 0:
                return i.a(this.f3962b);
            case 1:
                return i.c(this.f3962b);
            case 2:
                return i.d(this.f3962b);
            default:
                return i.b(this.f3962b);
        }
    }
}
