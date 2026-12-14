package vm;

import Am.b;
import Am.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.mp4parser.boxes.iso14496.part12.ChunkOffsetBox;
import org.mp4parser.boxes.iso14496.part12.CompositionTimeToSample;
import org.mp4parser.boxes.iso14496.part12.DataEntryUrlBox;
import org.mp4parser.boxes.iso14496.part12.DataInformationBox;
import org.mp4parser.boxes.iso14496.part12.DataReferenceBox;
import org.mp4parser.boxes.iso14496.part12.EditBox;
import org.mp4parser.boxes.iso14496.part12.EditListBox;
import org.mp4parser.boxes.iso14496.part12.FileTypeBox;
import org.mp4parser.boxes.iso14496.part12.HandlerBox;
import org.mp4parser.boxes.iso14496.part12.HintMediaHeaderBox;
import org.mp4parser.boxes.iso14496.part12.MediaBox;
import org.mp4parser.boxes.iso14496.part12.MediaHeaderBox;
import org.mp4parser.boxes.iso14496.part12.MediaInformationBox;
import org.mp4parser.boxes.iso14496.part12.MovieBox;
import org.mp4parser.boxes.iso14496.part12.MovieHeaderBox;
import org.mp4parser.boxes.iso14496.part12.NullMediaHeaderBox;
import org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationOffsetsBox;
import org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox;
import org.mp4parser.boxes.iso14496.part12.SampleDependencyTypeBox;
import org.mp4parser.boxes.iso14496.part12.SampleDescriptionBox;
import org.mp4parser.boxes.iso14496.part12.SampleSizeBox;
import org.mp4parser.boxes.iso14496.part12.SampleTableBox;
import org.mp4parser.boxes.iso14496.part12.SampleToChunkBox;
import org.mp4parser.boxes.iso14496.part12.SoundMediaHeaderBox;
import org.mp4parser.boxes.iso14496.part12.StaticChunkOffsetBox;
import org.mp4parser.boxes.iso14496.part12.SubtitleMediaHeaderBox;
import org.mp4parser.boxes.iso14496.part12.SyncSampleBox;
import org.mp4parser.boxes.iso14496.part12.TimeToSampleBox;
import org.mp4parser.boxes.iso14496.part12.TrackBox;
import org.mp4parser.boxes.iso14496.part12.TrackHeaderBox;
import org.mp4parser.boxes.iso14496.part12.VideoMediaHeaderBox;
import org.mp4parser.boxes.iso23001.part7.CencSampleAuxiliaryDataFormat;
import org.mp4parser.boxes.iso23001.part7.SampleEncryptionBox;
import org.mp4parser.boxes.sampleentry.VisualSampleEntry;
import org.mp4parser.boxes.samplegrouping.GroupEntry;
import org.mp4parser.boxes.samplegrouping.SampleGroupDescriptionBox;
import org.mp4parser.boxes.samplegrouping.SampleToGroupBox;
import tj.c;
import um.e;
import um.g;
import um.h;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: f, reason: collision with root package name */
    public static final b f56890f = d.b(a.class);

    /* renamed from: a, reason: collision with root package name */
    public HashMap f56891a;

    /* renamed from: b, reason: collision with root package name */
    public HashSet f56892b;

    /* renamed from: c, reason: collision with root package name */
    public HashMap f56893c;

    /* renamed from: d, reason: collision with root package name */
    public HashMap f56894d;

    /* renamed from: e, reason: collision with root package name */
    public c f56895e;

    public static long b(um.d dVar) {
        long j10 = ((h) dVar.f56484b.iterator().next()).o1().f56496c;
        Iterator it = dVar.f56484b.iterator();
        while (it.hasNext()) {
            long j11 = ((h) it.next()).o1().f56496c;
            long j12 = j10;
            long j13 = j11;
            while (j13 > 0) {
                long j14 = j12 % j13;
                j12 = j13;
                j13 = j14;
            }
            j10 *= j11 / j12;
        }
        return j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v23, types: [org.mp4parser.boxes.iso14496.part12.MediaInformationBox, rm.b] */
    /* JADX WARN: Type inference failed for: r2v31, types: [ym.a] */
    /* JADX WARN: Type inference failed for: r30v0, types: [rm.b] */
    /* JADX WARN: Type inference failed for: r31v0, types: [rm.b] */
    /* JADX WARN: Type inference failed for: r32v2, types: [rm.b, rm.c] */
    /* JADX WARN: Type inference failed for: r8v47, types: [org.mp4parser.boxes.iso14496.part12.DataInformationBox, rm.b, rm.c] */
    public final rm.b a(um.d dVar) {
        int i10;
        ArrayList arrayList;
        Iterator it;
        um.a aVar;
        EditBox editBox;
        Double d7;
        HashSet hashSet;
        HashMap hashMap;
        Integer num;
        int i11;
        Double d8;
        List list;
        long j10;
        MovieBox movieBox;
        MediaBox mediaBox;
        Iterator it2;
        long a2;
        HashSet hashSet2;
        double d10;
        a aVar2 = this;
        um.d dVar2 = dVar;
        HashSet hashSet3 = aVar2.f56892b;
        HashMap hashMap2 = aVar2.f56891a;
        HashMap hashMap3 = aVar2.f56894d;
        Double valueOf = Double.valueOf(0.0d);
        int i12 = 0;
        Integer num2 = 0;
        if (aVar2.f56895e == null) {
            aVar2.f56895e = new c(16);
        }
        b bVar = f56890f;
        bVar.t(dVar2, "Creating movie {}");
        for (h hVar : dVar2.f56484b) {
            List w02 = hVar.w0();
            int size = w02.size();
            long[] jArr = new long[size];
            for (int i13 = 0; i13 < size; i13++) {
                jArr[i13] = ((g) w02.get(i13)).getSize();
            }
            hashMap3.put(hVar, jArr);
        }
        rm.b bVar2 = new rm.b();
        LinkedList linkedList = new LinkedList();
        linkedList.add("mp42");
        linkedList.add("iso6");
        linkedList.add(VisualSampleEntry.TYPE3);
        linkedList.add("isom");
        long j11 = 1;
        bVar2.addBox(new FileTypeBox("iso6", 1L, linkedList));
        HashMap hashMap4 = new HashMap();
        Iterator it3 = dVar2.f56484b.iterator();
        while (it3.hasNext()) {
            h hVar2 = (h) it3.next();
            long j12 = j11;
            aVar2.f56895e.getClass();
            long[] jArr2 = new long[1];
            jArr2[i12] = j12;
            long[] E12 = hVar2.E1();
            int i14 = i12;
            long[] Y10 = hVar2.Y();
            Integer num3 = num2;
            Iterator it4 = it3;
            long j13 = hVar2.o1().f56496c;
            int i15 = i14;
            double d11 = 0.0d;
            while (i15 < E12.length) {
                HashSet hashSet4 = hashSet3;
                HashMap hashMap5 = hashMap2;
                double d12 = (E12[i15] / j13) + d11;
                if (d12 >= 2.0d) {
                    if (Y10 != null) {
                        hashSet2 = hashSet4;
                        d10 = d12;
                        if (Arrays.binarySearch(Y10, i15 + 1) < 0) {
                        }
                    } else {
                        hashSet2 = hashSet4;
                    }
                    if (i15 > 0) {
                        long[] jArr3 = new long[1];
                        jArr3[i14] = i15 + 1;
                        jArr2 = zm.a.h(jArr2, jArr3);
                    }
                    d10 = 0.0d;
                } else {
                    hashSet2 = hashSet4;
                    d10 = d12;
                }
                i15++;
                hashSet3 = hashSet2;
                hashMap2 = hashMap5;
                d11 = d10;
            }
            HashSet hashSet5 = hashSet3;
            HashMap hashMap6 = hashMap2;
            int[] iArr = new int[jArr2.length];
            int i16 = i14;
            while (i16 < jArr2.length) {
                int i17 = i16 + 1;
                iArr[i16] = zm.a.l((jArr2.length == i17 ? hVar2.w0().size() : jArr2[i17] - j12) - (jArr2[i16] - j12));
                i16 = i17;
            }
            hashMap4.put(hVar2, iArr);
            aVar2 = this;
            j11 = j12;
            i12 = i14;
            num2 = num3;
            it3 = it4;
            hashSet3 = hashSet5;
            hashMap2 = hashMap6;
        }
        HashSet hashSet6 = hashSet3;
        HashMap hashMap7 = hashMap2;
        int i18 = i12;
        Integer num4 = num2;
        long j14 = j11;
        MovieBox movieBox2 = new MovieBox();
        MovieHeaderBox movieHeaderBox = new MovieHeaderBox();
        movieHeaderBox.setCreationTime(new Date());
        movieHeaderBox.setModificationTime(new Date());
        movieHeaderBox.setMatrix(dVar2.f56483a);
        long b7 = b(dVar2);
        Iterator it5 = dVar2.f56484b.iterator();
        long j15 = 0;
        while (it5.hasNext()) {
            h hVar3 = (h) it5.next();
            um.a aVar3 = (um.a) hVar3;
            ArrayList arrayList2 = aVar3.f56477b;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                it2 = it5;
                a2 = (aVar3.a() * b7) / hVar3.o1().f56496c;
            } else {
                double d13 = 0.0d;
                while (arrayList2.iterator().hasNext()) {
                    d13 += (long) ((um.c) r10.next()).f56480b;
                    it5 = it5;
                }
                it2 = it5;
                a2 = (long) (b7 * d13);
            }
            if (a2 > j15) {
                j15 = a2;
            }
            it5 = it2;
        }
        movieHeaderBox.setDuration(j15);
        movieHeaderBox.setTimescale(b7);
        long j16 = 0;
        for (h hVar4 : dVar2.f56484b) {
            if (j16 < hVar4.o1().f56502i) {
                j16 = hVar4.o1().f56502i;
            }
        }
        movieHeaderBox.setNextTrackId(j16 + j14);
        movieBox2.addBox(movieHeaderBox);
        Iterator it6 = dVar2.f56484b.iterator();
        while (it6.hasNext()) {
            h hVar5 = (h) it6.next();
            TrackBox trackBox = new TrackBox();
            TrackHeaderBox trackHeaderBox = new TrackHeaderBox();
            trackHeaderBox.setEnabled(true);
            trackHeaderBox.setInMovie(true);
            trackHeaderBox.setMatrix(hVar5.o1().f56498e);
            hVar5.o1().getClass();
            trackHeaderBox.setAlternateGroup(i18);
            trackHeaderBox.setCreationTime(hVar5.o1().f56497d);
            um.a aVar4 = (um.a) hVar5;
            ArrayList arrayList3 = aVar4.f56477b;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                arrayList = arrayList3;
                trackHeaderBox.setDuration((b(dVar2) * aVar4.a()) / hVar5.o1().f56496c);
            } else {
                long j17 = 0;
                for (Iterator it7 = arrayList3.iterator(); it7.hasNext(); it7 = it7) {
                    j17 += (long) ((um.c) it7.next()).f56480b;
                    arrayList3 = arrayList3;
                }
                arrayList = arrayList3;
                trackHeaderBox.setDuration(hVar5.o1().f56496c * j17);
            }
            trackHeaderBox.setHeight(hVar5.o1().f56500g);
            trackHeaderBox.setWidth(hVar5.o1().f56499f);
            trackHeaderBox.setLayer(hVar5.o1().f56494a);
            trackHeaderBox.setModificationTime(new Date());
            trackHeaderBox.setTrackId(hVar5.o1().f56502i);
            trackHeaderBox.setVolume(hVar5.o1().f56501h);
            trackBox.addBox(trackHeaderBox);
            if (arrayList == null || arrayList.size() <= 0) {
                it = it6;
                aVar = aVar4;
                editBox = null;
            } else {
                EditListBox editListBox = new EditListBox();
                editListBox.setVersion(0);
                ArrayList arrayList4 = new ArrayList();
                Iterator it8 = arrayList.iterator();
                while (it8.hasNext()) {
                    um.c cVar = (um.c) it8.next();
                    um.a aVar5 = aVar4;
                    Iterator it9 = it8;
                    double d14 = cVar.f56480b;
                    Iterator it10 = it6;
                    long j18 = ((h) dVar2.f56484b.iterator().next()).o1().f56496c;
                    Iterator it11 = dVar2.f56484b.iterator();
                    while (it11.hasNext()) {
                        Iterator it12 = it11;
                        long j19 = ((h) it11.next()).o1().f56496c;
                        while (j18 > 0) {
                            long j20 = j18;
                            j18 = j19 % j18;
                            j19 = j20;
                        }
                        j18 = j19;
                        it11 = it12;
                    }
                    EditListBox editListBox2 = editListBox;
                    arrayList4.add(new EditListBox.Entry(editListBox2, Math.round(d14 * j18), (cVar.f56481c * hVar5.o1().f56496c) / cVar.f56479a, cVar.f56482d));
                    editListBox = editListBox2;
                    aVar4 = aVar5;
                    it8 = it9;
                    it6 = it10;
                    dVar2 = dVar;
                }
                it = it6;
                EditListBox editListBox3 = editListBox;
                aVar = aVar4;
                editListBox3.setEntries(arrayList4);
                editBox = new EditBox();
                editBox.addBox(editListBox3);
            }
            trackBox.addBox(editBox);
            MediaBox mediaBox2 = new MediaBox();
            trackBox.addBox(mediaBox2);
            MediaHeaderBox mediaHeaderBox = new MediaHeaderBox();
            mediaHeaderBox.setCreationTime(hVar5.o1().f56497d);
            mediaHeaderBox.setDuration(aVar.a());
            mediaHeaderBox.setTimescale(hVar5.o1().f56496c);
            mediaHeaderBox.setLanguage(hVar5.o1().f56495b);
            mediaBox2.addBox(mediaHeaderBox);
            HandlerBox handlerBox = new HandlerBox();
            mediaBox2.addBox(handlerBox);
            handlerBox.setHandlerType(hVar5.getHandler());
            ?? mediaInformationBox = new MediaInformationBox();
            if (hVar5.getHandler().equals("vide")) {
                mediaInformationBox.addBox(new VideoMediaHeaderBox());
            } else if (hVar5.getHandler().equals("soun")) {
                mediaInformationBox.addBox(new SoundMediaHeaderBox());
            } else if (hVar5.getHandler().equals("text")) {
                mediaInformationBox.addBox(new NullMediaHeaderBox());
            } else if (hVar5.getHandler().equals("subt")) {
                mediaInformationBox.addBox(new SubtitleMediaHeaderBox());
            } else if (hVar5.getHandler().equals("hint")) {
                mediaInformationBox.addBox(new HintMediaHeaderBox());
            } else if (hVar5.getHandler().equals("sbtl")) {
                mediaInformationBox.addBox(new NullMediaHeaderBox());
            }
            ?? dataInformationBox = new DataInformationBox();
            DataReferenceBox dataReferenceBox = new DataReferenceBox();
            dataInformationBox.addBox(dataReferenceBox);
            DataEntryUrlBox dataEntryUrlBox = new DataEntryUrlBox();
            dataEntryUrlBox.setFlags(1);
            dataReferenceBox.addBox(dataEntryUrlBox);
            mediaInformationBox.addBox(dataInformationBox);
            SampleTableBox sampleTableBox = new SampleTableBox();
            SampleDescriptionBox sampleDescriptionBox = new SampleDescriptionBox();
            sampleDescriptionBox.setBoxes(hVar5.s0());
            sampleTableBox.addBox(sampleDescriptionBox);
            ArrayList arrayList5 = new ArrayList();
            long[] E13 = hVar5.E1();
            int length = E13.length;
            TimeToSampleBox.Entry entry = null;
            int i19 = 0;
            while (i19 < length) {
                int i20 = length;
                int i21 = i19;
                long j21 = E13[i21];
                if (entry == null || entry.getDelta() != j21) {
                    movieBox = movieBox2;
                    mediaBox = mediaBox2;
                    entry = new TimeToSampleBox.Entry(j14, j21);
                    arrayList5.add(entry);
                } else {
                    entry.setCount(entry.getCount() + j14);
                    movieBox = movieBox2;
                    mediaBox = mediaBox2;
                }
                i19 = i21 + 1;
                length = i20;
                movieBox2 = movieBox;
                mediaBox2 = mediaBox;
                j14 = 1;
            }
            ?? r30 = movieBox2;
            ?? r31 = mediaBox2;
            TimeToSampleBox timeToSampleBox = new TimeToSampleBox();
            timeToSampleBox.setEntries(arrayList5);
            sampleTableBox.addBox(timeToSampleBox);
            List<CompositionTimeToSample.Entry> J10 = hVar5.J();
            if (J10 != null && !J10.isEmpty()) {
                CompositionTimeToSample compositionTimeToSample = new CompositionTimeToSample();
                compositionTimeToSample.setEntries(J10);
                sampleTableBox.addBox(compositionTimeToSample);
            }
            long[] Y11 = hVar5.Y();
            if (Y11 != null && Y11.length > 0) {
                SyncSampleBox syncSampleBox = new SyncSampleBox();
                syncSampleBox.setSampleNumber(Y11);
                sampleTableBox.addBox(syncSampleBox);
            }
            if (hVar5.o2() != null && !hVar5.o2().isEmpty()) {
                SampleDependencyTypeBox sampleDependencyTypeBox = new SampleDependencyTypeBox();
                sampleDependencyTypeBox.setEntries(hVar5.o2());
                sampleTableBox.addBox(sampleDependencyTypeBox);
            }
            int[] iArr2 = (int[]) hashMap4.get(hVar5);
            SampleToChunkBox sampleToChunkBox = new SampleToChunkBox();
            sampleToChunkBox.setEntries(new LinkedList());
            List w03 = hVar5.w0();
            List s02 = hVar5.s0();
            long j22 = -2147483648L;
            long j23 = -2147483648L;
            um.a aVar6 = aVar;
            int i22 = 0;
            int i23 = 0;
            while (i22 < iArr2.length) {
                int indexOf = s02.indexOf(((g) w03.get(i23)).a()) + 1;
                int[] iArr3 = iArr2;
                List list2 = s02;
                int i24 = i22;
                if (j23 == iArr3[i22] && j22 == indexOf) {
                    j10 = j22;
                    list = w03;
                } else {
                    list = w03;
                    j10 = indexOf;
                    sampleToChunkBox.getEntries().add(new SampleToChunkBox.Entry(i24 + 1, iArr3[i24], j10));
                    j23 = iArr3[i24];
                }
                i23 += iArr3[i24];
                i22 = i24 + 1;
                iArr2 = iArr3;
                s02 = list2;
                w03 = list;
                j22 = j10;
            }
            sampleTableBox.addBox(sampleToChunkBox);
            SampleSizeBox sampleSizeBox = new SampleSizeBox();
            sampleSizeBox.setSampleSizes((long[]) hashMap3.get(hVar5));
            sampleTableBox.addBox(sampleSizeBox);
            HashMap hashMap8 = hashMap7;
            if (hashMap8.get(hVar5) == null) {
                bVar.t(Long.valueOf(hVar5.o1().f56502i), "Calculating chunk offsets for track_{}");
                ArrayList arrayList6 = new ArrayList(hashMap4.keySet());
                Collections.sort(arrayList6, new C1.g(22));
                HashMap hashMap9 = new HashMap();
                HashMap hashMap10 = new HashMap();
                HashMap hashMap11 = new HashMap();
                Iterator it13 = arrayList6.iterator();
                while (it13.hasNext()) {
                    h hVar6 = (h) it13.next();
                    ArrayList arrayList7 = arrayList6;
                    Integer num5 = num4;
                    hashMap9.put(hVar6, num5);
                    hashMap10.put(hVar6, num5);
                    hashMap11.put(hVar6, valueOf);
                    hashMap8.put(hVar6, new StaticChunkOffsetBox());
                    it13 = it13;
                    num4 = num5;
                    arrayList6 = arrayList7;
                }
                ArrayList arrayList8 = arrayList6;
                long j24 = 0;
                while (true) {
                    num = num4;
                    Iterator it14 = arrayList8.iterator();
                    long j25 = j24;
                    h hVar7 = null;
                    while (it14.hasNext()) {
                        h hVar8 = (h) it14.next();
                        if (hVar7 == null || ((Double) hashMap11.get(hVar8)).doubleValue() < ((Double) hashMap11.get(hVar7)).doubleValue()) {
                            d8 = valueOf;
                            if (((Integer) hashMap9.get(hVar8)).intValue() < ((int[]) hashMap4.get(hVar8)).length) {
                                hVar7 = hVar8;
                            }
                        } else {
                            d8 = valueOf;
                        }
                        valueOf = d8;
                    }
                    d7 = valueOf;
                    if (hVar7 == null) {
                        break;
                    }
                    ChunkOffsetBox chunkOffsetBox = (ChunkOffsetBox) hashMap8.get(hVar7);
                    num4 = num;
                    rm.b bVar3 = bVar2;
                    chunkOffsetBox.setChunkOffsets(zm.a.h(chunkOffsetBox.getChunkOffsets(), j25));
                    int intValue = ((Integer) hashMap9.get(hVar7)).intValue();
                    int i25 = ((int[]) hashMap4.get(hVar7))[intValue];
                    int intValue2 = ((Integer) hashMap10.get(hVar7)).intValue();
                    double doubleValue = ((Double) hashMap11.get(hVar7)).doubleValue();
                    long[] E14 = hVar7.E1();
                    int i26 = intValue2;
                    while (true) {
                        i11 = intValue2 + i25;
                        if (i26 < i11) {
                            j25 += ((long[]) hashMap3.get(hVar7))[i26];
                            doubleValue = (E14[i26] / hVar7.o1().f56496c) + doubleValue;
                            i26++;
                            hashMap3 = hashMap3;
                        }
                    }
                    hashMap9.put(hVar7, Integer.valueOf(intValue + 1));
                    hashMap10.put(hVar7, Integer.valueOf(i11));
                    hashMap11.put(hVar7, Double.valueOf(doubleValue));
                    bVar2 = bVar3;
                    valueOf = d7;
                    j24 = j25;
                }
                num4 = num;
            } else {
                d7 = valueOf;
            }
            HashMap hashMap12 = hashMap3;
            rm.b bVar4 = bVar2;
            sampleTableBox.addBox((rm.c) hashMap8.get(hVar5));
            HashMap hashMap13 = new HashMap();
            for (Map.Entry entry2 : aVar6.f56478c.entrySet()) {
                String type = ((GroupEntry) entry2.getKey()).getType();
                List list3 = (List) hashMap13.get(type);
                if (list3 == null) {
                    list3 = new ArrayList();
                    hashMap13.put(type, list3);
                }
                list3.add((GroupEntry) entry2.getKey());
            }
            Iterator it15 = hashMap13.entrySet().iterator();
            Object obj = mediaInformationBox;
            while (it15.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it15.next();
                SampleGroupDescriptionBox sampleGroupDescriptionBox = new SampleGroupDescriptionBox();
                String str = (String) entry3.getKey();
                sampleGroupDescriptionBox.setGroupingType(str);
                sampleGroupDescriptionBox.setGroupEntries((List) entry3.getValue());
                SampleToGroupBox sampleToGroupBox = new SampleToGroupBox();
                sampleToGroupBox.setGroupingType(str);
                int i27 = 0;
                SampleToGroupBox.Entry entry4 = null;
                Object obj2 = obj;
                while (i27 < hVar5.w0().size()) {
                    int i28 = 0;
                    int i29 = 0;
                    Object obj3 = obj2;
                    while (true) {
                        hashMap = hashMap8;
                        if (i28 >= ((List) entry3.getValue()).size()) {
                            break;
                        }
                        Iterator it16 = it15;
                        Object obj4 = obj3;
                        if (Arrays.binarySearch((long[]) aVar6.f56478c.get((GroupEntry) ((List) entry3.getValue()).get(i28)), i27) >= 0) {
                            i29 = i28 + 1;
                        }
                        i28++;
                        it15 = it16;
                        hashMap8 = hashMap;
                        obj3 = obj4;
                    }
                    Iterator it17 = it15;
                    Object obj5 = obj3;
                    if (entry4 == null || entry4.getGroupDescriptionIndex() != i29) {
                        entry4 = new SampleToGroupBox.Entry(1L, i29);
                        sampleToGroupBox.getEntries().add(entry4);
                    } else {
                        entry4.setSampleCount(entry4.getSampleCount() + 1);
                    }
                    i27++;
                    it15 = it17;
                    hashMap8 = hashMap;
                    obj2 = obj5;
                }
                sampleTableBox.addBox(sampleGroupDescriptionBox);
                sampleTableBox.addBox(sampleToGroupBox);
                it15 = it15;
                hashMap8 = hashMap8;
                obj = obj2;
            }
            HashMap hashMap14 = hashMap8;
            ?? r32 = obj;
            if (hVar5 instanceof ym.a) {
                ?? r22 = (ym.a) hVar5;
                int[] iArr4 = (int[]) hashMap4.get(hVar5);
                SampleAuxiliaryInformationSizesBox sampleAuxiliaryInformationSizesBox = new SampleAuxiliaryInformationSizesBox();
                sampleAuxiliaryInformationSizesBox.setAuxInfoType("cenc");
                sampleAuxiliaryInformationSizesBox.setFlags(1);
                ArrayList R12 = r22.R1();
                sampleAuxiliaryInformationSizesBox.setDefaultSampleInfoSize(8);
                sampleAuxiliaryInformationSizesBox.setSampleCount(((e) r22).f56485d.f57302a.size());
                SampleAuxiliaryInformationOffsetsBox sampleAuxiliaryInformationOffsetsBox = new SampleAuxiliaryInformationOffsetsBox();
                SampleEncryptionBox sampleEncryptionBox = new SampleEncryptionBox();
                sampleEncryptionBox.setSubSampleEncryption(false);
                sampleEncryptionBox.setEntries(R12);
                long offsetToFirstIV = sampleEncryptionBox.getOffsetToFirstIV();
                long[] jArr4 = new long[iArr4.length];
                long j26 = offsetToFirstIV;
                int i30 = 0;
                int i31 = 0;
                while (i30 < iArr4.length) {
                    jArr4[i30] = j26;
                    int i32 = 0;
                    while (i32 < iArr4[i30]) {
                        j26 += ((CencSampleAuxiliaryDataFormat) R12.get(i31)).getSize();
                        i32++;
                        i31++;
                        i30 = i30;
                    }
                    i30++;
                }
                sampleAuxiliaryInformationOffsetsBox.setOffsets(jArr4);
                sampleTableBox.addBox(sampleAuxiliaryInformationSizesBox);
                sampleTableBox.addBox(sampleAuxiliaryInformationOffsetsBox);
                sampleTableBox.addBox(sampleEncryptionBox);
                hashSet = hashSet6;
                hashSet.add(sampleAuxiliaryInformationOffsetsBox);
            } else {
                hashSet = hashSet6;
            }
            if (hVar5.b0() != null) {
                sampleTableBox.addBox(hVar5.b0());
            }
            bVar.t(Long.valueOf(hVar5.o1().f56502i), "done with stbl for track_{}");
            r32.addBox(sampleTableBox);
            r31.addBox(r32);
            bVar.t(Long.valueOf(hVar5.o1().f56502i), "done with trak for track_{}");
            r30.addBox(trackBox);
            hashSet6 = hashSet;
            movieBox2 = r30;
            it6 = it;
            bVar2 = bVar4;
            valueOf = d7;
            hashMap3 = hashMap12;
            j14 = 1;
            i18 = 0;
            dVar2 = dVar;
            hashMap7 = hashMap14;
        }
        MovieBox movieBox3 = movieBox2;
        rm.b bVar5 = bVar2;
        Double d15 = valueOf;
        HashSet hashSet7 = hashSet6;
        HashMap hashMap15 = hashMap7;
        bVar5.addBox(movieBox3);
        int i33 = 0;
        Iterator it18 = zm.b.c("trak/mdia/minf/stbl/stsz", movieBox3, false).iterator();
        long j27 = 0;
        while (it18.hasNext()) {
            long j28 = 0;
            for (long j29 : ((SampleSizeBox) it18.next()).getSampleSizes()) {
                j28 += j29;
            }
            j27 += j28;
        }
        bVar.l("About to create mdat");
        org.mp4parser.boxes.sampleentry.a aVar7 = new org.mp4parser.boxes.sampleentry.a();
        aVar7.f53703c = new ArrayList();
        aVar7.f53702b = j27;
        ArrayList arrayList9 = new ArrayList(hashMap4.keySet());
        Collections.sort(arrayList9, new C1.g(23));
        HashMap hashMap16 = new HashMap();
        HashMap hashMap17 = new HashMap();
        HashMap hashMap18 = new HashMap();
        Iterator it19 = arrayList9.iterator();
        while (it19.hasNext()) {
            h hVar9 = (h) it19.next();
            Integer num6 = num4;
            hashMap16.put(hVar9, num6);
            hashMap17.put(hVar9, num6);
            hashMap18.put(hVar9, d15);
        }
        while (true) {
            Iterator it20 = arrayList9.iterator();
            h hVar10 = null;
            while (it20.hasNext()) {
                h hVar11 = (h) it20.next();
                if (hVar10 == null || ((Double) hashMap18.get(hVar11)).doubleValue() < ((Double) hashMap18.get(hVar10)).doubleValue()) {
                    if (((Integer) hashMap16.get(hVar11)).intValue() < ((int[]) hashMap4.get(hVar11)).length) {
                        hVar10 = hVar11;
                    }
                }
            }
            if (hVar10 == null) {
                break;
            }
            int intValue3 = ((Integer) hashMap16.get(hVar10)).intValue();
            int i34 = ((int[]) hashMap4.get(hVar10))[intValue3];
            int intValue4 = ((Integer) hashMap17.get(hVar10)).intValue();
            double doubleValue2 = ((Double) hashMap18.get(hVar10)).doubleValue();
            HashSet hashSet8 = hashSet7;
            int i35 = intValue4;
            while (true) {
                i10 = intValue4 + i34;
                if (i35 < i10) {
                    doubleValue2 += hVar10.E1()[i35] / hVar10.o1().f56496c;
                    i35++;
                    arrayList9 = arrayList9;
                    bVar5 = bVar5;
                }
            }
            ((ArrayList) aVar7.f53703c).add(hVar10.w0().subList(intValue4, i10));
            hashMap16.put(hVar10, Integer.valueOf(intValue3 + 1));
            hashMap17.put(hVar10, Integer.valueOf(i10));
            hashMap18.put(hVar10, Double.valueOf(doubleValue2));
            arrayList9 = arrayList9;
            hashSet7 = hashSet8;
            bVar5 = bVar5;
            i33 = 0;
        }
        Iterator<rm.c> it21 = bVar5.getBoxes().iterator();
        long j30 = 16;
        while (it21.hasNext()) {
            j30 += it21.next().getSize();
        }
        bVar5.addBox(aVar7);
        bVar.l("mdat crated");
        Iterator it22 = hashMap15.values().iterator();
        while (it22.hasNext()) {
            long[] chunkOffsets = ((StaticChunkOffsetBox) it22.next()).getChunkOffsets();
            for (int i36 = i33; i36 < chunkOffsets.length; i36++) {
                chunkOffsets[i36] = chunkOffsets[i36] + j30;
            }
        }
        Iterator it23 = hashSet7.iterator();
        while (it23.hasNext()) {
            SampleAuxiliaryInformationOffsetsBox sampleAuxiliaryInformationOffsetsBox2 = (SampleAuxiliaryInformationOffsetsBox) it23.next();
            long k10 = zm.a.k(bVar5, sampleAuxiliaryInformationOffsetsBox2, sampleAuxiliaryInformationOffsetsBox2.getSize() + 44);
            long[] offsets = sampleAuxiliaryInformationOffsetsBox2.getOffsets();
            for (int i37 = i33; i37 < offsets.length; i37++) {
                offsets[i37] = offsets[i37] + k10;
            }
            sampleAuxiliaryInformationOffsetsBox2.setOffsets(offsets);
        }
        return bVar5;
    }
}
