package Mk;

import ak.InterfaceC1191j;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import o4.C4488a;
import uk.G;

/* loaded from: classes4.dex */
public final class p extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10405c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f10406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f10407e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Serializable f10408f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, boolean z5, G g8) {
        super(0);
        this.f10407e = sVar;
        this.f10406d = z5;
        this.f10408f = g8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List list;
        switch (this.f10405c) {
            case 0:
                s sVar = (s) this.f10407e;
                B9.g gVar = sVar.f10419a;
                i iVar = (i) gVar.f1728b;
                v a2 = sVar.a((InterfaceC1191j) gVar.f1730d);
                if (a2 != null) {
                    boolean z5 = this.f10406d;
                    G g8 = (G) this.f10408f;
                    list = z5 ? CollectionsKt.G0(iVar.f10376e.d(a2, g8)) : CollectionsKt.G0(iVar.f10376e.h(a2, g8));
                } else {
                    list = null;
                }
                return list == null ? CollectionsKt.emptyList() : list;
            default:
                if (this.f10406d) {
                    m4.d dVar = (m4.d) this.f10407e;
                    String str = (String) this.f10408f;
                    C4488a c4488a = dVar.f51639a;
                    synchronized (c4488a.f53394c) {
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(boolean z5, m4.d dVar, String str) {
        super(0);
        this.f10406d = z5;
        this.f10407e = dVar;
        this.f10408f = str;
    }
}
