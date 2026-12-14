package bk;

import ak.C1162F;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import rk.C4730b;
import zk.C5432c;

/* renamed from: bk.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1537i implements InterfaceC1536h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23179a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f23180b;

    public C1537i(int i10, List delegates) {
        this.f23179a = i10;
        switch (i10) {
            case 1:
                Intrinsics.d(delegates, "delegates");
                this.f23180b = delegates;
                break;
            default:
                this.f23180b = delegates;
                break;
        }
    }

    @Override // bk.InterfaceC1536h
    public final InterfaceC1530b E0(C5432c fqName) {
        switch (this.f23179a) {
            case 0:
                return Cm.l.v(this, fqName);
            case 1:
                Intrinsics.d(fqName, "fqName");
                return (InterfaceC1530b) al.m.g2(al.m.o2(CollectionsKt.A((List) this.f23180b), new C1162F(fqName, 1)));
            default:
                Intrinsics.d(fqName, "fqName");
                if (Intrinsics.areEqual(fqName, (C5432c) this.f23180b)) {
                    return C4730b.f54644a;
                }
                return null;
        }
    }

    @Override // bk.InterfaceC1536h
    public final boolean isEmpty() {
        switch (this.f23179a) {
            case 0:
                return ((List) this.f23180b).isEmpty();
            case 1:
                List list = (List) this.f23180b;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return true;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC1536h) it.next()).isEmpty()) {
                        return false;
                    }
                }
                return true;
            default:
                return false;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f23179a) {
            case 0:
                return ((List) this.f23180b).iterator();
            case 1:
                return new al.g(al.m.h2(CollectionsKt.A((List) this.f23180b), C1539k.f23185c));
            default:
                return CollectionsKt.emptyList().iterator();
        }
    }

    public String toString() {
        switch (this.f23179a) {
            case 0:
                return ((List) this.f23180b).toString();
            default:
                return super.toString();
        }
    }

    @Override // bk.InterfaceC1536h
    public final boolean y0(C5432c fqName) {
        switch (this.f23179a) {
            case 1:
                Intrinsics.d(fqName, "fqName");
                Iterator it = ((Iterable) CollectionsKt.A((List) this.f23180b).f20093b).iterator();
                while (it.hasNext()) {
                    if (((InterfaceC1536h) it.next()).y0(fqName)) {
                        break;
                    }
                }
                break;
        }
        return Cm.l.C(this, fqName);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1537i(InterfaceC1536h[] interfaceC1536hArr) {
        this(1, ArraysKt.k0(interfaceC1536hArr));
        this.f23179a = 1;
    }

    public C1537i(C5432c fqNameToMatch) {
        this.f23179a = 2;
        Intrinsics.d(fqNameToMatch, "fqNameToMatch");
        this.f23180b = fqNameToMatch;
    }
}
