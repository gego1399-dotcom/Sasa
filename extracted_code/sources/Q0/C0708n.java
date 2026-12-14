package Q0;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* renamed from: Q0.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0708n extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12637c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0709o[] f12638d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0708n(C0709o[] c0709oArr, int i10) {
        super(2);
        this.f12637c = i10;
        this.f12638d = c0709oArr;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12637c) {
            case 0:
                return Float.valueOf(j0.d((a0) obj, true, this.f12638d, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(j0.d((a0) obj, false, this.f12638d, ((Number) obj2).floatValue()));
        }
    }
}
