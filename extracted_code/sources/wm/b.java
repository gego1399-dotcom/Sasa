package wm;

import A.B;
import java.lang.ref.SoftReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.mp4parser.boxes.iso14496.part12.MovieBox;
import org.mp4parser.boxes.iso14496.part12.SampleSizeBox;
import org.mp4parser.boxes.iso14496.part12.SampleToChunkBox;
import org.mp4parser.boxes.iso14496.part12.TrackBox;
import org.mp4parser.boxes.sampleentry.SampleEntry;
import rm.f;

/* loaded from: classes4.dex */
public final class b extends AbstractList {

    /* renamed from: k, reason: collision with root package name */
    public static final Am.b f57275k = Am.d.b(b.class);

    /* renamed from: a, reason: collision with root package name */
    public final TrackBox f57276a;

    /* renamed from: b, reason: collision with root package name */
    public final SoftReference[] f57277b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f57278c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f57279d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f57280e;

    /* renamed from: f, reason: collision with root package name */
    public final long[][] f57281f;

    /* renamed from: g, reason: collision with root package name */
    public final SampleSizeBox f57282g;

    /* renamed from: h, reason: collision with root package name */
    public int f57283h = 0;

    /* renamed from: i, reason: collision with root package name */
    public final Rf.a f57284i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f57285j;

    public b(long j10, f fVar, Rf.a aVar) {
        int i10;
        long j11;
        int i11;
        this.f57276a = null;
        this.f57277b = null;
        int i12 = 0;
        this.f57284i = aVar;
        for (TrackBox trackBox : ((MovieBox) fVar.getBoxes(MovieBox.class).get(0)).getBoxes(TrackBox.class)) {
            if (trackBox.getTrackHeaderBox().getTrackId() == j10) {
                this.f57276a = trackBox;
            }
        }
        if (this.f57276a == null) {
            throw new RuntimeException(B.k(j10, "This MP4 does not contain track "));
        }
        ArrayList arrayList = new ArrayList(this.f57276a.getSampleTableBox().getSampleDescriptionBox().getBoxes(SampleEntry.class));
        this.f57285j = arrayList;
        if (arrayList.size() != this.f57276a.getSampleTableBox().getSampleDescriptionBox().getBoxes().size()) {
            throw new AssertionError("stsd contains not only sample entries. Something's wrong here! Bailing out");
        }
        long[] chunkOffsets = this.f57276a.getSampleTableBox().getChunkOffsetBox().getChunkOffsets();
        this.f57280e = chunkOffsets;
        long[] jArr = new long[chunkOffsets.length];
        SoftReference[] softReferenceArr = new SoftReference[chunkOffsets.length];
        this.f57277b = softReferenceArr;
        Arrays.fill(softReferenceArr, new SoftReference(null));
        this.f57281f = new long[chunkOffsets.length][];
        this.f57279d = new int[chunkOffsets.length];
        this.f57282g = this.f57276a.getSampleTableBox().getSampleSizeBox();
        List<SampleToChunkBox.Entry> entries = this.f57276a.getSampleTableBox().getSampleToChunkBox().getEntries();
        SampleToChunkBox.Entry[] entryArr = (SampleToChunkBox.Entry[]) entries.toArray(new SampleToChunkBox.Entry[entries.size()]);
        SampleToChunkBox.Entry entry = entryArr[0];
        long firstChunk = entry.getFirstChunk();
        int l10 = zm.a.l(entry.getSamplesPerChunk());
        int l11 = zm.a.l(entry.getSampleDescriptionIndex());
        int size = size();
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1;
        int i17 = 1;
        while (true) {
            int i18 = i13 + 1;
            i10 = i12;
            long j12 = firstChunk;
            if (i18 != j12) {
                j11 = j12;
            } else if (entryArr.length > i16) {
                int i19 = i16 + 1;
                SampleToChunkBox.Entry entry2 = entryArr[i16];
                int l12 = zm.a.l(entry2.getSamplesPerChunk());
                int l13 = zm.a.l(entry2.getSampleDescriptionIndex());
                j11 = entry2.getFirstChunk();
                i15 = l11;
                l11 = l13;
                i14 = l10;
                l10 = l12;
                i16 = i19;
            } else {
                i15 = l11;
                i14 = l10;
                l11 = -1;
                l10 = -1;
                j11 = Long.MAX_VALUE;
            }
            this.f57281f[i13] = new long[i14];
            this.f57279d[i13] = i15;
            i17 += i14;
            if (i17 > size) {
                break;
            }
            i13 = i18;
            i12 = i10;
            firstChunk = j11;
        }
        this.f57278c = new int[i13 + 2];
        SampleToChunkBox.Entry entry3 = entryArr[i10];
        long firstChunk2 = entry3.getFirstChunk();
        int l14 = zm.a.l(entry3.getSamplesPerChunk());
        int i20 = 1;
        int i21 = 1;
        int i22 = i10;
        int i23 = i22;
        while (true) {
            i11 = i22 + 1;
            this.f57278c[i22] = i20;
            if (i11 == firstChunk2) {
                if (entryArr.length > i21) {
                    SampleToChunkBox.Entry entry4 = entryArr[i21];
                    int l15 = zm.a.l(entry4.getSamplesPerChunk());
                    i21++;
                    firstChunk2 = entry4.getFirstChunk();
                    i23 = l14;
                    l14 = l15;
                } else {
                    i23 = l14;
                    l14 = -1;
                    firstChunk2 = Long.MAX_VALUE;
                }
            }
            i20 += i23;
            if (i20 > size) {
                break;
            } else {
                i22 = i11;
            }
        }
        this.f57278c[i11] = Integer.MAX_VALUE;
        long j13 = 0;
        for (int i24 = 1; i24 <= this.f57282g.getSampleCount(); i24++) {
            while (i24 == this.f57278c[i10]) {
                i10++;
                j13 = 0;
            }
            int i25 = i10 - 1;
            int i26 = i24 - 1;
            jArr[i25] = this.f57282g.getSampleSizeAtIndex(i26) + jArr[i25];
            this.f57281f[i25][i24 - this.f57278c[i25]] = j13;
            j13 += this.f57282g.getSampleSizeAtIndex(i26);
        }
    }

    public static int f(b bVar, int i10) {
        synchronized (bVar) {
            int i11 = i10 + 1;
            int[] iArr = bVar.f57278c;
            int i12 = bVar.f57283h;
            int i13 = iArr[i12];
            if (i11 >= i13 && i11 < iArr[i12 + 1]) {
                return i12;
            }
            if (i11 < i13) {
                bVar.f57283h = 0;
                while (true) {
                    int[] iArr2 = bVar.f57278c;
                    int i14 = bVar.f57283h;
                    int i15 = i14 + 1;
                    if (iArr2[i15] > i11) {
                        return i14;
                    }
                    bVar.f57283h = i15;
                }
            } else {
                bVar.f57283h = i12 + 1;
                while (true) {
                    int[] iArr3 = bVar.f57278c;
                    int i16 = bVar.f57283h;
                    int i17 = i16 + 1;
                    if (iArr3[i17] > i11) {
                        return i16;
                    }
                    bVar.f57283h = i17;
                }
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        if (i10 < this.f57282g.getSampleCount()) {
            return new a(this, i10);
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return zm.a.l(this.f57276a.getSampleTableBox().getSampleSizeBox().getSampleCount());
    }
}
