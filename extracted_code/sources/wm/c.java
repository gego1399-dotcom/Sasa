package wm;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import org.mp4parser.boxes.iso14496.part12.TrackFragmentHeaderBox;
import org.mp4parser.boxes.sampleentry.SampleEntry;
import um.g;

/* loaded from: classes4.dex */
public final class c implements g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f57286a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f57287b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f57288c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TrackFragmentHeaderBox f57289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f57290e;

    public c(d dVar, long j10, ByteBuffer byteBuffer, int i10, TrackFragmentHeaderBox trackFragmentHeaderBox) {
        this.f57290e = dVar;
        this.f57286a = j10;
        this.f57287b = byteBuffer;
        this.f57288c = i10;
        this.f57289d = trackFragmentHeaderBox;
    }

    @Override // um.g
    public final SampleEntry a() {
        ArrayList arrayList = this.f57290e.f57301k;
        return (SampleEntry) arrayList.get(arrayList.size() == 1 ? 0 : zm.a.l(Math.max(0L, this.f57289d.getSampleDescriptionIndex() - 1)));
    }

    @Override // um.g
    public final void b(WritableByteChannel writableByteChannel) {
        ByteBuffer byteBuffer = (ByteBuffer) ((ByteBuffer) this.f57287b.position(this.f57288c)).slice().limit(zm.a.l(this.f57286a));
        System.err.println(byteBuffer.position() + "/" + byteBuffer.limit());
        writableByteChannel.write(byteBuffer);
    }

    @Override // um.g
    public final long getSize() {
        return this.f57286a;
    }
}
