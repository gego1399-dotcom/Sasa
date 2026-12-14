package a1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: a1.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1112l extends Lambda implements Function0 {

    /* renamed from: d, reason: collision with root package name */
    public static final C1112l f19659d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1112l f19660e;

    /* renamed from: f, reason: collision with root package name */
    public static final C1112l f19661f;

    /* renamed from: g, reason: collision with root package name */
    public static final C1112l f19662g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19663c;

    static {
        int i10 = 0;
        f19659d = new C1112l(i10, 0);
        f19660e = new C1112l(i10, 1);
        f19661f = new C1112l(i10, 2);
        f19662g = new C1112l(i10, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1112l(int i10, int i11) {
        super(i10);
        this.f19663c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f19663c) {
            case 0:
                return null;
            case 1:
                return Float.valueOf(BitmapDescriptorFactory.HUE_RED);
            case 2:
                return Float.valueOf(BitmapDescriptorFactory.HUE_RED);
            default:
                return Boolean.FALSE;
        }
    }
}
