package Q0;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class r0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12661c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0709o[] f12662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(C0709o[] c0709oArr, int i10) {
        super(2);
        this.f12661c = i10;
        this.f12662d = c0709oArr;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12661c) {
            case 0:
                return Float.valueOf(j0.d((a0) obj, true, this.f12662d, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(j0.d((a0) obj, false, this.f12662d, ((Number) obj2).floatValue()));
        }
    }
}
