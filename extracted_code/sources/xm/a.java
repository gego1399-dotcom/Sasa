package xm;

import Am.d;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.mp4parser.boxes.iso14496.part12.CompositionTimeToSample;
import org.mp4parser.boxes.iso14496.part12.SubSampleInformationBox;
import um.h;
import um.i;

/* loaded from: classes4.dex */
public final class a extends um.a {

    /* renamed from: d, reason: collision with root package name */
    public h[] f57824d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f57825e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f57826f;

    /* renamed from: g, reason: collision with root package name */
    public long[] f57827g;

    static {
        d.b(a.class);
    }

    @Override // um.h
    public final synchronized long[] E1() {
        return this.f57827g;
    }

    @Override // um.h
    public final List J() {
        h[] hVarArr = this.f57824d;
        if (hVarArr[0].J() == null || hVarArr[0].J().isEmpty()) {
            return null;
        }
        LinkedList<int[]> linkedList = new LinkedList();
        for (h hVar : hVarArr) {
            linkedList.add(CompositionTimeToSample.blowupCompositionTimes(hVar.J()));
        }
        LinkedList linkedList2 = new LinkedList();
        for (int[] iArr : linkedList) {
            for (int i10 : iArr) {
                if (linkedList2.isEmpty() || ((CompositionTimeToSample.Entry) linkedList2.getLast()).getOffset() != i10) {
                    linkedList2.add(new CompositionTimeToSample.Entry(1, i10));
                } else {
                    CompositionTimeToSample.Entry entry = (CompositionTimeToSample.Entry) linkedList2.getLast();
                    entry.setCount(entry.getCount() + 1);
                }
            }
        }
        return linkedList2;
    }

    @Override // um.h
    public final long[] Y() {
        h[] hVarArr = this.f57824d;
        if (hVarArr[0].Y() == null || hVarArr[0].Y().length <= 0) {
            return null;
        }
        int i10 = 0;
        for (h hVar : hVarArr) {
            i10 += hVar.Y() != null ? hVar.Y().length : 0;
        }
        long[] jArr = new long[i10];
        long j10 = 0;
        int i11 = 0;
        for (h hVar2 : hVarArr) {
            if (hVar2.Y() != null) {
                long[] Y10 = hVar2.Y();
                int length = Y10.length;
                int i12 = 0;
                while (i12 < length) {
                    jArr[i11] = Y10[i12] + j10;
                    i12++;
                    i11++;
                }
            }
            j10 += hVar2.w0().size();
        }
        return jArr;
    }

    @Override // um.h
    public final SubSampleInformationBox b0() {
        return this.f57824d[0].b0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        for (h hVar : this.f57824d) {
            hVar.close();
        }
    }

    @Override // um.h
    public final String getHandler() {
        return this.f57824d[0].getHandler();
    }

    @Override // um.h
    public final i o1() {
        return this.f57824d[0].o1();
    }

    @Override // um.h
    public final List o2() {
        h[] hVarArr = this.f57824d;
        if (hVarArr[0].o2() == null || hVarArr[0].o2().isEmpty()) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (h hVar : hVarArr) {
            linkedList.addAll(hVar.o2());
        }
        return linkedList;
    }

    @Override // um.h
    public final List s0() {
        return this.f57826f;
    }

    @Override // um.h
    public final List w0() {
        return this.f57825e;
    }
}
