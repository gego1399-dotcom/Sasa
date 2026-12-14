package T0;

import android.graphics.Matrix;
import android.view.View;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* renamed from: T0.r0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0925r0 extends Lambda implements Function2 {

    /* renamed from: d, reason: collision with root package name */
    public static final C0925r0 f15444d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0925r0 f15445e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15446c;

    static {
        int i10 = 2;
        f15444d = new C0925r0(i10, 0);
        f15445e = new C0925r0(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0925r0(int i10, int i11) {
        super(i10);
        this.f15446c = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f15446c) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Number) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (!c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    c3507s.Q();
                }
                break;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                break;
        }
        return Unit.INSTANCE;
    }
}
