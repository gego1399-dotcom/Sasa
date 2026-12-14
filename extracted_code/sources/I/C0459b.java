package I;

import kotlin.jvm.functions.Function2;
import t0.C4828i;

/* renamed from: I.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0459b implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6791a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4828i f6792b;

    public /* synthetic */ C0459b(C4828i c4828i, int i10) {
        this.f6791a = i10;
        this.f6792b = c4828i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6791a) {
            case 0:
                return Integer.valueOf(this.f6792b.a(0, ((Integer) obj).intValue()));
            default:
                return new q1.n((this.f6792b.a(0, (int) (((q1.r) obj).f54258a & 4294967295L)) & 4294967295L) | (0 << 32));
        }
    }
}
