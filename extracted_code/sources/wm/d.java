package wm;

import A.B;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.mp4parser.boxes.iso14496.part12.MovieFragmentBox;
import org.mp4parser.boxes.iso14496.part12.TrackBox;
import org.mp4parser.boxes.iso14496.part12.TrackExtendsBox;
import org.mp4parser.boxes.iso14496.part12.TrackFragmentBox;
import org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox;
import org.mp4parser.boxes.iso14496.part12.TrackRunBox;
import org.mp4parser.boxes.sampleentry.SampleEntry;
import rm.f;
import um.g;

/* loaded from: classes4.dex */
public final class d extends AbstractList {

    /* renamed from: a, reason: collision with root package name */
    public final f f57291a;

    /* renamed from: b, reason: collision with root package name */
    public final TrackBox f57292b;

    /* renamed from: c, reason: collision with root package name */
    public final TrackExtendsBox f57293c;

    /* renamed from: e, reason: collision with root package name */
    public final SoftReference[] f57295e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f57296f;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f57298h;

    /* renamed from: j, reason: collision with root package name */
    public final Rf.a f57300j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f57301k;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f57294d = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f57297g = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public int f57299i = -1;

    public d(long j10, f fVar, Rf.a aVar) {
        this.f57292b = null;
        this.f57293c = null;
        this.f57291a = fVar;
        this.f57300j = aVar;
        for (TrackBox trackBox : zm.b.c("moov[0]/trak", fVar, false)) {
            if (trackBox.getTrackHeaderBox().getTrackId() == j10) {
                this.f57292b = trackBox;
            }
        }
        if (this.f57292b == null) {
            throw new RuntimeException(B.k(j10, "This MP4 does not contain track "));
        }
        for (TrackExtendsBox trackExtendsBox : zm.b.c("moov[0]/mvex[0]/trex", fVar, false)) {
            if (trackExtendsBox.getTrackId() == this.f57292b.getTrackHeaderBox().getTrackId()) {
                this.f57293c = trackExtendsBox;
            }
        }
        ArrayList arrayList = new ArrayList(this.f57292b.getSampleTableBox().getSampleDescriptionBox().getBoxes(SampleEntry.class));
        this.f57301k = arrayList;
        if (arrayList.size() != this.f57292b.getSampleTableBox().getSampleDescriptionBox().getBoxes().size()) {
            throw new AssertionError("stsd contains not only sample entries. Something's wrong here! Bailing out");
        }
        this.f57295e = (SoftReference[]) Array.newInstance((Class<?>) SoftReference.class, size());
        ArrayList arrayList2 = new ArrayList();
        for (MovieFragmentBox movieFragmentBox : this.f57291a.getBoxes(MovieFragmentBox.class)) {
            for (TrackFragmentBox trackFragmentBox : movieFragmentBox.getBoxes(TrackFragmentBox.class)) {
                if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == this.f57292b.getTrackHeaderBox().getTrackId()) {
                    arrayList2.add(trackFragmentBox);
                    this.f57294d.put(trackFragmentBox, movieFragmentBox);
                }
            }
        }
        this.f57296f = arrayList2;
        this.f57298h = new int[arrayList2.size()];
        int i10 = 1;
        for (int i11 = 0; i11 < this.f57296f.size(); i11++) {
            this.f57298h[i11] = i10;
            int i12 = 0;
            for (rm.c cVar : ((TrackFragmentBox) this.f57296f.get(i11)).getBoxes()) {
                if (cVar instanceof TrackRunBox) {
                    i12 += zm.a.l(((TrackRunBox) cVar).getSampleCount());
                }
            }
            i10 += i12;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        long j10;
        boolean z5;
        TrackFragmentHeaderBox trackFragmentHeaderBox;
        Iterator<TrackRunBox.Entry> it;
        boolean z6;
        int i11;
        g gVar;
        d dVar = this;
        SoftReference[] softReferenceArr = dVar.f57295e;
        SoftReference softReference = softReferenceArr[i10];
        if (softReference != null && (gVar = (g) softReference.get()) != null) {
            return gVar;
        }
        int i12 = i10 + 1;
        int length = dVar.f57298h.length;
        do {
            length--;
        } while (i12 - dVar.f57298h[length] < 0);
        TrackFragmentBox trackFragmentBox = (TrackFragmentBox) dVar.f57296f.get(length);
        int i13 = i12 - dVar.f57298h[length];
        MovieFragmentBox movieFragmentBox = (MovieFragmentBox) dVar.f57294d.get(trackFragmentBox);
        int i14 = 0;
        for (rm.c cVar : trackFragmentBox.getBoxes()) {
            if (cVar instanceof TrackRunBox) {
                TrackRunBox trackRunBox = (TrackRunBox) cVar;
                int i15 = i13 - i14;
                if (trackRunBox.getEntries().size() > i15) {
                    List<TrackRunBox.Entry> entries = trackRunBox.getEntries();
                    TrackFragmentHeaderBox trackFragmentHeaderBox2 = trackFragmentBox.getTrackFragmentHeaderBox();
                    boolean isSampleSizePresent = trackRunBox.isSampleSizePresent();
                    boolean hasDefaultSampleSize = trackFragmentHeaderBox2.hasDefaultSampleSize();
                    if (isSampleSizePresent) {
                        j10 = 0;
                    } else if (hasDefaultSampleSize) {
                        j10 = trackFragmentHeaderBox2.getDefaultSampleSize();
                    } else {
                        TrackExtendsBox trackExtendsBox = dVar.f57293c;
                        if (trackExtendsBox == null) {
                            throw new RuntimeException("File doesn't contain trex box but track fragments aren't fully self contained. Cannot determine sample size.");
                        }
                        j10 = trackExtendsBox.getDefaultSampleSize();
                    }
                    HashMap hashMap = dVar.f57297g;
                    SoftReference softReference2 = (SoftReference) hashMap.get(trackRunBox);
                    ByteBuffer byteBuffer = softReference2 != null ? (ByteBuffer) softReference2.get() : null;
                    if (byteBuffer == null) {
                        long baseDataOffset = trackFragmentHeaderBox2.hasBaseDataOffset() ? trackFragmentHeaderBox2.getBaseDataOffset() : zm.a.k(dVar.f57291a, movieFragmentBox, 0L);
                        if (trackRunBox.isDataOffsetPresent()) {
                            trackFragmentHeaderBox = trackFragmentHeaderBox2;
                            baseDataOffset += trackRunBox.getDataOffset();
                        } else {
                            trackFragmentHeaderBox = trackFragmentHeaderBox2;
                        }
                        Iterator<TrackRunBox.Entry> it2 = entries.iterator();
                        int i16 = 0;
                        while (it2.hasNext()) {
                            TrackRunBox.Entry next = it2.next();
                            if (isSampleSizePresent) {
                                it = it2;
                                z6 = isSampleSizePresent;
                                i11 = (int) (next.getSampleSize() + i16);
                            } else {
                                it = it2;
                                z6 = isSampleSizePresent;
                                i11 = (int) (i16 + j10);
                            }
                            i16 = i11;
                            it2 = it;
                            isSampleSizePresent = z6;
                        }
                        z5 = isSampleSizePresent;
                        try {
                            byteBuffer = dVar.f57300j.a(baseDataOffset, i16);
                            hashMap.put(trackRunBox, new SoftReference(byteBuffer));
                        } catch (IOException e10) {
                            throw new RuntimeException(e10);
                        }
                    } else {
                        z5 = isSampleSizePresent;
                        trackFragmentHeaderBox = trackFragmentHeaderBox2;
                    }
                    ByteBuffer byteBuffer2 = byteBuffer;
                    int i17 = 0;
                    for (int i18 = 0; i18 < i15; i18++) {
                        i17 = z5 ? (int) (entries.get(i18).getSampleSize() + i17) : (int) (i17 + j10);
                    }
                    if (z5) {
                        j10 = entries.get(i15).getSampleSize();
                    }
                    c cVar2 = new c(dVar, j10, byteBuffer2, i17, trackFragmentHeaderBox);
                    softReferenceArr[i10] = new SoftReference(cVar2);
                    return cVar2;
                }
                i14 += trackRunBox.getEntries().size();
            }
            dVar = this;
        }
        throw new RuntimeException("Couldn't find sample in the traf I was looking");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i10 = this.f57299i;
        if (i10 != -1) {
            return i10;
        }
        Iterator it = this.f57291a.getBoxes(MovieFragmentBox.class).iterator();
        int i11 = 0;
        while (it.hasNext()) {
            for (TrackFragmentBox trackFragmentBox : ((MovieFragmentBox) it.next()).getBoxes(TrackFragmentBox.class)) {
                if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == this.f57292b.getTrackHeaderBox().getTrackId()) {
                    Iterator it2 = trackFragmentBox.getBoxes(TrackRunBox.class).iterator();
                    while (it2.hasNext()) {
                        i11 = (int) (((TrackRunBox) it2.next()).getSampleCount() + i11);
                    }
                }
            }
        }
        this.f57299i = i11;
        return i11;
    }
}
