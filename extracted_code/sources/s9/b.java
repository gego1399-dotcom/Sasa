package S9;

import android.content.Context;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15056a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15057b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f15058c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f15059d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f15060e;

    public /* synthetic */ b(String str, f fVar, Context context, int i10, int i11) {
        this.f15056a = i11;
        this.f15057b = str;
        this.f15058c = fVar;
        this.f15059d = context;
        this.f15060e = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f15056a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                kc.d.a(this.f15057b, this.f15058c, this.f15059d, interfaceC3500o, C3474b.t(this.f15060e | 1));
                break;
            default:
                kc.d.c(this.f15057b, this.f15058c, this.f15059d, interfaceC3500o, C3474b.t(this.f15060e | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
