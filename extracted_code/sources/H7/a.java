package H7;

import Cm.l;
import Hf.c;
import a.AbstractC1046a;
import com.bumptech.glide.d;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n7.InterfaceC4344b;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6187a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4344b f6188b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6189c;

    public /* synthetic */ a(InterfaceC4344b interfaceC4344b, String str, int i10, int i11) {
        this.f6187a = i11;
        this.f6188b = interfaceC4344b;
        this.f6189c = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f6187a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                Zl.b.a(this.f6188b, this.f6189c, interfaceC3500o, C3474b.t(1));
                break;
            case 1:
                AbstractC5192a.b(this.f6188b, this.f6189c, interfaceC3500o, C3474b.t(1));
                break;
            case 2:
                d.a(this.f6188b, this.f6189c, interfaceC3500o, C3474b.t(1));
                break;
            case 3:
                android.support.v4.media.session.a.a(this.f6188b, this.f6189c, interfaceC3500o, C3474b.t(1));
                break;
            case 4:
                kc.d.g(this.f6188b, this.f6189c, interfaceC3500o, C3474b.t(1));
                break;
            case 5:
                AbstractC1046a.d(this.f6188b, this.f6189c, interfaceC3500o, C3474b.t(1));
                break;
            case 6:
                l.h(this.f6188b, this.f6189c, interfaceC3500o, C3474b.t(1));
                break;
            default:
                c.h(this.f6188b, this.f6189c, interfaceC3500o, C3474b.t(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
