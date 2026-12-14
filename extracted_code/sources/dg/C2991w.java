package dg;

import com.incognia.internal.RjL;
import com.incognia.internal.d7p;
import com.incognia.internal.mXi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: dg.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2991w implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42606a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f42607b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C2991w(Lambda lambda, int i10) {
        this.f42606a = i10;
        this.f42607b = (Function1) lambda;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42606a) {
            case 0:
                RjL.b(this.f42607b);
                break;
            default:
                mXi.b(this.f42607b);
                break;
        }
    }
}
