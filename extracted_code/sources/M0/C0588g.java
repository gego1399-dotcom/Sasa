package M0;

import S0.H0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import o2.C4479d;

/* renamed from: M0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0588g extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9990c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.s f9991d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0588g(kotlin.jvm.internal.s sVar) {
        super(1);
        this.f9991d = sVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f9990c) {
            case 0:
                if (!((AbstractC0590i) obj).f9994q) {
                    break;
                } else {
                    this.f9991d.f50898a = false;
                    break;
                }
            default:
                w0.f fVar = (w0.f) obj;
                if (!fVar.n) {
                    break;
                } else {
                    if (fVar.f56915p != null) {
                        P0.a.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                    }
                    fVar.f56915p = null;
                    kotlin.jvm.internal.s sVar = this.f9991d;
                    sVar.f50898a = sVar.f50898a;
                    break;
                }
        }
        return H0.f14653a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0588g(C4479d c4479d, w0.f fVar, kotlin.jvm.internal.s sVar) {
        super(1);
        this.f9991d = sVar;
    }
}
