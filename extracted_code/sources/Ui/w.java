package ui;

import Fi.AbstractC0381f;
import Fi.C0382g;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Bi.c f55940j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f55941k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f55942l;
    public final /* synthetic */ Charset m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String str, Charset charset, Continuation continuation) {
        super(3, continuation);
        this.f55942l = str;
        this.m = charset;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        w wVar = new w(this.f55942l, this.m, (Continuation) obj3);
        wVar.f55940j = (Bi.c) obj;
        wVar.f55941k = obj2;
        return wVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Charset charset;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        Bi.c cVar = this.f55940j;
        Object obj2 = this.f55941k;
        Am.b bVar = z.f55947a;
        Fi.q qVar = cVar.f2039c;
        Fi.D d7 = cVar.f2037a;
        List list = Fi.t.f5242a;
        if (qVar.A2("Accept-Charset") == null) {
            Am.b bVar2 = z.f55947a;
            StringBuilder sb2 = new StringBuilder("Adding Accept-Charset=");
            String value = this.f55942l;
            sb2.append(value);
            sb2.append(" to ");
            sb2.append(d7);
            bVar2.r(sb2.toString());
            Fi.q qVar2 = cVar.f2039c;
            qVar2.getClass();
            Intrinsics.d(value, "value");
            qVar2.L2(value);
            List z22 = qVar2.z2("Accept-Charset");
            z22.clear();
            z22.add(value);
        }
        if (!(obj2 instanceof String)) {
            return null;
        }
        C0382g o3 = jc.g.o(cVar);
        if (o3 != null && !Intrinsics.areEqual(o3.f5225d, AbstractC0381f.f5222a.f5225d)) {
            return null;
        }
        String str = (String) obj2;
        C0382g c0382g = o3 == null ? AbstractC0381f.f5222a : o3;
        if (o3 == null || (charset = im.c.j(o3)) == null) {
            charset = this.m;
        }
        z.f55947a.r("Sending request body to " + d7 + " as text/plain with charset " + charset);
        Intrinsics.d(c0382g, "<this>");
        Intrinsics.d(charset, "charset");
        return new Ii.f(str, c0382g.v(com.bumptech.glide.c.x(charset)));
    }
}
