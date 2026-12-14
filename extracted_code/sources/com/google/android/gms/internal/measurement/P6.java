package com.google.android.gms.internal.measurement;

import S0.C0871h0;
import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import md.C4243t;
import md.InterfaceC4223A;

/* loaded from: classes3.dex */
public final /* synthetic */ class P6 implements InterfaceC4223A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29923a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f29924b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f29925c;

    public /* synthetic */ P6(int i10, Object obj, Object obj2) {
        this.f29923a = i10;
        this.f29924b = obj;
        this.f29925c = obj2;
    }

    @Override // md.InterfaceC4223A
    public final ListenableFuture apply(Object obj) {
        switch (this.f29923a) {
            case 0:
                S6 s6 = (S6) this.f29924b;
                return ((U5) s6.f29964d.get()).e(new R6(s6, (X6) this.f29925c));
            case 1:
                List list = (List) this.f29924b;
                Q7 q72 = (Q7) obj;
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    throw Rh.C.h(it);
                }
                J7 j72 = new J7(this, arrayList, size);
                int i10 = AbstractC2332v8.f30472a;
                int i11 = 4;
                P6 p62 = new P6(i11, AbstractC2173f8.a(), j72);
                md.D d7 = md.D.f51784a;
                return md.M.e(md.M.d(md.M.e(md.M.c(q72.f29941a.f29790e.Y()), new P6(i11, AbstractC2173f8.a(), new P6(3, q72, p62)), d7), new gd.f(), d7), new P6(i11, AbstractC2173f8.a(), new J7(this, size, arrayList)), d7);
            case 2:
                C0871h0 c0871h0 = (C0871h0) this.f29924b;
                C4243t c4243t = (C4243t) this.f29925c;
                c0871h0.u((Uri) md.M.a((ListenableFuture) c0871h0.f14816c), obj);
                synchronized (c0871h0.f14822i) {
                    c0871h0.f14824k = c4243t;
                }
                return md.M.b(obj);
            case 3:
                return ((Q7) this.f29924b).f29941a.f29788c.s((P6) this.f29925c, md.D.f51784a);
            default:
                InterfaceC2312t8 interfaceC2312t8 = (InterfaceC2312t8) this.f29924b;
                Intrinsics.checkNotNull(interfaceC2312t8);
                InterfaceC2312t8 b7 = AbstractC2173f8.b(AbstractC2173f8.c(), interfaceC2312t8);
                try {
                    ListenableFuture apply = ((InterfaceC4223A) this.f29925c).apply(obj);
                    if (apply != null) {
                        return apply;
                    }
                    throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
                } finally {
                }
        }
    }

    public String toString() {
        switch (this.f29923a) {
            case 4:
                InterfaceC4223A interfaceC4223A = (InterfaceC4223A) this.f29925c;
                StringBuilder sb2 = new StringBuilder(interfaceC4223A.toString().length() + 14);
                sb2.append("propagating=[");
                sb2.append(interfaceC4223A);
                sb2.append("]");
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
