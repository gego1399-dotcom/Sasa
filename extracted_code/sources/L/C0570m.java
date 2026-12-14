package L;

import java.util.Comparator;

/* renamed from: L.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0570m implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9477a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.layout.e f9478b;

    public /* synthetic */ C0570m(androidx.compose.foundation.lazy.layout.e eVar, int i10) {
        this.f9477a = i10;
        this.f9478b = eVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f9477a) {
            case 0:
                Object obj3 = ((K.o) obj).f8732i;
                androidx.compose.foundation.lazy.layout.e eVar = this.f9478b;
                return P4.y.D(Integer.valueOf(eVar.a(obj3)), Integer.valueOf(eVar.a(((K.o) obj2).f8732i)));
            case 1:
                Object obj4 = ((K.o) obj).f8732i;
                androidx.compose.foundation.lazy.layout.e eVar2 = this.f9478b;
                return P4.y.D(Integer.valueOf(eVar2.a(obj4)), Integer.valueOf(eVar2.a(((K.o) obj2).f8732i)));
            case 2:
                Object obj5 = ((K.o) obj2).f8732i;
                androidx.compose.foundation.lazy.layout.e eVar3 = this.f9478b;
                return P4.y.D(Integer.valueOf(eVar3.a(obj5)), Integer.valueOf(eVar3.a(((K.o) obj).f8732i)));
            default:
                Object obj6 = ((K.o) obj2).f8732i;
                androidx.compose.foundation.lazy.layout.e eVar4 = this.f9478b;
                return P4.y.D(Integer.valueOf(eVar4.a(obj6)), Integer.valueOf(eVar4.a(((K.o) obj).f8732i)));
        }
    }
}
