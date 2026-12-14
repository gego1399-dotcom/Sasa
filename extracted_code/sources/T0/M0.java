package T0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class M0 extends Lambda implements Function0 {

    /* renamed from: d, reason: collision with root package name */
    public static final M0 f15263d;

    /* renamed from: e, reason: collision with root package name */
    public static final M0 f15264e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15265c;

    static {
        int i10 = 0;
        f15263d = new M0(i10, 0);
        f15264e = new M0(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M0(int i10, int i11) {
        super(i10);
        this.f15265c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f15265c) {
            case 0:
                return null;
            default:
                return Boolean.FALSE;
        }
    }
}
