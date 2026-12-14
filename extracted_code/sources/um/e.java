package um;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.mp4parser.boxes.iso14496.part12.CompositionTimeToSample;
import org.mp4parser.boxes.iso14496.part12.EditListBox;
import org.mp4parser.boxes.iso14496.part12.MediaHeaderBox;
import org.mp4parser.boxes.iso14496.part12.MovieExtendsBox;
import org.mp4parser.boxes.iso14496.part12.MovieFragmentBox;
import org.mp4parser.boxes.iso14496.part12.MovieHeaderBox;
import org.mp4parser.boxes.iso14496.part12.SampleDescriptionBox;
import org.mp4parser.boxes.iso14496.part12.SampleFlags;
import org.mp4parser.boxes.iso14496.part12.SampleTableBox;
import org.mp4parser.boxes.iso14496.part12.SubSampleInformationBox;
import org.mp4parser.boxes.iso14496.part12.TimeToSampleBox;
import org.mp4parser.boxes.iso14496.part12.TrackBox;
import org.mp4parser.boxes.iso14496.part12.TrackExtendsBox;
import org.mp4parser.boxes.iso14496.part12.TrackFragmentBox;
import org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox;
import org.mp4parser.boxes.iso14496.part12.TrackHeaderBox;
import org.mp4parser.boxes.iso14496.part12.TrackRunBox;
import org.mp4parser.boxes.sampleentry.SampleEntry;
import org.mp4parser.boxes.samplegrouping.GroupEntry;
import org.mp4parser.boxes.samplegrouping.SampleGroupDescriptionBox;
import org.mp4parser.boxes.samplegrouping.SampleToGroupBox;

/* loaded from: classes4.dex */
public class e extends a {

    /* renamed from: d, reason: collision with root package name */
    public final wm.e f56485d;

    /* renamed from: e, reason: collision with root package name */
    public final SampleDescriptionBox f56486e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f56487f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f56488g;

    /* renamed from: h, reason: collision with root package name */
    public final long[] f56489h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f56490i;

    /* renamed from: j, reason: collision with root package name */
    public final i f56491j;

    /* renamed from: k, reason: collision with root package name */
    public final String f56492k;

    /* renamed from: l, reason: collision with root package name */
    public final SubSampleInformationBox f56493l;

    /* JADX WARN: Type inference failed for: r0v0, types: [um.a, um.e] */
    public e(long j10, rm.f fVar, Rf.a aVar, String str) {
        Iterator it;
        Iterator it2;
        String str2;
        ArrayList arrayList;
        TrackFragmentHeaderBox trackFragmentHeaderBox;
        Iterator<TrackRunBox.Entry> it3;
        Iterator it4;
        TrackExtendsBox trackExtendsBox;
        int i10;
        int i11;
        long j11 = j10;
        ?? aVar2 = new a(str);
        TrackBox trackBox = null;
        aVar2.f56489h = null;
        i iVar = new i();
        iVar.f56495b = "eng";
        new Date();
        iVar.f56497d = new Date();
        iVar.f56498e = org.mp4parser.support.d.f53704j;
        long j12 = 1;
        iVar.f56502i = 1L;
        aVar2.f56491j = iVar;
        aVar2.f56493l = null;
        aVar2.f56485d = new wm.e(j11, fVar, aVar);
        Iterator it5 = zm.b.c("moov/trak", fVar, false).iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            TrackBox trackBox2 = (TrackBox) it5.next();
            if (trackBox2.getTrackHeaderBox().getTrackId() == j11) {
                trackBox = trackBox2;
                break;
            }
        }
        SampleTableBox sampleTableBox = trackBox.getMediaBox().getMediaInformationBox().getSampleTableBox();
        aVar2.f56492k = trackBox.getMediaBox().getHandlerBox().getHandlerType();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        aVar2.f56488g = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        aVar2.f56490i = arrayList4;
        arrayList2.addAll(sampleTableBox.getTimeToSampleBox().getEntries());
        if (sampleTableBox.getCompositionTimeToSample() != null) {
            arrayList3.addAll(sampleTableBox.getCompositionTimeToSample().getEntries());
        }
        if (sampleTableBox.getSampleDependencyTypeBox() != null) {
            arrayList4.addAll(sampleTableBox.getSampleDependencyTypeBox().getEntries());
        }
        if (sampleTableBox.getSyncSampleBox() != null) {
            aVar2.f56489h = sampleTableBox.getSyncSampleBox().getSampleNumber();
        }
        String str3 = SubSampleInformationBox.TYPE;
        aVar2.f56493l = (SubSampleInformationBox) zm.b.a(sampleTableBox, SubSampleInformationBox.TYPE);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.addAll(fVar.getBoxes(MovieFragmentBox.class));
        aVar2.f56486e = sampleTableBox.getSampleDescriptionBox();
        List c2 = zm.b.c("moov/mvex", fVar, false);
        if (c2.size() > 0) {
            Iterator it6 = c2.iterator();
            while (true) {
                long j13 = j12;
                if (!it6.hasNext()) {
                    break;
                }
                Iterator it7 = ((MovieExtendsBox) it6.next()).getBoxes(TrackExtendsBox.class).iterator();
                while (it7.hasNext()) {
                    TrackExtendsBox trackExtendsBox2 = (TrackExtendsBox) it7.next();
                    if (trackExtendsBox2.getTrackId() == j11) {
                        if (zm.b.c("moof/traf/subs", fVar, false).size() > 0) {
                            aVar2.f56493l = new SubSampleInformationBox();
                        }
                        Iterator it8 = arrayList5.iterator();
                        long j14 = j13;
                        while (it8.hasNext()) {
                            Iterator it9 = ((MovieFragmentBox) it8.next()).getBoxes(TrackFragmentBox.class).iterator();
                            while (it9.hasNext()) {
                                Iterator it10 = it8;
                                TrackFragmentBox trackFragmentBox = (TrackFragmentBox) it9.next();
                                if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == j10) {
                                    List boxes = sampleTableBox.getBoxes(SampleGroupDescriptionBox.class);
                                    it = it9;
                                    List c4 = zm.b.c(SampleGroupDescriptionBox.TYPE, trackFragmentBox, false);
                                    List c10 = zm.b.c(SampleToGroupBox.TYPE, trackFragmentBox, false);
                                    HashMap hashMap = aVar2.f56478c;
                                    b(boxes, c4, c10, hashMap, j14 - j13);
                                    aVar2.f56478c = hashMap;
                                    SubSampleInformationBox subSampleInformationBox = (SubSampleInformationBox) zm.b.a(trackFragmentBox, str3);
                                    if (subSampleInformationBox != null) {
                                        str2 = str3;
                                        arrayList = arrayList5;
                                        long j15 = (j14 - 0) - j13;
                                        Iterator<SubSampleInformationBox.SubSampleEntry> it11 = subSampleInformationBox.getEntries().iterator();
                                        while (it11.hasNext()) {
                                            SubSampleInformationBox.SubSampleEntry next = it11.next();
                                            Iterator<SubSampleInformationBox.SubSampleEntry> it12 = it11;
                                            SubSampleInformationBox.SubSampleEntry subSampleEntry = new SubSampleInformationBox.SubSampleEntry();
                                            Iterator it13 = it7;
                                            long j16 = j15;
                                            subSampleEntry.getSubsampleEntries().addAll(next.getSubsampleEntries());
                                            if (j16 != 0) {
                                                subSampleEntry.setSampleDelta(next.getSampleDelta() + j16);
                                                j15 = 0;
                                            } else {
                                                subSampleEntry.setSampleDelta(next.getSampleDelta());
                                                j15 = j16;
                                            }
                                            aVar2.f56493l.getEntries().add(subSampleEntry);
                                            it11 = it12;
                                            it7 = it13;
                                        }
                                    } else {
                                        str2 = str3;
                                        arrayList = arrayList5;
                                    }
                                    it2 = it7;
                                    for (TrackRunBox trackRunBox : trackFragmentBox.getBoxes(TrackRunBox.class)) {
                                        TrackFragmentHeaderBox trackFragmentHeaderBox2 = trackFragmentBox.getTrackFragmentHeaderBox();
                                        Iterator<TrackRunBox.Entry> it14 = trackRunBox.getEntries().iterator();
                                        TrackFragmentBox trackFragmentBox2 = trackFragmentBox;
                                        int i12 = 1;
                                        long j17 = j14;
                                        boolean z5 = true;
                                        while (it14.hasNext()) {
                                            TrackRunBox.Entry next2 = it14.next();
                                            if (!trackRunBox.isSampleDurationPresent()) {
                                                trackFragmentHeaderBox = trackFragmentHeaderBox2;
                                                it3 = it14;
                                                it4 = it6;
                                                trackExtendsBox = trackExtendsBox2;
                                                long j18 = j13;
                                                if (trackFragmentHeaderBox.hasDefaultSampleDuration()) {
                                                    arrayList2.add(new TimeToSampleBox.Entry(j18, trackFragmentHeaderBox.getDefaultSampleDuration()));
                                                } else {
                                                    arrayList2.add(new TimeToSampleBox.Entry(j18, trackExtendsBox.getDefaultSampleDuration()));
                                                }
                                            } else if (arrayList2.size() == 0 || ((TimeToSampleBox.Entry) j0.f.d(i12, arrayList2)).getDelta() != next2.getSampleDuration()) {
                                                trackFragmentHeaderBox = trackFragmentHeaderBox2;
                                                it3 = it14;
                                                it4 = it6;
                                                trackExtendsBox = trackExtendsBox2;
                                                arrayList2.add(new TimeToSampleBox.Entry(j13, next2.getSampleDuration()));
                                            } else {
                                                TimeToSampleBox.Entry entry = (TimeToSampleBox.Entry) j0.f.d(i12, arrayList2);
                                                trackFragmentHeaderBox = trackFragmentHeaderBox2;
                                                it3 = it14;
                                                entry.setCount(entry.getCount() + j13);
                                                it4 = it6;
                                                trackExtendsBox = trackExtendsBox2;
                                            }
                                            if (trackRunBox.isSampleCompositionTimeOffsetPresent()) {
                                                if (aVar2.f56488g.size() != 0) {
                                                    i11 = 1;
                                                    if (((CompositionTimeToSample.Entry) j0.f.d(1, aVar2.f56488g)).getOffset() == next2.getSampleCompositionTimeOffset()) {
                                                        CompositionTimeToSample.Entry entry2 = (CompositionTimeToSample.Entry) j0.f.d(1, aVar2.f56488g);
                                                        entry2.setCount(entry2.getCount() + 1);
                                                    }
                                                } else {
                                                    i11 = 1;
                                                }
                                                aVar2.f56488g.add(new CompositionTimeToSample.Entry(i11, zm.a.l(next2.getSampleCompositionTimeOffset())));
                                            }
                                            SampleFlags sampleFlags = trackRunBox.isSampleFlagsPresent() ? next2.getSampleFlags() : (z5 && trackRunBox.isFirstSampleFlagsPresent()) ? trackRunBox.getFirstSampleFlags() : trackFragmentHeaderBox.hasDefaultSampleFlags() ? trackFragmentHeaderBox.getDefaultSampleFlags() : trackExtendsBox.getDefaultSampleFlags();
                                            if (sampleFlags == null || sampleFlags.isSampleIsDifferenceSample()) {
                                                i10 = 1;
                                            } else {
                                                i10 = 1;
                                                aVar2.f56489h = zm.a.h(aVar2.f56489h, j17);
                                            }
                                            j13 = 1;
                                            j17++;
                                            i12 = i10;
                                            trackFragmentHeaderBox2 = trackFragmentHeaderBox;
                                            it6 = it4;
                                            trackExtendsBox2 = trackExtendsBox;
                                            it14 = it3;
                                            z5 = false;
                                        }
                                        trackFragmentBox = trackFragmentBox2;
                                        j14 = j17;
                                    }
                                } else {
                                    it = it9;
                                    it2 = it7;
                                    str2 = str3;
                                    arrayList = arrayList5;
                                }
                                it8 = it10;
                                it9 = it;
                                str3 = str2;
                                arrayList5 = arrayList;
                                it7 = it2;
                                it6 = it6;
                                trackExtendsBox2 = trackExtendsBox2;
                            }
                        }
                    }
                    j11 = j10;
                    str3 = str3;
                    arrayList5 = arrayList5;
                    it7 = it7;
                    it6 = it6;
                }
                j11 = j10;
                j12 = j13;
            }
            Iterator it15 = arrayList5.iterator();
            while (it15.hasNext()) {
                for (TrackFragmentBox trackFragmentBox3 : ((MovieFragmentBox) it15.next()).getBoxes(TrackFragmentBox.class)) {
                    if (trackFragmentBox3.getTrackFragmentHeaderBox().getTrackId() == j10) {
                        List boxes2 = sampleTableBox.getBoxes(SampleGroupDescriptionBox.class);
                        List c11 = zm.b.c(SampleGroupDescriptionBox.TYPE, trackFragmentBox3, false);
                        List c12 = zm.b.c(SampleToGroupBox.TYPE, trackFragmentBox3, false);
                        HashMap hashMap2 = aVar2.f56478c;
                        b(boxes2, c11, c12, hashMap2, 0L);
                        aVar2.f56478c = hashMap2;
                    }
                }
            }
        } else {
            List boxes3 = sampleTableBox.getBoxes(SampleGroupDescriptionBox.class);
            List boxes4 = sampleTableBox.getBoxes(SampleToGroupBox.class);
            HashMap hashMap3 = aVar2.f56478c;
            b(boxes3, null, boxes4, hashMap3, 0L);
            aVar2.f56478c = hashMap3;
        }
        aVar2.f56487f = TimeToSampleBox.blowupTimeToSamples(arrayList2);
        MediaHeaderBox mediaHeaderBox = trackBox.getMediaBox().getMediaHeaderBox();
        TrackHeaderBox trackHeaderBox = trackBox.getTrackHeaderBox();
        aVar2.f56491j.f56502i = trackHeaderBox.getTrackId();
        aVar2.f56491j.f56497d = mediaHeaderBox.getCreationTime();
        aVar2.f56491j.f56495b = mediaHeaderBox.getLanguage();
        i iVar2 = aVar2.f56491j;
        mediaHeaderBox.getModificationTime();
        iVar2.getClass();
        aVar2.f56491j.f56496c = mediaHeaderBox.getTimescale();
        aVar2.f56491j.f56500g = trackHeaderBox.getHeight();
        aVar2.f56491j.f56499f = trackHeaderBox.getWidth();
        aVar2.f56491j.f56494a = trackHeaderBox.getLayer();
        aVar2.f56491j.f56498e = trackHeaderBox.getMatrix();
        aVar2.f56491j.f56501h = trackHeaderBox.getVolume();
        EditListBox editListBox = (EditListBox) zm.b.a(trackBox, "edts/elst");
        MovieHeaderBox movieHeaderBox = (MovieHeaderBox) zm.b.b(fVar, "moov/mvhd");
        if (editListBox != null) {
            e eVar = aVar2;
            for (EditListBox.Entry entry3 : editListBox.getEntries()) {
                ArrayList arrayList6 = eVar.f56477b;
                long mediaTime = entry3.getMediaTime();
                long timescale = mediaHeaderBox.getTimescale();
                double mediaRate = entry3.getMediaRate();
                c cVar = new c();
                cVar.f56479a = timescale;
                cVar.f56480b = entry3.getSegmentDuration() / movieHeaderBox.getTimescale();
                cVar.f56481c = mediaTime;
                cVar.f56482d = mediaRate;
                arrayList6.add(cVar);
                eVar = this;
                mediaHeaderBox = mediaHeaderBox;
            }
        }
    }

    public static void b(List list, List list2, List list3, HashMap hashMap, long j10) {
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            SampleToGroupBox sampleToGroupBox = (SampleToGroupBox) it.next();
            int i10 = 0;
            for (SampleToGroupBox.Entry entry : sampleToGroupBox.getEntries()) {
                if (entry.getGroupDescriptionIndex() > 0) {
                    GroupEntry groupEntry = null;
                    if (entry.getGroupDescriptionIndex() > 65535) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            SampleGroupDescriptionBox sampleGroupDescriptionBox = (SampleGroupDescriptionBox) it2.next();
                            if (sampleGroupDescriptionBox.getGroupingType().equals(sampleToGroupBox.getGroupingType())) {
                                groupEntry = sampleGroupDescriptionBox.getGroupEntries().get((entry.getGroupDescriptionIndex() - 1) & 65535);
                            }
                        }
                    } else {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            SampleGroupDescriptionBox sampleGroupDescriptionBox2 = (SampleGroupDescriptionBox) it3.next();
                            if (sampleGroupDescriptionBox2.getGroupingType().equals(sampleToGroupBox.getGroupingType())) {
                                groupEntry = sampleGroupDescriptionBox2.getGroupEntries().get(entry.getGroupDescriptionIndex() - 1);
                            }
                        }
                    }
                    long[] jArr = (long[]) hashMap.get(groupEntry);
                    if (jArr == null) {
                        jArr = new long[0];
                    }
                    long[] jArr2 = new long[zm.a.l(entry.getSampleCount()) + jArr.length];
                    System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
                    int i11 = 0;
                    while (true) {
                        long j11 = i11;
                        if (j11 >= entry.getSampleCount()) {
                            break;
                        }
                        jArr2[jArr.length + i11] = j10 + i10 + j11;
                        i11++;
                    }
                    hashMap.put(groupEntry, jArr2);
                }
                i10 = (int) (entry.getSampleCount() + i10);
            }
        }
    }

    @Override // um.h
    public final synchronized long[] E1() {
        return this.f56487f;
    }

    @Override // um.h
    public final List J() {
        return this.f56488g;
    }

    @Override // um.h
    public final long[] Y() {
        long[] jArr = this.f56489h;
        if (jArr == null || jArr.length == this.f56485d.f57302a.size()) {
            return null;
        }
        return jArr;
    }

    @Override // um.h
    public final SubSampleInformationBox b0() {
        return this.f56493l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // um.h
    public final String getHandler() {
        return this.f56492k;
    }

    @Override // um.h
    public final i o1() {
        return this.f56491j;
    }

    @Override // um.h
    public final List o2() {
        return this.f56490i;
    }

    @Override // um.h
    public final List s0() {
        return this.f56486e.getBoxes(SampleEntry.class);
    }

    @Override // um.h
    public final List w0() {
        return this.f56485d;
    }
}
