package Hk;

import Km.f;
import ak.InterfaceC1186e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import xj.C5218b;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class a implements e {

    /* renamed from: b, reason: collision with root package name */
    public final List f6681b;

    public a(List inner) {
        Intrinsics.d(inner, "inner");
        this.f6681b = inner;
    }

    public final void a(f _context_receiver_0, InterfaceC1186e thisDescriptor, ArrayList arrayList) {
        Intrinsics.d(_context_receiver_0, "_context_receiver_0");
        Intrinsics.d(thisDescriptor, "thisDescriptor");
        Iterator it = this.f6681b.iterator();
        while (it.hasNext()) {
            ((a) ((e) it.next())).a(_context_receiver_0, thisDescriptor, arrayList);
        }
    }

    public final void b(f _context_receiver_0, InterfaceC1186e thisDescriptor, C5435f name, ArrayList arrayList) {
        Intrinsics.d(_context_receiver_0, "_context_receiver_0");
        Intrinsics.d(thisDescriptor, "thisDescriptor");
        Intrinsics.d(name, "name");
        Iterator it = this.f6681b.iterator();
        while (it.hasNext()) {
            ((a) ((e) it.next())).b(_context_receiver_0, thisDescriptor, name, arrayList);
        }
    }

    public final void c(f _context_receiver_0, InterfaceC1186e thisDescriptor, C5435f name, C5218b c5218b) {
        Intrinsics.d(_context_receiver_0, "_context_receiver_0");
        Intrinsics.d(thisDescriptor, "thisDescriptor");
        Intrinsics.d(name, "name");
        Iterator it = this.f6681b.iterator();
        while (it.hasNext()) {
            ((a) ((e) it.next())).c(_context_receiver_0, thisDescriptor, name, c5218b);
        }
    }

    public final void d(f _context_receiver_0, InterfaceC1186e thisDescriptor, C5435f name, ArrayList arrayList) {
        Intrinsics.d(_context_receiver_0, "_context_receiver_0");
        Intrinsics.d(thisDescriptor, "thisDescriptor");
        Intrinsics.d(name, "name");
        Iterator it = this.f6681b.iterator();
        while (it.hasNext()) {
            ((a) ((e) it.next())).d(_context_receiver_0, thisDescriptor, name, arrayList);
        }
    }

    public final ArrayList e(f _context_receiver_0, InterfaceC1186e thisDescriptor) {
        Intrinsics.d(_context_receiver_0, "_context_receiver_0");
        Intrinsics.d(thisDescriptor, "thisDescriptor");
        List list = this.f6681b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((a) ((e) it.next())).e(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    public final ArrayList f(f _context_receiver_0, InterfaceC1186e thisDescriptor) {
        Intrinsics.d(_context_receiver_0, "_context_receiver_0");
        Intrinsics.d(thisDescriptor, "thisDescriptor");
        List list = this.f6681b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((a) ((e) it.next())).f(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    public final ArrayList g(f _context_receiver_0, InterfaceC1186e thisDescriptor) {
        Intrinsics.d(_context_receiver_0, "_context_receiver_0");
        Intrinsics.d(thisDescriptor, "thisDescriptor");
        List list = this.f6681b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((a) ((e) it.next())).g(_context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }
}
