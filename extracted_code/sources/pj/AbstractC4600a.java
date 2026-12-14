package pj;

import dc.C2914i0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.regex.Pattern;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import org.mp4parser.boxes.iso14496.part12.ChunkOffsetBox;
import org.mp4parser.boxes.iso14496.part12.MovieBox;
import org.mp4parser.boxes.iso14496.part12.MovieFragmentBox;
import org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationOffsetsBox;
import org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox;
import org.mp4parser.boxes.iso14496.part12.SchemeTypeBox;
import org.mp4parser.boxes.iso14496.part12.TrackBox;
import org.mp4parser.boxes.iso14496.part12.TrackFragmentBox;
import org.mp4parser.boxes.iso14496.part12.TrackRunBox;
import org.mp4parser.boxes.iso23001.part7.AbstractSampleEncryptionBox;
import org.mp4parser.boxes.iso23001.part7.AbstractTrackEncryptionBox;
import org.mp4parser.boxes.iso23001.part7.CencSampleAuxiliaryDataFormat;
import org.mp4parser.boxes.iso23001.part7.TrackEncryptionBox;
import org.mp4parser.boxes.sampleentry.SampleEntry;
import rm.h;
import sl.InterfaceC4815a;
import u0.l;
import ug.C4928b;
import ug.z0;
import um.g;
import xl.AbstractC5236d;
import xl.C5227A;
import yl.v;

/* renamed from: pj.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4600a {
    public static final u0.e a(String str) {
        return new u0.e(o.i(str));
    }

    public static um.d b(String str) {
        MovieBox movieBox;
        MovieBox movieBox2;
        Iterator it;
        TrackBox trackBox;
        TrackBox trackBox2;
        rm.f fVar;
        SampleAuxiliaryInformationOffsetsBox sampleAuxiliaryInformationOffsetsBox;
        int i10;
        long j10;
        long j11;
        long[] jArr;
        int i11;
        List list;
        int i12;
        long j12;
        long j13;
        int i13;
        int i14;
        File file = new File(str);
        FileInputStream fileInputStream = new FileInputStream(file);
        FileChannel channel = fileInputStream.getChannel();
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        Rf.a aVar = new Rf.a();
        aVar.f14437b = randomAccessFile;
        h hVar = new h();
        hVar.f54688a = new Bd.a(14);
        hVar.f54693d = Pattern.compile("(.*)\\((.*?)\\)");
        hVar.f54694e = new StringBuilder();
        hVar.f54695f = new ThreadLocal();
        hVar.f54696g = new ThreadLocal();
        if (h.f54690h != null) {
            hVar.f54692c = new Properties(h.f54690h);
        } else {
            InputStream resourceAsStream = h.class.getResourceAsStream("/isoparser2-default.properties");
            try {
                Properties properties = new Properties();
                hVar.f54692c = properties;
                try {
                    properties.load(resourceAsStream);
                    ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                    if (contextClassLoader == null) {
                        contextClassLoader = ClassLoader.getSystemClassLoader();
                    }
                    Enumeration<URL> resources = contextClassLoader.getResources("isoparser-custom.properties");
                    while (resources.hasMoreElements()) {
                        FileInputStream fileInputStream2 = fileInputStream;
                        InputStream openStream = resources.nextElement().openStream();
                        try {
                            hVar.f54692c.load(openStream);
                            openStream.close();
                            fileInputStream = fileInputStream2;
                        } catch (Throwable th2) {
                            openStream.close();
                            throw th2;
                        }
                    }
                    h.f54690h = hVar.f54692c;
                    try {
                        resourceAsStream.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                } catch (IOException e11) {
                    throw new RuntimeException(e11);
                }
            } finally {
            }
        }
        rm.f fVar2 = new rm.f();
        fVar2.f54689a = channel;
        fVar2.initContainer(channel, -1L, hVar);
        um.d dVar = new um.d();
        Iterator<rm.c> it2 = fVar2.getBoxes().iterator();
        while (true) {
            if (!it2.hasNext()) {
                movieBox = null;
                break;
            }
            rm.c next = it2.next();
            if (next instanceof MovieBox) {
                movieBox = (MovieBox) next;
                break;
            }
        }
        Iterator it3 = movieBox.getBoxes(TrackBox.class).iterator();
        while (it3.hasNext()) {
            TrackBox trackBox3 = (TrackBox) it3.next();
            SchemeTypeBox schemeTypeBox = (SchemeTypeBox) zm.b.a(trackBox3, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schm[0]");
            FileInputStream fileInputStream3 = fileInputStream;
            if (schemeTypeBox != null) {
                it = it3;
                if (schemeTypeBox.getSchemeType().equals("cenc") || schemeTypeBox.getSchemeType().equals("cbc1")) {
                    long trackId = trackBox3.getTrackHeaderBox().getTrackId();
                    StringBuilder o3 = j0.f.o(str, "[");
                    o3.append(trackBox3.getTrackHeaderBox().getTrackId());
                    o3.append("]");
                    String sb2 = o3.toString();
                    long j14 = trackId;
                    int i15 = 0;
                    um.b bVar = new um.b(j14, fVar2, aVar, sb2);
                    Iterator it4 = zm.b.c("moov/trak", fVar2, false).iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            trackBox2 = null;
                            break;
                        }
                        trackBox2 = (TrackBox) it4.next();
                        if (trackBox2.getTrackHeaderBox().getTrackId() == j14) {
                            break;
                        }
                    }
                    for (SchemeTypeBox schemeTypeBox2 : zm.b.c("mdia[0]/minf[0]/stbl[0]/stsd[0]/enc./sinf[0]/schm[0]", trackBox2, false)) {
                    }
                    List boxes = trackBox2.getMediaBox().getMediaInformationBox().getSampleTableBox().getSampleDescriptionBox().getBoxes(SampleEntry.class);
                    bVar.m = new ArrayList();
                    if (zm.b.c("moov/mvex", fVar2, false).isEmpty()) {
                        fVar = fVar2;
                        ChunkOffsetBox chunkOffsetBox = (ChunkOffsetBox) zm.b.a(trackBox2, "mdia[0]/minf[0]/stbl[0]/stco[0]");
                        if (chunkOffsetBox == null) {
                            chunkOffsetBox = (ChunkOffsetBox) zm.b.a(trackBox2, "mdia[0]/minf[0]/stbl[0]/co64[0]");
                        }
                        long[] blowup = trackBox2.getSampleTableBox().getSampleToChunkBox().blowup(chunkOffsetBox.getChunkOffsets().length);
                        C2914i0 c2914i0 = new C2914i0((rm.e) zm.b.a(trackBox2, "mdia[0]/minf[0]/stbl[0]"));
                        c2914i0.n();
                        SampleAuxiliaryInformationOffsetsBox sampleAuxiliaryInformationOffsetsBox2 = (SampleAuxiliaryInformationOffsetsBox) c2914i0.f42132d;
                        SampleAuxiliaryInformationSizesBox sampleAuxiliaryInformationSizesBox = (SampleAuxiliaryInformationSizesBox) c2914i0.f42130b;
                        int length = sampleAuxiliaryInformationOffsetsBox2.getOffsets().length;
                        wm.e eVar = bVar.f56485d;
                        if (length == 1) {
                            long j15 = sampleAuxiliaryInformationOffsetsBox2.getOffsets()[0];
                            if (sampleAuxiliaryInformationSizesBox.getDefaultSampleInfoSize() > 0) {
                                i11 = sampleAuxiliaryInformationSizesBox.getDefaultSampleInfoSize() * sampleAuxiliaryInformationSizesBox.getSampleCount();
                            } else {
                                i11 = 0;
                                for (int i16 = 0; i16 < sampleAuxiliaryInformationSizesBox.getSampleCount(); i16++) {
                                    i11 += sampleAuxiliaryInformationSizesBox.getSampleInfoSizes()[i16];
                                }
                            }
                            ByteBuffer a2 = aVar.a(j15, i11);
                            int i17 = 0;
                            SampleEntry sampleEntry = null;
                            TrackEncryptionBox trackEncryptionBox = null;
                            while (i17 < sampleAuxiliaryInformationSizesBox.getSampleCount()) {
                                long size = sampleAuxiliaryInformationSizesBox.getSize(i17);
                                SampleEntry a10 = ((g) eVar.get(i17)).a();
                                if (sampleEntry != a10) {
                                    trackEncryptionBox = (TrackEncryptionBox) zm.b.b(a10, "sinf[0]/schi[0]/tenc[0]");
                                }
                                if (trackEncryptionBox != null) {
                                    bVar.m.add(um.b.c(size, a2, trackEncryptionBox.getDefaultIvSize()));
                                } else {
                                    bVar.m.add(new CencSampleAuxiliaryDataFormat());
                                }
                                i17++;
                                sampleEntry = a10;
                            }
                        } else {
                            if (sampleAuxiliaryInformationOffsetsBox2.getOffsets().length != blowup.length) {
                                throw new RuntimeException("Number of saio offsets must be either 1 or number of chunks");
                            }
                            int i18 = 0;
                            int i19 = 0;
                            TrackEncryptionBox trackEncryptionBox2 = null;
                            SampleEntry sampleEntry2 = null;
                            while (i18 < blowup.length) {
                                long j16 = sampleAuxiliaryInformationOffsetsBox2.getOffsets()[i18];
                                if (sampleAuxiliaryInformationSizesBox.getDefaultSampleInfoSize() > 0) {
                                    sampleAuxiliaryInformationOffsetsBox = sampleAuxiliaryInformationOffsetsBox2;
                                    i10 = i18;
                                    j10 = sampleAuxiliaryInformationSizesBox.getSampleCount() * blowup[i10];
                                } else {
                                    sampleAuxiliaryInformationOffsetsBox = sampleAuxiliaryInformationOffsetsBox2;
                                    i10 = i18;
                                    long j17 = 0;
                                    for (int i20 = 0; i20 < blowup[i10]; i20++) {
                                        j17 += sampleAuxiliaryInformationSizesBox.getSize(i19 + i20);
                                    }
                                    j10 = j17;
                                }
                                ByteBuffer a11 = aVar.a(j16, j10);
                                int i21 = 0;
                                while (true) {
                                    long j18 = i21;
                                    j11 = blowup[i10];
                                    if (j18 < j11) {
                                        int i22 = i19 + i21;
                                        long size2 = sampleAuxiliaryInformationSizesBox.getSize(i22);
                                        SampleEntry a12 = ((g) eVar.get(i22)).a();
                                        if (sampleEntry2 != a12) {
                                            trackEncryptionBox2 = (TrackEncryptionBox) zm.b.b(a12, "sinf[0]/schi[0]/tenc[0]");
                                        }
                                        if (trackEncryptionBox2 != null) {
                                            jArr = blowup;
                                            bVar.m.add(um.b.c(size2, a11, trackEncryptionBox2.getDefaultIvSize()));
                                        } else {
                                            jArr = blowup;
                                            bVar.m.add(new CencSampleAuxiliaryDataFormat());
                                        }
                                        i21++;
                                        sampleEntry2 = a12;
                                        blowup = jArr;
                                    }
                                }
                                i19 = (int) (i19 + j11);
                                i18 = i10 + 1;
                                sampleAuxiliaryInformationOffsetsBox2 = sampleAuxiliaryInformationOffsetsBox;
                            }
                        }
                    } else {
                        Iterator it5 = fVar2.getBoxes(MovieFragmentBox.class).iterator();
                        while (it5.hasNext()) {
                            MovieFragmentBox movieFragmentBox = (MovieFragmentBox) it5.next();
                            for (TrackFragmentBox trackFragmentBox : movieFragmentBox.getBoxes(TrackFragmentBox.class)) {
                                if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == j14) {
                                    if (trackFragmentBox.getTrackFragmentHeaderBox().hasBaseDataOffset()) {
                                        j13 = trackFragmentBox.getTrackFragmentHeaderBox().getBaseDataOffset();
                                        i12 = i15;
                                    } else {
                                        Iterator it6 = fVar2.getBoxes().iterator();
                                        i12 = i15;
                                        j13 = 0;
                                        for (rm.c cVar = (rm.c) it6.next(); cVar != movieFragmentBox; cVar = (rm.c) it6.next()) {
                                            j13 = cVar.getSize() + j13;
                                        }
                                    }
                                    TrackEncryptionBox trackEncryptionBox3 = (TrackEncryptionBox) zm.b.b((rm.e) boxes.get(zm.a.l(trackFragmentBox.getTrackFragmentHeaderBox().getSampleDescriptionIndex() - 1)), "sinf[0]/schi[0]/tenc[0]");
                                    list = boxes;
                                    C2914i0 c2914i02 = new C2914i0(trackFragmentBox);
                                    c2914i02.n();
                                    SampleAuxiliaryInformationOffsetsBox sampleAuxiliaryInformationOffsetsBox3 = (SampleAuxiliaryInformationOffsetsBox) c2914i02.f42132d;
                                    SampleAuxiliaryInformationSizesBox sampleAuxiliaryInformationSizesBox2 = (SampleAuxiliaryInformationSizesBox) c2914i02.f42130b;
                                    long[] offsets = sampleAuxiliaryInformationOffsetsBox3.getOffsets();
                                    List boxes2 = trackFragmentBox.getBoxes(TrackRunBox.class);
                                    j12 = j14;
                                    int i23 = i12;
                                    int i24 = i23;
                                    while (i23 < offsets.length) {
                                        int size3 = ((TrackRunBox) boxes2.get(i23)).getEntries().size();
                                        long j19 = offsets[i23];
                                        long[] jArr2 = offsets;
                                        int i25 = i23;
                                        rm.f fVar3 = fVar2;
                                        int i26 = i24;
                                        long j20 = 0;
                                        while (true) {
                                            i13 = i24 + size3;
                                            if (i26 >= i13) {
                                                break;
                                            }
                                            j20 += sampleAuxiliaryInformationSizesBox2.getSize(i26);
                                            i26++;
                                            it5 = it5;
                                            movieFragmentBox = movieFragmentBox;
                                        }
                                        Iterator it7 = it5;
                                        MovieFragmentBox movieFragmentBox2 = movieFragmentBox;
                                        ByteBuffer a13 = aVar.a(j13 + j19, j20);
                                        int i27 = i24;
                                        while (i27 < i13) {
                                            short size4 = sampleAuxiliaryInformationSizesBox2.getSize(i27);
                                            if (trackEncryptionBox3 != null) {
                                                i14 = i27;
                                                bVar.m.add(um.b.c(size4, a13, trackEncryptionBox3.getDefaultIvSize()));
                                            } else {
                                                i14 = i27;
                                                bVar.m.add(new CencSampleAuxiliaryDataFormat());
                                            }
                                            i27 = i14 + 1;
                                        }
                                        i23 = i25 + 1;
                                        i24 = i13;
                                        offsets = jArr2;
                                        fVar2 = fVar3;
                                        it5 = it7;
                                        movieFragmentBox = movieFragmentBox2;
                                    }
                                } else {
                                    list = boxes;
                                    i12 = i15;
                                    j12 = j14;
                                }
                                boxes = list;
                                i15 = i12;
                                j14 = j12;
                                fVar2 = fVar2;
                                it5 = it5;
                                movieFragmentBox = movieFragmentBox;
                            }
                        }
                        fVar = fVar2;
                    }
                    dVar.a(bVar);
                    fVar2 = fVar;
                    fileInputStream = fileInputStream3;
                    it3 = it;
                }
            } else {
                it = it3;
            }
            rm.f fVar4 = fVar2;
            if (schemeTypeBox == null || !schemeTypeBox.getSchemeType().equals("piff")) {
                fVar2 = fVar4;
                long trackId2 = trackBox3.getTrackHeaderBox().getTrackId();
                StringBuilder o10 = j0.f.o(str, "[");
                o10.append(trackBox3.getTrackHeaderBox().getTrackId());
                o10.append("]");
                dVar.a(new um.e(trackId2, fVar2, aVar, o10.toString()));
            } else {
                long trackId3 = trackBox3.getTrackHeaderBox().getTrackId();
                StringBuilder o11 = j0.f.o(str, "[");
                o11.append(trackBox3.getTrackHeaderBox().getTrackId());
                o11.append("]");
                fVar2 = fVar4;
                um.f fVar5 = new um.f(trackId3, fVar2, aVar, o11.toString());
                Iterator it8 = zm.b.c("moov/trak", fVar2, false).iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        trackBox = null;
                        break;
                    }
                    trackBox = (TrackBox) it8.next();
                    if (trackBox.getTrackHeaderBox().getTrackId() == trackId3) {
                        break;
                    }
                }
                fVar5.m = new ArrayList();
                if (!zm.b.c("moov/mvex", fVar2, false).isEmpty()) {
                    for (MovieFragmentBox movieFragmentBox3 : fVar2.getBoxes(MovieFragmentBox.class)) {
                        for (TrackFragmentBox trackFragmentBox2 : movieFragmentBox3.getBoxes(TrackFragmentBox.class)) {
                            if (trackFragmentBox2.getTrackFragmentHeaderBox().getTrackId() == trackId3) {
                                ((AbstractTrackEncryptionBox) zm.b.a(trackBox, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schi[0]/uuid[0]")).getDefault_KID();
                                if (!trackFragmentBox2.getTrackFragmentHeaderBox().hasBaseDataOffset()) {
                                    Iterator it9 = fVar2.getBoxes().iterator();
                                    while (true) {
                                        rm.c cVar2 = (rm.c) it9.next();
                                        if (cVar2 == movieFragmentBox3) {
                                            break;
                                        }
                                        cVar2.getSize();
                                    }
                                } else {
                                    trackFragmentBox2.getTrackFragmentHeaderBox().getBaseDataOffset();
                                }
                                trackFragmentBox2.getBoxes(TrackRunBox.class);
                                Iterator<CencSampleAuxiliaryDataFormat> it10 = ((AbstractSampleEncryptionBox) trackFragmentBox2.getBoxes(AbstractSampleEncryptionBox.class).get(0)).getEntries().iterator();
                                while (it10.hasNext()) {
                                    fVar5.m.add(it10.next());
                                }
                            }
                        }
                    }
                }
                dVar.a(fVar5);
            }
            fileInputStream = fileInputStream3;
            it3 = it;
        }
        FileInputStream fileInputStream4 = fileInputStream;
        Iterator<rm.c> it11 = fVar2.getBoxes().iterator();
        while (true) {
            if (!it11.hasNext()) {
                movieBox2 = null;
                break;
            }
            rm.c next2 = it11.next();
            if (next2 instanceof MovieBox) {
                movieBox2 = (MovieBox) next2;
                break;
            }
        }
        dVar.f56483a = movieBox2.getMovieHeaderBox().getMatrix();
        fileInputStream4.close();
        return dVar;
    }

    public static p5.a c(Y6.b bVar) {
        long j10 = 0;
        long j11 = 0;
        String str = "";
        String str2 = str;
        String str3 = str2;
        while (true) {
            int f6 = bVar.f();
            if (f6 == 0) {
                return new p5.a(j10, j11, str, str2, str3);
            }
            int i10 = f6 >>> 3;
            int i11 = f6 & 7;
            switch (i10) {
                case 1:
                    Y6.b.a(i10, 0, i11);
                    j10 = bVar.g();
                    break;
                case 2:
                    Y6.b.a(i10, 0, i11);
                    j11 = bVar.g();
                    break;
                case 3:
                    Y6.b.a(i10, 0, i11);
                    bVar.g();
                    break;
                case 4:
                    Y6.b.a(i10, 2, i11);
                    str = bVar.e();
                    break;
                case 5:
                    Y6.b.a(i10, 0, i11);
                    bVar.g();
                    break;
                case 6:
                    Y6.b.a(i10, 2, i11);
                    str2 = bVar.e();
                    break;
                case 7:
                    Y6.b.a(i10, 0, i11);
                    bVar.g();
                    break;
                case 8:
                    Y6.b.a(i10, 2, i11);
                    str3 = bVar.e();
                    break;
                default:
                    bVar.h(i11);
                    break;
            }
        }
    }

    public static C4430a d(Y6.b bVar) {
        while (true) {
            int f6 = bVar.f();
            if (f6 == 0) {
                return new C4430a(12);
            }
            int i10 = f6 >>> 3;
            int i11 = f6 & 7;
            if (i10 == 1) {
                Y6.b.a(i10, 2, i11);
                bVar.e();
            } else if (i10 == 2) {
                Y6.b.a(i10, 2, i11);
                bVar.e();
            } else if (i10 == 3) {
                Y6.b.a(i10, 0, i11);
                bVar.g();
            } else if (i10 == 4) {
                Y6.b.a(i10, 2, i11);
                bVar.c();
            } else if (i10 != 6) {
                bVar.h(i11);
            } else {
                Y6.b.a(i10, 2, i11);
                Y6.b d7 = bVar.d();
                while (true) {
                    int f10 = d7.f();
                    if (f10 != 0) {
                        int i12 = f10 >>> 3;
                        int i13 = f10 & 7;
                        if (i12 != 1) {
                            d7.h(i13);
                        } else {
                            Y6.b.a(i12, 2, i13);
                            d7.c();
                        }
                    }
                }
            }
        }
    }

    public static void e(Y6.b bVar, HashMap hashMap) {
        int i10;
        int i11;
        Y6.b bVar2;
        int i12 = 0;
        p5.d dVar = null;
        int i13 = 0;
        while (true) {
            int f6 = bVar.f();
            if (f6 == 0) {
                if (dVar != null) {
                    hashMap.put(Integer.valueOf(i13), dVar);
                    return;
                }
                return;
            }
            int i14 = f6 >>> 3;
            int i15 = f6 & 7;
            int i16 = 1;
            if (i14 == 1) {
                i10 = i12;
                Y6.b.a(i14, i10, i15);
                i13 = (int) bVar.g();
            } else if (i14 != 2) {
                bVar.h(i15);
                i10 = i12;
            } else {
                Y6.b.a(i14, 2, i15);
                Y6.b d7 = bVar.d();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int i17 = i12;
                String str = "";
                while (true) {
                    int f10 = d7.f();
                    if (f10 != 0) {
                        int i18 = f10 >>> 3;
                        int i19 = f10 & 7;
                        switch (i18) {
                            case 1:
                                i11 = i12;
                                bVar2 = d7;
                                Y6.b.a(i18, i11, i19);
                                i17 = (int) bVar2.g();
                                break;
                            case 2:
                                bVar2 = d7;
                                Y6.b.a(i18, 2, i19);
                                str = bVar2.e();
                                i11 = 0;
                                break;
                            case 3:
                                Y6.b.a(i18, 2, i19);
                                Y6.b d8 = d7.d();
                                String str2 = "";
                                long j10 = 0;
                                while (true) {
                                    int f11 = d8.f();
                                    if (f11 == 0) {
                                        bVar2 = d7;
                                        arrayList.add(new p5.c(str2, j10));
                                        i11 = 0;
                                        break;
                                    } else {
                                        int i20 = f11 >>> 3;
                                        Y6.b bVar3 = d7;
                                        int i21 = f11 & 7;
                                        if (i20 == i16) {
                                            Y6.b.a(i20, 2, i21);
                                            str2 = d8.e();
                                        } else if (i20 != 2) {
                                            d8.h(i21);
                                        } else {
                                            Y6.b.a(i20, 0, i21);
                                            j10 = d8.g();
                                        }
                                        d7 = bVar3;
                                        i16 = 1;
                                    }
                                }
                            case 4:
                                Y6.b.a(i18, 2, i19);
                                arrayList4.add(c(d7.d()));
                                bVar2 = d7;
                                i11 = 0;
                                break;
                            case 5:
                                Y6.b.a(i18, 2, i19);
                                arrayList5.add(d(d7.d()));
                                bVar2 = d7;
                                i11 = 0;
                                break;
                            case 6:
                                Y6.b.a(i18, i12, i19);
                                d7.g();
                                i11 = i12;
                                bVar2 = d7;
                                break;
                            case 7:
                                Y6.b.a(i18, 2, i19);
                                arrayList2.add(d7.e());
                                bVar2 = d7;
                                i11 = 0;
                                break;
                            case 8:
                                Y6.b.a(i18, i12, i19);
                                d7.g();
                                i11 = i12;
                                bVar2 = d7;
                                break;
                            case 9:
                                Y6.b.a(i18, 2, i19);
                                arrayList3.add(d7.e());
                                bVar2 = d7;
                                i11 = 0;
                                break;
                            default:
                                d7.h(i19);
                                bVar2 = d7;
                                i11 = 0;
                                break;
                        }
                        i12 = i11;
                        d7 = bVar2;
                        i16 = 1;
                    } else {
                        i10 = i12;
                        dVar = new p5.d(i17, str, arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
                    }
                }
            }
            i12 = i10;
        }
    }

    public static z0 f(List list) {
        return new z0((C4928b) list.get(0));
    }

    public static final String[] g(l lVar) {
        Intrinsics.b(lVar, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType");
        return (String[]) ((u0.e) lVar).f55294b.toArray(new String[0]);
    }

    public static final Object h(AbstractC5236d abstractC5236d, String discriminator, C5227A c5227a, InterfaceC4815a interfaceC4815a) {
        Intrinsics.d(abstractC5236d, "<this>");
        Intrinsics.d(discriminator, "discriminator");
        return new v(abstractC5236d, c5227a, discriminator, interfaceC4815a.getDescriptor()).A(interfaceC4815a);
    }
}
