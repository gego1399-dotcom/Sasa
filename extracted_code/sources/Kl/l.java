package Kl;

import Gl.C0404a;
import Gl.C0410g;
import Gl.C0419p;
import Rd.A0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class l extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0410g f9325c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0419p f9326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0404a f9327e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(C0410g c0410g, C0419p c0419p, C0404a c0404a) {
        super(0);
        this.f9325c = c0410g;
        this.f9326d = c0419p;
        this.f9327e = c0404a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        A0 a02 = this.f9325c.f5915b;
        Intrinsics.checkNotNull(a02);
        return a02.m(this.f9327e.f5890h.f5984d, this.f9326d.a());
    }
}
