package nh;

import A.B;
import Em.X;
import com.huawei.hms.actions.SearchIntents;
import io.flutter.plugin.common.MethodCall;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oh.C4523a;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53079a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MethodCall f53080b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f53081c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f53082d;

    public /* synthetic */ l(MethodCall methodCall, io.flutter.plugin.common.a aVar, e eVar) {
        this.f53079a = 4;
        this.f53082d = eVar;
        this.f53080b = methodCall;
        this.f53081c = aVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f53079a;
        final int i11 = 3;
        final int i12 = 2;
        final int i13 = 1;
        final int i14 = 0;
        io.flutter.plugin.common.a aVar = this.f53081c;
        MethodCall methodCall = this.f53080b;
        final e eVar = this.f53082d;
        switch (i10) {
            case 0:
                HashMap hashMap = p.f53098c;
                final oh.c cVar = new oh.c(methodCall, aVar);
                eVar.l(cVar, new Runnable() { // from class: nh.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i12) {
                            case 0:
                                eVar.e(cVar);
                                break;
                            case 1:
                                eVar.f(cVar);
                                break;
                            case 2:
                                eVar.d(cVar);
                                break;
                            default:
                                oh.c cVar2 = cVar;
                                Object V10 = cVar2.V("inTransaction");
                                Boolean bool = V10 instanceof Boolean ? (Boolean) V10 : null;
                                boolean z5 = Boolean.TRUE.equals(bool) && cVar2.e0() && ((Integer) cVar2.V("transactionId")) == null;
                                e eVar2 = eVar;
                                if (z5) {
                                    int i15 = eVar2.f53055k + 1;
                                    eVar2.f53055k = i15;
                                    eVar2.f53056l = Integer.valueOf(i15);
                                }
                                if (!eVar2.g(cVar2)) {
                                    if (z5) {
                                        eVar2.f53056l = null;
                                        break;
                                    }
                                } else if (!z5) {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar2.f53056l = null;
                                    }
                                    cVar2.success(null);
                                    break;
                                } else {
                                    HashMap hashMap2 = new HashMap();
                                    hashMap2.put("transactionId", eVar2.f53056l);
                                    cVar2.success(hashMap2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                HashMap hashMap2 = p.f53098c;
                final oh.c cVar2 = new oh.c(methodCall, aVar);
                eVar.l(cVar2, new Runnable() { // from class: nh.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i14) {
                            case 0:
                                eVar.e(cVar2);
                                break;
                            case 1:
                                eVar.f(cVar2);
                                break;
                            case 2:
                                eVar.d(cVar2);
                                break;
                            default:
                                oh.c cVar22 = cVar2;
                                Object V10 = cVar22.V("inTransaction");
                                Boolean bool = V10 instanceof Boolean ? (Boolean) V10 : null;
                                boolean z5 = Boolean.TRUE.equals(bool) && cVar22.e0() && ((Integer) cVar22.V("transactionId")) == null;
                                e eVar2 = eVar;
                                if (z5) {
                                    int i15 = eVar2.f53055k + 1;
                                    eVar2.f53055k = i15;
                                    eVar2.f53056l = Integer.valueOf(i15);
                                }
                                if (!eVar2.g(cVar22)) {
                                    if (z5) {
                                        eVar2.f53056l = null;
                                        break;
                                    }
                                } else if (!z5) {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar2.f53056l = null;
                                    }
                                    cVar22.success(null);
                                    break;
                                } else {
                                    HashMap hashMap22 = new HashMap();
                                    hashMap22.put("transactionId", eVar2.f53056l);
                                    cVar22.success(hashMap22);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 2:
                HashMap hashMap3 = p.f53098c;
                final oh.c cVar3 = new oh.c(methodCall, aVar);
                eVar.l(cVar3, new Runnable() { // from class: nh.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i11) {
                            case 0:
                                eVar.e(cVar3);
                                break;
                            case 1:
                                eVar.f(cVar3);
                                break;
                            case 2:
                                eVar.d(cVar3);
                                break;
                            default:
                                oh.c cVar22 = cVar3;
                                Object V10 = cVar22.V("inTransaction");
                                Boolean bool = V10 instanceof Boolean ? (Boolean) V10 : null;
                                boolean z5 = Boolean.TRUE.equals(bool) && cVar22.e0() && ((Integer) cVar22.V("transactionId")) == null;
                                e eVar2 = eVar;
                                if (z5) {
                                    int i15 = eVar2.f53055k + 1;
                                    eVar2.f53055k = i15;
                                    eVar2.f53056l = Integer.valueOf(i15);
                                }
                                if (!eVar2.g(cVar22)) {
                                    if (z5) {
                                        eVar2.f53056l = null;
                                        break;
                                    }
                                } else if (!z5) {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar2.f53056l = null;
                                    }
                                    cVar22.success(null);
                                    break;
                                } else {
                                    HashMap hashMap22 = new HashMap();
                                    hashMap22.put("transactionId", eVar2.f53056l);
                                    cVar22.success(hashMap22);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                HashMap hashMap4 = p.f53098c;
                final oh.c cVar4 = new oh.c(methodCall, aVar);
                eVar.l(cVar4, new Runnable() { // from class: nh.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i13) {
                            case 0:
                                eVar.e(cVar4);
                                break;
                            case 1:
                                eVar.f(cVar4);
                                break;
                            case 2:
                                eVar.d(cVar4);
                                break;
                            default:
                                oh.c cVar22 = cVar4;
                                Object V10 = cVar22.V("inTransaction");
                                Boolean bool = V10 instanceof Boolean ? (Boolean) V10 : null;
                                boolean z5 = Boolean.TRUE.equals(bool) && cVar22.e0() && ((Integer) cVar22.V("transactionId")) == null;
                                e eVar2 = eVar;
                                if (z5) {
                                    int i15 = eVar2.f53055k + 1;
                                    eVar2.f53055k = i15;
                                    eVar2.f53056l = Integer.valueOf(i15);
                                }
                                if (!eVar2.g(cVar22)) {
                                    if (z5) {
                                        eVar2.f53056l = null;
                                        break;
                                    }
                                } else if (!z5) {
                                    if (Boolean.FALSE.equals(bool)) {
                                        eVar2.f53056l = null;
                                    }
                                    cVar22.success(null);
                                    break;
                                } else {
                                    HashMap hashMap22 = new HashMap();
                                    hashMap22.put("transactionId", eVar2.f53056l);
                                    cVar22.success(hashMap22);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                HashMap hashMap5 = p.f53098c;
                Boolean bool = Boolean.TRUE;
                boolean equals = bool.equals(methodCall.a("noResult"));
                boolean equals2 = bool.equals(methodCall.a("continueOnError"));
                List list = (List) methodCall.a("operations");
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C4523a c4523a = new C4523a((Map) it.next(), equals);
                    String X10 = c4523a.X();
                    X10.getClass();
                    char c2 = 65535;
                    switch (X10.hashCode()) {
                        case -1319569547:
                            if (X10.equals("execute")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case -1183792455:
                            if (X10.equals("insert")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case -838846263:
                            if (X10.equals("update")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 107944136:
                            if (X10.equals(SearchIntents.EXTRA_QUERY)) {
                                c2 = 3;
                                break;
                            }
                            break;
                    }
                    X x10 = c4523a.f53531d;
                    switch (c2) {
                        case 0:
                            if (!eVar.g(c4523a)) {
                                if (!equals2) {
                                    aVar.error((String) x10.f4419c, (String) x10.f4420d, x10.f4421e);
                                    break;
                                } else {
                                    c4523a.X0(arrayList);
                                    break;
                                }
                            } else {
                                c4523a.success(null);
                                c4523a.Y0(arrayList);
                                break;
                            }
                        case 1:
                            if (!eVar.d(c4523a)) {
                                if (!equals2) {
                                    aVar.error((String) x10.f4419c, (String) x10.f4420d, x10.f4421e);
                                    break;
                                } else {
                                    c4523a.X0(arrayList);
                                    break;
                                }
                            } else {
                                c4523a.Y0(arrayList);
                                break;
                            }
                        case 2:
                            if (!eVar.f(c4523a)) {
                                if (!equals2) {
                                    aVar.error((String) x10.f4419c, (String) x10.f4420d, x10.f4421e);
                                    break;
                                } else {
                                    c4523a.X0(arrayList);
                                    break;
                                }
                            } else {
                                c4523a.Y0(arrayList);
                                break;
                            }
                        case 3:
                            if (!eVar.e(c4523a)) {
                                if (!equals2) {
                                    aVar.error((String) x10.f4419c, (String) x10.f4420d, x10.f4421e);
                                    break;
                                } else {
                                    c4523a.X0(arrayList);
                                    break;
                                }
                            } else {
                                c4523a.Y0(arrayList);
                                break;
                            }
                        default:
                            aVar.error("bad_param", B.m("Batch method '", X10, "' not supported"), null);
                            break;
                    }
                }
                if (!equals) {
                    aVar.success(arrayList);
                    break;
                } else {
                    aVar.success(null);
                    break;
                }
        }
    }

    public /* synthetic */ l(MethodCall methodCall, io.flutter.plugin.common.a aVar, e eVar, int i10) {
        this.f53079a = i10;
        this.f53080b = methodCall;
        this.f53081c = aVar;
        this.f53082d = eVar;
    }
}
