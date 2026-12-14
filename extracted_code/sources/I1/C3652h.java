package i1;

import Ak.C0111h;
import d1.C2836g;
import d1.L;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: i1.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3652h {

    /* renamed from: a, reason: collision with root package name */
    public w f46608a;

    /* renamed from: b, reason: collision with root package name */
    public C2.r f46609b;

    /* JADX WARN: Multi-variable type inference failed */
    public final w a(List list) {
        InterfaceC3651g interfaceC3651g;
        try {
            int size = list.size();
            int i10 = 0;
            L l10 = null;
            while (i10 < size) {
                try {
                    interfaceC3651g = (InterfaceC3651g) list.get(i10);
                } catch (Exception e10) {
                    e = e10;
                    r1 = l10;
                }
                try {
                    interfaceC3651g.a(this.f46609b);
                    i10++;
                    l10 = interfaceC3651g;
                } catch (Exception e11) {
                    e = e11;
                    r1 = interfaceC3651g;
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                    sb3.append(((C0111h) this.f46609b.f2376f).l());
                    sb3.append(", composition=");
                    sb3.append(this.f46609b.f());
                    sb3.append(", selection=");
                    C2.r rVar = this.f46609b;
                    sb3.append((Object) L.h(d1.D.b(rVar.f2372b, rVar.f2373c)));
                    sb3.append("):");
                    sb2.append(sb3.toString());
                    sb2.append('\n');
                    CollectionsKt.S(list, sb2, "\n", null, null, new W7.p(18, r1, this), 60);
                    String sb4 = sb2.toString();
                    Intrinsics.c(sb4, "toString(...)");
                    throw new RuntimeException(sb4, e);
                }
            }
            C2.r rVar2 = this.f46609b;
            rVar2.getClass();
            C2836g c2836g = new C2836g(((C0111h) rVar2.f2376f).toString());
            C2.r rVar3 = this.f46609b;
            long b7 = d1.D.b(rVar3.f2372b, rVar3.f2373c);
            r1 = L.g(this.f46608a.f46638b) ? null : new L(b7);
            w wVar = new w(c2836g, r1 != null ? r1.f41647a : d1.D.b(L.e(b7), L.f(b7)), this.f46609b.f());
            this.f46608a = wVar;
            return wVar;
        } catch (Exception e12) {
            e = e12;
        }
    }
}
