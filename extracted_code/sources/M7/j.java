package m7;

import com.checkout.components.interfaces.model.DisplayCvvConfiguration;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.text.Regex;

/* loaded from: classes3.dex */
public final class j extends Cj.i implements Kj.q {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ boolean f51664j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ boolean f51665k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ boolean f51666l;
    public /* synthetic */ boolean m;
    public /* synthetic */ boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ O7.g f51667o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(O7.g gVar, Continuation continuation) {
        super(6, continuation);
        this.f51667o = gVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        boolean z5 = this.f51664j;
        boolean z6 = this.f51665k;
        boolean z10 = this.f51666l;
        boolean z11 = this.m;
        boolean z12 = this.n;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        DisplayCvvConfiguration a2 = this.f51667o.a();
        Regex regex = R7.b.f13785a;
        if (a2 == null) {
            a2 = DisplayCvvConfiguration.SHOW;
        }
        boolean z13 = false;
        boolean z14 = !(a2 == DisplayCvvConfiguration.SHOW || z12) || z11;
        if (z5 && z6 && z10 && z14) {
            z13 = true;
        }
        return Boolean.valueOf(z13);
    }
}
