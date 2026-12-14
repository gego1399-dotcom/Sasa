package bk;

import Qk.Y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* renamed from: bk.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1540l implements InterfaceC1536h {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1536h f23186a;

    /* renamed from: b, reason: collision with root package name */
    public final Y f23187b;

    public C1540l(InterfaceC1536h interfaceC1536h, Y y6) {
        this.f23186a = interfaceC1536h;
        this.f23187b = y6;
    }

    @Override // bk.InterfaceC1536h
    public final InterfaceC1530b E0(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        if (((Boolean) this.f23187b.invoke(fqName)).booleanValue()) {
            return this.f23186a.E0(fqName);
        }
        return null;
    }

    @Override // bk.InterfaceC1536h
    public final boolean isEmpty() {
        InterfaceC1536h interfaceC1536h = this.f23186a;
        if ((interfaceC1536h instanceof Collection) && ((Collection) interfaceC1536h).isEmpty()) {
            return false;
        }
        Iterator it = interfaceC1536h.iterator();
        while (it.hasNext()) {
            C5432c c2 = ((InterfaceC1530b) it.next()).c();
            if (c2 != null && ((Boolean) this.f23187b.invoke(c2)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f23186a) {
            C5432c c2 = ((InterfaceC1530b) obj).c();
            if (c2 != null && ((Boolean) this.f23187b.invoke(c2)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    @Override // bk.InterfaceC1536h
    public final boolean y0(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        if (((Boolean) this.f23187b.invoke(fqName)).booleanValue()) {
            return this.f23186a.y0(fqName);
        }
        return false;
    }
}
