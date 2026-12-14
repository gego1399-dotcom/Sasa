package com.shakebugs.shake.internal;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import pj.AbstractC4600a;

/* loaded from: classes4.dex */
public class b7 {

    /* renamed from: a, reason: collision with root package name */
    private final f7 f40340a;

    public b7(f7 f7Var) {
        this.f40340a = f7Var;
    }

    public void a(String str) {
        try {
            File[] a2 = this.f40340a.a(new C2719a2());
            List a10 = a();
            if (a10.size() > 0) {
                a(a(a10), str);
            }
            if (a2 != null) {
                for (File file : a2) {
                    file.delete();
                }
            }
        } catch (Exception e10) {
            d4.a("Failed to finalize recording", e10);
        }
    }

    private void a(um.d dVar, String str) {
        try {
            vm.a aVar = new vm.a();
            aVar.f56891a = new HashMap();
            aVar.f56892b = new HashSet();
            aVar.f56893c = new HashMap();
            aVar.f56894d = new HashMap();
            rm.b a2 = aVar.a(dVar);
            FileChannel channel = new FileOutputStream(str).getChannel();
            a2.writeContainer(channel);
            channel.close();
        } catch (Exception e10) {
            d4.a("Failed to save movie.", e10);
        }
    }

    private List a() {
        ArrayList arrayList = new ArrayList();
        try {
            File[] a2 = this.f40340a.a(new C2719a2());
            if (a2 != null && a2.length > 0) {
                for (File file : a2) {
                    try {
                        arrayList.add(AbstractC4600a.b(file.getAbsolutePath()));
                    } catch (Throwable th2) {
                        d4.a("Failed to create movie from corrupted file.", th2);
                        file.delete();
                    }
                }
            }
        } catch (Exception e10) {
            d4.a("Failed to build movies.", e10);
        }
        return arrayList;
    }

    private um.d a(List list) {
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (um.h hVar : ((um.d) it.next()).f56484b) {
                if (hVar.getHandler().equals("vide")) {
                    linkedList.add(hVar);
                }
            }
        }
        um.d dVar = new um.d();
        int i10 = 0;
        if (!linkedList.isEmpty()) {
            um.h[] hVarArr = (um.h[]) linkedList.toArray(new um.h[0]);
            String str = "";
            for (um.h hVar2 : hVarArr) {
                StringBuilder m = j0.f.m(str);
                m.append(hVar2.getName());
                m.append(" + ");
                str = m.toString();
            }
            xm.a aVar = new xm.a(A.B.i(3, 0, str));
            aVar.f57825e = new ArrayList();
            aVar.f57826f = new ArrayList();
            aVar.f57824d = hVarArr;
            for (um.h hVar3 : hVarArr) {
                aVar.f57826f.addAll(hVar3.s0());
            }
            for (um.h hVar4 : hVarArr) {
                aVar.f57825e.addAll(hVar4.w0());
            }
            int i11 = 0;
            for (um.h hVar5 : hVarArr) {
                i11 += hVar5.E1().length;
            }
            aVar.f57827g = new long[i11];
            int i12 = 0;
            for (um.h hVar6 : hVarArr) {
                long[] E12 = hVar6.E1();
                System.arraycopy(E12, 0, aVar.f57827g, i12, E12.length);
                i12 += E12.length;
            }
            dVar.a(aVar);
        }
        LinkedList<um.h> linkedList2 = dVar.f56484b;
        dVar.f56484b = new LinkedList();
        Iterator it2 = linkedList2.iterator();
        double d7 = 0.0d;
        double d8 = 0.0d;
        while (it2.hasNext()) {
            for (int i13 = 0; i13 < ((um.h) it2.next()).E1().length; i13++) {
                d8 += r9.E1()[i13] / r9.o1().f56496c;
            }
        }
        double max = Math.max(0.0d, d8 - 15.0d);
        boolean z5 = false;
        for (um.h hVar7 : linkedList2) {
            if (hVar7.Y() != null && hVar7.Y().length > 0) {
                if (!z5) {
                    max = a(hVar7, max, false);
                    z5 = true;
                    d8 = a(hVar7, d8, true);
                } else {
                    throw new RuntimeException("The startTime has already been corrected by another track with SyncSample. Not Supported.");
                }
            }
        }
        Iterator it3 = linkedList2.iterator();
        while (it3.hasNext()) {
            um.h hVar8 = (um.h) it3.next();
            long j10 = -1;
            double d10 = d7;
            double d11 = -1.0d;
            long j11 = 0;
            long j12 = -1;
            while (i10 < hVar8.E1().length) {
                Iterator it4 = it3;
                long j13 = hVar8.E1()[i10];
                if (d10 > d11 && d10 <= max) {
                    j10 = j11;
                }
                if (d10 > d11 && d10 <= d8) {
                    j12 = j11;
                }
                j11++;
                i10++;
                d11 = d10;
                d10 = (j13 / hVar8.o1().f56496c) + d10;
                it3 = it4;
            }
            Iterator it5 = it3;
            if (j10 == j12) {
                dVar.a(hVar8);
            } else {
                xm.b bVar = new xm.b("crop(" + hVar8.getName() + ")");
                bVar.f57828d = hVar8;
                bVar.f57829e = (int) j10;
                bVar.f57830f = (int) j12;
                dVar.a(bVar);
            }
            it3 = it5;
            i10 = 0;
            d7 = 0.0d;
        }
        return dVar;
    }

    private double a(um.h hVar, double d7, boolean z5) {
        int length = hVar.Y().length;
        double[] dArr = new double[length];
        long j10 = 0;
        double d8 = 0.0d;
        int i10 = 0;
        double d10 = 0.0d;
        for (int i11 = 0; i11 < hVar.E1().length; i11++) {
            long j11 = hVar.E1()[i11];
            j10++;
            if (Arrays.binarySearch(hVar.Y(), j10) >= 0) {
                dArr[Arrays.binarySearch(hVar.Y(), j10)] = d10;
            }
            d10 += j11 / hVar.o1().f56496c;
        }
        while (i10 < length) {
            double d11 = dArr[i10];
            if (d11 > d7) {
                return z5 ? d11 : d8;
            }
            i10++;
            d8 = d11;
        }
        return dArr[length - 1];
    }
}
