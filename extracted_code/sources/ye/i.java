package Ye;

import cf.C1602a;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import io.flutter.plugin.platform.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes3.dex */
public final class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18767a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f18768b;

    /* renamed from: c, reason: collision with root package name */
    public y f18769c;

    /* renamed from: d, reason: collision with root package name */
    public cf.b f18770d;

    /* renamed from: e, reason: collision with root package name */
    public float f18771e;

    /* renamed from: f, reason: collision with root package name */
    public Runnable f18772f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f18773g;

    public /* synthetic */ i(a aVar, Set set, int i10) {
        this.f18767a = i10;
        this.f18773g = aVar;
        this.f18768b = set;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LatLngBounds a2;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z5;
        float f6;
        LatLngBounds a10;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z6;
        float f10;
        switch (this.f18767a) {
            case 0:
                k kVar = (k) this.f18773g;
                int i10 = kVar.f18790k;
                boolean z10 = kVar.f18783d;
                Set set = kVar.f18791l;
                Set unmodifiableSet = set != null ? Collections.unmodifiableSet(set) : Collections.EMPTY_SET;
                Set<We.a> set2 = this.f18768b;
                if ((set2 != null ? Collections.unmodifiableSet(set2) : Collections.EMPTY_SET).equals(unmodifiableSet)) {
                    ((A2.b) this.f18772f).run();
                    break;
                } else {
                    g gVar = new g(kVar);
                    k kVar2 = (k) gVar.f18764j;
                    float f11 = this.f18771e;
                    float f12 = kVar.n;
                    boolean z11 = f11 > f12;
                    float f13 = f11 - f12;
                    Set<h> set3 = kVar.f18787h;
                    try {
                        a2 = this.f18769c.k().f30796e;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        lc.e f14 = LatLngBounds.f();
                        f14.b(new LatLng(0.0d, 0.0d));
                        a2 = f14.a();
                    }
                    if (kVar.f18791l == null || !z10) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        for (We.a aVar : kVar.f18791l) {
                            if (aVar.getSize() >= i10 && a2.R(aVar.getPosition())) {
                                arrayList.add(this.f18770d.b(aVar.getPosition()));
                            }
                        }
                    }
                    Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                    for (We.a aVar2 : set2) {
                        boolean z12 = z10;
                        boolean R5 = a2.R(aVar2.getPosition());
                        if (z11 && R5 && z12) {
                            z5 = z11;
                            C1602a g8 = k.g(kVar, arrayList, this.f18770d.b(aVar2.getPosition()));
                            if (g8 != null) {
                                gVar.a(true, new e(kVar, aVar2, newSetFromMap, this.f18770d.a(g8)));
                                f6 = f13;
                            } else {
                                f6 = f13;
                                gVar.a(true, new e(kVar, aVar2, newSetFromMap, null));
                            }
                        } else {
                            z5 = z11;
                            f6 = f13;
                            gVar.a(R5, new e(kVar, aVar2, newSetFromMap, null));
                        }
                        z10 = z12;
                        z11 = z5;
                        f13 = f6;
                    }
                    boolean z13 = z10;
                    boolean z14 = z11;
                    float f15 = f13;
                    gVar.f();
                    set3.removeAll(newSetFromMap);
                    if (z13) {
                        arrayList2 = new ArrayList();
                        for (We.a aVar3 : set2) {
                            if (aVar3.getSize() >= i10 && a2.R(aVar3.getPosition())) {
                                arrayList2.add(this.f18770d.b(aVar3.getPosition()));
                            }
                        }
                    } else {
                        arrayList2 = null;
                    }
                    for (h hVar : set3) {
                        LatLng latLng = hVar.f18766b;
                        lc.f fVar = hVar.f18765a;
                        boolean R10 = a2.R(latLng);
                        if (z14 || f15 <= -3.0f || !R10 || !z13) {
                            gVar.e(fVar, R10);
                        } else {
                            C1602a g9 = k.g(kVar, arrayList2, this.f18770d.b(hVar.f18766b));
                            if (g9 != null) {
                                LatLng a11 = this.f18770d.a(g9);
                                LatLng latLng2 = hVar.f18766b;
                                ReentrantLock reentrantLock = gVar.f18756b;
                                reentrantLock.lock();
                                d dVar = new d(kVar2, hVar, latLng2, a11);
                                dVar.f18747f = kVar2.f18782c.f18006a;
                                dVar.f18746e = true;
                                gVar.f18762h.add(dVar);
                                reentrantLock.unlock();
                            } else {
                                gVar.e(fVar, true);
                            }
                        }
                    }
                    gVar.f();
                    kVar.f18787h = newSetFromMap;
                    kVar.f18791l = set2;
                    kVar.n = f11;
                    ((A2.b) this.f18772f).run();
                    break;
                }
                break;
            default:
                q qVar = (q) this.f18773g;
                int i11 = qVar.f18825k;
                boolean z15 = qVar.f18818d;
                Set set4 = qVar.f18826l;
                Set unmodifiableSet2 = set4 != null ? Collections.unmodifiableSet(set4) : Collections.EMPTY_SET;
                Set<We.a> set5 = this.f18768b;
                if ((set5 != null ? Collections.unmodifiableSet(set5) : Collections.EMPTY_SET).equals(unmodifiableSet2)) {
                    ((p) this.f18772f).run();
                    break;
                } else {
                    g gVar2 = new g(qVar);
                    q qVar2 = (q) gVar2.f18764j;
                    float f16 = this.f18771e;
                    float f17 = qVar.n;
                    boolean z16 = f16 > f17;
                    float f18 = f16 - f17;
                    Set<o> set6 = qVar.f18822h;
                    try {
                        a10 = this.f18769c.k().f30796e;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        lc.e f19 = LatLngBounds.f();
                        f19.b(new LatLng(0.0d, 0.0d));
                        a10 = f19.a();
                    }
                    if (qVar.f18826l == null || !z15) {
                        arrayList3 = null;
                    } else {
                        arrayList3 = new ArrayList();
                        for (We.a aVar4 : qVar.f18826l) {
                            if (aVar4.getSize() >= i11 && a10.R(aVar4.getPosition())) {
                                arrayList3.add(this.f18770d.b(aVar4.getPosition()));
                            }
                        }
                    }
                    Set newSetFromMap2 = Collections.newSetFromMap(new ConcurrentHashMap());
                    for (We.a aVar5 : set5) {
                        boolean z17 = z15;
                        boolean R11 = a10.R(aVar5.getPosition());
                        if (z16 && R11 && z17) {
                            z6 = z16;
                            C1602a g10 = q.g(qVar, arrayList3, this.f18770d.b(aVar5.getPosition()));
                            if (g10 != null) {
                                gVar2.b(true, new n(qVar, aVar5, newSetFromMap2, this.f18770d.a(g10)));
                                f10 = f18;
                            } else {
                                f10 = f18;
                                gVar2.b(true, new n(qVar, aVar5, newSetFromMap2, null));
                            }
                        } else {
                            z6 = z16;
                            f10 = f18;
                            gVar2.b(R11, new n(qVar, aVar5, newSetFromMap2, null));
                        }
                        z15 = z17;
                        z16 = z6;
                        f18 = f10;
                    }
                    boolean z18 = z15;
                    boolean z19 = z16;
                    float f20 = f18;
                    gVar2.f();
                    set6.removeAll(newSetFromMap2);
                    if (z18) {
                        arrayList4 = new ArrayList();
                        for (We.a aVar6 : set5) {
                            if (aVar6.getSize() >= i11 && a10.R(aVar6.getPosition())) {
                                arrayList4.add(this.f18770d.b(aVar6.getPosition()));
                            }
                        }
                    } else {
                        arrayList4 = null;
                    }
                    for (o oVar : set6) {
                        LatLng latLng3 = oVar.f18810b;
                        lc.f fVar2 = oVar.f18809a;
                        boolean R12 = a10.R(latLng3);
                        if (z19 || f20 <= -3.0f || !R12 || !z18) {
                            gVar2.e(fVar2, R12);
                        } else {
                            C1602a g11 = q.g(qVar, arrayList4, this.f18770d.b(oVar.f18810b));
                            if (g11 != null) {
                                LatLng a12 = this.f18770d.a(g11);
                                LatLng latLng4 = oVar.f18810b;
                                ReentrantLock reentrantLock2 = gVar2.f18756b;
                                reentrantLock2.lock();
                                m mVar = new m(qVar2, oVar, latLng4, a12);
                                mVar.f18803f = qVar2.f18817c.f18006a;
                                mVar.f18802e = true;
                                gVar2.f18762h.add(mVar);
                                reentrantLock2.unlock();
                            } else {
                                gVar2.e(fVar2, true);
                            }
                        }
                    }
                    gVar2.f();
                    qVar.f18822h = newSetFromMap2;
                    qVar.f18826l = set5;
                    qVar.n = f16;
                    ((p) this.f18772f).run();
                    break;
                }
                break;
        }
    }
}
