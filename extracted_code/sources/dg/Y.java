package dg;

import com.incognia.internal.d7p;
import com.incognia.internal.xIr;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class Y implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42543a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f42544b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xIr f42545c;

    public /* synthetic */ Y(Function1 function1, xIr xir, int i10) {
        this.f42543a = i10;
        this.f42544b = function1;
        this.f42545c = xir;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42543a) {
            case 0:
                xIr.b(this.f42544b, this.f42545c);
                break;
            case 1:
                xIr.W(this.f42544b, this.f42545c);
                break;
            default:
                xIr.f9(this.f42544b, this.f42545c);
                break;
        }
    }
}
