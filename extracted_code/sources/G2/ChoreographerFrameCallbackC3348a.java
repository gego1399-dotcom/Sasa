package g2;

import A.i0;
import T2.p;
import android.os.SystemClock;
import android.view.Choreographer;
import com.google.android.gms.internal.identity.C2111q;
import com.google.firebase.messaging.C2637g;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import y.U;
import y4.C5306A;
import y4.q;
import y4.r;
import y4.t;
import y4.u;

/* renamed from: g2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ChoreographerFrameCallbackC3348a implements Choreographer.FrameCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45104a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f45105b;

    public /* synthetic */ ChoreographerFrameCallbackC3348a(int i10, Object obj) {
        this.f45104a = i10;
        this.f45105b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        int i10;
        boolean z5;
        long j11;
        long j12;
        long j13;
        long j14;
        int i11;
        C3350c c3350c;
        switch (this.f45104a) {
            case 0:
                C3349b c3349b = (C3349b) ((C2111q) ((C2637g) this.f45105b).f33118b).f29522b;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = c3349b.f45108b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                int i12 = 0;
                while (i12 < arrayList.size()) {
                    C3350c c3350c2 = (C3350c) arrayList.get(i12);
                    if (c3350c2 != null) {
                        U u = c3349b.f45107a;
                        Long l10 = (Long) u.get(c3350c2);
                        if (l10 != null) {
                            if (l10.longValue() < uptimeMillis2) {
                                u.remove(c3350c2);
                            }
                        }
                        long j15 = c3350c2.f45119h;
                        if (j15 == 0) {
                            c3350c2.f45119h = uptimeMillis;
                            c3350c2.b(c3350c2.f45113b);
                        } else {
                            long j16 = uptimeMillis - j15;
                            c3350c2.f45119h = uptimeMillis;
                            if (c3350c2.m != Float.MAX_VALUE) {
                                C3351d c3351d = c3350c2.f45123l;
                                double d7 = c3351d.f45132i;
                                long j17 = j16 / 2;
                                i0 a2 = c3351d.a(c3350c2.f45113b, c3350c2.f45112a, j17);
                                C3351d c3351d2 = c3350c2.f45123l;
                                c3351d2.f45132i = c3350c2.m;
                                c3350c2.m = Float.MAX_VALUE;
                                i0 a10 = c3351d2.a(a2.f141a, a2.f142b, j17);
                                c3350c2.f45113b = a10.f141a;
                                c3350c2.f45112a = a10.f142b;
                            } else {
                                i0 a11 = c3350c2.f45123l.a(c3350c2.f45113b, c3350c2.f45112a, j16);
                                c3350c2.f45113b = a11.f141a;
                                c3350c2.f45112a = a11.f142b;
                            }
                            float max = Math.max(c3350c2.f45113b, c3350c2.f45118g);
                            c3350c2.f45113b = max;
                            c3350c2.f45113b = Math.min(max, c3350c2.f45117f);
                            float f6 = c3350c2.f45112a;
                            C3351d c3351d3 = c3350c2.f45123l;
                            c3351d3.getClass();
                            i10 = i12;
                            if (Math.abs(f6) >= c3351d3.f45128e || Math.abs(r10 - ((float) c3351d3.f45132i)) >= c3351d3.f45127d) {
                                z5 = false;
                            } else {
                                c3350c2.f45113b = (float) c3350c2.f45123l.f45132i;
                                c3350c2.f45112a = BitmapDescriptorFactory.HUE_RED;
                                z5 = true;
                            }
                            float min = Math.min(c3350c2.f45113b, c3350c2.f45117f);
                            c3350c2.f45113b = min;
                            float max2 = Math.max(min, c3350c2.f45118g);
                            c3350c2.f45113b = max2;
                            c3350c2.b(max2);
                            if (z5) {
                                ArrayList arrayList2 = c3350c2.f45121j;
                                c3350c2.f45116e = false;
                                ThreadLocal threadLocal = C3349b.f45106f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new C3349b());
                                }
                                C3349b c3349b2 = (C3349b) threadLocal.get();
                                c3349b2.f45107a.remove(c3350c2);
                                ArrayList arrayList3 = c3349b2.f45108b;
                                int indexOf = arrayList3.indexOf(c3350c2);
                                if (indexOf >= 0) {
                                    arrayList3.set(indexOf, null);
                                    c3349b2.f45111e = true;
                                }
                                c3350c2.f45119h = 0L;
                                c3350c2.f45114c = false;
                                int i13 = 0;
                                while (i13 < arrayList2.size()) {
                                    if (arrayList2.get(i13) != null) {
                                        q qVar = (q) arrayList2.get(i13);
                                        float f10 = c3350c2.f45113b;
                                        r rVar = qVar.f58306a;
                                        C5306A c5306a = rVar.f58313g;
                                        t tVar = t.f58315K0;
                                        if (f10 < 1.0f) {
                                            j13 = uptimeMillis;
                                            long j18 = c5306a.f58343x;
                                            u P5 = c5306a.P(0);
                                            u uVar = P5.f58339s;
                                            P5.f58339s = null;
                                            j14 = uptimeMillis2;
                                            i11 = i13;
                                            c3350c = c3350c2;
                                            c5306a.F(-1L, rVar.f58307a);
                                            c5306a.F(j18, -1L);
                                            rVar.f58307a = j18;
                                            p pVar = rVar.f58312f;
                                            if (pVar != null) {
                                                pVar.run();
                                            }
                                            c5306a.u.clear();
                                            if (uVar != null) {
                                                uVar.x(uVar, tVar, true);
                                            }
                                        } else {
                                            j13 = uptimeMillis;
                                            j14 = uptimeMillis2;
                                            i11 = i13;
                                            c3350c = c3350c2;
                                            c5306a.x(c5306a, tVar, false);
                                        }
                                        i13 = i11 + 1;
                                        c3350c2 = c3350c;
                                        uptimeMillis = j13;
                                        uptimeMillis2 = j14;
                                    } else {
                                        j13 = uptimeMillis;
                                        j14 = uptimeMillis2;
                                        i11 = i13;
                                        c3350c = c3350c2;
                                    }
                                    i13 = i11 + 1;
                                    c3350c2 = c3350c;
                                    uptimeMillis = j13;
                                    uptimeMillis2 = j14;
                                }
                                j11 = uptimeMillis;
                                j12 = uptimeMillis2;
                                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                    if (arrayList2.get(size) == null) {
                                        arrayList2.remove(size);
                                    }
                                }
                            } else {
                                j11 = uptimeMillis;
                                j12 = uptimeMillis2;
                            }
                            i12 = i10 + 1;
                            uptimeMillis = j11;
                            uptimeMillis2 = j12;
                        }
                    }
                    j11 = uptimeMillis;
                    j12 = uptimeMillis2;
                    i10 = i12;
                    i12 = i10 + 1;
                    uptimeMillis = j11;
                    uptimeMillis2 = j12;
                }
                if (c3349b.f45111e) {
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        if (arrayList.get(size2) == null) {
                            arrayList.remove(size2);
                        }
                    }
                    c3349b.f45111e = false;
                }
                if (arrayList.size() > 0) {
                    if (c3349b.f45110d == null) {
                        c3349b.f45110d = new C2637g(c3349b.f45109c);
                    }
                    C2637g c2637g = c3349b.f45110d;
                    ((Choreographer) c2637g.f33119c).postFrameCallback((ChoreographerFrameCallbackC3348a) c2637g.f33120d);
                    break;
                }
                break;
            default:
                ((Runnable) this.f45105b).run();
                break;
        }
    }
}
