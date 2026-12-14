package org.mp4parser.boxes.sampleentry;

import io.sentry.SentryOptions;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mp4parser.boxes.iso14496.part12.MediaDataBox;
import rm.c;
import rm.f;
import um.g;

/* loaded from: classes4.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53701a = 1;

    /* renamed from: b, reason: collision with root package name */
    public long f53702b;

    /* renamed from: c, reason: collision with root package name */
    public Object f53703c;

    public /* synthetic */ a() {
    }

    @Override // rm.c, org.mp4parser.boxes.sampleentry.SampleEntry
    public final void getBox(WritableByteChannel writableByteChannel) {
        switch (this.f53701a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) this.f53703c;
                byteBuffer.rewind();
                writableByteChannel.write(byteBuffer);
                break;
            default:
                ByteBuffer allocate = ByteBuffer.allocate(16);
                long size = getSize();
                long j10 = 8 + size;
                if (j10 < 4294967296L) {
                    allocate.putInt((int) size);
                } else {
                    allocate.putInt((int) 1);
                }
                allocate.put(f.b(MediaDataBox.TYPE));
                if (j10 < 4294967296L) {
                    allocate.put(new byte[8]);
                } else {
                    allocate.putLong(size);
                }
                allocate.rewind();
                writableByteChannel.write(allocate);
                vm.a.f56890f.t(Long.valueOf(this.f53702b), "About to write {}");
                Iterator it = ((ArrayList) this.f53703c).iterator();
                long j11 = 0;
                long j12 = 0;
                while (it.hasNext()) {
                    for (g gVar : (List) it.next()) {
                        gVar.b(writableByteChannel);
                        long size2 = gVar.getSize() + j11;
                        if (size2 > SentryOptions.MAX_EVENT_SIZE_BYTES) {
                            size2 -= SentryOptions.MAX_EVENT_SIZE_BYTES;
                            j12++;
                            vm.a.f56890f.t(Long.valueOf(j12), "Written {} MB");
                        }
                        j11 = size2;
                    }
                }
                break;
        }
    }

    @Override // rm.c, org.mp4parser.boxes.sampleentry.SampleEntry
    public final long getSize() {
        switch (this.f53701a) {
            case 0:
                return this.f53702b;
            default:
                return this.f53702b + 16;
        }
    }

    @Override // rm.c
    public final String getType() {
        switch (this.f53701a) {
            case 0:
                return "----";
            default:
                return MediaDataBox.TYPE;
        }
    }

    public a(ByteBuffer byteBuffer, long j10) {
        this.f53702b = j10;
        this.f53703c = byteBuffer;
    }
}
