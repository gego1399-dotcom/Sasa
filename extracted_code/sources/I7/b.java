package I7;

import com.checkout.components.ui.model.CardScheme;
import h0.C3474b;
import h0.InterfaceC3500o;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7591a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f7592b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f7593c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7595e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7596f;

    public /* synthetic */ b(String str, c9.d dVar, long j10, InterfaceC4837r interfaceC4837r, Function0 function0, int i10) {
        this.f7594d = str;
        this.f7595e = dVar;
        this.f7592b = j10;
        this.f7593c = interfaceC4837r;
        this.f7596f = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7591a) {
            case 0:
                ((Integer) obj2).getClass();
                int t9 = C3474b.t(7);
                Hf.c.d(this.f7593c, (Map) this.f7594d, (Function1) this.f7595e, (CardScheme) this.f7596f, this.f7592b, (InterfaceC3500o) obj, t9);
                break;
            default:
                ((Integer) obj2).getClass();
                int t10 = C3474b.t(27649);
                com.bumptech.glide.c.e((String) this.f7594d, (c9.d) this.f7595e, this.f7592b, this.f7593c, (Function0) this.f7596f, (InterfaceC3500o) obj, t10);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ b(InterfaceC4837r interfaceC4837r, Map map, Function1 function1, CardScheme cardScheme, long j10, int i10) {
        this.f7593c = interfaceC4837r;
        this.f7594d = map;
        this.f7595e = function1;
        this.f7596f = cardScheme;
        this.f7592b = j10;
    }
}
