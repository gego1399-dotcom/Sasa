package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.os.Process;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import hd.AbstractC3588u;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;
import md.C4224B;
import md.InterfaceC4223A;
import md.InterfaceC4249z;
import tc.InterfaceC4867c;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class M2 implements InterfaceC4867c, InterfaceC2272p7, InterfaceC4249z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29819a;

    /* renamed from: b, reason: collision with root package name */
    public Object f29820b;

    /* renamed from: c, reason: collision with root package name */
    public Object f29821c;

    public /* synthetic */ M2(int i10, Object obj, Object obj2) {
        this.f29819a = i10;
        this.f29820b = obj;
        this.f29821c = obj2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2272p7
    public Object a(i9 i9Var) {
        Uri uri = (Uri) i9Var.f30260d;
        AtomicLong atomicLong = G7.f29699a;
        int myPid = Process.myPid();
        long id2 = Thread.currentThread().getId();
        long currentTimeMillis = System.currentTimeMillis();
        long andIncrement = G7.f29699a.getAndIncrement();
        int length = String.valueOf(myPid).length();
        StringBuilder sb2 = new StringBuilder(length + 15 + String.valueOf(id2).length() + 1 + String.valueOf(currentTimeMillis).length() + 1 + String.valueOf(andIncrement).length());
        sb2.append(".mobstore_tmp-");
        sb2.append(myPid);
        sb2.append("-");
        sb2.append(id2);
        A.B.y(sb2, "-", currentTimeMillis, "-");
        sb2.append(andIncrement);
        Uri build = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(sb2.toString())).build();
        H7 h72 = (H7) i9Var.f30257a;
        ArrayList c2 = i9Var.c(h72.e(build));
        M2[] m2Arr = (M2[]) this.f29821c;
        if (m2Arr != null) {
            m2Arr[0].c(c2);
        }
        try {
            OutputStream outputStream = (OutputStream) c2.get(0);
            try {
                M m = (M) this.f29820b;
                m.getClass();
                AbstractC2245n0 abstractC2245n0 = (AbstractC2245n0) m;
                int l10 = abstractC2245n0.l();
                boolean z5 = AbstractC2135c0.f30164b;
                if (l10 > 4096) {
                    l10 = 4096;
                }
                C2125b0 c2125b0 = new C2125b0(outputStream, l10);
                abstractC2245n0.d(c2125b0);
                c2125b0.Q0();
                M2[] m2Arr2 = (M2[]) this.f29821c;
                if (m2Arr2 != null) {
                    M2 m22 = m2Arr2[0];
                    if (((B7) m22.f29821c) == null) {
                        throw new C2371z7("Cannot sync underlying stream");
                    }
                    ((OutputStream) m22.f29820b).flush();
                    ((B7) m22.f29821c).f29609a.getFD().sync();
                }
                outputStream.close();
                h72.g(build, uri);
                return null;
            } finally {
            }
        } catch (Exception e10) {
            try {
                h72.f(build);
            } catch (FileNotFoundException unused) {
            }
            if (e10 instanceof IOException) {
                throw ((IOException) e10);
            }
            throw new IOException(e10);
        }
    }

    public void b(L2 l22) {
        Iterator it = l22.f29810a.iterator();
        while (it.hasNext()) {
            ((HashMap) this.f29820b).put(Integer.valueOf(((P2) it.next()).f29922a).toString(), l22);
        }
    }

    public void c(ArrayList arrayList) {
        OutputStream outputStream = (OutputStream) AbstractC3588u.i(arrayList);
        if (outputStream instanceof B7) {
            this.f29821c = (B7) outputStream;
            this.f29820b = (OutputStream) arrayList.get(0);
        }
    }

    @Override // md.InterfaceC4249z
    public ListenableFuture call() {
        switch (this.f29819a) {
            case 4:
                K7 k72 = (K7) this.f29821c;
                String valueOf = String.valueOf(k72.f29786a);
                L7 l72 = k72.f29793h;
                String concat = "Initialize ".concat(valueOf);
                l72.getClass();
                RunnableC2243m8 a2 = L7.a(concat);
                try {
                    synchronized (k72.f29792g) {
                        try {
                            if (((List) this.f29820b) == null) {
                                this.f29820b = k72.f29794i;
                                k72.f29794i = Collections.EMPTY_LIST;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    ArrayList arrayList = new ArrayList(((List) this.f29820b).size());
                    Q7 q72 = new Q7((K7) this.f29821c);
                    Iterator it = ((List) this.f29820b).iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList.add(((InterfaceC4223A) it.next()).apply(q72));
                        } catch (Exception e10) {
                            arrayList.add(new md.O(e10));
                        }
                    }
                    hd.J B10 = hd.J.B(arrayList);
                    CallableC2114a callableC2114a = new CallableC2114a(2, this);
                    md.C c2 = new md.C(B10, true);
                    c2.n = new C4224B(c2, callableC2114a);
                    c2.r();
                    a2.a(c2);
                    a2.close();
                    return c2;
                } catch (Throwable th3) {
                    try {
                        a2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                InterfaceC2312t8 interfaceC2312t8 = (InterfaceC2312t8) this.f29820b;
                Intrinsics.checkNotNull(interfaceC2312t8);
                C2302s8 c4 = AbstractC2173f8.c();
                InterfaceC2312t8 b7 = AbstractC2173f8.b(c4, interfaceC2312t8);
                try {
                    ListenableFuture call = ((InterfaceC4249z) this.f29821c).call();
                    AbstractC2173f8.b(c4, b7);
                    Intrinsics.c(call, "wrapInTrace(...)");
                    return call;
                } finally {
                }
        }
    }

    public G2 d(B.V0 v02, G2 g22) {
        K0.c.c0(v02);
        if (!(g22 instanceof H2)) {
            return g22;
        }
        H2 h22 = (H2) g22;
        ArrayList arrayList = h22.f29723b;
        String str = h22.f29722a;
        HashMap hashMap = (HashMap) this.f29820b;
        return (hashMap.containsKey(str) ? (L2) hashMap.get(str) : (L2) this.f29821c).a(str, v02, arrayList);
    }

    @Override // tc.InterfaceC4867c
    public Object e(Task task) {
        boolean z5 = task.i() instanceof UnsupportedApiCallException;
        N5 n52 = (N5) this.f29821c;
        C2230l5 c2230l5 = (C2230l5) this.f29820b;
        if (z5) {
            return c2230l5.c(n52.s());
        }
        if (!(task.i() instanceof Fb.c)) {
            return task;
        }
        Fb.c cVar = (Fb.c) task.i();
        cVar.getClass();
        return cVar.f5104a.f28743a == 29514 ? c2230l5.c(n52.s()) : task;
    }

    public void f(B.V0 v02, C5066c c5066c) {
        C2299s5 c2299s5 = new C2299s5(c5066c);
        TreeMap treeMap = (TreeMap) this.f29820b;
        for (Integer num : treeMap.keySet()) {
            C2124b clone = ((C2124b) c5066c.f56857c).clone();
            G2 b7 = ((F2) treeMap.get(num)).b(v02, Collections.singletonList(c2299s5));
            int Y10 = b7 instanceof C2305t1 ? K0.c.Y(((C2305t1) b7).f30427a.doubleValue()) : -1;
            if (Y10 == 2 || Y10 == -1) {
                c5066c.f56857c = clone;
            }
        }
        TreeMap treeMap2 = (TreeMap) this.f29821c;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            G2 b8 = ((F2) treeMap2.get((Integer) it.next())).b(v02, Collections.singletonList(c2299s5));
            if (b8 instanceof C2305t1) {
                K0.c.Y(((C2305t1) b8).f30427a.doubleValue());
            }
        }
    }

    public String toString() {
        switch (this.f29819a) {
            case 5:
                InterfaceC4249z interfaceC4249z = (InterfaceC4249z) this.f29821c;
                StringBuilder sb2 = new StringBuilder(interfaceC4249z.toString().length() + 14);
                sb2.append("propagating=[");
                sb2.append(interfaceC4249z);
                sb2.append("]");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public M2(M m) {
        this.f29819a = 3;
        this.f29820b = m;
    }

    public M2(int i10) {
        this.f29819a = i10;
        switch (i10) {
            case 2:
                break;
            case 6:
                this.f29820b = new TreeMap();
                this.f29821c = new TreeMap();
                break;
            default:
                this.f29820b = new HashMap();
                this.f29821c = new L2(6);
                L2 l22 = new L2(0);
                P2 p22 = P2.BITWISE_AND;
                ArrayList arrayList = l22.f29810a;
                arrayList.add(p22);
                arrayList.add(P2.BITWISE_LEFT_SHIFT);
                arrayList.add(P2.BITWISE_NOT);
                arrayList.add(P2.BITWISE_OR);
                arrayList.add(P2.BITWISE_RIGHT_SHIFT);
                arrayList.add(P2.BITWISE_UNSIGNED_RIGHT_SHIFT);
                arrayList.add(P2.BITWISE_XOR);
                b(l22);
                L2 l23 = new L2(1);
                P2 p23 = P2.EQUALS;
                ArrayList arrayList2 = l23.f29810a;
                arrayList2.add(p23);
                arrayList2.add(P2.GREATER_THAN);
                arrayList2.add(P2.GREATER_THAN_EQUALS);
                arrayList2.add(P2.IDENTITY_EQUALS);
                arrayList2.add(P2.IDENTITY_NOT_EQUALS);
                arrayList2.add(P2.LESS_THAN);
                arrayList2.add(P2.LESS_THAN_EQUALS);
                arrayList2.add(P2.NOT_EQUALS);
                b(l23);
                L2 l24 = new L2(2);
                P2 p24 = P2.APPLY;
                ArrayList arrayList3 = l24.f29810a;
                arrayList3.add(p24);
                arrayList3.add(P2.BLOCK);
                arrayList3.add(P2.BREAK);
                arrayList3.add(P2.CASE);
                arrayList3.add(P2.DEFAULT);
                arrayList3.add(P2.CONTINUE);
                arrayList3.add(P2.DEFINE_FUNCTION);
                arrayList3.add(P2.FN);
                arrayList3.add(P2.IF);
                arrayList3.add(P2.QUOTE);
                arrayList3.add(P2.RETURN);
                arrayList3.add(P2.SWITCH);
                arrayList3.add(P2.TERNARY);
                b(l24);
                L2 l25 = new L2(3);
                P2 p25 = P2.AND;
                ArrayList arrayList4 = l25.f29810a;
                arrayList4.add(p25);
                arrayList4.add(P2.NOT);
                arrayList4.add(P2.OR);
                b(l25);
                L2 l26 = new L2(4);
                P2 p26 = P2.FOR_IN;
                ArrayList arrayList5 = l26.f29810a;
                arrayList5.add(p26);
                arrayList5.add(P2.FOR_IN_CONST);
                arrayList5.add(P2.FOR_IN_LET);
                arrayList5.add(P2.FOR_LET);
                arrayList5.add(P2.FOR_OF);
                arrayList5.add(P2.FOR_OF_CONST);
                arrayList5.add(P2.FOR_OF_LET);
                arrayList5.add(P2.WHILE);
                b(l26);
                L2 l27 = new L2(5);
                P2 p27 = P2.ADD;
                ArrayList arrayList6 = l27.f29810a;
                arrayList6.add(p27);
                arrayList6.add(P2.DIVIDE);
                arrayList6.add(P2.MODULUS);
                arrayList6.add(P2.MULTIPLY);
                arrayList6.add(P2.NEGATE);
                arrayList6.add(P2.POST_DECREMENT);
                arrayList6.add(P2.POST_INCREMENT);
                arrayList6.add(P2.PRE_DECREMENT);
                arrayList6.add(P2.PRE_INCREMENT);
                arrayList6.add(P2.SUBTRACT);
                b(l27);
                L2 l28 = new L2(7);
                P2 p28 = P2.ASSIGN;
                ArrayList arrayList7 = l28.f29810a;
                arrayList7.add(p28);
                arrayList7.add(P2.CONST);
                arrayList7.add(P2.CREATE_ARRAY);
                arrayList7.add(P2.CREATE_OBJECT);
                arrayList7.add(P2.EXPRESSION_LIST);
                arrayList7.add(P2.GET);
                arrayList7.add(P2.GET_INDEX);
                arrayList7.add(P2.GET_PROPERTY);
                arrayList7.add(P2.NULL);
                arrayList7.add(P2.SET_PROPERTY);
                arrayList7.add(P2.TYPEOF);
                arrayList7.add(P2.UNDEFINED);
                arrayList7.add(P2.VAR);
                b(l28);
                break;
        }
    }

    public /* synthetic */ M2(K7 k72) {
        this.f29819a = 4;
        this.f29821c = k72;
    }
}
