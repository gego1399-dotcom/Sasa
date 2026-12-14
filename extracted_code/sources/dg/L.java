package dg;

import com.incognia.internal.d7p;
import com.incognia.internal.fU;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final /* synthetic */ class L implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42508a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fU f42509b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f42510c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ L(fU fUVar, Lambda lambda, int i10) {
        this.f42508a = i10;
        this.f42509b = fUVar;
        this.f42510c = (Function1) lambda;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42508a) {
            case 0:
                fU.b(this.f42509b, this.f42510c);
                break;
            default:
                fU.W(this.f42509b, this.f42510c);
                break;
        }
    }
}
