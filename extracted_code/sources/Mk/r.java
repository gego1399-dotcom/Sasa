package Mk;

import Ak.AbstractC0105b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import uk.Z;

/* loaded from: classes4.dex */
public final class r extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f10413c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f10414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC0105b f10415e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10416f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f10417g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Z f10418h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, v vVar, AbstractC0105b abstractC0105b, int i10, int i11, Z z5) {
        super(0);
        this.f10413c = sVar;
        this.f10414d = vVar;
        this.f10415e = abstractC0105b;
        this.f10416f = i10;
        this.f10417g = i11;
        this.f10418h = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return CollectionsKt.G0(((i) this.f10413c.f10419a.f1728b).f10376e.o(this.f10414d, this.f10415e, this.f10416f, this.f10417g, this.f10418h));
    }
}
