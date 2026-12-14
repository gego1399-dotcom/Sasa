package xm;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.mp4parser.boxes.iso14496.part12.CompositionTimeToSample;
import org.mp4parser.boxes.iso14496.part12.SubSampleInformationBox;
import um.h;
import um.i;

/* loaded from: classes4.dex */
public final class b extends um.a {

    /* renamed from: d, reason: collision with root package name */
    public h f57828d;

    /* renamed from: e, reason: collision with root package name */
    public int f57829e;

    /* renamed from: f, reason: collision with root package name */
    public int f57830f;

    @Override // um.h
    public final synchronized long[] E1() {
        long[] jArr;
        int i10 = this.f57830f - this.f57829e;
        jArr = new long[i10];
        System.arraycopy(this.f57828d.E1(), this.f57829e, jArr, 0, i10);
        return jArr;
    }

    @Override // um.h
    public final List J() {
        CompositionTimeToSample.Entry entry;
        List J10 = this.f57828d.J();
        long j10 = this.f57829e;
        long j11 = this.f57830f;
        if (J10 == null || J10.isEmpty()) {
            return null;
        }
        ListIterator listIterator = J10.listIterator();
        ArrayList arrayList = new ArrayList();
        long j12 = 0;
        while (true) {
            entry = (CompositionTimeToSample.Entry) listIterator.next();
            if (entry.getCount() + j12 > j10) {
                break;
            }
            j12 += entry.getCount();
        }
        if (entry.getCount() + j12 >= j11) {
            arrayList.add(new CompositionTimeToSample.Entry((int) (j11 - j10), entry.getOffset()));
            return arrayList;
        }
        arrayList.add(new CompositionTimeToSample.Entry((int) ((entry.getCount() + j12) - j10), entry.getOffset()));
        int count = entry.getCount();
        while (true) {
            j12 += count;
            if (!listIterator.hasNext()) {
                break;
            }
            entry = (CompositionTimeToSample.Entry) listIterator.next();
            if (entry.getCount() + j12 >= j11) {
                break;
            }
            arrayList.add(entry);
            count = entry.getCount();
        }
        arrayList.add(new CompositionTimeToSample.Entry((int) (j11 - j12), entry.getOffset()));
        return arrayList;
    }

    @Override // um.h
    public final synchronized long[] Y() {
        try {
            if (this.f57828d.Y() == null) {
                return null;
            }
            long[] Y10 = this.f57828d.Y();
            int length = Y10.length;
            int i10 = 0;
            while (i10 < Y10.length && Y10[i10] < this.f57829e) {
                i10++;
            }
            while (length > 0 && this.f57830f < Y10[length - 1]) {
                length--;
            }
            int i11 = length - i10;
            long[] jArr = new long[i11];
            System.arraycopy(this.f57828d.Y(), i10, jArr, 0, i11);
            for (int i12 = 0; i12 < i11; i12++) {
                jArr[i12] = jArr[i12] - this.f57829e;
            }
            return jArr;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // um.h
    public final SubSampleInformationBox b0() {
        return this.f57828d.b0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f57828d.close();
    }

    @Override // um.h
    public final String getHandler() {
        return this.f57828d.getHandler();
    }

    @Override // um.h
    public final i o1() {
        return this.f57828d.o1();
    }

    @Override // um.h
    public final List o2() {
        h hVar = this.f57828d;
        if (hVar.o2() == null || hVar.o2().isEmpty()) {
            return null;
        }
        return hVar.o2().subList(this.f57829e, this.f57830f);
    }

    @Override // um.h
    public final List s0() {
        return this.f57828d.s0();
    }

    @Override // um.h
    public final List w0() {
        return this.f57828d.w0().subList(this.f57829e, this.f57830f);
    }
}
